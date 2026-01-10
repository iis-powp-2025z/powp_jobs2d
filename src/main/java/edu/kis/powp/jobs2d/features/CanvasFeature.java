package edu.kis.powp.jobs2d.features;

import java.awt.Color;

import edu.kis.powp.appbase.Application;
import edu.kis.powp.jobs2d.Job2dDriver;
import edu.kis.powp.jobs2d.canvas.CanvasFormat;
import edu.kis.powp.jobs2d.canvas.CanvasManager;
import edu.kis.powp.jobs2d.drivers.adapter.Line;
import edu.kis.powp.jobs2d.drivers.adapter.LineDrawerAdapter;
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
	 * Draw current canvas border on the panel using dashed red line.
	 * Clears the panel before drawing.
	 */
	public static void drawCanvasBorder() {
		CanvasFormat canvasFormat = canvasManager.getCurrentCanvas();
		DrawerFeature.getDrawerController().clearPanel();
		Job2dDriver driver = new LineDrawerAdapter(DrawerFeature.getDrawerController(), new Line(Color.RED, 0.5f, true));
		driver.setPosition(-canvasFormat.getWidth() / 2, -canvasFormat.getLength() / 2);
		driver.operateTo(canvasFormat.getWidth() / 2, -canvasFormat.getLength() / 2);
		driver.operateTo(canvasFormat.getWidth() / 2, canvasFormat.getLength() / 2);
		driver.operateTo(-canvasFormat.getWidth() / 2, canvasFormat.getLength() / 2);
		driver.operateTo(-canvasFormat.getWidth() / 2, -canvasFormat.getLength() / 2);
	}

}
