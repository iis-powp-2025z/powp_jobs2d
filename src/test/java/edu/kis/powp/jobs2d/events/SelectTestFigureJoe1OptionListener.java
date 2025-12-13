package edu.kis.powp.jobs2d.events;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import edu.kis.powp.jobs2d.drivers.DriverManager;
import edu.kis.powp.jobs2d.magicpresets.FiguresJoe;

public class SelectTestFigureJoe1OptionListener implements ActionListener {
	private DriverManager driverManager;

	public SelectTestFigureJoe1OptionListener(DriverManager driverManager) {
		this.driverManager = driverManager;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
        FiguresJoe.figureScript1(driverManager.getCurrentDriver());
	}
}
