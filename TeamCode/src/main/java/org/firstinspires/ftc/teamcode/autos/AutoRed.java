/*package org.firstinspires.ftc.teamcode.autos;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.Utilities.Alliance;
import org.firstinspires.ftc.teamcode.Utilities.OpModeCommand;


public class AutoRed extends OpModeCommand {
    @Override
    public void initialize() {

    }
/*
    private Command autoCommand;

    public AutoRed(Alliance alliance) {
        super(alliance, true);
    }

    @Override
    public void initialize() {
        //pedroSb.follower.setPose(start);

        new SequentialCommandGroup(
                pedroSb.followPathCmd(initShoot()),

                new WaitCommand(2000)



        ).schedule();
    }

    // GENERADO POR PEDRO VISUALIZER

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(56, 8, 90);
    private final Pose initShoot = poseFactory.of(56, 19.7859, 90);
    private final Pose flowerGrabStart = poseFactory.of(56, 19.7859, 90);
    private final Pose flowerGrab = poseFactory.of(14.0863, 45.7686, 180);
    private final Pose flowerGrabControl1 = poseFactory.of(63.6651, 44.9227, 0);
    private final Pose checkHiveStart = poseFactory.of(14.0863, 45.7686, 180);
    private final Pose checkHive = poseFactory.of(53.4789, 112.4953, 270);
    private final Pose checkHiveControl1 = poseFactory.of(10.3008, 87.4247, 0);
    private final Pose parkStart = poseFactory.of(11.6628, 46.9009, 180);
    private final Pose park = poseFactory.of(11.3494, 94.9164, 180);
    private final Pose parkControl1 = poseFactory.of(22.0013, 60.9043, 0);


    public Path initShoot() {
        return Paths.line(start, initShoot).linear(start, initShoot);
    }

    public Path flowerGrab() {
        return Paths.curve(flowerGrabStart, flowerGrabControl1, flowerGrab).linear(flowerGrabStart, flowerGrab);
    }

    public Path checkHive() {
        return Paths.curve(checkHiveStart, checkHiveControl1, checkHive).linear(checkHiveStart, checkHive);
    }

    public Path park() {
        return Paths.curve(parkStart, parkControl1, park).linear(parkStart, park);
    }
*/

