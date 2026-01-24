// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.Constants.OperatorConstants;
// import frc.robot.commands.Autos;
// import frc.robot.commands.ExampleCommand;
import frc.robot.subsystems.Shooter;
import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
@Logged
public class RobotContainer {
  // The robot's subsystems and commands are defined here...
  private final Shooter shooter = new Shooter();

  // Replace with CommandPS4Controller or CommandJoystick if needed
  private final CommandXboxController m_driverController =
      new CommandXboxController(OperatorConstants.kDriverControllerPort);

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    // Configure the trigger bindings
    configureBindings();
  }

  /**
   * Use this method to define your trigger->command mappings. Triggers can be created via the
   * {@link Trigger#Trigger(java.util.function.BooleanSupplier)} constructor with an arbitrary
   * predicate, or via the named factories in {@link
   * edu.wpi.first.wpilibj2.command.button.CommandGenericHID}'s subclasses for {@link
   * CommandXboxController Xbox}/{@link edu.wpi.first.wpilibj2.command.button.CommandPS4Controller
   * PS4} controllers or {@link edu.wpi.first.wpilibj2.command.button.CommandJoystick Flight
   * joysticks}.
   */
  private void configureBindings() {
    //Glass Shooter buttons
      SmartDashboard.putData("set voltage 0V", shooter.setVoltage(0));
      SmartDashboard.putData("set voltage 8V", shooter.setVoltage(8));
      SmartDashboard.putData("set voltage 9V", shooter.setVoltage(9));
      SmartDashboard.putData("set voltage 10V", shooter.setVoltage(10));
      SmartDashboard.putData("set voltage 11V", shooter.setVoltage(11));
      SmartDashboard.putData("set voltage 12V", shooter.setVoltage(12));
      // SmartDashboard.putData("set velocity 5", shooter.moveAtVelocityCommand(5));
      // SmartDashboard.putData("set velocity 4.6", shooter.moveAtVelocityCommand(4.6));
      // SmartDashboard.putData("set velocity 25 rps", shooter.moveAtVelocityCommand(25));
      // SmartDashboard.putData("set velocity 50 rps", shooter.moveAtVelocityCommand(50));
      SmartDashboard.putData("trench shot, set velocity 51 rps", shooter.moveAtVelocityCommand(51)); //Trench shot estimate
      // SmartDashboard.putData("set velocity 52 rps", shooter.moveAtVelocityCommand(52));
      // SmartDashboard.putData("set velocity 53 rps", shooter.moveAtVelocityCommand(53));
      // SmartDashboard.putData("set velocity 54 rps", shooter.moveAtVelocityCommand(54));
      // SmartDashboard.putData("set velocity 55 rps", shooter.moveAtVelocityCommand(55));
      // SmartDashboard.putData("set velocity 57 rps", shooter.moveAtVelocityCommand(57));
      // SmartDashboard.putData("set velocity 60 rps", shooter.moveAtVelocityCommand(60));
      SmartDashboard.putData("set velocity 65 rps", shooter.moveAtVelocityCommand(65));


  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
  return null;
  }
}
