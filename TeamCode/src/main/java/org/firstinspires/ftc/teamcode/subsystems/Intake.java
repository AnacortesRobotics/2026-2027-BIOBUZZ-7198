package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.*;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.commands.Command;
import org.firstinspires.ftc.teamcode.commands.InstantCommand;
import org.firstinspires.ftc.teamcode.commands.Subsystem;

public class Intake implements Subsystem {

    private DcMotorEx intake;
    private Servo flower;
    private Telemetry telemetry;

    public Intake(HardwareMap hMap, Telemetry telemetry) {
        intake = hMap.get(DcMotorEx.class, "intake");
        intake.setDirection(DcMotorSimple.Direction.REVERSE);
        flower = hMap.get(Servo.class, "flower");
        flower.setDirection(Servo.Direction.FORWARD);
        this.telemetry = telemetry;
    }

    public Command startIntake(){
        return new InstantCommand(()->{/*setServoPower(.75);*/ setIntakePower(.8);}, this);
    }

    public Command reverseIntake(){
        return new InstantCommand(()->intake.setPower(-.7));
    }

    public Command stopIntake() {
        return new InstantCommand(()->setIntakePower(0), this);
    }

    private void setIntakePower(double power) {
        intake.setPower(power);
    }

    public Command flowerUp(){
        return new InstantCommand(()->flower.setPosition(.22));
    }

    public Command flowerDown(){
        return new InstantCommand(()->flower.setPosition(.7));
    }

    public double getAmps() {
        return intake.getCurrent(CurrentUnit.AMPS);
    }

    public void periodic() {
        telemetry.addData("Intake motor current", intake.getCurrent(CurrentUnit.AMPS));
    }

}
