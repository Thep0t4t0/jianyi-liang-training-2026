package frc.robot.subsystems.arm.armio;

import com.revrobotics.REVLibError;
import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkAbsoluteEncoder;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.Voltage;
import frc.robot.subsystems.arm.ArmConstants;

public class ArmIOSpark implements ArmIO {

    private SparkMax motor;
    private SparkAbsoluteEncoder encoder;
    private SparkMaxConfig sparkMaxConfig;

    public ArmIOSpark() {
        motor = new SparkMax(ArmConstants.CANID, MotorType.kBrushless);
        encoder = motor.getAbsoluteEncoder();
        sparkMaxConfig = new SparkMaxConfig();
        sparkMaxConfig.closedLoop.pid(ArmConstants.kP, ArmConstants.kI, ArmConstants.kD, ClosedLoopSlot.kSlot0);
        sparkMaxConfig.idleMode(IdleMode.kBrake);
        sparkMaxConfig.inverted(ArmConstants.isInverted);
        sparkMaxConfig.voltageCompensation(ArmConstants.voltageCompensation);
        sparkMaxConfig.absoluteEncoder.zeroOffset(ArmConstants.absoluteEncZeroOff).positionConversionFactor(ArmConstants.absoluteEncPosConver).velocityConversionFactor(ArmConstants.velConverFac);
        motor.configure(sparkMaxConfig, SparkBase.ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        

        sparkMaxConfig.signals
            .appliedOutputPeriodMs(20)
            .outputCurrentPeriodMs(100)
            .busVoltagePeriodMs(100)
            .faultsAlwaysOn(true)
            .faultsPeriodMs(1000)
            .iAccumulationAlwaysOn(true)
            .motorTemperaturePeriodMs(1000)
            .primaryEncoderPositionAlwaysOn(true)
            .primaryEncoderPositionPeriodMs(20)
            .primaryEncoderVelocityAlwaysOn(true)
            .primaryEncoderVelocityPeriodMs(20)
            .warningsAlwaysOn(true)
            .warningsPeriodMs(1000);
        }


    // how do i implement these methods

    @Override
    public void updateInputs(ArmIOInputs inputs) {
        inputs.data = new ArmIOData(
        );
    }

    @Override
    public void runPercentPower(double percentPower) {
        motor.set(percentPower);
    }

    @Override
    public void runVoltage(double voltage) {
        motor.setVoltage(voltage);
    }

    @Override
    public void runPosition(double position) {
        motor.getClosedLoopController().setReference(position, ControlType.kPosition);
    }

    @Override
    public void stop() {
        motor.stopMotor();
    }

    @Override
    public void setClosedLoopSlot(int slot) {
        switch (slot) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            default:
                break;
        }
    }

    @Override
    public void setPID(double kP, double kI, double kD) {
        sparkMaxConfig.closedLoop.pid(kP, kI, kD);
        motor.configure(sparkMaxConfig, SparkBase.ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    }

    @Override
    public void setkS(double kS) {
    }

    @Override
    public void setBrakeMode(boolean isBrake) {
        if (isBrake == true) {
            sparkMaxConfig.idleMode(IdleMode.kBrake);
        } else {
            sparkMaxConfig.idleMode(IdleMode.kCoast);
        }
        motor.configure(sparkMaxConfig, SparkBase.ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    }

    @Override
    public void reset(int CANID, MotorType motorType) {
        motor.stopMotor();
        motor = new SparkMax(CANID, motorType);
        encoder = motor.getAbsoluteEncoder();
        sparkMaxConfig = new SparkMaxConfig();
        sparkMaxConfig.closedLoop.pid(ArmConstants.kP, ArmConstants.kI, ArmConstants.kD, ClosedLoopSlot.kSlot0);
        sparkMaxConfig.idleMode(IdleMode.kBrake);
        sparkMaxConfig.inverted(ArmConstants.isInverted);
        sparkMaxConfig.voltageCompensation(ArmConstants.voltageCompensation);
        sparkMaxConfig.absoluteEncoder.zeroOffset(ArmConstants.absoluteEncZeroOff).positionConversionFactor(ArmConstants.absoluteEncPosConver).velocityConversionFactor(ArmConstants.velConverFac);
        motor.configure(sparkMaxConfig, SparkBase.ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

        sparkMaxConfig.signals
            .appliedOutputPeriodMs(20)
            .outputCurrentPeriodMs(100)
            .busVoltagePeriodMs(100)
            .faultsAlwaysOn(true)
            .faultsPeriodMs(1000)
            .iAccumulationAlwaysOn(true)
            .motorTemperaturePeriodMs(1000)
            .primaryEncoderPositionAlwaysOn(true)
            .primaryEncoderPositionPeriodMs(20)
            .primaryEncoderVelocityAlwaysOn(true)
            .primaryEncoderVelocityPeriodMs(20)
            .warningsAlwaysOn(true)
            .warningsPeriodMs(1000);
    }
    
}