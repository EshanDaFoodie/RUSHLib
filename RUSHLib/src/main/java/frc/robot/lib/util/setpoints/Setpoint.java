package frc.robot.lib.util.setpoints;

import java.util.function.Consumer;
import java.util.function.Supplier;

import com.ctre.phoenix6.controls.ControlRequest;
import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.controls.VoltageOut;

import frc.robot.lib.io.MotorIO;

import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.controls.TorqueCurrentFOC;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.controls.MotionMagicVelocityVoltage;




public class Setpoint implements Consumer<MotorIO>{

    ControlMode controlMode;
    double setpoint;
    Consumer<MotorIO> requestApplier;

    public Setpoint(double units, ControlMode controlMode, Consumer<MotorIO> requestApplier) {
        this.requestApplier = requestApplier;
        this.controlMode = controlMode;
        setpoint = units;

    }

    public double getSetpoint() {
        return this.setpoint;
    }

    public ControlMode getControlMode() {
        return controlMode;
    }

    @Override
    public void accept(MotorIO io) {
        requestApplier.accept(io);
    }


    public static enum ControlMode {
    MOTIONMAGICPOSITION(),
    MOTIONMAGICVELOCITY(),
    VOLTAGE(),
    DUTYCYCLE(),
    POSITION(),
    VELOCITY(),
    TORQUECURRENT();

}


public static class ControlRequestRetriever {

    public static ControlRequest getVelocityRequest() {
        return new VelocityVoltage(0).withEnableFOC(false);
    }

    public static ControlRequest getPositionRequest() {
        return new PositionVoltage(0).withEnableFOC(false);
    }

    public static ControlRequest getVoltageRequest() {
        return new VoltageOut(0);
    }

    public static ControlRequest getDutyCycleRequest() {
        return new DutyCycleOut(0);
    }

    public static ControlRequest getTorqueCurrentRequest() {
        return new TorqueCurrentFOC(0);
    }

    public static ControlRequest getMotionMagicVelocityRequest() {
        return new MotionMagicVelocityVoltage(0).withEnableFOC(true);
    }

    public static ControlRequest getMotionMagicPositionRequest() {
        return new MotionMagicVoltage(0).withEnableFOC(true);
    }
}



}
