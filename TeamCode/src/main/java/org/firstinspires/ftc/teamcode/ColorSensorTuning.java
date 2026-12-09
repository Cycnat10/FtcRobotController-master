package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.rev.RevColorSensorV3;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "ColorSensorTuning", group = "Linear OpMode")
public class ColorSensorTuning extends LinearOpMode {
    private RevColorSensorV3 ballreader;

    @Override
    public void runOpMode() throws InterruptedException{
        ballreader = hardwareMap.get(RevColorSensorV3.class, "ballreader");
        waitForStart();
        while (opModeIsActive()) {
            int r = ballreader.red();
            int g = ballreader.green();
            int b = ballreader.blue();
            int rgb = r+g+b;
            double rPercent = (double) r /rgb;
            double gPercent = (double) g /rgb;
            double bPercent = (double) b /rgb;

            telemetry.addData("r", r);
            telemetry.addData("g", g);
            telemetry.addData("b", b);
            telemetry.addData("rpercent", rPercent);
            telemetry.addData("bpercent", bPercent);
            telemetry.addData("gpercent", gPercent);
            telemetry.update();
        }
    }
}
