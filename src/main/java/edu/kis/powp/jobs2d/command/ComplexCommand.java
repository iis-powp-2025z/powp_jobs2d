package edu.kis.powp.jobs2d.command;

import edu.kis.powp.jobs2d.Job2dDriver;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComplexCommand implements DriverCommand {
	private final List<DriverCommand> commands;

	public ComplexCommand(List<? extends DriverCommand> commands) {
		this.commands = Collections.unmodifiableList(new ArrayList<>(commands));
	}

	public ComplexCommand add(DriverCommand command) {
		List<DriverCommand> updated = new ArrayList<>(commands);
		updated.add(command);
		return new ComplexCommand(updated);
	}

	@Override
	public void execute(Job2dDriver driver) {
		for (DriverCommand command : commands) {
			command.execute(driver);
		}
	}

	public List<DriverCommand> getCommands() {
		return commands;
	}
}