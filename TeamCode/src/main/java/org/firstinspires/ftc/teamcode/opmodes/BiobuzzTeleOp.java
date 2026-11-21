package org.firstinspires.ftc.teamcode.opmodes;

import android.provider.Settings;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.commands.CommandScheduler;
import org.firstinspires.ftc.teamcode.commands.InstantCommand;
import org.firstinspires.ftc.teamcode.commands.SequentialCommandGroup;
import org.firstinspires.ftc.teamcode.commands.Trigger;
import org.firstinspires.ftc.teamcode.subsystems.*;


@TeleOp
public class BiobuzzTeleOp extends OpMode {

    Intake intake;
    FlyWheelLauncher launcher;
    TransferSystem transfer;
    ButterflyChassis chassis;
    TelemetryManager panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();



    @Override
    public void init() {
        intake = new Intake(hardwareMap, telemetry);
        launcher = new FlyWheelLauncher(hardwareMap, telemetry);
        transfer = new TransferSystem(hardwareMap, telemetry);
        chassis = new ButterflyChassis(hardwareMap, telemetry);


        new Trigger(()->gamepad1.a).onTrue(intake.startIntake());
        new Trigger(()->gamepad1.b).onTrue(intake.stopIntake());

        new Trigger(()->gamepad2.a).onTrue(launcher.chargeLauncher(1900));
        new Trigger(()->gamepad2.b).onTrue(launcher.stopMotor());
        new Trigger(()->gamepad2.y).onTrue(transfer.loadLauncher());
        new Trigger(()->gamepad2.x).onTrue(transfer.stopTransfer()).onTrue(launcher.stopLoading());
        new Trigger(()->gamepad2.left_bumper).onTrue(launcher.loadLauncher());
        new Trigger(()-> gamepad2.right_bumper).onTrue(launcher.reverseLoading());

        chassis.setDefaultCommand( new InstantCommand(()->{chassis.mecanumDriveFieldCentric(
                gamepad1.left_stick_x, gamepad1.left_stick_y, gamepad1.right_stick_x);}, chassis));


        CommandScheduler.getInstance().registerSubsystem(intake, launcher, transfer, chassis);
    }

    @Override
    public void loop() {
        panelsTelemetry.addData("launcher velocity", launcher.launcherVelocity());
        panelsTelemetry.update(telemetry);
        CommandScheduler.getInstance().run();
    }

    public void stop() {
        CommandScheduler.getInstance().endAll();
    }

}
