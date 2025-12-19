package edu.kis.powp.jobs2d.commands;

import java.util.List;

import edu.kis.powp.jobs2d.Job2dDriver;

public class ComplexCommand implements DriverCommand{
    final private List<DriverCommand> commands;

    public ComplexCommand(List<DriverCommand> commands) {
        this.commands = commands;
    }

    @Override
    public void execute(Job2dDriver driver) {
        for(DriverCommand command: commands) {
            command.execute(driver);
        }
    }
}
