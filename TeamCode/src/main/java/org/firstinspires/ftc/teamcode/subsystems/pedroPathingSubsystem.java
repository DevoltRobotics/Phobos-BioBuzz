package org.firstinspires.ftc.teamcode.subsystems;

import com.bylazar.field.FieldManager;
import com.bylazar.field.PanelsField;
import com.bylazar.field.Style;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;


import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.command.SubsystemBase;


import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Utilities.Alliance;

public class pedroPathingSubsystem extends SubsystemBase {






        public Follower follower;

        public static double slowModeMultiplier = 0.2;
    Pose hivepos;
    FieldManager field = PanelsField.INSTANCE.getField();



        Telemetry telemetry;

        public static Pose EndPose = new Pose(0,0);

        Alliance alliance;

    double targetAngle;
    double distance;

    FieldManager field1 = PanelsField.INSTANCE.getField();
    Style robotStyle = new Style("", "#3F31B5",0.75);
    Style goalStyle = new Style("", "#FFEE8C",0.75);
    Style pathStyle = new Style("", "#DB91EF",0.75);


    public pedroPathingSubsystem(Follower follower, Telemetry telemetry, Alliance alliance) {
            this.follower = follower;

            this.telemetry = telemetry;
            this.alliance = alliance;

        }

    @Override
    public void periodic() {
        follower.update();

        Pose robotpos = follower.pose();

        if (alliance == Alliance.RED) {
            if (robotpos.y() < 70) {
                hivepos = new Pose(57.5, 56);
            } else {
                hivepos = new Pose(57.5, 82);
            }
        } else {
            if (robotpos.y() > 70) {
                hivepos = new Pose(84, 82);
            } else {
                hivepos = new Pose(84, 56);
            }
        }

        double dx = hivepos.x() - robotpos.x();
        double dy = hivepos.y() - robotpos.y();

        targetAngle = Math.atan2(dy, dx);
        distance = Math.hypot(dx, dy);

        field.setStyle(robotStyle);
        field.moveCursor(robotpos.x(), robotpos.y());
        field.circle(9);
        field.line(robotpos.x() + 9 * Math.cos(robotpos.heading()), robotpos.y() + 9 * Math.sin(robotpos.heading()));

        field.setStyle(goalStyle);

        field.line(robotpos.x() + 9 * Math.cos(targetAngle), robotpos.y() + 9 * Math.sin(targetAngle));

        field.moveCursor(hivepos.x(), hivepos.y());
        field.circle(4);

        if(follower.currentPath() != null) {
            Pose targetPose = follower.currentPath().endPose();

            field.setStyle(pathStyle);

            field.moveCursor(targetPose.x(), targetPose.y());
            field.line(targetPose.x() + 9 * Math.cos(targetPose.heading()), targetPose.y() + 9 * Math.sin(targetPose.heading()));

            field.moveCursor(targetPose.x(), targetPose.y());
            field.circle(9);
        }

        field.update();

        }

        public Command followPathCmd(Path path) {
            return new FollowPathCmd(path);
        }





        public Command fieldCentricCmd(Gamepad gamepad, double angleOffset, Alliance alliance) {
            return new FieldCentricCmd(gamepad, angleOffset, alliance);
        }



        class FieldCentricCmd extends CommandBase {
            Gamepad gamepad;
            Alliance alliance;
            double angleOffset;
            Pose cornerLeft = new Pose(5.825,135.75,0);

            FieldCentricCmd(Gamepad gamepad, double angleOffset, Alliance alliance) {
                this.gamepad = gamepad;
                this.alliance = alliance;
                this.angleOffset = angleOffset;
                addRequirements(pedroPathingSubsystem.this);
            }

            @Override
            public void initialize() {
            cornerLeft = alliance.equals(Alliance.RED) ? cornerLeft : cornerLeft.invert();
            }

            @Override
            public void execute() {
                double multiplier = 1;

                if (gamepad.right_trigger >= 0.4) {
                    multiplier = slowModeMultiplier;
                }

                DrivePowers powers = ManualDrive.fieldCentric(
                        -gamepad.left_stick_y*multiplier,
                        -gamepad.left_stick_x*multiplier,
                        -gamepad.right_stick_x*multiplier,
                        follower.pose().heading()+angleOffset
                );
                follower.manual(powers);


                if (gamepad.yWasPressed()) {
                    follower.setPose(cornerLeft);
            /*if (gamepad.yWasPressed()) {
                follower.setPose(new Pose(follower.getPose().getX(), follower.getPose().getY(), angleOffset));
            }

             */
            }

                }

            @Override
            public void end(boolean interrupted) {
                //follower.breakFollowing();
            }

            @Override
            public boolean isFinished() {
                return false;
            }
        }

        class FollowPathCmd extends CommandBase {
            Path path;

            FollowPathCmd(Path path) {
                this.path = path;

                addRequirements(pedroPathingSubsystem.this);
            }

            @Override
            public void initialize() {
                follower.follow(path);

            }

            @Override
            public boolean isFinished() {

                return !follower.isBusy();

            }
        }





    }

