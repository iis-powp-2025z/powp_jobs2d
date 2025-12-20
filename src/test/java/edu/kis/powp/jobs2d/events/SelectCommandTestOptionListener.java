package edu.kis.powp.jobs2d.events;

import edu.kis.powp.jobs2d.Job2dDriver;
import edu.kis.powp.jobs2d.drivers.DriverManager;
import edu.kis.powp.jobs2d.drivers.command.ComplexCommand;
import edu.kis.powp.jobs2d.drivers.command.FigureFactory;
import edu.kis.powp.jobs2d.magicpresets.FiguresJoe;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SelectCommandTestOptionListener implements ActionListener {
    private final DriverManager driverManager;

    public SelectCommandTestOptionListener(DriverManager driverManager) {
        this.driverManager = driverManager;
    }

    @Override
    public void actionPerformed(ActionEvent e){
        Job2dDriver driver = driverManager.getCurrentDriver();

        String command = e.getActionCommand();

        switch (e.getActionCommand()) {
            case "Rectangle":
                ComplexCommand rectangle = FigureFactory.createRectangle(50, 50, 50, 100);
                rectangle.execute(driver);
                break;
            case "Circle":
                ComplexCommand circle = FigureFactory.createCircle(30, 20, 30, 500);
                circle.execute(driver);
                break;
        }

    }
}
