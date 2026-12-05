package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.*;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.commands.*;
import org.firstinspires.ftc.teamcode.controllers.PIDController;

import java.util.function.DoubleSupplier;
import java.util.function.Supplier;

public class FlyWheelLauncher implements Subsystem {

    DcMotorEx launcher;
    double position;
    Telemetry telemetry;
    Servo loadingServo;
    CRServo turret;
    PIDController turretPID;
    DcMotorEx turretPosition;


    public FlyWheelLauncher(HardwareMap hMap, Telemetry telemetry){
        launcher = hMap.get(DcMotorEx.class, "launcher");
        launcher.setDirection(DcMotorSimple.Direction.FORWARD);
        launcher.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        launcher.setTargetPosition(0);
        launcher.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        launcher.setVelocityPIDFCoefficients(1.73835, .163835, 0, 16.3835);// original numbers P: 1.63835 I: 0.163835 D:0 F: 16.3835
        launcher.setPositionPIDFCoefficients(31);
        loadingServo = hMap.get(Servo.class, "loading");
        turret = hMap.get(CRServo.class, "turret");
        turretPID = new PIDController(.004, 0, 0, false);
        turretPosition = hMap.get(DcMotorEx.class, "position");
        turretPosition.setDirection(DcMotorSimple.Direction.REVERSE);
        this.telemetry = telemetry;
    }

    public void telemetryData(){
        telemetry.addData("launcher velocity", launcher.getVelocity());
        telemetry.addData("turret position", getTurretAngle());
        telemetry.addData("turret PID target", turretPID.getTarget());
    }

    public Command loadLauncher(){
        return new InstantCommand(()-> loadingServo.setPosition(.5));
    }

    public Command blockTransfer() {return new InstantCommand(()->loadingServo.setPosition(.8));}

    public Command resetLoading(){
        return new InstantCommand(()-> loadingServo.setPosition(.96));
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

    public Command chargeLauncher(DoubleSupplier power) {
        return new InstantCommand(() -> launcher.setVelocity(power.getAsDouble()));
    }

    private double getAngleFromPoint(Pose2D target, Pose2D current) {
        double xDif = target.getX(DistanceUnit.INCH) - current.getX(DistanceUnit.INCH);
        double yDif = target.getY(DistanceUnit.INCH) - current.getY(DistanceUnit.INCH);
        return Math.atan2(yDif, xDif) * 180 / Math.PI;
    }

    public Command autoTurn(Supplier<Pose2D> target, Supplier<Pose2D> current) {
        return new FunctionalCommand(()->{},
                ()->{
                    Pose2D adjustedPos = new Pose2D(DistanceUnit.INCH,
                            current.get().getX(DistanceUnit.INCH) - (4 * Math.cos(current.get().getHeading(AngleUnit.RADIANS))),
                            current.get().getY(DistanceUnit.INCH) - (4 * Math.sin(current.get().getHeading(AngleUnit.RADIANS))),
                            AngleUnit.DEGREES, current.get().getHeading(AngleUnit.DEGREES)
                    );
                    double targetAngle = getAngleFromPoint(target.get(), adjustedPos);
                    if (targetAngle - adjustedPos.getHeading(AngleUnit.DEGREES) > 270 | targetAngle - adjustedPos.getHeading(AngleUnit.DEGREES) < 0) {
                        turret.setPower(0);
                    }
                    else if (targetAngle - getTurretAngle() < 5 & targetAngle - getTurretAngle() > -5) {
                        turret.setPower(0);
                    } else {
                        turretPID.setTarget(targetAngle - adjustedPos.getHeading(AngleUnit.DEGREES));
                        turret.setPower(turretPID.update(getTurretAngle()));
                    }
                },
                (interrupted)->{},
                ()->false).setInterruptable(true);
    }

    public Command turnTurret(double target, Supplier<Pose2D> current) {
        return new FunctionalCommand(()->{},
                ()->{
                    if (target - getTurretAngle() < 6 & target - getTurretAngle() > -6) {
                        turret.setPower(0);
                    } else {
                        turretPID.setTarget(target - current.get().getHeading(AngleUnit.DEGREES));
                        turret.setPower(turretPID.update(getTurretAngle()));
                    }
                },
                (interrupted)->{},
                ()->false).setInterruptable(true);
    }

    public double getTurretAngle() {
        return (((double)turretPosition.getCurrentPosition() * 360 / 8192) * 18/60) + 180.0;
    }

    @Override
    public void periodic(){
        telemetryData();
    }
}
