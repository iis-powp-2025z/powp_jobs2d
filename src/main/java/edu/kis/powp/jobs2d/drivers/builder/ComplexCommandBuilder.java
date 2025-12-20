package edu.kis.powp.jobs2d.drivers.builder;

import java.util.ArrayList;
import java.util.List;

import edu.kis.powp.jobs2d.drivers.command.ComplexCommand;
import edu.kis.powp.jobs2d.drivers.command.DriverCommand;

public class ComplexCommandBuilder {
    private List<DriverCommand> commands = new ArrayList<DriverCommand>();

    public ComplexCommandBuilder addCommand(DriverCommand command) {
        this.commands.add(command);
        return this;
    }

    public ComplexCommand build() {
        return new ComplexCommand(commands);
    }
}
