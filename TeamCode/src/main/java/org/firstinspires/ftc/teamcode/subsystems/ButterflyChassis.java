package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.localization.MotionState;
import com.pedropathing.math.Pose;
import com.pedropathing.math.Velocity;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.robotcore.external.navigation.UnnormalizedAngleUnit;
import org.firstinspires.ftc.teamcode.commands.Command;
import org.firstinspires.ftc.teamcode.commands.FunctionalCommand;
import org.firstinspires.ftc.teamcode.commands.InstantCommand;
import org.firstinspires.ftc.teamcode.commands.Subsystem;
import org.firstinspires.ftc.teamcode.controllers.PIDController;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.pedro.CustomLocalizer;

import java.util.Locale;
import java.util.function.BooleanSupplier;
import java.util.function.DoubleSupplier;
import java.util.function.Supplier;

public class ButterflyChassis implements Subsystem {

    public final double ROBOT_WIDTH = 14.25;  // for 1st chassis : 15.6
    public final double ROBOT_LENGTH = 15.25;  // for 1st chassis : 16.4

    public DcMotor leftFront;
    public DcMotor rightFront;
    public DcMotor leftBack;
    public DcMotor rightBack;

    public Servo leftServo;
    public Servo rightServo;

    private double scaleSpeed = 1;
    private double maxSpeed = 1;
    public boolean isTankDrive = false;
    public MotionState motionState;
    private final DistanceUnit globalDistanceUnit;

    private Telemetry telemetry;
    public GoBildaPinpointDriver odo;

    public PIDController pidRotate = new PIDController(0.036, 0, 0, true);

    public ButterflyChassis(HardwareMap hMap, Telemetry telemetry) {

        leftFront = hMap.get(DcMotor.class, "frontLeft");
        leftFront.setDirection(DcMotor.Direction.REVERSE);
        rightFront = hMap.get(DcMotor.class, "frontRight");
        rightFront.setDirection(DcMotor.Direction.FORWARD);
        leftBack = hMap.get(DcMotor.class, "backLeft");
        leftBack.setDirection(DcMotor.Direction.REVERSE);
        rightBack = hMap.get(DcMotor.class, "backRight");
        rightBack.setDirection(DcMotor.Direction.FORWARD);

        leftServo = hMap.get(Servo.class, "leftServo");
        rightServo = hMap.get(Servo.class, "rightServo");

        leftFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        globalDistanceUnit = Constants.localizerConfig.globalDistanceUnit.get();
        odo = hMap.get(GoBildaPinpointDriver.class, Constants.localizerConfig.name.get());
        odo.setEncoderResolution(Constants.localizerConfig.podType.get());
        odo.setOffsets(Constants.localizerConfig.xPodOffset.get(),
                Constants.localizerConfig.yPodOffset.get(),
                Constants.localizerConfig.offsetUnits.get());
        odo.setEncoderDirections(
                Constants.localizerConfig.xPodDirection.get(),
                Constants.localizerConfig.yPodDirection.get()
        );

        odo.resetPosAndIMU();

        this.telemetry = telemetry;

        odo.update();
    }

    public void setCurrentPose(Pose pose) {
        odo.setPosition(
            new Pose2D(
                    globalDistanceUnit,
                    pose.x(),
                    pose.y(),
                    AngleUnit.RADIANS,
                    pose.heading()
            ));
    }

    public void mecanumDrive(double forward, double strafe, double rotate) {
        double lfPower = (forward + strafe - rotate) * scaleSpeed;
        double rfPower = (forward - strafe + rotate) * scaleSpeed;
        double lbPower = (forward - strafe - rotate) * scaleSpeed;
        double rbPower = (forward + strafe + rotate) * scaleSpeed;
        double fastMotor = Math.max(Math.abs(lfPower),
                Math.max(Math.abs(rfPower),
                        Math.max(Math.abs(lbPower),
                                Math.abs(rbPower))));
        double scaleFactor = Math.min(maxSpeed / fastMotor, 1);
        leftFront.setPower(lfPower * scaleFactor);
        rightFront.setPower(rfPower * scaleFactor);
        leftBack.setPower(lbPower * scaleFactor);
        rightBack.setPower(rbPower * scaleFactor);
    }

    public void mecanumDriveFieldCentric(double horizontal, double vertical, double rotate) {
        double heading = odo.getHeading(AngleUnit.RADIANS);
        double robotVert = Math.sin(heading) * horizontal + Math.cos(heading) * vertical;
        double robotHoriz = Math.cos(heading) * horizontal - Math.sin(heading) * vertical;
        mecanumDrive(-robotVert, robotHoriz, -rotate);
    }

    public void tankDrive(double right, double left) {
        double lfPower = left * scaleSpeed;
        double rfPower = right * scaleSpeed;
        double lbPower = left * scaleSpeed;
        double rbPower = right * scaleSpeed;
        double fastMotor = Math.max(Math.abs(lfPower),
                Math.max(Math.abs(rfPower),
                        Math.max(Math.abs(lbPower),
                                Math.abs(rbPower))));
        double scaleFactor = Math.min(maxSpeed / fastMotor, 1);
        leftFront.setPower(lfPower * scaleFactor);
        rightFront.setPower(rfPower * scaleFactor);
        leftBack.setPower(lbPower * scaleFactor);
        rightBack.setPower(rbPower * scaleFactor);
    }

    public void tankDriveFieldCentric(double horizontal, double vertical, double rotate) {
        double magnitude = Math.sqrt(horizontal * horizontal + vertical * vertical) / 1.3;
        double heading = -odo.getHeading(AngleUnit.RADIANS);
        double targetHeading = Math.atan2(-horizontal, vertical);  // could be +h, -v -> needs to have direction reversed (1,-1)
        double headingDifference = magnitude == 0 ? 0 : heading - targetHeading;
        int direction = -Math.PI/2 < headingDifference && headingDifference < Math.PI/2 ? -1 : 1;
        tankDrive(direction * magnitude - direction * Math.sin(headingDifference) + rotate * direction,
                direction * magnitude + direction * Math.sin(headingDifference) - rotate * direction);
        telemetry.addData("heading", heading);
        telemetry.addData("target heading", targetHeading);
    }

//    public Command driveTo(Pose2D pose) {
//        PIDController forward = new PIDController(1, 0 ,0, false);
//        PIDController strafe = new PIDController(1, 0 ,0, false);
//        return new FunctionalCommand(()->{
//            forward.setTarget(pose.getX(DistanceUnit.INCH));
//            strafe.setTarget(pose.getY(DistanceUnit.INCH));},
//            ()->{mecanumDrive(forward.update(odo.getPosX(DistanceUnit.INCH)),
//                    strafe.update(), );}
//        )
//
//    }

    public void setServoPosition(double position) {
        leftServo.setPosition(position);
        rightServo.setPosition(position);
    }

    public Command dropWheels() {
        isTankDrive = true; return new InstantCommand(()->{leftServo.setPosition(.16);
        rightServo.setPosition(.22);}, this);
    }

    public Command raiseWheels() {
        isTankDrive = false; return new InstantCommand(()->{leftServo.setPosition(.44);
        rightServo.setPosition(.5);}, this);
    }

    public Pose2D getPose() {
        return odo.getPosition();
    }

    public void setMaxSpeed(double speed) {
        maxSpeed = speed;
    }

    public double getMaxSpeed() {
        return maxSpeed;
    }

    private void updateOdo() {
        odo.update();

        Pose pose = new Pose(
                odo.getPosX(globalDistanceUnit),
                odo.getPosY(globalDistanceUnit),
                odo.getHeading(AngleUnit.RADIANS)
        );

        Velocity velocity = new Velocity(
                odo.getVelX(globalDistanceUnit),
                odo.getVelY(globalDistanceUnit),
                odo.getHeadingVelocity(UnnormalizedAngleUnit.RADIANS)
        );

        motionState = MotionState.ofVelocity(pose, velocity);
    }

//    -12, +-16

    private double getAngleFromPoint(Pose2D target) {
        double xDif = target.getX(DistanceUnit.INCH) - odo.getPosX(DistanceUnit.INCH);
        double yDif = target.getY(DistanceUnit.INCH) - odo.getPosY(DistanceUnit.INCH);
        return Math.atan2(yDif, xDif) * 180 / Math.PI;
    }

    public Command autoTurn(DoubleSupplier forward, DoubleSupplier strafe, Supplier<Pose2D> target) {
        return new FunctionalCommand(()->{},
                ()->{
                    double targetAngle = getAngleFromPoint(target.get());
                    if (targetAngle - odo.getHeading(AngleUnit.DEGREES) > 180) {
                        targetAngle -= 360;
                    } else if (targetAngle - odo.getHeading(AngleUnit.DEGREES) < -180) {
                        targetAngle += 360;
                    }
                    pidRotate.setTarget(targetAngle < 0 ? targetAngle + 180 : targetAngle - 180);
                    mecanumDriveFieldCentric(forward.getAsDouble(), strafe.getAsDouble(),
                            -pidRotate.update(odo.getHeading(AngleUnit.DEGREES)));
                },
                (interrupted)->{},
                ()->false,
                this).setInterruptable(true);
    }

    public BooleanSupplier isTankDrive() {
        return ()->isTankDrive;
    }

    @Override
    public void periodic() {
        updateOdo();
        String data = String.format(Locale.US, "{X: %.3f, Y: %.3f, H: %.3f}", odo.getPosition().getX(DistanceUnit.INCH), odo.getPosition().getY(DistanceUnit.INCH), odo.getPosition().getHeading(AngleUnit.DEGREES));
        telemetry.addData("True Position (Raw odo values)", data);
        telemetry.addData("Max speed", maxSpeed);
        telemetry.addData("Rotate PID output", pidRotate.update(odo.getHeading(AngleUnit.DEGREES)));
        telemetry.addData("Rotate PID target", pidRotate.getTarget());
        telemetry.addData("Get angle from point", getAngleFromPoint(new Pose2D(DistanceUnit.INCH, 0,0, AngleUnit.DEGREES, 0)));
    }

}
