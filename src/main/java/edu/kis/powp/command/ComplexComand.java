package edu.kis.powp.command;

import java.util.List;

import edu.kis.powp.jobs2d.Job2dDriver;

import java.util.ArrayList;

public class ComplexComand implements DriverCommand {
    
    List<DriverCommand> commands = new ArrayList<>();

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
