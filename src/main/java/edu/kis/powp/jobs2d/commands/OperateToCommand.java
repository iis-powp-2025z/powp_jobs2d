package edu.kis.powp.jobs2d.commands;
import edu.kis.legacy.drawer.shape.ILine;
import edu.kis.legacy.drawer.shape.LineFactory;

public class OperateToCommand {
    private int x;
    private int y;
    
    public OperateToCommand(int x, int y) {
        this.x = x;
        this.y = y;
    }
}
// public void operateTo(int x, int y) {
// 		ILine line = LineFactory.getBasicLine();
// 		line.setStartCoordinates(this.startX, this.startY);
// 		line.setEndCoordinates(x, y);
// 		drawLine(line);
// 		this.setPosition(x, y);
// 	}