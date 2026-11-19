package org.firstinspires.ftc.teamcode;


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


@TeleOp (name = "23737")
public class TeleOp23737 extends LinearOpMode {
    double vertical, horizontal, rotate, sin, cos, max, theta, power;
    public double highVelocity = 1500;
    public double lowVelocity = 900;
    double currentVelocity = highVelocity;
    double P = 0;
    double F = 0;
    double[] stepSizes = {10.0, 1.0, .1, .01, .001, .0001};




    public DcMotor intake;
    private DcMotor LF, RF, LB, RB;
    public DcMotorEx turret;
    public Servo gate, flower1, flower2;
    private IMU imu;

    boolean motorOff = true;


    public void runOpMode() throws InterruptedException {

        ///Initializing everything
        LF = hardwareMap.get(DcMotorEx.class, "LF");
        RF = hardwareMap.get(DcMotor.class, "RF");
        LB = hardwareMap.get(DcMotorEx.class, "LB");
        RB = hardwareMap.get(DcMotor.class, "RB");
        turret = hardwareMap.get(DcMotorEx.class, "Turret");
        intake = hardwareMap.get(DcMotor.class, "Intake");

        gate = hardwareMap.get(Servo.class, "gate");
        flower1 = hardwareMap.get(Servo.class, "flower1");
        flower2 = hardwareMap.get(Servo.class, "flower2");
        
        imu = hardwareMap.get(IMU.class, "imu");

        ///Setting the direction of everything
        turret.setDirection(DcMotorSimple.Direction.REVERSE); //these are random
        intake.setDirection(DcMotorSimple.Direction.FORWARD);
        RB.setDirection(DcMotorSimple.Direction.REVERSE);
        RF.setDirection(DcMotorSimple.Direction.FORWARD);
        LB.setDirection(DcMotorSimple.Direction.FORWARD);
        LF.setDirection(DcMotorSimple.Direction.FORWARD);

        ///Motor encoder
        LF.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        RF.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        LB.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        RB.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        turret.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);



        ///PIDF stuff
        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        turret.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);


        RevHubOrientationOnRobot RevOrientation = new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD);
        imu.initialize(new IMU.Parameters(RevOrientation));




        waitForStart();
        while (opModeIsActive()) {





// Wait for the game to start (driver presses PLAY)
            double vertical = -gamepad1.left_stick_y;
            double horizontal = -gamepad1.left_stick_x;
            double pivot = -gamepad1.right_stick_x;


            //
            RF.setPower(pivot + (vertical + horizontal));
            RB.setPower(pivot + (vertical - horizontal));
            LF.setPower(-pivot + (vertical - horizontal));
            LB.setPower(-pivot + (vertical + horizontal));





//


            if (gamepad1.x) {
                intake.setPower(1);
               // motorOff = true;
            }
            if (gamepad1.y) {
                intake.setPower(-1);
              //  motorOff = true;
            }
           // intake.setPower(0);
           /* if (motorOff) {
                intake.setPower(0);
                motorOff = false;
            }

            */

            if (gamepad1.a) {
                turret.setPower(1);
            }
            if (gamepad1.b) {
                turret.setPower(0);
            }


            if (gamepad1.dpad_up) {
                gate.setPosition(180); // these values are random
            }
            if (gamepad1.dpad_down) {
                gate.setPosition(0);
            }
            if (gamepad1.dpad_left) {
                flower1.setPosition(0); //this one is used to close it/ put it down
                flower2.setPosition(0);
            }


            if (gamepad1.dpad_right) {
                flower1.setPosition(180);
                flower2.setPosition(180);
            }











        }


    }
}


