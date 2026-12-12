package org.usfirst.frc4904.robot.subsystems;

import org.usfirst.frc4904.standard.custom.motorcontrollers.SmartMotorController;
import org.usfirst.frc4904.standard.custom.sensors.CustomDutyCycleEncoder;
import org.usfirst.frc4904.standard.util.Util;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import edu.wpi.first.math.controller.PIDController;

public class IntakeSubsystem extends SubsystemBase {

    private static final double rollerVoltage = 6;
    private boolean moveUp = false;
    private boolean movingFinished = false;
    private final CustomDutyCycleEncoder encoder;
    private final SmartMotorController rollerMotor, angleMotor;

    private final PIDController anglePID = new PIDController(0,0,0);


    public IntakeSubsystem(SmartMotorController rollerMotor, SmartMotorController angleMotor, CustomDutyCycleEncoder encoder) {
        //YOUR CONSTRUCTOR HERE
        this.rollerMotor = rollerMotor;
        this.angleMotor = angleMotor;
        this.encoder = encoder;
        
    }

    private void setRollerVoltage(double rollerVoltage) {
        rollerMotor.setVoltage(rollerVoltage);
    }
    private void setAngleVoltage(double angleVoltage) {
        angleMotor.setVoltage(angleVoltage);
    }


    public void periodic() {
        double goal;
        if (movingFinished == false) {
            if (moveUp == true) {
                goal = 0;
            }
            else {
                goal = 0.25;
            }
            double current = encoder.get();
            double angleVoltage = anglePID.calculate(current, goal);
            double maxVoltage = 4;
            setAngleVoltage(Util.clamp(angleVoltage, -maxVoltage, maxVoltage));
            if (Math.abs(goal - current) < 0.005) {
                movingFinished = true;
            }
        }
    }


    public void rollerStop() {
        rollerMotor.stopMotor();
    }
    public void angleStop() {
        angleMotor.stopMotor();
    }


    public Command intake_in() {
        return startEnd(() -> setRollerVoltage(rollerVoltage), this::rollerStop);
    }
    public Command intake_out() {
        return startEnd(() -> setRollerVoltage(-rollerVoltage), this::rollerStop);
    }


    public Command intake_up() {
        return runOnce(() -> {
            moveUp = true;
            movingFinished = false;
        });
    }
    public Command intake_down() {
        return runOnce(() -> {
            moveUp = false;
            movingFinished = false;
        });
    }

    //TODO:
    //the Intake has a roller motor that needs to spin to intake balls,
    //and an angle motor that needs to spin a certain amount to put it up and down.
    //for now, don't worry about encoders (we will get to that :D)
}
