package edu.kis.powp.jobs2d.canvas;


/**
 * Canvas manager provides means to setup the canvas. It also enables other
 * components and features of the application to react on canvas changes.
 */
public class CanvasManager {

	private CanvasFormat currentCanvas = CanvasFormatFactory.createA4();

	/**
	 * @param canvas Set the canvas as current
	 */
	public synchronized void setCurrentCanvas(CanvasFormat canvas) {
		currentCanvas = canvas;
	}

	/**
	 * @return Current canvas.
	 */
	public synchronized CanvasFormat getCurrentCanvas() {
		return currentCanvas;
	}
}
