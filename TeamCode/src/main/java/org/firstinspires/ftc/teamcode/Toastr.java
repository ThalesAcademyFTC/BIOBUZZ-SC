package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcontroller.external.samples.SensorLimelight3A;

@TeleOp(name = "Toastr")
public class Toastr extends OpMode{
    private Johnathan_X johnX;

    private LLResult LLR;

    public void init(){
        johnX = new Johnathan_X(this, Johnathan_X.Drivetrain.TEST);
        johnX.initCam();
    }
    public void loop(){
        double x = gamepad1.left_stick_x;
        double y = gamepad1.left_stick_y;
        double turn = gamepad1.right_stick_x/2;

        x *= x;
        if (gamepad1.left_stick_x < 0){
            boolean John = true;
            x = -x;
        }
        y *= y;
        if (gamepad1.left_stick_y > 0){
            y = -y;
        }
        if (gamepad1.a){
            x /= 3;
            y /= 3;
            turn /= 2;
        }

        johnX.move(x, y, turn);

        // Gets data for color and distance
        johnX.getHSV();
        johnX.getDistance();

        // Gets camera data, if it detects an apriltag gives x, y, and size.
        LLR = johnX.LLCam.getLatestResult();
        if (LLR != null && LLR.isValid()){
            telemetry.addData("Cam's Ex", LLR.getTx());
            telemetry.addData("Cam Why", LLR.getTy());
            telemetry.addData("Cam Sizzle", LLR.getTa());
        } else {
            telemetry.addLine("NULL");
        }

        telemetry.update();
    }
}
