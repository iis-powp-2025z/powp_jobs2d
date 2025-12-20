package edu.kis.powp.jobs2d.command;

import edu.kis.powp.jobs2d.Job2dDriver;

public class ComplexCommandFactory {

    public static DriverCommand getRectangleCommand(Job2dDriver driver, int width, int height) {
        ComplexCommand command = new ComplexCommand();

        command.addCommand(new SetPositionCommand(driver, 0, 0));
        command.addCommand(new OperateToCommand(driver, width, 0));
        command.addCommand(new OperateToCommand(driver, width, height));
        command.addCommand(new OperateToCommand(driver, 0, height));
        command.addCommand(new OperateToCommand(driver, 0, 0));

        return command;
    }

    public static DriverCommand getTriangleCommand(Job2dDriver driver, int base, int height) {
        ComplexCommand command = new ComplexCommand();

        command.addCommand(new SetPositionCommand(driver, 0, 0));
        command.addCommand(new OperateToCommand(driver, base / 2, height));
        command.addCommand(new OperateToCommand(driver, -base / 2, height));
        command.addCommand(new OperateToCommand(driver, 0, 0));

        return command;
    }
}