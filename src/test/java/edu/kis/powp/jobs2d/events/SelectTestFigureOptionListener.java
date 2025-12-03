package edu.kis.powp.jobs2d.events;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.function.Consumer;
import edu.kis.powp.jobs2d.drivers.DriverManager;
import edu.kis.powp.jobs2d.Job2dDriver;


public class SelectTestFigureOptionListener implements ActionListener {

	private DriverManager driverManager;
	private Consumer<Job2dDriver> figureConsumer;

	public SelectTestFigureOptionListener(DriverManager driverManager, Consumer<Job2dDriver> figureConsumer) {
		this.driverManager = driverManager;
		this.figureConsumer = figureConsumer;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		figureConsumer.accept(driverManager.getCurrentDriver());
	}
}
