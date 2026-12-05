package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.hardware.rev.RevColorSensorV3;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.*;
import org.firstinspires.ftc.teamcode.commands.CommandScheduler;
import org.firstinspires.ftc.teamcode.commands.FunctionalCommand;
import org.firstinspires.ftc.teamcode.commands.InstantCommand;
import org.firstinspires.ftc.teamcode.commands.Trigger;
import org.firstinspires.ftc.teamcode.subsystems.ButterflyChassis;
import org.firstinspires.ftc.teamcode.subsystems.SubsystemTest;

import java.util.List;

@TeleOp
public class CommandTest extends OpMode {

//    private ButterflyChassis butterflyChassis;

    public DcMotorEx testMotor;
    public CRServo testServo;
    public RevColorSensorV3 colorSensor;
    public TouchSensor touchSensor;

    private Trigger gamepadTest;

    private List<LynxModule> hubs;

    @Override
    public void init() {

        hubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule module : hubs) {
            module.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }

        testMotor = hardwareMap.get(DcMotorEx.class, "launcher");
//        testServo = hardwareMap.get(CRServo.class, "crServo");
//        colorSensor = hardwareMap.get(RevColorSensorV3.class, "colorSens");
//        touchSensor = hardwareMap.get(TouchSensor.class, "touchSens");


//        butterflyChassis = new ButterflyChassis(hardwareMap, telemetry);
//        CommandScheduler.getInstance().registerSubsystem(butterflyChassis);

//        butterflyChassis.setDefaultCommand(new InstantCommand(()->{
//            if (!butterflyChassis.isTankDrive().getAsBoolean()) {
//                butterflyChassis.mecanumDrive(
//                    gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
//            } else {
//                butterflyChassis.tankDrive(
//                        gamepad1.left_stick_y,/* gamepad1.left_stick_y,*/ gamepad1.right_stick_y);
//            }}, butterflyChassis));
//        new Trigger(()->gamepad1.right_trigger_pressed).whileTrue(new FunctionalCommand(
//                ()->{}, ()->{butterflyChassis.setMaxSpeed(1 - gamepad1.right_trigger)
//            ;}, (interrupted)->{}, ()->false
//        )).onFalse(new InstantCommand(()->{butterflyChassis.setMaxSpeed(1);}));
//        new Trigger(()->gamepad1.a).onTrue(butterflyChassis.dropWheels());
//        new Trigger(()->gamepad1.b).onTrue(butterflyChassis.raiseWheels());
    }

    @Override
    public void loop() {
        for (LynxModule module : hubs) {
            module.clearBulkCache();
        }
        telemetry.addData("encoder ticks", ((double)testMotor.getCurrentPosition() * 360 / 8192) * 18/60);
        CommandScheduler.getInstance().run();
    }

    @Override
    public void stop() {
        CommandScheduler.getInstance().endAll();
    }
}
