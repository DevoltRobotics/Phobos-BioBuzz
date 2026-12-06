package org.firstinspires.ftc.teamcode.subsystems.shootersubsystem;

import static org.firstinspires.ftc.teamcode.Utilities.shooterConstants.kTurretvel;
import static org.firstinspires.ftc.teamcode.Utilities.shooterConstants.nominalProjectileSpeed;
import static org.firstinspires.ftc.teamcode.Utilities.shooterConstants.redHive1;
import static org.firstinspires.ftc.teamcode.Utilities.shooterConstants.redHive2;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.math.Vector;
import com.qualcomm.robotcore.util.Range;
import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.geometry.Pose2d;
import com.seattlesolvers.solverslib.geometry.Translation2d;
import com.seattlesolvers.solverslib.geometry.Vector2d;
import com.seattlesolvers.solverslib.util.InterpLUT;

import org.firstinspires.ftc.teamcode.Utilities.Alliance;
import org.firstinspires.ftc.teamcode.Utilities.shooterConstants;
import org.firstinspires.ftc.teamcode.subsystems.turret.turretSubsystem;

import java.util.function.BooleanSupplier;

@Configurable
public class aimCMD extends CommandBase {




    public static InterpLUT vsFunc = new InterpLUT();

    private Double provTarget;


    static {
        vsFunc.add(1, 1530);
        vsFunc.add(24.5, 1520);
        vsFunc.add(28.5, 1465);
        vsFunc.add(37.5, 1400);
        vsFunc.add(65, 1270);
        vsFunc.add(100, 1230);
        vsFunc.add(130, 1150);
        vsFunc.add(200, 1100);
        vsFunc.add(400, 1100);

        vsFunc.createLUT();



    }

    shooterSubsystem shooterSb;
    turretSubsystem turretSb;

    public static double offsetX = -1.53;

    Follower follower;

    Pose hive1;
    Pose hive2;
    Pose currentHive;


    public static int extraOffset = 0;





    BooleanSupplier isShooting;

    boolean reAnguled = false;

    public aimCMD(shooterSubsystem shooterSubsystem, Follower follower, turretSubsystem turretSb) {

        this.shooterSb = shooterSubsystem;

        this.isShooting = ()->false;

        this.follower = follower;


        this.turretSb = turretSb;

        hive1 = Alliance.RED.equals(shooterSb.alliance) ? redHive1 : redHive1.invert();
        hive2 = Alliance.RED.equals(shooterSb.alliance) ? redHive2 : redHive2.invert();



        addRequirements(shooterSubsystem);
    }



    @Override
    public void execute() {
        shooterSb.telemetry.addLine("---------------------------");



// shooter is 2.5 inches behind robot center
// rotate offset into global frame
        double shooterX =  Range.clip(shooterSb.follower.pose().x() + offsetX * Math.cos(shooterSb.follower.pose().heading()), 0, 144);
        double shooterY =  Range.clip(shooterSb.follower.pose().y() + offsetX * Math.sin(shooterSb.follower.pose().heading()), 0, 144);

        Pose2d shooterPose = new Pose2d(shooterX, shooterY, shooterSb.follower.pose().heading());

        PanelsTelemetry.INSTANCE.getFtcTelemetry().addData("shooterPose", shooterPose);

        if (shooterPose.getY() < 72) {
       currentHive = hive1;

        } else {
         currentHive = hive2;
        }
        Vector robotVelocity = shooterSb.follower.velocity().toVector();
        Translation2d goalPosition = new Translation2d(currentHive.x(), currentHive.y());
        Translation2d robotPosition = new Translation2d(shooterPose.getX(), shooterPose.getY());

        Translation2d robotToGoal = goalPosition.minus(robotPosition);
        Vector2d robotToGoalVector = new Vector2d(robotToGoal.getX(), robotToGoal.getY());

        double robotVelX = shooterSb.follower.velocity().toVector2D().x();
        double robotVelY = shooterSb.follower.velocity().toVector2D().y();

        double distance = robotToGoalVector.magnitude();
        double estimatedTimeOfFlight = distance / nominalProjectileSpeed; // Ajusta según tu shooter

// 4. Calcular la posición "futura" o virtual de la meta basada en el movimiento del robot
// (El robot se mueve, por lo que el objetivo relativo cambia)
        double compensatedGoalX = goalPosition.getX() - (robotVelX * estimatedTimeOfFlight);
        double compensatedGoalY = goalPosition.getY() - (robotVelY * estimatedTimeOfFlight);

        Translation2d compensatedGoal = new Translation2d(compensatedGoalX, compensatedGoalY);
        Translation2d adjustedRobotToGoal = compensatedGoal.minus(robotPosition);

        double targetAngleRad = Math.atan2(adjustedRobotToGoal.getY(), adjustedRobotToGoal.getX());

        double turretAngleRad = targetAngleRad - shooterPose.getHeading();

        double turretAngleDeg = Math.toDegrees(angleWrap(turretAngleRad));

        turretSb.setAngle(turretAngleDeg);
    }



    private double angleWrap(double angle) {
        while (angle > Math.PI) angle -= 2 * Math.PI;
        while (angle < -Math.PI) angle += 2 * Math.PI;
        return angle;
    }

    private double angleWrapDegree(double angle) {
        while (angle > 180) angle -= 360;
        while (angle < -180) angle += 360;
        return angle;
    }
}
