package edu.kis.powp.jobs2d.drivers.adapter;

import edu.kis.legacy.drawer.panel.DrawPanelController;
import edu.kis.legacy.drawer.shape.ILine;
import edu.kis.legacy.drawer.shape.LineFactory;
import edu.kis.powp.jobs2d.Job2dDriver;
/**
 * driver adapter to drawer with several bugs.
 */
public class DriverForDrawer extends DrawPanelController implements Job2dDriver {
	private int startX = 0, startY = 0;
	private DrawPanelController panel;

	public DriverForDrawer(DrawPanelController drawPanelController) {
		super();
		panel = drawPanelController;
	}
	@Override
	public void setPosition(int x, int y) {
		this.startX = x;
		this.startY = y;
	}

	@Override
	public void operateTo(int x, int y) {
		ILine line = LineFactory.getBasicLine();
		line.setStartCoordinates(this.startX, this.startY);
		line.setEndCoordinates(x, y);

		panel.drawLine(line);
		setPosition(x, y);
	}

	@Override
	public String toString() {
		return "@Q!$!@$!#@$(*#@&Q(%^*#@";
	}
}
