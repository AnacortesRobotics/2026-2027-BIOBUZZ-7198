package org.firstinspires.ftc.teamcode.opmodes;


import com.pedropathing.api.PoseFactory;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import org.firstinspires.ftc.teamcode.util.ValueTurnover;
import org.firstinspires.ftc.teamcode.commands.CommandScheduler;
import org.firstinspires.ftc.teamcode.commands.FollowCommand;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.ButterflyChassis;

import java.util.List;

import static com.pedropathing.api.Paths.line;

@Autonomous
public class BiobuzzAutoTwo extends OpMode {

    ButterflyChassis chassis;
    private final PoseFactory p = PoseFactory.degrees();
    private List<LynxModule> hubs;

    @Override
    public void init() {
        hubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule module : hubs) {
            module.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }

        chassis = new ButterflyChassis(hardwareMap, telemetry);

        CommandScheduler.getInstance().registerSubsystem(chassis);
    }

    @Override
    public void start() {
        chassis.setCurrentPose(p.of(-72 + chassis.ROBOT_LENGTH/2, 72 - chassis.ROBOT_WIDTH/2, 0));
        CommandScheduler.getInstance().schedule(
//                new FunctionalCommand(()->{}, ()->{
//                    chassis.mecanumDrive();
//                })

//                new FollowCommand(line(p.of(-72 + chassis.ROBOT_LENGTH/2, 72 - chassis.ROBOT_WIDTH/2, 0),
//                        p.of(0, 72 - chassis.ROBOT_WIDTH/2, 0)).constant(0), chassis, new Mecanum(hardwareMap, Constants.drivetrainConfig), Constants.foresightConfig)

                new FollowCommand(line(p.of(-72 + chassis.ROBOT_LENGTH/2, 72 - chassis.ROBOT_WIDTH/2, 0),
                        p.of(-62, 52, 0)).constant(0), chassis, new Mecanum(hardwareMap, Constants.drivetrainConfig), Constants.foresightConfig)
        );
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
