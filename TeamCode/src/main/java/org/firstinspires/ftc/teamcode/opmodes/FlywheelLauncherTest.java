package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.commands.CommandScheduler;
import org.firstinspires.ftc.teamcode.commands.Trigger;
import org.firstinspires.ftc.teamcode.subsystems.FlyWheelLauncher;
import org.firstinspires.ftc.teamcode.subsystems.Launcher;


@TeleOp
public class FlywheelLauncherTest extends OpMode {
    FlyWheelLauncher launcher;

    double currentVelocity;
    double maxVelocity = 0.0;
    @Override
    public void init() {
        launcher = new FlyWheelLauncher(hardwareMap, telemetry);

        new Trigger(()->gamepad1.a).onTrue(launcher.chargeLauncher(1));
        new Trigger(()->gamepad1.b).onTrue(launcher.stopMotor());

        CommandScheduler.getInstance().registerSubsystem(launcher);
    }

    @Override
    public void loop() {
        CommandScheduler.getInstance().run();
        }
}
