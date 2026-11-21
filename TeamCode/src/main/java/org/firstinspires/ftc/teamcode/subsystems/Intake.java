package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.*;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.commands.Command;
import org.firstinspires.ftc.teamcode.commands.InstantCommand;
import org.firstinspires.ftc.teamcode.commands.Subsystem;

public class Intake implements Subsystem {

    private DcMotor intake;


    public Intake(HardwareMap hMap, Telemetry telemetry) {
        intake = hMap.get(DcMotor.class, "intake");
        intake.setDirection(DcMotorSimple.Direction.FORWARD);

    }

    public Command startIntake(){
        return new InstantCommand(()->{/*setServoPower(.75);*/ setIntakePower(.8);}, this);
    }

    public Command reverseIntake(){
        return new InstantCommand(()->intake.setPower(-1));
    }

    public Command stopIntake() {
        return new InstantCommand(()->setIntakePower(0), this);
    }

    private void setIntakePower(double power) {
        intake.setPower(power);
    }

}
