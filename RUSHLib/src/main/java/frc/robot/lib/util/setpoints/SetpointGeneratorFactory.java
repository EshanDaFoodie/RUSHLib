package frc.robot.lib.util.setpoints;

import java.util.function.Consumer;

import frc.robot.lib.io.MotorIO;
import frc.robot.lib.util.setpoints.Setpoint.ControlMode;

public class SetpointGeneratorFactory {

    public static Setpoint getMotionMagicVelocitySetpoint(double setpoint) {
        Consumer<MotorIO> requestConsumer = (MotorIO io) -> {
            io.setMotionMagicVelocitySetpoint(setpoint);
        };

        return new Setpoint(setpoint, ControlMode.MOTIONMAGICVELOCITY, requestConsumer);
    }

    public static Setpoint getMotionMagicPositionSetpoint(double setpoint) {
        Consumer<MotorIO> requestConsumer = (MotorIO io) -> {
            io.setMotionMagicPositionSetpoint(setpoint);
        };

        return new Setpoint(setpoint, ControlMode.MOTIONMAGICPOSITION, requestConsumer);
    }

    public static Setpoint getPositionSetpoint(double setpoint) {
        Consumer<MotorIO> requestConsumer = (MotorIO io) -> {
            io.setPositionSetpoint(setpoint);
        };

        return new Setpoint(setpoint, ControlMode.POSITION, requestConsumer);
    }

    public static Setpoint getVelocitySetpoint(double setpoint) {
        Consumer<MotorIO> requestConsumer = (MotorIO io) -> {
            io.setVelocitySetpoint(setpoint);
        };

        return new Setpoint(setpoint, ControlMode.VELOCITY, requestConsumer);
    }

    public static Setpoint getVoltageSetpoint(double setpoint) {
        Consumer<MotorIO> requestConsumer = (MotorIO io) -> {
            io.setVoltageSetpoint(setpoint);
        };

        return new Setpoint(setpoint, ControlMode.VOLTAGE, requestConsumer);
    }

    public static Setpoint getDutyCycleSetpoint(double setpoint) {
        Consumer<MotorIO> requestConsumer = (MotorIO io) -> {
            io.setDutyCycleSetpoint(setpoint);
        };

        return new Setpoint(setpoint, ControlMode.DUTYCYCLE, requestConsumer);
    }

    public static Setpoint getTorqueCurrentSetpoint(double setpoint) {
        Consumer<MotorIO> requestConsumer = (MotorIO io) -> {
            io.setTorqueCurrentSetpoint(setpoint);
        };

        return new Setpoint(setpoint, ControlMode.DUTYCYCLE, requestConsumer);
    }

}
