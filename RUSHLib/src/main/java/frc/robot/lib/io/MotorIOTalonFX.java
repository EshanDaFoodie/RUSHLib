package frc.robot.lib.io;

import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.mechanisms.swerve.LegacySwerveRequest.PointWheelsAt;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularAcceleration;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Temperature;
import edu.wpi.first.units.measure.Velocity;
import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.wpilibj.motorcontrol.Talon;
import frc.robot.lib.SignalUtils.PhoenixUtil;

public class MotorIOTalonFX implements MotorIO{

    TalonFX talonMotor;

    StatusSignal<Current> statorCurrentSignal;
    StatusSignal<Current> supplyCurrentSignal;
    StatusSignal<Angle> positionSignal;
    StatusSignal<AngularVelocity> velocitySignal;
    StatusSignal<AngularAcceleration> accelerationSignal;
    StatusSignal<Voltage> voltageSignal;
    StatusSignal<Temperature> temperatureSignal;
    StatusSignal<Double> feedbackErrorSignal;

    



    public MotorIOTalonFX(CANBus bus, int id, TalonFXConfiguration config) {
        talonMotor = new TalonFX(id, bus);

        PhoenixUtil.tryMotorConfiguration(talonMotor, config);
        


    }



}
