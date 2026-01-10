package edu.kis.powp.jobs2d.events;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import edu.kis.powp.jobs2d.features.CanvasFeature;
import edu.kis.powp.jobs2d.canvas.CanvasFormat;
import edu.kis.powp.jobs2d.canvas.CanvasManager;

public class SelectCanvasMenuOptionListener implements ActionListener {
	private CanvasManager canvasManager;
	private CanvasFormat canvasFormat;

	public SelectCanvasMenuOptionListener(CanvasFormat canvasFormat, CanvasManager canvasManager) {
		this.canvasManager = canvasManager;
		this.canvasFormat = canvasFormat;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		canvasManager.setCurrentCanvas(canvasFormat);
		CanvasFeature.updateCanvasInfo();
		CanvasFeature.drawCanvasBorder();
	}
}
