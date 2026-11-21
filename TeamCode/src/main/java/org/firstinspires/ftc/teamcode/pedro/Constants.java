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

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {  //  Second Robot
        c.name.set("odo");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(-3.162382531353808);
        c.yPodOffset.set(-5.957680649644747);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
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

    public static ForesightConfig foresightConfig = new ForesightConfig(  //  Second Robot
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.350297221668203);
                Controller secondaryTranslationalForward = Controller.proportional(0.12942546329225035);
                Controller primaryTranslationalLateral = Controller.proportional(0.5419397737363081);
                Controller secondaryTranslationalLateral = Controller.proportional(0.20023226549811307);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.013764355684458855));
                c.brake.set(Controller.proportionalFeedforward(0.011699702331790027));

                c.headingFeedback.set(Controller.proportional(5.176268084934184));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.06616405243765437, 0.004146972735278022));

                c.linearBrakeCoefficients.set(Matrix.diag(0.08976536184774427, 0.0757559923931957));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.001961418391226554, 0.001426261585164985));

                c.maxAchievableForwardVelocity.set(73.03552545550951);
                c.maxAchievableStrafeVelocity.set(57.069376272961584);
                c.naturalForwardDeceleration.set(38.3367694626428);
                c.naturalStrafeDeceleration.set(74.39827859163006);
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