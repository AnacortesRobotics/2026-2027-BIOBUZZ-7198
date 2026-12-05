package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.follower.Follower;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;

public class Constants {
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("frontLeft");
        c.frontRightName.set("frontRight");
        c.backLeftName.set("backLeft");
        c.backRightName.set("backRight");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });

//    public static PinpointConfig localizerConfig = new PinpointConfig(c -> { // Real
//        c.name.set("odo");
//        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_SWINGARM_POD);
//        c.xPodOffset.set(2.82869354007751);
//        c.yPodOffset.set(-5.733230470672368);
//        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
//        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
//        c.globalDistanceUnit.set(DistanceUnit.INCH);
//        c.offsetUnits.set(DistanceUnit.INCH);
//    });

//    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {  // Mentorbot
//        c.name.set("odo");
//        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_SWINGARM_POD);
//        c.xPodOffset.set(7.237441896453617);
//        c.yPodOffset.set(4.606717928188053);
//        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
//        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
//        c.globalDistanceUnit.set(DistanceUnit.INCH);
//        c.offsetUnits.set(DistanceUnit.INCH);
//    });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {  // third robot
        c.name.set("odo");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_SWINGARM_POD);
        c.xPodOffset.set(1.2235770638533465);
        c.yPodOffset.set(-6.237422913078248);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

//    public static ForesightConfig foresightConfig = new ForesightConfig(  //  Real
//            c -> {
//                Controller primaryTranslationalForward = Controller.proportional(0.7249382556120015);
//                Controller secondaryTranslationalForward = Controller.proportional(0.26784531474168927);
//                Controller primaryTranslationalLateral = Controller.proportional(9.021154534560363);
//                Controller secondaryTranslationalLateral = Controller.proportional(3.333075550831415);
//
//                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
//                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));
//
//                c.coast.set(Controller.proportionalFeedforward(0.013821388272691974));
//                c.brake.set(Controller.proportionalFeedforward(0.011748180031788177));
//
//                c.headingFeedback.set(Controller.proportional(20.12540702501456));
//                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.17175741438723588, 0.008769694469699956));
//
//                c.linearBrakeCoefficients.set(Matrix.diag(0.07605685515280745, 0.04784160982335627));
//                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0033549856448642423, 0.0029603181395510348));
//
//                c.maxAchievableForwardVelocity.set(76.64213293094966);
//                c.maxAchievableStrafeVelocity.set(45.78930151769833);
//                c.naturalForwardDeceleration.set(29.713045453768753);
//                c.naturalStrafeDeceleration.set(76.9398379416349);
//            }
//    );

//    public static ForesightConfig foresightConfig = new ForesightConfig(  //  Mentorbot
//            c -> {
//                Controller primaryTranslationalForward = Controller.proportional(0.357968641863682);
//                Controller secondaryTranslationalForward = Controller.proportional(0.13225984807035696);
//                Controller primaryTranslationalLateral = Controller.proportional(0.49653575579327053);
//                Controller secondaryTranslationalLateral = Controller.proportional(0.1834566940858643);
//
//                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
//                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));
//
//                c.coast.set(Controller.proportionalFeedforward(0.012966055314693461));
//                c.brake.set(Controller.proportionalFeedforward(0.011021147017489442));
//
//                c.headingFeedback.set(Controller.proportional(4.209651579804705));
//                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.042631517769659205, 0.006021841722747721));
//
//                c.linearBrakeCoefficients.set(Matrix.diag(0.10210119544318996, 0.05646163373797661));
//                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0011145392755509103, 0.0019410468517294121));
//
//                c.maxAchievableForwardVelocity.set(79.26116237369219);
//                c.maxAchievableStrafeVelocity.set(59.35523762538652);
//                c.naturalForwardDeceleration.set(27.67466191838815);
//                c.naturalStrafeDeceleration.set(73.25249028267504);
//            }
//    );

    public static ForesightConfig foresightConfig = new ForesightConfig(  //  third robot
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.39572502484496136);
                Controller secondaryTranslationalForward = Controller.proportional(0.14620982271280583);
                Controller primaryTranslationalLateral = Controller.proportional(2.9321134684369516);
                Controller secondaryTranslationalLateral = Controller.proportional(1.08333757907263);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.01972650874543603));
                c.brake.set(Controller.proportionalFeedforward(0.016767532433620624));

                c.headingFeedback.set(Controller.proportional(6.843349388813748));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.06737293922696941, 0.001624411418719618));

                c.linearBrakeCoefficients.set(Matrix.diag(0.07021001204926694, 0.06718221187332878));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.00156386289523927, 0.0011967874682866093));

                c.maxAchievableForwardVelocity.set(61.15116913712141);
                c.maxAchievableStrafeVelocity.set(48.09765624294671);
                c.naturalForwardDeceleration.set(59.33492233194361);
                c.naturalStrafeDeceleration.set(89.47754194077757);
            }
    );

//    public static ForesightConfig slowForesightConfig = new ForesightConfig(
//            c -> {
//                Controller primaryTranslationalForward = Controller.proportional(0.7415223170592058);
//                Controller secondaryTranslationalForward = Controller.proportional(0.273972682312148);
//                Controller primaryTranslationalLateral = Controller.proportional(-1.3203007743558312E7);
//                Controller secondaryTranslationalLateral = Controller.proportional(-4878158.570380446);
//
//                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
//                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));
//
//                c.coast.set(Controller.proportionalFeedforward(0.012907412218514812));
//                c.brake.set(Controller.proportionalFeedforward(0.01097130038573759));
//
//                c.headingFeedback.set(Controller.proportional(18.93638255548305));
//                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.13622002758722562, 0.01090306450481218));
//
//                c.linearBrakeCoefficients.set(Matrix.diag(0.04857792813892435, 0.10145810447317373));
//                c.quadraticBrakeCoefficients.set(Matrix.diag(0.004757287898342751, 0.001812790233108092));
//
//                c.maxAchievableForwardVelocity.set(75.99848672449897);
//                c.maxAchievableStrafeVelocity.set(54.98222608281655);
//                c.naturalForwardDeceleration.set(38.195219727377456);
//                c.naturalStrafeDeceleration.set(71.64673267657257);
//
//                c.maxPathSpeed.set(.4);
//            }
//    );

    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }

    public static Follower createNormal(HardwareMap h, CustomLocalizer localizer) {
        return new Follower(
                localizer,
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
}