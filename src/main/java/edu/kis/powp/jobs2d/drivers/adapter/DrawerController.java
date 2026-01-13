package edu.kis.powp.jobs2d.drivers.adapter;

import java.util.function.Supplier;

import edu.kis.legacy.drawer.panel.DrawPanelController;
import edu.kis.legacy.drawer.shape.ILine;
import edu.kis.powp.jobs2d.Job2dDriver;

public class DrawerController implements Job2dDriver {

    private int startX = 0;
    private int startY = 0;

    private final DrawPanelController panel;
    private final ILine line;

    public DrawerController(DrawPanelController panel, ILine line) {
        this.panel = panel;
        this.line = line;
    }

    @Override
    public void setPosition(int x, int y) {
        this.startX = x;
        this.startY = y;
    }

    @Override
    public void operateTo(int x, int y) {
        line.setStartCoordinates(this.startX, this.startY);
        line.setEndCoordinates(x, y);

        panel.drawLine(line);
        setPosition(x, y);
    }

    @Override
    public String toString() {
        return "Line Drawer (configurable)";
    }
}
