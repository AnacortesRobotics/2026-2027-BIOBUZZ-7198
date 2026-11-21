package org.firstinspires.ftc.teamcode.opmodes;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import org.firstinspires.ftc.teamcode.util.ValueTurnover;
import org.firstinspires.ftc.teamcode.commands.*;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.ButterflyChassis;

import java.util.List;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;

@Autonomous
public class BiobuzzAutoOne extends OpMode {

    ButterflyChassis chassis;
//    Intake intake;
//    Launcher launcher;
//    TransferSystem transfer;

    private final PoseFactory p = PoseFactory.degrees();

    private List<LynxModule> hubs;

    @Override
    public void init() {
        hubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule module : hubs) {
            module.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }

//        intake = new Intake(hardwareMap, telemetry);
//        launcher = new Launcher(hardwareMap, telemetry);
//        transfer = new TransferSystem(hardwareMap, telemetry);
        chassis = new ButterflyChassis(hardwareMap, telemetry);

        CommandScheduler.getInstance().registerSubsystem(/*intake, launcher, transfer,*/ chassis);

    }

    @Override
    public void start() {
        chassis.setCurrentPose(p.of(-23.5 + chassis.ROBOT_LENGTH/2, -72 + chassis.ROBOT_WIDTH/2, 90));

        CommandScheduler.getInstance().schedule(
                new SequentialCommandGroup(
//                    intake.intakeDown(),
//                    new FollowCommand(line(p.of(-23.5 + chassis.ROBOT_LENGTH/2, -72 + chassis.ROBOT_WIDTH/2, 90),
//                                p.of(-24 + chassis.ROBOT_LENGTH/2, -70 + chassis.ROBOT_WIDTH/2, -5)).linear(0 ,.0873),
//                                chassis, new Mecanum(hardwareMap, Constants.drivetrainConfig) ,Constants.slowForesightConfig),
                    new ParallelRaceCommandGroup(
                        new HoldCommand(p.of(-23.5 + chassis.ROBOT_LENGTH/2, -72 + chassis.ROBOT_WIDTH/2, 90),
                        chassis, new Mecanum(hardwareMap, Constants.drivetrainConfig) ,Constants.foresightConfig),
//                new RepeatCommand(
//                        new SequentialCommandGroup(
//                                launcher.launch(),
//                                transfer.loadLauncher(),
//                                new WaitCommand(1500),
//                                transfer.stopTransfer()
//                        ), 3),
//                launcher.launch(),
                new WaitCommand(2000)),
                new FollowCommand(curve(p.of(-23.5 + chassis.ROBOT_LENGTH/2, -72 + chassis.ROBOT_WIDTH/2, 90),
                        p.of(-48, -48 ,90), p.of(-60, 24, 90)).constant(Math.PI/2),
                        chassis, new Mecanum(hardwareMap, Constants.drivetrainConfig), Constants.foresightConfig),
                new HoldCommand(p.of(-58, 19, 90),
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
