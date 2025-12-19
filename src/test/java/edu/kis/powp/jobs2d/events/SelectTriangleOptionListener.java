package edu.kis.powp.jobs2d.events;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import edu.kis.powp.jobs2d.commands.FigureFactory;
import edu.kis.powp.jobs2d.drivers.DriverManager;

public class SelectTriangleOptionListener implements ActionListener {

	private DriverManager driverManager;

	public SelectTriangleOptionListener(DriverManager driverManager) {
		this.driverManager = driverManager;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// AbstractDriverAdapter driver = new AbstractDriverAdapter(driverManager.getCurrentDriver());
		FigureFactory.drawTriangleCommand(-50, -150, 50, -150, 0, 150).execute(driverManager.getCurrentDriver());
	}
}
