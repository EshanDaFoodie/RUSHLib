package frc.robot.lib.io;

import frc.robot.lib.util.setpoints.Setpoint;

public interface MotorIO extends Refresher {

   class MotorInputs {

        double statorCurrent = 0;
        double supplyCurrent = 0;
        double volts = 0;
        double rps = 0;
        double rpm = 0;
        double rotations = 0;
        double degrees = 0;
        double temperature = 0;
        double feedbackLoopError = 0;
        double acceleration = 0;

    }


    void setMotionMagicVelocitySetpoint(double velocity);

    void setMotionMagicPositionSetpoint(double angle);

    void setDutyCycleSetpoint(double percent);

    void setVoltageSetpoint(double percent);

    void setPositionSetpoint(double angle);

    void updateInputs(MotorInputs inputs);

    void setVelocitySetpoint(double velocity);

    void setTorqueCurrentSetpoint(double angle);

    default void applySetpoint(Setpoint setpoint) {
        
        setpoint.accept(this);
    }


    }


