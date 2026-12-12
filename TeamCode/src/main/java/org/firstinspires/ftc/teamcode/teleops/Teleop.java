package org.firstinspires.ftc.teamcode.teleops;

import static org.firstinspires.ftc.teamcode.subsystems.pedroPathingSubsystem.EndPose;

import com.bylazar.configurables.annotations.Configurable;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;

import org.firstinspires.ftc.teamcode.subsystems.intake.moveIntakeTeleOpCMD;
import org.firstinspires.ftc.teamcode.subsystems.pedroPathingSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.shootersubsystem.aimCMD;
import org.firstinspires.ftc.teamcode.subsystems.turret.turretDefaultTeleopCMD;
import org.firstinspires.ftc.teamcode.subsystems.turret.turretSubsystem;
import org.firstinspires.ftc.teamcode.Utilities.Alliance;
import org.firstinspires.ftc.teamcode.Utilities.OpModeCommand;

import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.button.Button;
import com.seattlesolvers.solverslib.command.button.GamepadButton;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

@Configurable
public abstract class Teleop extends OpModeCommand {
    public Teleop(Alliance alliance) {
        super(alliance, false);
    }

    GamepadEx chassis;
    GamepadEx garra;
    double angleOffSet;
    static double shooterTarget = 1200;
    Boolean isTurretManual = true;


    @Override
    public void initialize() {


        angleOffSet = currentAlliance.equals(Alliance.RED) ? 0 : Math.toRadians(180);

        //follower.setPose(new Pose(7.5, 8.2, 0));

        follower.setPose(EndPose);

        chassis = new GamepadEx(gamepad1);
        garra = new GamepadEx(gamepad2);


        ///CHASSIS

        CommandScheduler.getInstance().setDefaultCommand(pedroSb, pedroSb.fieldCentricCmd(gamepad1, angleOffSet, currentAlliance));


        /// TORRETA (bumpers de la garra)

        turretSb.setAngle(0);

       CommandScheduler.getInstance().setDefaultCommand(turretSb, new turretDefaultTeleopCMD(turretSb, () -> isTurretManual, gamepad2));
       //CommandScheduler.getInstance().setDefaultCommand(shooterSb, new aimCMD(shooterSb, follower, turretSb, gamepad2));


        /// //////////////////////////////////

        Trigger intakeIn = new Trigger(() -> gamepad2.left_trigger >= 0.3);
        Trigger intakeOut = new Trigger(() -> gamepad2.right_trigger >= 0.3);

        intakeIn.whileActiveOnce(new moveIntakeTeleOpCMD(intakeSb,1,-0.5));
        intakeOut.whileActiveOnce(new moveIntakeTeleOpCMD(intakeSb,-1,0.5));


        Button blockPollen = new GamepadButton(
                garra,
                GamepadKeys.Button.DPAD_DOWN);

        //blockPollen.whenPressed(new InstantCommand(() -> intakeSb.transBlock()));

        blockPollen.whenPressed(new SequentialCommandGroup(
                new InstantCommand(() -> intakeSb.transBlock()),
                new InstantCommand(() -> intakeSb.setIntakePower(0, 0)),
                new InstantCommand(() -> shooterSb.setShooterTarget(() -> shooterTarget))));

        Button releasePollen = new GamepadButton(
                garra,
                GamepadKeys.Button.DPAD_UP);

       // releasePollen.whenPressed(new InstantCommand(() -> intakeSb.transRelease()));

        releasePollen.whenPressed(new SequentialCommandGroup(
                new InstantCommand(() -> intakeSb.transRelease()),
                new InstantCommand(() -> intakeSb.setIntakePower(-0.8, 1)),
                new InstantCommand(() -> shooterSb.setShooterTarget(() -> shooterTarget))));


        Button flowerUp = new GamepadButton(
                garra,
                GamepadKeys.Button.Y);
        flowerUp.whenPressed(new InstantCommand(() -> intakeSb.flowerUp()));


        Button flowerDown = new GamepadButton(
                garra,
                GamepadKeys.Button.X);
        flowerDown.whenPressed(new InstantCommand(() -> intakeSb.flowerDown()));

        Button turretZero = new GamepadButton(
                chassis,
                GamepadKeys.Button.Y);
        turretZero.whenPressed(new InstantCommand(() -> turretSb.setAngle(0)));

        final double shooterStep = 50.0;

        Button decreaseShooterTarget = new GamepadButton(
                garra,
                GamepadKeys.Button.DPAD_LEFT);
        decreaseShooterTarget.whenPressed(new InstantCommand(() -> {
            shooterTarget = Math.max(0.0, shooterTarget - shooterStep);
            shooterSb.setShooterTarget(() -> shooterTarget);
        }));

        Button increaseShooterTarget = new GamepadButton(
                garra,
                GamepadKeys.Button.DPAD_RIGHT);
        increaseShooterTarget.whenPressed(new InstantCommand(() -> {
            shooterTarget = shooterTarget + shooterStep;
            shooterSb.setShooterTarget(() -> shooterTarget);
        }));
     /*   Button startShooter = new GamepadButton(
                garra,
                GamepadKeys.Button.B);
        startShooter.whenPressed(new InstantCommand(() -> shooterSb.setShooterTarget(() -> shooterTarget)));


        Button stopShooter = new GamepadButton(
                garra,
                GamepadKeys.Button.A);
        stopShooter.whenPressed(new InstantCommand(() -> shooterSb.setShooterTarget(shooterTarget -300)));
*/



        //CommandScheduler.getInstance().setDefaultCommand(shooterSb,new shooterToBasketTeleOpCMD(shooterSb, VisionSb, turretSb, 1700.0));

    }

    @Override
    public void start() {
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

