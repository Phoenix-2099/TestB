package org.firstinspires.ftc.teamcode;


import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;


import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.PIDCoefficients;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;


@TeleOp (name = "23737")
public class TeleOp23737 extends LinearOpMode {
    public double highVelocity = 1500;
    public double lowVelocity = 900;
    double currentVelocity = highVelocity;
    double P = 0;
    double F = 0;
    double[] stepSizes = {10.0, 1.0, .1, .01, .001, .0001};



    public DcMotor intake, LF, LB, RF, RB;
    public DcMotor turret;
    public DcMotorEx LBXEncoder, LFYEncoder;
    public Servo gate, flower1, flower2;
    private IMU imu;

    boolean motorOff = true;

    private Limelight3A limelight;

    public void runOpMode() throws InterruptedException {

        ///Initializing everything
        LF = hardwareMap.get(DcMotor.class, "LF");
        RF = hardwareMap.get(DcMotor.class, "RF");
        LB = hardwareMap.get(DcMotor.class, "LB");
        RB = hardwareMap.get(DcMotor.class, "RB");
        turret = hardwareMap.get(DcMotor.class, "Turret");
        intake = hardwareMap.get(DcMotor.class, "Intake");
        LBXEncoder = hardwareMap.get(DcMotorEx.class, "x-pod");
        LFYEncoder = hardwareMap.get(DcMotorEx.class, "y-pod");

        gate = hardwareMap.get(Servo.class, "gate");
        flower1 = hardwareMap.get(Servo.class, "flower1");
        flower2 = hardwareMap.get(Servo.class, "flower2");
        
        imu = hardwareMap.get(IMU.class, "imu");


        ///Setting the direction of everything
        turret.setDirection(DcMotorSimple.Direction.FORWARD); //these are random
        intake.setDirection(DcMotorSimple.Direction.FORWARD);

        RB.setDirection(DcMotorSimple.Direction.REVERSE);
        RF.setDirection(DcMotorSimple.Direction.REVERSE);
        LB.setDirection(DcMotorSimple.Direction.REVERSE);
        LF.setDirection(DcMotorSimple.Direction.FORWARD);

        flower2.setDirection(Servo.Direction.REVERSE);
        gate.setDirection(Servo.Direction.REVERSE);

        ///Motor encoder
        LF.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        RF.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        LB.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        RB.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        turret.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        LBXEncoder.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        LFYEncoder.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        /*Limelight
        limelight = hardwareMap.get(Limelight3A.class, "limelight");

        telemetry.setMsTransmissionInterval(11);

        limelight.pipelineSwitch(0);

        /*
         * Starts polling for data.
         */
        /*limelight.start();

*/

        ///PIDF stuff
       /* PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        turret.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);


        RevHubOrientationOnRobot RevOrientation = new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD);
        imu.initialize(new IMU.Parameters(RevOrientation));

        */


        waitForStart();
        while (opModeIsActive()) {

// Wait for the game to start (driver presses PLAY)
            double vertical = -gamepad1.left_stick_y;
            double horizontal = -gamepad1.left_stick_x;
            double pivot = -gamepad1.right_stick_x;
            float intakein = gamepad1.left_trigger;
            float outtake = gamepad1.right_trigger;

// Mecanum drive calculations
            double lfPower = vertical - horizontal - pivot;
            double rfPower = vertical + horizontal + pivot;
            double lbPower = vertical + horizontal - pivot;
            double rbPower = vertical - horizontal + pivot;

// Normalize motor powers
            double maxPower = Math.max(
                    Math.max(Math.abs(lfPower), Math.abs(rfPower)),
                    Math.max(Math.abs(lbPower), Math.abs(rbPower)));

            if (maxPower > 1.0) {
                lfPower /= maxPower;
                rfPower /= maxPower;
                lbPower /= maxPower;
                rbPower /= maxPower;
            }

// Apply power
            LF.setPower(lfPower);
            RF.setPower(rfPower);
            LB.setPower(lbPower);
            RB.setPower(rbPower);



            if (gamepad1.a) {
                turret.setPower(1);
            }
            if (gamepad1.b) {
                turret.setPower(0);
                intake.setPower(0);
            }
            if (intakein > 0) {
                intake.setmotordirection(forward);
                intake.setPower(intakein);
            }if (outtake > 0) {
                intake.setmotordirection(reverse);
                intake.setPower(outtake);
            }else
                    intake.setPower(0);}

            if (gamepad1.dpad_up) {
                gate.setPosition(15); // these values are random
            }
            if (gamepad1.dpad_down) {
                gate.setPosition(20);
            }
            if (gamepad1.dpad_left) {
                flower1.setPosition(10); //this one is used to close it/ put it down
                flower2.setPosition(10);
            }

            if (gamepad1.dpad_right) {
                flower1.setPosition(360);
                flower2.setPosition(360);
            }
            /*limelight
            YawPitchRollAngles orientation = imu.getRobotYawPitchRollAngles();
            limelight.updateRobotOrientation(orientation.getYaw(AngleUnit.DEGREES));
            LLResult result = limelight.getLatestResult();
            if (result != null) {
                if (result.isValid()) {
                    Pose3D botpose = result.getBotpose_MT2();
                    // Use botpose data
                }
            }*/
        }

        /* how many degrees back is your limelight rotated from perfectly vertical?
        double limelightMountAngleDegrees = 25.0;

        // distance from the center of the Limelight lens to the floor
        double limelightLensHeightInches = 20.0;

        // distance from the target to the floor
        double goalHeightInches = 53.349528;

        double angleToGoalDegrees = limelightMountAngleDegrees + targetOffsetAngle_Vertical;
        double angleToGoalRadians = angleToGoalDegrees * (3.14159 / 180.0);

        //calculate distance
        double distanceFromLimelightToGoalInches = (goalHeightInches - limelightLensHeightInches) / Math.tan(angleToGoalRadians);
*/
    }
}

///This is code to test each individual motor
/*
@TeleOp(name = "Drive Motor Test")
public class DriveMotorTest extends LinearOpMode {

    private DcMotor LF, RF, LB, RB;

    @Override
    public void runOpMode() {

        LF = hardwareMap.get(DcMotor.class, "LF");
        RF = hardwareMap.get(DcMotor.class, "RF");
        LB = hardwareMap.get(DcMotor.class, "LB");
        RB = hardwareMap.get(DcMotor.class, "RB");

        waitForStart();

        while (opModeIsActive()) {

            LF.setPower(gamepad1.a ? 0.2 : 0);
            RF.setPower(gamepad1.b ? 0.2 : 0);
            LB.setPower(gamepad1.x ? 0.2 : 0);
            RB.setPower(gamepad1.y ? 0.2 : 0);
        }
    }
}

 */

///This is the new code that supposedly works
/*
double vertical = -gamepad1.left_stick_y;
double horizontal = gamepad1.left_stick_x;
double pivot = -gamepad1.right_stick_x;

// Mecanum drive calculations
double lfPower = vertical - horizontal - pivot;
double rfPower = vertical + horizontal + pivot;
double lbPower = vertical + horizontal - pivot;
double rbPower = vertical - horizontal + pivot;

// Normalize motor powers
double maxPower = Math.max(
        Math.max(Math.abs(lfPower), Math.abs(rfPower)),
        Math.max(Math.abs(lbPower), Math.abs(rbPower))
);

if (maxPower > 1.0) {
lfPower /= maxPower;
rfPower /= maxPower;
lbPower /= maxPower;
rbPower /= maxPower;
}

// Apply power
        LF.setPower(lfPower);
RF.setPower(rfPower);
LB.setPower(lbPower);
RB.setPower(rbPower);

 */