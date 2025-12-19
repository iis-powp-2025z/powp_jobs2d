package edu.kis.powp.jobs2d.events;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import edu.kis.powp.jobs2d.commands.FigureFactory;
import edu.kis.powp.jobs2d.drivers.DriverManager;

public class SelectSquareOptionListener implements ActionListener {

	private DriverManager driverManager;

	public SelectSquareOptionListener(DriverManager driverManager) {
		this.driverManager = driverManager;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// AbstractDriverAdapter driver = new AbstractDriverAdapter(driverManager.getCurrentDriver());
		FigureFactory.drawSquareCommand(-50, -150, 100).execute(driverManager.getCurrentDriver());
	}
}
