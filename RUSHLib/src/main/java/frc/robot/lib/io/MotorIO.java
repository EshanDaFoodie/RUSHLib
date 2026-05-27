package frc.robot.lib.io;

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


    void setMotionMagicSetpoint(double angle);

    void setDutyCycle(double percent);

    void setPosition(double angle);

    void updateInputs(MotorInputs inputs);

    void setVelocity(double velocity);

    void setTorqueCurrent(double angle);

    default void applySetpoint(Setpoint setpoint) {
        
    }

}
