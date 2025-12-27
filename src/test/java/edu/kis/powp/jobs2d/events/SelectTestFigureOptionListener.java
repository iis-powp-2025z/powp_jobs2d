package edu.kis.powp.jobs2d.events;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;
import java.util.List;

import edu.kis.powp.jobs2d.Job2dDriver;
import edu.kis.powp.jobs2d.command.DriverCommand;
import edu.kis.powp.jobs2d.command.OperateToCommand;
import edu.kis.powp.jobs2d.command.SetPositionCommand;
import edu.kis.powp.jobs2d.drivers.DriverManager;
import edu.kis.powp.jobs2d.magicpresets.FiguresJoe;
import edu.kis.powp.jobs2d.drivers.adapter.FiguresJaneToJob2DriverAdapter;

public class SelectTestFigureOptionListener implements ActionListener {

	private DriverManager driverManager;

	public SelectTestFigureOptionListener(DriverManager driverManager) {
		this.driverManager = driverManager;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		String command = e.getActionCommand();
		if ("Figure Joe 1".equals(command)) {
			FiguresJoe.figureScript1(driverManager.getCurrentDriver());
		} else if ("Figure Joe 2".equals(command)) {
			FiguresJoe.figureScript2(driverManager.getCurrentDriver());
		} else if ("Figure Jane".equals(command)) {
			FiguresJaneToJob2DriverAdapter.draw();
		} else if ("Figure Command".equals(command)) {
			Job2dDriver driver = driverManager.getCurrentDriver();
			// Star drawn via explicit command objects to keep commands driver-agnostic.
			List<DriverCommand> starCommands = Arrays.asList(
					new SetPositionCommand(0, 50),
					new OperateToCommand(14, 14),
					new OperateToCommand(47, 15),
					new OperateToCommand(23, -7),
					new OperateToCommand(29, -40),
					new OperateToCommand(0, -20),
					new OperateToCommand(-29, -40),
					new OperateToCommand(-23, -7),
					new OperateToCommand(-47, 15),
					new OperateToCommand(-14, 14),
					new OperateToCommand(0, 50));

			for (DriverCommand driverCommand : starCommands) {
				driverCommand.execute(driver);
			}
		}
	}
}
