package edu.kis.powp.jobs2d.drivers.command;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import edu.kis.powp.jobs2d.Job2dDriver;

public class CompositeCommand implements DriverCommand {
    private final List<DriverCommand> commands;

    public CompositeCommand(List<DriverCommand> commands) {
        this.commands = new ArrayList<>(commands);
    }

    public List<DriverCommand> getCommands() {
        return Collections.unmodifiableList(commands);
    }

    @Override
    public void execute(Job2dDriver driver) {
        for (DriverCommand cmd : commands) {
            cmd.execute(driver);
        }
    }
}
