// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.climb;

import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ClimbConstants;
import frc.robot.util.TalonFXFactory;

public class ClimbPID extends SubsystemBase {

  private TalonFX m_climbLeader =
      TalonFXFactory.createTalon(
          ClimbConstants.climbTalonID,
          ClimbConstants.climbTalonCANBus,
          ClimbConstants.kClimbConfiguration);
  /** Creates a new Arm. */
  public ClimbPID() {}
  /**
   * PID arm to position
   *
   * @param rotations 0 to 1 rotations
   */
  public void setAngle(double position) {
    m_climbLeader.setControl(ClimbConstants.climbPositionControl.withPosition(position));
  }

  /**
   * PID arm to position
   *
   * @param rotations Rotation 2d
   */
  public void setAngle(Rotation2d position) {
    setAngle(position.getRotations());
  }

  /** Just PID to the current angle to hold position */
  public Rotation2d getSetpointError() {
    return Rotation2d.fromRotations(m_climbLeader.getClosedLoopError().getValue());
  }

  public boolean isAtSetpoint() {
    return Math.abs(getSetpointError().getDegrees())
        <= ClimbConstants.angleErrorTolerance.getDegrees();
  }

  public void stop() {
    m_climbLeader.setControl(new DutyCycleOut(0));
  }

  public void setarmVoltage(double volts) {
    m_climbLeader.setControl(new VoltageOut(volts));
  }

  @Override
  public void periodic() {
    SmartDashboard.putNumber("Climb Angle", getSetpointError().getDegrees());
  }
}
