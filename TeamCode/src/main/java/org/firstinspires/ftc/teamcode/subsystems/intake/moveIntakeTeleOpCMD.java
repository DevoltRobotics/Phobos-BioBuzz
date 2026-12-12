package org.firstinspires.ftc.teamcode.subsystems.intake;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandBase;

@Configurable
public class moveIntakeTeleOpCMD extends CommandBase {

    private final IntakeSubsystem intakeSubsystem;

    private double inPower;
    private double transPower;

    private final ElapsedTime transferTimer = new ElapsedTime();
    private final ElapsedTime startupTimer = new ElapsedTime();
    private boolean transferTriggered = false;

    // Estas variables ya son editables en tu Panel gracias al @Configurable
    public static double CURRENT_THRESHOLD = 2.5;
    public static double TRANSFER_DURATION = 0.5; // Tiempo (segundos) que girará la transferencia
    public static double STARTUP_IGNORE_TIME = 0.1; // Evita falsos picos al arrancar

    public moveIntakeTeleOpCMD(IntakeSubsystem intakeSb, double powerTarget) {
        this.intakeSubsystem = intakeSb;
        this.inPower = powerTarget;
        this.transPower = powerTarget;

        addRequirements(intakeSubsystem);
    }

    public moveIntakeTeleOpCMD(IntakeSubsystem intakeSb, double powerTarget, double transferTarget) {
        this.intakeSubsystem = intakeSb;
        this.inPower = powerTarget;
        this.transPower = transferTarget;

        addRequirements(intakeSubsystem);
    }

    @Override
    public void initialize() {
        transferTriggered = false;
        startupTimer.reset();
        transferTimer.reset();
    }

    @Override
    public void execute() {
        // Ejecutamos la potencia base del intake
        intakeSubsystem.setIntakeOnlyPower(inPower);

        double current = intakeSubsystem.getIntakeCurrent();

        if (intakeSubsystem.telemetry != null) {
            intakeSubsystem.telemetry.addData("Umbral Objetivo", CURRENT_THRESHOLD);
        }

        // =====================================================================
        // SI ESTAMOS INTAKEANDO (Entrada: potencia mayor a 0)
        // =====================================================================
        if (inPower > 0.0) {
            // 3. Detectar el pico de corriente (ignorando los primeros 0.1s de arranque)
            if (!transferTriggered && startupTimer.seconds() > STARTUP_IGNORE_TIME) {
                if (current >= CURRENT_THRESHOLD) {
                    transferTriggered = true;
                    transferTimer.reset(); // Reiniciamos cronómetro para los 0.5 segundos
                }
            }

            // 4. Activar la transferencia por 0.5 segundos cuando ocurre el pico
            if (transferTriggered) {
                if (transferTimer.seconds() < TRANSFER_DURATION) {
                    intakeSubsystem.setTransferOnlyPower(transPower); // Se ACTIVA la transferencia
                } else {
                    intakeSubsystem.setTransferOnlyPower(0); // Se apaga tras los 0.5s
                    transferTriggered = false; // Se rearma para la siguiente pelota
                }
            } else {
                intakeSubsystem.setTransferOnlyPower(0); // Apagada por defecto esperando la pelota
            }
        }
        // =====================================================================
        // SI ESTAMOS HACIENDO OUTTAKE (Salida: potencia menor o igual a 0)
        // =====================================================================
        else {
            transferTriggered = false;
            // Aquí mandamos el transPower para que también escupa junto con el intake
            intakeSubsystem.setTransferOnlyPower(transPower);
        }
    }

    @Override
    public void end(boolean interruptible) {
        intakeSubsystem.setIntakePower(0, 0);
        transferTriggered = false;
    }
}