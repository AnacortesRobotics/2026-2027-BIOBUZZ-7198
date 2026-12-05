package org.firstinspires.ftc.teamcode.opmodes;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import org.firstinspires.ftc.teamcode.commands.*;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.ButterflyChassis;
import org.firstinspires.ftc.teamcode.subsystems.FlyWheelLauncher;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.TransferSystem;
import org.firstinspires.ftc.teamcode.util.ValueTurnover;

import java.util.List;

import static com.pedropathing.api.Paths.line;

@Autonomous
public class BiobuzzAutoThree extends OpMode {

    Intake intake;
    FlyWheelLauncher launcher;
    TransferSystem transfer;
    ButterflyChassis chassis;

    private final PoseFactory p = PoseFactory.degrees();

    private List<LynxModule> hubs;

    @Override
    public void init() {
        hubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule module : hubs) {
            module.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }

        intake = new Intake(hardwareMap, telemetry);
        launcher = new FlyWheelLauncher(hardwareMap, telemetry);
        transfer = new TransferSystem(hardwareMap, telemetry);
        chassis = new ButterflyChassis(hardwareMap, telemetry);

        CommandScheduler.getInstance().registerSubsystem(intake, launcher, transfer, chassis);

    }

    @Override
    public void start() {
        chassis.setCurrentPose(p.of(-72 + chassis.ROBOT_LENGTH/2, -47.5 + chassis.ROBOT_WIDTH/2, 0));

        CommandScheduler.getInstance().schedule(
                new SequentialCommandGroup(
                        new WaitCommand(20000),
                        launcher.chargeLauncher(1640),
                        new FollowCommand(line(p.of(-72 + chassis.ROBOT_LENGTH/2, -47.5 + chassis.ROBOT_WIDTH/2, 0),
                                p.of(-60, -60, 45)) ,chassis, new Mecanum(hardwareMap, Constants.drivetrainConfig), Constants.foresightConfig),
                        new HoldCommand(p.of(-60, -60, 45) ,chassis, new Mecanum(hardwareMap, Constants.drivetrainConfig), Constants.foresightConfig),
                        new WaitCommand(2000),
                        transfer.loadLauncher(), launcher.loadLauncher(),
                        new WaitCommand(6000),
                        transfer.stopTransfer(), launcher.stopMotor(),
                        new FollowCommand(line(p.of(-60, -60, 45),
                                p.of(-60, 44, 0)).linear(Math.PI/4, 0),
                                chassis, new Mecanum(hardwareMap, Constants.drivetrainConfig), Constants.foresightConfig),
                        new HoldCommand(p.of(-60, 44, 0),
                                chassis, new Mecanum(hardwareMap, Constants.drivetrainConfig), Constants.foresightConfig)
                ));
    }


    @Override
    public void loop() {
        for (LynxModule module : hubs) {
            module.clearBulkCache();
        }
        CommandScheduler.getInstance().run();
        CommandScheduler.getInstance().printCommandData(telemetry);
    }

    @Override
    public void stop() {
        ValueTurnover.getInstance().setCurrentPos(chassis.getPose());
        CommandScheduler.getInstance().endAll();
    }

}
