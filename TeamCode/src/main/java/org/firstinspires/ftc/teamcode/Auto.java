package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

@Autonomous(name = "Auto", group = "LinearOpMode")
public class Auto extends LinearOpMode {
    private DcMotorEx Shooter;
    private DcMotorEx turret;
    private DcMotor intake;
    private DcMotor lf;
    private DcMotor rf;
    private DcMotor lb;
    private DcMotor rb;
    private DcMotor Transfer;

    @Override
    public void runOpMode() throws InterruptedException {
        //References to Electronics
        //Servos
        //Motors
        intake = hardwareMap.get(DcMotor.class, "intake");
        lf = hardwareMap.get(DcMotor.class, "leftfront");
        rf = hardwareMap.get(DcMotor.class, "rightfront");
        lb = hardwareMap.get(DcMotor.class, "leftback");
        rb = hardwareMap.get(DcMotor.class, "rightback");
        turret = hardwareMap.get(DcMotorEx.class, "turret");
        Shooter = hardwareMap.get(DcMotorEx.class, "Shooter");
        Transfer = hardwareMap.get(DcMotor.class, "Transfer");

        lf.setDirection(DcMotor.Direction.FORWARD);
        lb.setDirection(DcMotor.Direction.FORWARD);
        rf.setDirection(DcMotor.Direction.REVERSE);
        rb.setDirection(DcMotor.Direction.FORWARD);

        waitForStart();
        sleep(22000);
            lf.setPower(0.5);
            lb.setPower(0.5);
            rf.setPower(0.5);
            rb.setPower(0.5);
            sleep(400);
            lf.setPower(0);
            lb.setPower(0);
            rf.setPower(0);
            rb.setPower(0);
    }

    }
