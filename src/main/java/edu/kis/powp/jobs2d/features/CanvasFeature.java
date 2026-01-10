package edu.kis.powp.jobs2d.features;

import edu.kis.legacy.drawer.shape.ILine;
import edu.kis.legacy.drawer.shape.LineFactory;
import edu.kis.powp.appbase.Application;
import edu.kis.powp.jobs2d.canvas.CanvasFormat;
import edu.kis.powp.jobs2d.canvas.CanvasManager;
import edu.kis.powp.jobs2d.events.SelectCanvasMenuOptionListener;

public class CanvasFeature {

	private static CanvasManager canvasManager = new CanvasManager();
	private static Application app;

	public static CanvasManager getCanvasManager() {
		return canvasManager;
	}

	/**
	 * Setup canvas feature Plugin and add to application.
	 * 
	 * @param application Application context.
	 */
	public static void setupCanvasPlugin(Application application) {
		app = application;
		app.addComponentMenu(CanvasFeature.class, "Canvas");
	}

	/**
	 * Add canvas to context, create button in canvas menu.
	 * 
	 * @param canvas CanvasFormat object.
	 */
	public static void addCanvas(CanvasFormat canvas) {
		SelectCanvasMenuOptionListener listener = new SelectCanvasMenuOptionListener(canvas, canvasManager);
		app.addComponentMenuElement(CanvasFeature.class, canvas.getName(), listener);
	}

	/**
	 * Update canvas info.
	 */
	public static void updateCanvasInfo() {
		app.updateInfo(canvasManager.getCurrentCanvas().toString());
	}

	/**
	 * Draw current canvas border on the panel using dashed line.
	 * Clears the panel before drawing.
	 */
	public static void drawCanvasBorder() {
		CanvasFormat canvasFormat = canvasManager.getCurrentCanvas();
		DrawerFeature.getDrawerController().clearPanel();
		
		int w = canvasFormat.getWidth() / 2;
		int h = canvasFormat.getLength() / 2;
		
		drawBorderLine(-w, -h, w, -h);  // bottom
		drawBorderLine(w, -h, w, h);    // right
		drawBorderLine(w, h, -w, h);    // top
		drawBorderLine(-w, h, -w, -h);  // left
	}
	
	private static void drawBorderLine(int x1, int y1, int x2, int y2) {
		ILine line = LineFactory.getDottedLine();
		line.setStartCoordinates(x1, y1);
		line.setEndCoordinates(x2, y2);
		DrawerFeature.getDrawerController().drawLine(line);
	}

}
