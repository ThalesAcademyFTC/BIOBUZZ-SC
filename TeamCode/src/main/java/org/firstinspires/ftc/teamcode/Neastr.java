package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

@Autonomous
public class Neastr extends LinearOpMode {
    private Johnathan_X johnX;
    private ElapsedTime runtime = new ElapsedTime();
    private LLResult LLR;

    @Override
    public void runOpMode(){
        johnX = new Johnathan_X(this, Johnathan_X.Drivetrain.TEST);
        johnX.initCam();
        int rest = 20;
        boolean clawOpen = false;
        boolean loop = true;
        waitForStart();
        runtime.reset();
        if (opModeIsActive()) {
            while (loop){
                LLR = johnX.LLCam.getLatestResult();
                if (LLR != null && LLR.isValid()) {
                    telemetry.addData("X: ", LLR.getTx());
                    if (Math.abs(LLR.getTx()) > 5) {
                        johnX.moveRightInches(LLR.getTx(), .5);
                    } else {
                        loop = false;
                    }
                } else {
                    telemetry.addLine("NULL");
                }
                telemetry.update();
            }
            loop = true;
            while (loop){
                LLR = johnX.LLCam.getLatestResult();
                if (LLR != null && LLR.isValid()) {
                    telemetry.addData("Z: ", LLR.getTa());
                    if (Math.abs(LLR.getTa()) > .002) {
                        johnX.moveForwardInches(LLR.getTa(), 0.5);
                    } else {
                        loop = false;
                    }
                } else {
                    telemetry.addLine("NULL");
                }
                telemetry.update();
            }
        }
    }
}