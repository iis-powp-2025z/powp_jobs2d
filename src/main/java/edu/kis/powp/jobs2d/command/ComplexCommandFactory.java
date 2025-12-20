package edu.kis.powp.jobs2d.command;

import edu.kis.powp.jobs2d.Job2dDriver;

public class ComplexCommandFactory {

    public static DriverCommand getRectangleCommand(Job2dDriver driver) {
        ComplexCommand command = new ComplexCommand();

        command.addCommand(new SetPositionCommand(driver, 0, 0));
        command.addCommand(new OperateToCommand(driver, 150, 0));
        command.addCommand(new OperateToCommand(driver, 150, 100));
        command.addCommand(new OperateToCommand(driver, 0, 100));
        command.addCommand(new OperateToCommand(driver, 0, 0));

        return command;
    }

    public static DriverCommand getTriangleCommand(Job2dDriver driver) {
        ComplexCommand command = new ComplexCommand();

        command.addCommand(new SetPositionCommand(driver, 0, 0));
        command.addCommand(new OperateToCommand(driver, 100, 100));
        command.addCommand(new OperateToCommand(driver, -100, 100));
        command.addCommand(new OperateToCommand(driver, 0, 0));

        return command;
    }
}