package frc.robot.lib.SignalUtils;

import java.util.function.Supplier;

import com.ctre.phoenix6.StatusCode;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj.DriverStation;

public class PhoenixUtil {

    private static double ALLOWED_TRIES = 20;

    public static void tryUntilOK(Supplier<StatusCode> statusCodeAttempt) {
      
        for (int i = 0; i < ALLOWED_TRIES; i++) {
           var statusCode = statusCodeAttempt.get();
           if (statusCode == StatusCode.OK) {
            break;
           }

           if(statusCodeAttempt.get() != StatusCode.OK) {
            DriverStation.reportError("Configuration Attempt Not Successful", false);
           }

        }
        
    }

    public static void tryMotorConfiguration(TalonFX motor, TalonFXConfiguration config) {
        tryUntilOK(() -> motor.getConfigurator().apply(config));
    }



}
