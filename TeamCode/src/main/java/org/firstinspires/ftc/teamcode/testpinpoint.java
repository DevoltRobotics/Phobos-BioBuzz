package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
@TeleOp
public class testpinpoint extends OpMode {
    GoBildaPinpointDriver pin;

    @Override
    public void init() {
        pin = hardwareMap.get(GoBildaPinpointDriver.class,"pinpoint");
    }

    @Override
    public void loop() {
        telemetry.addData("x", pin.getPosX(DistanceUnit.INCH));
        telemetry.addData("y", pin.getPosY(DistanceUnit.INCH));
        telemetry.addData("head", pin.getHeading(AngleUnit.DEGREES));


    }
}
