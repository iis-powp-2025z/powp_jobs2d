package edu.kis.powp.jobs2d.command;

import edu.kis.powp.jobs2d.Job2dDriver;
import java.util.ArrayList;
import java.util.List;


public class CompoundCommandCollector implements Job2dDriver {
    private List<DriverCommand> commands = new ArrayList<>();

    @Override
    public void setPosition(int x, int y) {
        commands.add(new SetPositionCommand(x, y));
    }

    @Override
    public void operateTo(int x, int y) {
        commands.add(new OperateToCommand(x, y));
    }

    public ComplexCommand getComplexCommand() {
        ComplexCommand complex = new ComplexCommand();
        for (DriverCommand cmd : commands) {
            complex.addCommand(cmd);
        }
        return complex;
    }
}