package edu.kis.powp.jobs2d.events;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import edu.kis.powp.jobs2d.drivers.DriverManager;
import edu.kis.powp.jobs2d.drivers.command.DriverCommand;
import edu.kis.powp.jobs2d.drivers.factory.CircleCommandFactory;

public class SelectTestCircleOptionListener implements ActionListener {
    private DriverManager driverManager;

    public SelectTestCircleOptionListener(DriverManager driverManager) {
        this.driverManager = driverManager;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        DriverCommand command = CircleCommandFactory.makeFromCenterRadius(50, 50, 50, 8);

        command.execute(driverManager.getCurrentDriver());
    }
}
