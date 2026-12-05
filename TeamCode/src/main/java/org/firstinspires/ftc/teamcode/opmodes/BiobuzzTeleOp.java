package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.util.ValueTurnover;
import org.firstinspires.ftc.teamcode.commands.*;
import org.firstinspires.ftc.teamcode.subsystems.ButterflyChassis;

import java.util.List;
import org.firstinspires.ftc.teamcode.commands.CommandScheduler;
import org.firstinspires.ftc.teamcode.commands.InstantCommand;
import org.firstinspires.ftc.teamcode.commands.Trigger;
import org.firstinspires.ftc.teamcode.subsystems.*;


@TeleOp
public class BiobuzzTeleOp extends OpMode {

    Intake intake;
    FlyWheelLauncher launcher;
    TransferSystem transfer;
    ButterflyChassis chassis;
//    TelemetryManager panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();
    private double launcherPower = 1820;


    private List<LynxModule> hubs;

    private boolean isHiveLeft = false;
    private Pose2D rotateTarget = new Pose2D(DistanceUnit.INCH ,-12 ,16 ,AngleUnit.DEGREES, 0);

    @Override
    public void init() {
        intake = new Intake(hardwareMap, telemetry);
        launcher = new FlyWheelLauncher(hardwareMap, telemetry);
        transfer = new TransferSystem(hardwareMap, telemetry);
        chassis = new ButterflyChassis(hardwareMap, telemetry);
        hubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule module : hubs) {
            module.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }

        CommandScheduler.getInstance().registerSubsystem(intake, launcher, transfer, chassis);

        Command targetAngle = launcher.autoTurn(()->rotateTarget, ()->chassis.getPose());

        Command launch = new SequentialCommandGroup(launcher.resetLoading(), transfer.loadLauncher(),
                new WaitCommand(500), transfer.stopTransfer(), launcher.loadLauncher());

        new Trigger(()->gamepad1.a).onTrue(intake.startIntake());
        new Trigger(()->gamepad1.b).onTrue(intake.stopIntake());
        new Trigger(()->gamepad1.y).onTrue(intake.reverseIntake());
        new Trigger(()->gamepad1.x).flipFlop(intake.flowerUp(), intake.flowerDown());
        new Trigger(()->gamepad2.a).onTrue(launcher.chargeLauncher(launcherPower));
        new Trigger(()->gamepad2.dpad_left).onTrue(new InstantCommand(()->launcherPower += 40));
        new Trigger(()->gamepad2.dpad_right).onTrue(new InstantCommand(()->launcherPower -= 40));
        new Trigger(()->gamepad2.b).onTrue(launcher.stopMotor());
        new Trigger(()->gamepad2.y).onTrue(transfer.loadLauncher());
        new Trigger(()->gamepad2.x).onTrue(transfer.stopTransfer());
        new Trigger(()->gamepad2.left_bumper).onTrue(launcher.loadLauncher());
        new Trigger(()->gamepad2.dpad_down).onTrue(transfer.reverseTransfer());
        new Trigger(()->gamepad2.dpad_up).onTrue(launcher.resetLoading());
        new Trigger(()->gamepad2.dpad_left).onTrue(launcher.blockTransfer());

        new Trigger(()->intake.getAmps() > 2).onTrue(transfer.loadLauncher()).onFalse(
                new SequentialCommandGroup(new WaitCommand(250), transfer.stopTransfer()));

        new Trigger(()->gamepad1.dpad_up).onTrue(launcher.turnTurret(45, ()->chassis.getPose()));
        new Trigger(()->gamepad1.dpad_left).onTrue(launcher.turnTurret(110, ()->chassis.getPose()));
        new Trigger(()->gamepad1.dpad_down).onTrue(launcher.turnTurret(180, ()->chassis.getPose()));
        new Trigger(()->gamepad1.dpad_right).onTrue(launcher.turnTurret(240, ()->chassis.getPose()));


//        new Trigger(()->gamepad1.a && !intake.intakeUp).onTrue(intake.startIntake());
//        new Trigger(()->gamepad1.b).onTrue(intake.stopIntake());
//        new Trigger(()->gamepad1.dpad_down).onTrue(intake.intakeDown());
//        new Trigger(()->gamepad1.dpad_up).onTrue(intake.intakeUp());
        new Trigger(()->gamepad1.right_trigger_pressed).whileTrue(new FunctionalCommand(
                ()->{}, ()->chassis.setMaxSpeed(1 - gamepad1.right_trigger),
        (interrupted)->{}, ()->false
        )).onFalse(new InstantCommand(()->chassis.setMaxSpeed(1)));
        new Trigger(()->gamepad1.right_bumper).flipFlop(targetAngle, targetAngle.cancel());
        new Trigger(()->gamepad1.left_bumper).onTrue(new InstantCommand(
                ()->{if (isHiveLeft) {
                    rotateTarget = new Pose2D(DistanceUnit.INCH, -12 ,16, AngleUnit.DEGREES, 0);
                    isHiveLeft = false;
                } else {
                    rotateTarget = new Pose2D(DistanceUnit.INCH, -12 ,-16, AngleUnit.DEGREES, 0);
                    isHiveLeft = true;
                }
                }));

        chassis.setDefaultCommand(new InstantCommand(()->{chassis.mecanumDriveFieldCentric(
                gamepad1.left_stick_x, gamepad1.left_stick_y, gamepad1.right_stick_x);}, chassis));
    }

    @Override
    public void start() {
        chassis.setCurrentPose(ValueTurnover.getInstance().getCurrentPos());
    }

    @Override
    public void loop() {
        for (LynxModule module : hubs) {
            module.clearBulkCache();
        }
//        panelsTelemetry.addData("launcher velocity", launcher.launcherVelocity());
//        panelsTelemetry.update(telemetry);
        CommandScheduler.getInstance().run();
    }

    public void stop() {
        CommandScheduler.getInstance().endAll();
    }

}
