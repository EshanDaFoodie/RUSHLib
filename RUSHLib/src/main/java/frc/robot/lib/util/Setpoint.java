package frc.robot.lib.util;

public class Setpoint {



    public Setpoint(double units, ControlMode controlMode) {


    }




    public static enum ControlMode {
    MOTIONMAGICPOSITION(),
    MOTIONMAGICVELOCITY,
    VOLTAGE,
    DUTYCYCLE,
    POSITION,
    VELOCITY,
    TORQUECURRENT



    CONTROLMODE(Supplier<ControlRequest> request) {

    }
}



}
