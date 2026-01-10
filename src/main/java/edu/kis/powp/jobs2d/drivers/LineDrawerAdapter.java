package edu.kis.powp.jobs2d.drivers;

import edu.kis.legacy.drawer.panel.DrawPanelController;
import edu.kis.legacy.drawer.shape.ILine;
import edu.kis.powp.jobs2d.Job2dDriver;

public class LineDrawerAdapter implements Job2dDriver {
    private int startX = 0;
    private int startY = 0;
    private DrawPanelController drawerController;
    private ILine lineType; 

    public LineDrawerAdapter(DrawPanelController drawerController, ILine lineType) {
        this.drawerController = drawerController;
        this.lineType = lineType;
    }

    @Override
    public void setPosition(int x, int y) {
        this.startX = x;
        this.startY = y;
    }

    @Override
    public void operateTo(int x, int y) {
     
        lineType.setStartCoordinates(this.startX, this.startY);
        lineType.setEndCoordinates(x, y);

        
        drawerController.drawLine(lineType);

       
        setPosition(x, y);
    }

    @Override
    public String toString() {
        return "Specjalny Rysownik Linii";
    }
}