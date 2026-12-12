package org.firstinspires.ftc.teamcode.subsystems.shootersubsystem;


import static org.firstinspires.ftc.teamcode.Utilities.shooterConstants.shooterCoeffs;
import static org.firstinspires.ftc.teamcode.Utilities.shooterConstants.shooterkS;
import static org.firstinspires.ftc.teamcode.Utilities.shooterConstants.shooterkV;

import com.bylazar.telemetry.PanelsTelemetry;
import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDFController;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Utilities.Alliance;

import java.util.function.DoubleSupplier;

public class shooterSubsystem extends SubsystemBase {

    public Follower follower;

    //SHOOTER
    DcMotorEx shootR;
    DcMotorEx shootL;


    PIDFController shooterController;

    Telemetry telemetry;

    double feedforward = 0;


    public DoubleSupplier shooterTarget = () -> 0;

    public double shooterError;

    //HOOD


    //TURRET


    public Alliance alliance;


    public double robotToGoalAngle;
    public double turretToGoalAngle;

    public double distanceToGoal = 0;

    boolean isAuto;

    public static boolean useSecondaryPID = true;


    public shooterSubsystem(HardwareMap hMap, Telemetry telemetry, Follower follower, Alliance alliance, boolean isAuto) {

        //SHOOTER
        shootL = hMap.get(DcMotorEx.class, "shootL");
        shootR = hMap.get(DcMotorEx.class, "shootR");

        shootL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        shootR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        shootL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shootR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);


        shooterController = new PIDFController(shooterCoeffs);


        this.follower = follower;
        this.telemetry = telemetry;
        this.alliance = alliance;

    }

    @Override
    public void periodic() {
        double sTarget = shooterTarget.getAsDouble();
        double motorVel = -shootR.getVelocity();

        double shooterTargetPwr = 0.0;
        if (sTarget > 10) {
            shooterController.setSetPoint(sTarget);
            double feedForward = (shooterkV * sTarget);// + Math.copshooterkS, sTargetySign();
            shooterTargetPwr = feedForward + shooterController.calculate(motorVel);
        } else {
            shooterController.reset();
            shooterTargetPwr = 0.0;
        }

// Limita la potencia a [-1.0, 1.0]
        shooterTargetPwr = Math.max(-1.0, Math.min(1.0, shooterTargetPwr));

        shootR.setPower(shooterTargetPwr);
        shootL.setPower(-shooterTargetPwr);

        shooterError = sTarget - motorVel;

    telemetry.addData("shooterTarget", sTarget);
    telemetry.addData("shooterVel", motorVel);

        PanelsTelemetry.INSTANCE.getFtcTelemetry().addData("shooterTarget", sTarget);
        PanelsTelemetry.INSTANCE.getFtcTelemetry().addData("shooterVel", motorVel);
    }

    public void setShooterTarget(double target) {
        shooterTarget = () ->target;

    }
    public void setShooterTarget(DoubleSupplier target) {
        shooterTarget = target;
    }

    public void setShooterPower(double leftShootPower, double rightShootPower ){
        shootL.setPower(leftShootPower);

        shootR.setPower(rightShootPower);

    }

    public void adjustShooterTarget(double delta) {
        double currentTarget = shooterTarget.getAsDouble();
        double updatedTarget = Math.max(0.0, currentTarget + delta);
        shooterTarget = () -> updatedTarget;
    }



}
