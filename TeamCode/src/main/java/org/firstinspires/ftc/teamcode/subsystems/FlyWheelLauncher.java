package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.*;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.commands.*;

import java.util.function.IntSupplier;

public class FlyWheelLauncher implements Subsystem {

    DcMotorEx launcher;
    double position;
    Telemetry telemetry;
    CRServo loadingServo;
    public FlyWheelLauncher(HardwareMap hMap, Telemetry telemetry){
        launcher = hMap.get(DcMotorEx.class, "launcher");
        launcher.setDirection(DcMotorSimple.Direction.FORWARD);
        launcher.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        launcher.setTargetPosition(0);
        launcher.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        launcher.setVelocityPIDFCoefficients(1.73835, .163835, 0, 16.3835);// original numbers P: 1.63835 I: 0.163835 D:0 F: 16.3835
        launcher.setPositionPIDFCoefficients(31);
        loadingServo = hMap.get(CRServo.class, "loading");
        this.telemetry = telemetry;
    }




    public void telemetryData(){
        telemetry.addData("launcher velocity", launcher.getVelocity());
    }

    public Command loadLauncher(){
        return new InstantCommand(()-> loadingServo.setPower(1));
    }

    public Command reverseLoading(){
        return new InstantCommand(()-> loadingServo.setPower(-0.8));
    }

    public Command stopLoading(){
        return new InstantCommand(()-> loadingServo.setPower(0));
    }

    public double launcherVelocity(){
        return launcher.getVelocity();
    }

    public Command stopMotor(){
        return new InstantCommand(()->launcher.setPower(0));
    }

    private double getDegrees(){
        return (360/145.1*launcher.getCurrentPosition());
    }

    public Command chargeLauncher(double power) {
        return new InstantCommand(() -> launcher.setVelocity(power));
    }

    @Override
    public void periodic(){
        telemetryData();
    }
}
