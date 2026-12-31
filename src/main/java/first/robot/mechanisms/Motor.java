package first.robot.mechanisms;

import java.util.function.Supplier;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.epilogue.Logged;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;

import first.robot.Robot;

@Logged 
public class Motor implements Mechanism{
    private final TalonFX motor = new TalonFX(2, Robot.mainCAN);

    public Motor() {
        TalonFXConfiguration config = new TalonFXConfiguration();
        config.CurrentLimits.withStatorCurrentLimit(10);
        motor.getConfigurator().apply(config);
    }

    public Command run(Supplier<Double> power) {
        return run(coroutine -> {
            while (true) {
                motor.setThrottle(power.get() * .2);
                coroutine.yield();
            }
        })
        .named("Run Motor");
    }

    public Command stop() {
        return run(coroutine -> {
            motor.stopMotor();
        })
        .named("Stop Motor");
    }

    @Override
    public Command idle() {
        return stop();
    }
}
