package org.firstinspires.ftc.teamcode.Utilities;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.seattlesolvers.solverslib.geometry.Pose2d;


@Configurable
public class shooterConstants {


    public static Pose redHive1 = new Pose(57,57,0);
    public static Pose redHive2 = new Pose(57,83,0);
    public static double nominalProjectileSpeed = 0.2;

    public static PIDFCoefficients shooterCoeffs = new PIDFCoefficients(0.005, 0, 0, 0);
    public static double shooterkV = 0.0005;
    public static double shooterkS = 0.0; // Sube ligeramente (ej. 0.02 - 0.08) si cuesta arrancar



    //FLYWHEEL

    // ===============================
// Convert flywheel linear velocity (in/s) → ticks/sec
// ===============================

// Clamp to motor capability




    //TURRET
    public static double kTurretvel = 1.13;

    public static PIDFCoefficients principalTurretCoeffs = new PIDFCoefficients(0.04, 0.0, 0.002, 0.001); //f = 0.001

    public static PIDFCoefficients secondaryTurretCoeffs = new PIDFCoefficients(0.07, 0.0, 0.0008, 0.0004);

    public static double kG = 0.02; // start small, tune later
    public static double thetaOffset = Math.toRadians(120);

    public static double turretPidSwitch = 3.5; // start SMALL

    public static double minimunPower = 0.042;

    public static double capstanRatio =  27 / 80d; //0.331

    public static double ticktsToDegrees = (double) 360 / 8192;

    public static int upperLimit = 102;

    public static int lowerLimit = -110;

    public static int manualIncrement = -3;

}
