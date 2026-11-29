package org.firstinspires.ftc.teamcode.drive.opmode.autonomous;

// Imported Libraries

import com.acmerobotics.roadrunner.geometry.Pose2d;
import com.acmerobotics.roadrunner.trajectory.Trajectory;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.drive.SampleMecanumDrive;
import org.firstinspires.ftc.teamcode.drive.SubSystem;

// Other Libraries


@Autonomous(group = "drive")
public class AutoShootSecondFlower extends LinearOpMode {




    @Override
    public void runOpMode() throws InterruptedException {
        SampleMecanumDrive drive = new SampleMecanumDrive(hardwareMap);         // Change to SampleTankDrive if using tank drive
        drive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        SubSystem subSystem = new SubSystem();
        subSystem.init(hardwareMap, drive);

        Pose2d poseEstimate = drive.getPoseEstimate();


        if (isStopRequested()) return;
        waitForStart();

        sleep(15000);
        subSystem.startLauncher();
        sleep(500);

        subSystem.startPass();
        sleep(10000);

        Trajectory trajectory0 = drive.trajectoryBuilder(new Pose2d(poseEstimate.getX(), poseEstimate.getY(), poseEstimate.getHeading()))
                .forward(10)
                .build();

        drive.followTrajectory(trajectory0);

        drive.turn(Math.toRadians(90));
        Trajectory trajectory = drive.trajectoryBuilder(new Pose2d(poseEstimate.getX(), poseEstimate.getY(), poseEstimate.getHeading()))
                .forward(10)
                .build();

        drive.followTrajectory(trajectory);

        drive.turn(Math.toRadians(180));
        Trajectory trajectory2 = drive.trajectoryBuilder(new Pose2d(poseEstimate.getX(), poseEstimate.getY(), poseEstimate.getHeading()))
                .forward(20)
                .build();

        subSystem.startIntake();

        drive.followTrajectory(trajectory2);


        Trajectory trajectory3 = drive.trajectoryBuilder(new Pose2d(poseEstimate.getX(), poseEstimate.getY(), poseEstimate.getHeading()))
                .back(20)
                .build();

        drive.followTrajectory(trajectory3);

        drive.turn(Math.toRadians(90));

        Trajectory trajectory4 = drive.trajectoryBuilder(new Pose2d(poseEstimate.getX(), poseEstimate.getY(), poseEstimate.getHeading()))
                .forward(50)
                .back(10)
                .build();

        drive.followTrajectory(trajectory4);










    }
}