package edu.kis.powp.jobs2d.events;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;
import java.util.List;

import edu.kis.powp.jobs2d.Job2dDriver;
import edu.kis.powp.jobs2d.command.ComplexCommand;
import edu.kis.powp.jobs2d.command.DriverCommand;
import edu.kis.powp.jobs2d.command.OperateToCommand;
import edu.kis.powp.jobs2d.command.SetPositionCommand;
import edu.kis.powp.jobs2d.command.factory.FiguresJoeCommandFactory;
import edu.kis.powp.jobs2d.drivers.DriverManager;
import edu.kis.powp.jobs2d.magicpresets.FiguresJoe;
import edu.kis.powp.jobs2d.drivers.adapter.FiguresJaneToJob2DriverAdapter;
import edu.kis.powp.jobs2d.command.factory.RectangleCommandFactory;
import edu.kis.powp.jobs2d.command.factory.CircleCommandFactory;

public class SelectTestFigureOptionListener implements ActionListener {

	private DriverManager driverManager;

	public SelectTestFigureOptionListener(DriverManager driverManager) {
		this.driverManager = driverManager;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		String command = e.getActionCommand();
		Job2dDriver driver = driverManager.getCurrentDriver();
		if ("Figure Joe 1".equals(command)) {
			FiguresJoe.figureScript1(driver);
		} else if ("Figure Joe 2".equals(command)) {
			FiguresJoe.figureScript2(driver);
		} else if ("Figure Jane".equals(command)) {
			FiguresJaneToJob2DriverAdapter.draw();
		} else if ("Figure Command".equals(command)) {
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
		} else if ("Figure Complex".equals(command)) {
			List<DriverCommand> starCommands = Arrays.asList(
					new SetPositionCommand(0,0),
					new OperateToCommand(0, 50),
					new OperateToCommand(50, 50),
					new OperateToCommand(50, 0),
					new OperateToCommand(0, 0));
			DriverCommand complexCommand = new ComplexCommand(starCommands);
			complexCommand.execute(driver);
		} else if ("Figure Rectangle".equals(command)) {
			RectangleCommandFactory.rectangle(-25, -15, 50, 30).execute(driver);
		} else if ("Figure Circle".equals(command)) {
			CircleCommandFactory.circle(0, 0, 60).execute(driver);
		} else if ("Figure FactoryJoe".equals(command)) {
			ComplexCommand complexCommand = new ComplexCommand(Arrays.asList(FiguresJoeCommandFactory.figureScript1(), FiguresJoeCommandFactory.figureScript2()));
			complexCommand.execute(driver);

		}
	}
}
