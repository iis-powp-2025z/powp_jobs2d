package edu.kis.powp.command;

import java.util.ArrayList;
import java.util.List;

import edu.kis.powp.jobs2d.Job2dDriver;

public class ComplexComand implements DriverCommand {
    
    private  List<DriverCommand> commands = new ArrayList<>();

    public ComplexComand(List<DriverCommand> commands) {
        this.commands = commands;
    }

    public void addCommand(DriverCommand command) {
        commands.add(command);
    }

    @Override
    public void execute(Job2dDriver jobs2dDriver) {
        for (DriverCommand command : commands) {
            command.execute(jobs2dDriver);
        }
    }
}
