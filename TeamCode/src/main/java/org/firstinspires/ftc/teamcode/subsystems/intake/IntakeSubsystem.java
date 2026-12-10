package org.firstinspires.ftc.teamcode.subsystems.intake;

import static org.firstinspires.ftc.teamcode.subsystems.intake.moveIntakeTeleOpCMD.CURRENT_THRESHOLD;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx; // <-- Importante para medir corriente
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;

@Configurable
public class IntakeSubsystem extends SubsystemBase {

    public DcMotorEx intakeM; // <-- Cambiado a DcMotorEx
    public DcMotor transferM;
    public Servo tBlock;
    public Servo flower;

    private final ElapsedTime transferTimer = new ElapsedTime();
    private final ElapsedTime startupTimer = new ElapsedTime();
    private boolean transferTriggered = false;

    public static double openPose = 0.53;
    public static double closePose = 0.43;
    public static double flowerVert = 0.85;
    public static double flowerHor = 0.23;

    public Telemetry telemetry; // Objeto para telemetría

    public IntakeSubsystem(HardwareMap hMap, Telemetry telemetry) {
        intakeM = hMap.get(DcMotorEx.class, "in"); // <-- Inicializado como DcMotorEx
        intakeM.setDirection(DcMotorSimple.Direction.REVERSE);

        transferM = hMap.dcMotor.get("trans");
        tBlock = hMap.servo.get("tBlock");
        flower = hMap.servo.get("flower");
        this.telemetry = telemetry;

        intakeM.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        transferM.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    @Override
    public void periodic() {
            telemetry.addData("Intake Amps", getIntakeCurrent());
        double current = getIntakeCurrent();

        PanelsTelemetry.INSTANCE.getFtcTelemetry().addData("intake current (A)", current);
            PanelsTelemetry.INSTANCE.getFtcTelemetry().addData("trasnfer activa", transferTriggered);
            PanelsTelemetry.INSTANCE.getFtcTelemetry().addData("umbral objetivo", CURRENT_THRESHOLD);



    }

    //metodo para obtener la corriente del motor del intake en Amperios
    public double getIntakeCurrent() {
        return intakeM.getCurrent(CurrentUnit.AMPS);
    }

    // Controlar solo el intake
    public void setIntakeOnlyPower(double power) {
        intakeM.setPower(power);
    }

    // Controlar solo la transferencia
    public void setTransferOnlyPower(double power) {
        transferM.setPower(power);
    }

    public void setIntakePower(double inPower, double transPower) {
        intakeM.setPower(inPower);
        transferM.setPower(transPower);
    }

    public void flowerUp() {
        flower.setPosition(flowerVert);
    }

    public void flowerDown() {
        flower.setPosition(flowerHor);
    }

    public void transBlock() {
        tBlock.setPosition(closePose);
    }

    public void transRelease() {
        tBlock.setPosition(openPose);
    }
}