package edu.kis.powp.command;

import edu.kis.powp.jobs2d.Job2dDriver;

import java.util.ArrayList;
import java.util.List;

public class InstructionsGenerator implements Job2dDriver {
    private final List<DriverCommand> commands = new ArrayList<>();

    @Override
    public void setPosition(int x, int y) {
        commands.add(new SetPositionCommand(x, y));
    }

    @Override
    public void operateTo(int x, int y) {
        commands.add(new OperateToCommand(x, y));
    }

    public List<DriverCommand> getCommands() {
        return commands;
    }
}
