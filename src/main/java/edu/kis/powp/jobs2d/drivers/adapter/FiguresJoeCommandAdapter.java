package edu.kis.powp.jobs2d.drivers.adapter;

import edu.kis.powp.jobs2d.Job2dDriver;
import edu.kis.powp.jobs2d.command.ComplexCommand;
import edu.kis.powp.jobs2d.command.DriverCommand;
import edu.kis.powp.jobs2d.command.OperateToCommand;
import edu.kis.powp.jobs2d.command.SetPositionCommand;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * Adapter capturing calls issued by FiguresJoe scripts and exposing them as complex commands.
 */
public final class FiguresJoeCommandAdapter implements Job2dDriver {
    private final List<DriverCommand> recordedCommands = new ArrayList<>();

    private FiguresJoeCommandAdapter() {
    }

    public static ComplexCommand capture(Consumer<Job2dDriver> scriptInvoker) {
        FiguresJoeCommandAdapter adapter = new FiguresJoeCommandAdapter();
        scriptInvoker.accept(adapter);
        return new ComplexCommand(adapter.snapshot());
    }

    private List<DriverCommand> snapshot() {
        return new ArrayList<>(recordedCommands);
    }

    @Override
    public void setPosition(int x, int y) {
        recordedCommands.add(new SetPositionCommand(x, y));
    }

    @Override
    public void operateTo(int x, int y) {
        recordedCommands.add(new OperateToCommand(x, y));
    }
}
