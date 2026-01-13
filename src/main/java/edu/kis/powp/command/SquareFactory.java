package edu.kis.powp.command;

import java.util.ArrayList;
import java.util.List;

public class SquareFactory implements CommandFactory {

    @Override
    public DriverCommand createCommand() {
        List<DriverCommand> commands = new ArrayList<>();
        commands.add(new SetPositionCommand(0, 0));
        commands.add(new OperateToCommand(100, 0));
        commands.add(new OperateToCommand(100, 100));
        commands.add(new OperateToCommand(0, 100));
        commands.add(new OperateToCommand(0, 0));

        return new ComplexCommand(commands);
    }
}