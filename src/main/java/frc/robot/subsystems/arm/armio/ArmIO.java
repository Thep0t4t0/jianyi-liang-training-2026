package frc.robot.subsystems.arm.armio;

import org.littletonrobotics.junction.AutoLog;

import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Temperature;
import edu.wpi.first.units.measure.Voltage;


public interface ArmIO {
    public record ArmIOData() {
        public static boolean isConnected;
        public static double position;
        public static double velocity;
        public static double appliedVoltage;
        public static double current;
        public static double temperature;

    }
    
    @AutoLog 
    public class ArmIOInputs {
        public ArmIOData data;
    }

    public void updateInputs(ArmIOInputs inputs);
    public void runPercentPower(double percentpower);
    public void runVoltage(double voltage);
    public void runPosition(double position);
    public void stop();
    public void setClosedLoopSlot(int slot);
    public void setPID(double kP, double kI, double kD);
    public void setkS(double kS);
    public void setBrakeMode(boolean isBrake);
    public void reset(int CANID, MotorType motorType);
}
