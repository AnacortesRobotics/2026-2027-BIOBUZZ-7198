package org.firstinspires.ftc.teamcode.opmodes;

import com.bylazar.gamepad.GamepadManager;
import com.bylazar.gamepad.PanelsGamepad;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Gamepad;
import org.firstinspires.ftc.teamcode.commands.CommandScheduler;
import org.firstinspires.ftc.teamcode.commands.Trigger;
import org.firstinspires.ftc.teamcode.subsystems.FlyWheelLauncher;
import org.firstinspires.ftc.teamcode.subsystems.Launcher;


@TeleOp
public class FlywheelLauncherTest extends OpMode {
    FlyWheelLauncher launcher;

    double currentVelocity;
    double maxVelocity = 0.0;
    TelemetryManager panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();
    GamepadManager g1 = PanelsGamepad.INSTANCE.getFirstManager();
    GamepadManager g2 = PanelsGamepad.INSTANCE.getSecondManager();


    @Override
    public void init() {
        launcher = new FlyWheelLauncher(hardwareMap, telemetry);

        new Trigger(()-> gamepad1.a).onTrue(launcher.chargeLauncher(1900));
        new Trigger(()-> gamepad1.y).onTrue(launcher.chargeLauncher(1800));
        new Trigger(()-> gamepad1.b).onTrue(launcher.stopMotor());

        CommandScheduler.getInstance().registerSubsystem(launcher);
    }

    @Override
    public void loop() {
        Gamepad g1 = this.g1.asCombinedFTCGamepad(gamepad1);
        panelsTelemetry.addData("launcher velocity", launcher.launcherVelocity());
        panelsTelemetry.update(telemetry);
        CommandScheduler.getInstance().run();
        }
}
