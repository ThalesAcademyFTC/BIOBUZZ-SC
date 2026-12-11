package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "motorTesting")
public class motorTesting extends OpMode {
    private Johnathan_X johnX;
    boolean servoToggle = false;
    double servoPos = .5;

    public void init(){
        johnX = new Johnathan_X(this, Johnathan_X.Drivetrain.JOHNX);
    }

    public void loop() {
        if (gamepad1.dpad_up) {
            johnX.motorFL.setPower(1);
        } else if (gamepad1.dpad_right) {
            johnX.motorFR.setPower(1);
        } else if (gamepad1.dpad_down) {
            johnX.motorBR.setPower(1);
        } else if (gamepad1.dpad_left) {
            johnX.motorBL.setPower(1);
        } else {
            johnX.rest();
        }

        if (gamepad1.left_bumper) {
            johnX.motorIntakeLow.setPower(1);
        } else if (gamepad1.right_bumper) {
            johnX.motorIntakeHigh.setPower(1);
        } else {
            johnX.motorIntakeLow.setPower(0);
            johnX.motorIntakeHigh.setPower(0);
        }

        johnX.runLauncher(gamepad2.right_trigger);
        if (!servoToggle) {
            if (gamepad2.dpad_up) {
                servoPos += .1;
                servoToggle = true;
            } else if (gamepad2.dpad_down) {
                servoPos -= .1;
                servoToggle = true;
            } else if (gamepad2.dpad_right) {
                servoPos += .01;
                servoToggle = true;
            } else if (gamepad2.dpad_left) {
                servoPos -= .01;
                servoToggle = true;
            }
        } else {
            if (gamepad2.dpad_up || gamepad2.dpad_down || gamepad2.dpad_right || gamepad2.dpad_left){
                servoToggle = false;
            }
        }
        telemetry.addData("Servo Position:", servoPos);
        telemetry.update();

    }
}
