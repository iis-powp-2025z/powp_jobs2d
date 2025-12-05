package edu.kis.powp.jobs2d.drivers.adapter;

import java.awt.Color;
import edu.kis.legacy.drawer.panel.DrawPanelController;
import edu.kis.legacy.drawer.shape.ILine;
import edu.kis.powp.jobs2d.Job2dDriver;
import edu.kis.powp.jobs2d.features.DrawerFeature;

/**
 * Sterownik (Adapter) wykorzystujący linię edytowalną (EditableLine).
 * Umożliwia zmianę parametrów linii (kolor, grubość) w trakcie działania aplikacji.
 */
public class CustomLineDrawerAdapter implements Job2dDriver {
    private int startX = 0, startY = 0;
    private EditableLine line;

    public CustomLineDrawerAdapter() {
        this.line = new EditableLine();
    }

    public void setLineColor(Color color) {
        this.line.setCurrentColor(color);
    }

    /**
     * Metoda umożliwiająca zmianę grubości linii.
     */
    public void setLineThickness(float thickness) {
        this.line.setCurrentThickness(thickness);
    }

    /**
     * Metoda umożliwiająca włączenie/wyłączenie przerywanej linii.
     */
    public void setDotted(boolean dotted) {
        this.line.setDotted(dotted);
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

        setPosition(x, y);

        DrawPanelController controller = DrawerFeature.getDrawerController();
        controller.drawLine(line);
    }

    @Override
    public String toString() {
        return "Custom Line Simulator";
    }
}