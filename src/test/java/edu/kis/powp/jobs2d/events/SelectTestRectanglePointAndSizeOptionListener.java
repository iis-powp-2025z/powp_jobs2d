package edu.kis.powp.jobs2d.events;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import edu.kis.powp.jobs2d.drivers.DriverManager;
import edu.kis.powp.jobs2d.drivers.command.DriverCommand;
import edu.kis.powp.jobs2d.drivers.factory.RectangleCommandFactory;

public class SelectTestRectanglePointAndSizeOptionListener implements ActionListener {
    private DriverManager driverManager;

    public SelectTestRectanglePointAndSizeOptionListener(DriverManager driverManager) {
        this.driverManager = driverManager;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        DriverCommand command = RectangleCommandFactory.makeFromPointAndSize(-125, -125, 25, 100);

        command.execute(driverManager.getCurrentDriver());
    }
}
