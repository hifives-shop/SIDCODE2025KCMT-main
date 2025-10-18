package frc.robot.subsystems.climb;

import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ClimbConstants;
import frc.robot.util.TalonFXFactory;

public class ClimbSubsystem extends SubsystemBase {

  DigitalInput limitswitch = new DigitalInput(8);

  private TalonFX climbTalon =
      configureClimbTalon(
          TalonFXFactory.createTalon(
              ClimbConstants.climbTalonID,
              ClimbConstants.climbTalonCANBus,
              ClimbConstants.kClimbConfiguration));

  public ClimbSubsystem() {}

  public void stop() {
    climbTalon.setControl(new DutyCycleOut(0));
  }

  public void setClimbVoltage(double volts) {
    climbTalon.setControl(new VoltageOut(volts));
  }

  public void stopMotor(double speed) {
    if (speed > 0) {
      if (limitswitch.get()) {
        climbTalon.set(0);
      } else {
        climbTalon.set(speed);
      }
    }
  }

  public boolean isClimbRunning() {
    return Math.abs(climbTalon.get()) > 0.01;
  }

  private TalonFX configureClimbTalon(TalonFX motor) {
    return motor;
  }

  @Override
  public void periodic() {
    SmartDashboard.putBoolean("ClimbLimit", limitswitch.get());
    if (!limitswitch.get() && climbTalon.get() > 0) {
      stop();
    }
  }
}
