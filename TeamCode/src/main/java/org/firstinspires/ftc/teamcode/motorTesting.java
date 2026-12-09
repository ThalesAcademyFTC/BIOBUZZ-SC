package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "motorTesting")
public class motorTesting extends OpMode {
    private Johnathan_X johnX;

    public void init(){
        johnX = new Johnathan_X(this, Johnathan_X.Drivetrain.JOHNX);
    }

    // FL = FR
    // FR = BR
    // BR = FL (REVERSE
    // BL = BL
    public void loop(){
       if (gamepad1.dpad_up){
           johnX.motorFL.setPower(1);
       } else if (gamepad1.dpad_right){
           johnX.motorFR.setPower(1);
       }  else if (gamepad1.dpad_down){
           johnX.motorBR.setPower(1);
       } else if (gamepad1.dpad_left){
           johnX.motorBL.setPower(1);
       } else {
           johnX.rest();
       }

       /*if (gamepad1.left_bumper){
           johnX.motorIntakeLow.setPower(1);
       } else if (gamepad1.right_bumper) {
           johnX.motorIntakeHigh.setPower(1);
       } else {
           johnX.motorIntakeLow.setPower(0);
           johnX.motorIntakeHigh.setPower(0);
       }

       johnX.runLauncher(gamepad2.right_trigger);*/
    }
}
