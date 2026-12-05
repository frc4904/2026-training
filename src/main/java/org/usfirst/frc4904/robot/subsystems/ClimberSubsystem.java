package org.usfirst.frc4904.robot.subsystems;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import org.usfirst.frc4904.standard.custom.motorcontrollers.SmartMotorController;
import org.usfirst.frc4904.standard.custom.sensors.LinearDutyCycleEncoder;
import org.usfirst.frc4904.standard.util.Util;

public class ClimberSubsystem extends SubsystemBase {

    SmartMotorController motor;

    
    public ClimberSubsystem(SmartMotorController motor) {
        this.motor = motor;
    }

    public Command c_up() {
       return this.startEnd(() -> motor.setVoltage(1), () -> motor.stopMotor());

    }

    public Command c_down() {
        return this.startEnd(() -> motor.setVoltage(-1), () -> motor.stopMotor());
    }
    
}
