package edu.kis.powp.jobs2d.events;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import edu.kis.powp.jobs2d.drivers.DriverManager;
import edu.kis.powp.jobs2d.drivers.builder.ComplexCommandBuilder;
import edu.kis.powp.jobs2d.drivers.command.ComplexCommand;
import edu.kis.powp.jobs2d.drivers.factory.JoeCommandFactory;
import edu.kis.powp.jobs2d.drivers.factory.RectangleCommandFactory;

public class SelectTestComplexJoeFigureOptionListener implements ActionListener {
    private DriverManager driverManager;

    public SelectTestComplexJoeFigureOptionListener(DriverManager driverManager) {
        this.driverManager = driverManager;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ComplexCommand command = new ComplexCommandBuilder()
                .addCommand(JoeCommandFactory.makeFigure1())
                .addCommand(RectangleCommandFactory.makeFromPointAndSize(0, 0, 50, 50))
                .addCommand(JoeCommandFactory.makeFigure2())
                .build();

        command.execute(driverManager.getCurrentDriver());
    }
}
