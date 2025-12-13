package edu.kis.powp.jobs2d.events;

import java.awt.event.ActionListener;
import java.util.List;
import java.awt.event.ActionEvent;

import edu.kis.powp.jobs2d.drivers.DriverManager;
import edu.kis.powp.jobs2d.drivers.command.DriverCommand;
import edu.kis.powp.jobs2d.drivers.command.OperateToCommand;
import edu.kis.powp.jobs2d.drivers.command.SetPositionCommand;

public class SelectTestCommandFigureOptionListener implements ActionListener {
	private DriverManager driverManager;

	public SelectTestCommandFigureOptionListener(DriverManager driverManager) {
		this.driverManager = driverManager;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		List<DriverCommand> commands = List.of(
            new SetPositionCommand(50, 50),
            new OperateToCommand( 0, 0),
            new OperateToCommand(0, 50),
            new OperateToCommand(50, 50)
        );

        for (DriverCommand command : commands) {
            command.execute(driverManager.getCurrentDriver());
        }
	}
}
