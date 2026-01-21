package org.firstinspires.ftc.teamcode;

import androidx.annotation.NonNull;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import java.lang.Math;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public final class MecanumDrive {

    public static class Params {

        // voltage sensor stuff
        VoltageSensor voltageSensor = new VoltageSensor() {
            @Override
            public double getVoltage() {
                return 0;
            }

            @Override
            public Manufacturer getManufacturer() {
                return null;
            }

            @Override
            public String getDeviceName() {
                return "";
            }

            @Override
            public String getConnectionInfo() {
                return "";
            }

            @Override
            public int getVersion() {
                return 0;
            }

            @Override
            public void resetDeviceConfigurationForOpMode() {

            }

            @Override
            public void close() {

            }
        };

        DcMotorSimple testMotor1, testMotor2; // non-drive base motors
        Servo testServo1, testServo2; // servos

        // drive model parameters
        public float inPerTick = 1; // parallel encoder inches per tick forward
        public float lateralInPerTick = 1; // perpendicular encoder inches per tick left
        public float parTicksPer90 = 1; // parallel encoder ticks per 90 degrees left
        public float perpTicksPer90 = 1; // perpendicular encoder ticks per 90 degrees left
        public float drivePower = 0.5f; // maximum amount of power provided to drive base at optimal voltage
        public double optimalVoltage = 12; // desired voltage to run drive base ata
        public double currentVoltage = voltageSensor.getVoltage(); // the current voltage of the robot
        public double powerMultiplier = optimalVoltage/currentVoltage;

        // drive motor setup
        public String leftFrontDriveName = "front_left";
        public String leftBackDriveName = "back_left";
        public String rightFrontDriveName = "front_right";
        public String rightBackDriveName = "back_right";

        public DcMotorSimple.Direction leftFrontDriveDirection = DcMotorSimple.Direction.REVERSE;
        public DcMotorSimple.Direction leftBackDriveDirection = DcMotorSimple.Direction.REVERSE;
        public DcMotorSimple.Direction rightFrontDriveDirection = DcMotorSimple.Direction.FORWARD;
        public DcMotorSimple.Direction rightBackDriveDirection = DcMotorSimple.Direction.FORWARD;
    }

    public static Params PARAMS = new Params();


}
