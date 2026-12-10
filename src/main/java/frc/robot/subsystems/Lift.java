package frc.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Lift extends SubsystemBase {
    private static TalonFX liftMotor;
    private static double moveVoltage = 12;

    public Lift() {
        liftMotor = new TalonFX(24);

        TalonFXConfiguration config = new TalonFXConfiguration();
        config.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
        config.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    }

    public Command up() {
        return run(() -> liftMotor.setVoltage(moveVoltage));
    }

    public Command down() {
        return run(() -> liftMotor.setVoltage(-1 * moveVoltage));
    }

    public Command off() {
        return run(() -> liftMotor.setVoltage(0));
    }
}
