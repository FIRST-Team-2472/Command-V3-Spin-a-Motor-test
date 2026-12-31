// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import org.wpilib.command3.Scheduler;
import org.wpilib.command3.button.CommandGamepad;
import org.wpilib.command3.button.CommandXboxController;
import org.wpilib.epilogue.Epilogue;
import org.wpilib.epilogue.Logged;
import org.wpilib.framework.OpModeRobot;
import org.wpilib.hardware.bus.CANPort;

import com.ctre.phoenix6.CANBus;

import first.robot.constants.DriverConstants;
import first.robot.mechanisms.Motor;

@Logged
public class Robot extends OpModeRobot {

  public final Motor motor = new Motor();

  public static final CANBus mainCAN = new CANBus(CANPort.CAN_S0);

  public final CommandXboxController xboxController =
      new CommandXboxController(DriverConstants.DRIVER_CONTROLLER_PORT);

  // Store the scheduler in a field for Epilogue to pick up and log for us
  private final Scheduler scheduler = Scheduler.getDefault();

  public Robot() {
    motor.setDefaultCommand(motor.idle());
  }

  @Override
  public void robotPeriodic() {
    scheduler.run();
    Epilogue.update(this);
  }
}
