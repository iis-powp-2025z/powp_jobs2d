package edu.kis.powp.jobs2d.events;

import java.awt.event.ActionListener;
import java.util.List;
import java.awt.event.ActionEvent;

import edu.kis.powp.jobs2d.drivers.DriverManager;
import edu.kis.powp.jobs2d.drivers.command.ComplexCommand;
import edu.kis.powp.jobs2d.drivers.command.OperateToCommand;
import edu.kis.powp.jobs2d.drivers.command.SetPositionCommand;

public class SelectTestComplexCommandFigureOptionListener implements ActionListener {
    private DriverManager driverManager;

    public SelectTestComplexCommandFigureOptionListener(DriverManager driverManager) {
        this.driverManager = driverManager;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ComplexCommand command = new ComplexCommand(List.of(
                new SetPositionCommand(50, 50),
                new OperateToCommand(0, 0),
                new OperateToCommand(0, 50),
                new OperateToCommand(50, 50)));

        command.execute(driverManager.getCurrentDriver());
    }
}
