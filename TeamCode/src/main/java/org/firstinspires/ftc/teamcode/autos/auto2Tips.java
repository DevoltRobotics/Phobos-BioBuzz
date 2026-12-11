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

public class auto2Tips extends OpModeCommand {

    public auto2Tips(Alliance alliance) {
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

                pedroSb.followPathCmd(preloadgarden()),
                new WaitCommand(500),

                pedroSb.followPathCmd(gardento2ndhive()),
                new WaitCommand(500),

                pedroSb.followPathCmd(flower2ndhive()),
                new WaitCommand(500),

                pedroSb.followPathCmd(wiggleback()),
                new WaitCommand(500),

                pedroSb.followPathCmd(wigglefront()),
                new WaitCommand(500),

                pedroSb.followPathCmd(lastshoot()),
                new WaitCommand(500),

                pedroSb.followPathCmd(park()),
                new WaitCommand(500)
        );
    }

    // GENERADO POR PEDRO VISUALIZER

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(52.5337, 5.7555, 180);
    private final Pose preloadgarden = poseFactory.of(4.1855, 5.4289, 180);
    private final Pose gardento2ndhiveStart = poseFactory.of(4.1855, 5.4289, 180);
    private final Pose gardento2ndhive = poseFactory.of(46.3407, 121.2794, 90);
    private final Pose gardento2ndhiveControl1 = poseFactory.of(29.6931, 1.5455, 0);
    private final Pose gardento2ndhiveControl2 = poseFactory.of(8.1266, 108.0618, 0);
    private final Pose gardento2ndhiveControl3 = poseFactory.of(43.1922, 108.9883, 0);
    private final Pose flower2ndhiveStart = poseFactory.of(46.3407, 121.2794, 90);
    private final Pose flower2ndhive = poseFactory.of(46.3649, 130.522, 90);
    private final Pose wigglebackStart = poseFactory.of(46.3649, 130.522, 90);
    private final Pose wiggleback = poseFactory.of(46.4542, 126.1178, 90);
    private final Pose wigglefrontStart = poseFactory.of(46.4542, 126.1178, 90);
    private final Pose wigglefront = poseFactory.of(46.2076, 129.5466, 90);
    private final Pose lastshoot = poseFactory.of(46.1729, 107.4704, 89.9099);
    private final Pose parkStart = poseFactory.of(46.1729, 107.4704, 90);
    private final Pose park = poseFactory.of(10.4702, 119.0199, 90);

    public Path preloadgarden() {
        return Paths.line(start, preloadgarden).linear(start, preloadgarden);
    }

    public Path gardento2ndhive() {
        return Paths.curve(gardento2ndhiveStart, gardento2ndhiveControl1, gardento2ndhiveControl2, gardento2ndhiveControl3, gardento2ndhive).linear(gardento2ndhiveStart, gardento2ndhive);
    }

    public Path flower2ndhive() {
        return Paths.line(flower2ndhiveStart, flower2ndhive).linear(flower2ndhiveStart, flower2ndhive);
    }

    public Path wiggleback() {
        return Paths.line(wigglebackStart, wiggleback).linear(wigglebackStart, wiggleback);
    }

    public Path wigglefront() {
        return Paths.line(wigglefrontStart, wigglefront).linear(wigglefrontStart, wigglefront);
    }

    public Path lastshoot() {
        return Paths.line(wigglefront, lastshoot).reverseTangent();
    }

    public Path park() {
        return Paths.line(parkStart, park).linear(parkStart, park);
    }
}