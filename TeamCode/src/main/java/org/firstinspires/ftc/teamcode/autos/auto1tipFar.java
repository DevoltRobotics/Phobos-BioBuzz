package org.firstinspires.ftc.teamcode.autos;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.Utilities.Alliance;
import org.firstinspires.ftc.teamcode.Utilities.OpModeCommand;
import org.firstinspires.ftc.teamcode.subsystems.pedroPathingSubsystem;

public class auto1tipFar extends OpModeCommand {

    public auto1tipFar(Alliance alliance) {
        super(alliance, true);
    }

    @Override
    public void initialize() {
        schedule(new InstantCommand(() -> pedroSb.follower.setPose(start)));
    }

    @Override
    public void onStart() {
        schedule(crearAutoSequence());
    }

    private Command crearAutoSequence() {
        return new SequentialCommandGroup(
                new InstantCommand(() -> pedroSb.follower.setPose(start)),
                new WaitCommand(1000),

                new InstantCommand(()->shooterSb.setShooterTarget(1200)),
                new InstantCommand(()->turretSb.setAngle(90)),
                new WaitCommand(2500),


                new InstantCommand(() -> intakeSb.transRelease()),
                new InstantCommand(() -> intakeSb.setIntakePower(-0.8, 1)),
        new WaitCommand(1500),

                new InstantCommand(()->shooterSb.setShooterTarget(0)),
                new InstantCommand(() -> intakeSb.setIntakePower(0, 0)),


        pedroSb.followPathCmd(path1()),
                new WaitCommand(500)

        );
    }

    // GENERADO POR PEDRO VISUALIZER

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(55.8449, 8.3102, 90);
    private final Pose path1 = poseFactory.of(55.5348, 13.9803, 0);
    public Path path1() {

        return Paths.curve(start, path1).constant(path1);
    }
    @Override
    public void run() {
        pedroPathingSubsystem.EndPose = follower.pose();

        telemetry.addLine("-----------------------------");
        telemetry.addData("EndPose", pedroPathingSubsystem.EndPose);
        telemetry.addData("HeadingDeg", Math.toDegrees(pedroPathingSubsystem.EndPose.heading()));

        telemetry.addData("Torreta (°)", "%.1f", turretSb.getTargetAngle());
    }
}

