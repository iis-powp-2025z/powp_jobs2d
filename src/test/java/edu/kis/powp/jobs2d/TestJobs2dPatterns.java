package edu.kis.powp.jobs2d;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.util.logging.Level;
import java.util.logging.Logger;

import edu.kis.legacy.drawer.panel.DefaultDrawerFrame;
import edu.kis.legacy.drawer.panel.DrawPanelController;
import edu.kis.legacy.drawer.shape.LineFactory;
import edu.kis.powp.appbase.Application;
import edu.kis.powp.jobs2d.drivers.adapter.DrawerController;
import edu.kis.powp.jobs2d.events.SelectChangeVisibleOptionListener;
import edu.kis.powp.jobs2d.events.SelectTestFigureOptionListener;
import edu.kis.powp.jobs2d.features.DrawerFeature;
import edu.kis.powp.jobs2d.features.DriverFeature;
import edu.kis.powp.jobs2d.magicpresets.FiguresJoe;

public class TestJobs2dPatterns {

	private static final Logger logger =
			Logger.getLogger(Logger.GLOBAL_LOGGER_NAME);

	private static void setupPresetTests(Application application) {

		// Figure Joe 1 (WYMAGANE)
		application.addTest(
				"Figure Joe 1",
				new SelectTestFigureOptionListener(
						DriverFeature.getDriverManager()
				)
		);

		application.addTest(
				"Figure Joe 2",
				(ActionEvent e) -> FiguresJoe.figureScript2(
						DriverFeature.getDriverManager().getCurrentDriver()
				)
		);
	}

	/**
	 * === DRIVERY (JAK rysować) ===
	 */
	private static void setupDrivers(Application application) {

		Job2dDriver loggerDriver = new LoggerDriver();
		DriverFeature.addDriver("Logger Driver", loggerDriver);
		DriverFeature.getDriverManager().setCurrentDriver(loggerDriver);

		Job2dDriver specialLineDriver =
				new DrawerController(
						DrawerFeature.getDrawerController(),
						() -> LineFactory.getSpecialLine()
				);
		DriverFeature.addDriver("Special Line Simulator", specialLineDriver);

		DriverFeature.updateDriverInfo();
	}

	/**
	 * === WIDOCZNOŚĆ DRAWERA (JEDNO OKNO) ===
	 */
	private static void setupDefaultDrawerVisibilityManagement(Application application) {

		DefaultDrawerFrame drawerWindow =
				DefaultDrawerFrame.getDefaultDrawerFrame();

		application.addComponentMenuElementWithCheckBox(
				DrawPanelController.class,
				"Default Drawer Visibility",
				new SelectChangeVisibleOptionListener(drawerWindow),
				true
		);
	}

	/**
	 * === LOGGER ===
	 */
	private static void setupLogger(Application application) {

		application.addComponentMenu(Logger.class, "Logger", 0);

		application.addComponentMenuElement(
				Logger.class,
				"Clear log",
				(ActionEvent e) -> application.flushLoggerOutput()
		);

		application.addComponentMenuElement(
				Logger.class,
				"Fine level",
				(ActionEvent e) -> logger.setLevel(Level.FINE)
		);

		application.addComponentMenuElement(
				Logger.class,
				"Info level",
				(ActionEvent e) -> logger.setLevel(Level.INFO)
		);

		application.addComponentMenuElement(
				Logger.class,
				"Warning level",
				(ActionEvent e) -> logger.setLevel(Level.WARNING)
		);

		application.addComponentMenuElement(
				Logger.class,
				"Severe level",
				(ActionEvent e) -> logger.setLevel(Level.SEVERE)
		);

		application.addComponentMenuElement(
				Logger.class,
				"OFF logging",
				(ActionEvent e) -> logger.setLevel(Level.OFF)
		);
	}

	/**
	 * === START APLIKACJI ===
	 */
	public static void main(String[] args) {

		EventQueue.invokeLater(() -> {

			Application app = new Application("2d jobs Visio");

			DrawerFeature.setupDrawerPlugin(app);
			setupDefaultDrawerVisibilityManagement(app);

			DriverFeature.setupDriverPlugin(app);
			setupDrivers(app);
			setupPresetTests(app);
			setupLogger(app);

			app.setVisibility(true);
		});
	}
}
