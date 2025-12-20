package edu.kis.powp.jobs2d;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.util.logging.Level;
import java.util.logging.Logger;

import edu.kis.legacy.drawer.panel.DefaultDrawerFrame;
import edu.kis.legacy.drawer.panel.DrawPanelController;
import edu.kis.powp.appbase.Application;
import edu.kis.powp.jobs2d.drivers.adapter.LineDrawerAdapter;
import edu.kis.powp.jobs2d.events.SelectChangeVisibleOptionListener;
import edu.kis.powp.jobs2d.events.SelectTestFigureOptionListener;
import edu.kis.powp.jobs2d.features.DrawerFeature;
import edu.kis.powp.jobs2d.features.DriverFeature;

import edu.kis.powp.jobs2d.magicpresets.FiguresJoe;
import edu.kis.powp.jobs2d.drivers.adapter.SpecialLineDrawerAdapter;
import edu.kis.powp.jobs2d.drivers.adapter.CustomLineDrawerAdapter;

import edu.kis.powp.jobs2d.command.DriverCommand;
import edu.kis.powp.jobs2d.command.OperateToCommand;
import edu.kis.powp.jobs2d.command.SetPositionCommand;
import edu.kis.powp.jobs2d.command.ComplexCommandFactory;

public class TestJobs2dPatterns {
	private final static Logger logger = Logger.getLogger(Logger.GLOBAL_LOGGER_NAME);

	/**
	 * Setup test concerning preset figures in context.
	 * 
	 * @param application Application context.
	 */
	private static void setupPresetTests(Application application) {
		SelectTestFigureOptionListener selectTestFigureOptionListener1 = new SelectTestFigureOptionListener(
				DriverFeature.getDriverManager(), FiguresJoe::figureScript1);

		SelectTestFigureOptionListener selectTestFigureOptionListener2 = new SelectTestFigureOptionListener(
				DriverFeature.getDriverManager(), FiguresJoe::figureScript2);

		application.addTest("Figure Joe 1", selectTestFigureOptionListener1);
		application.addTest("Figure Joe 2", selectTestFigureOptionListener2);

		application.addTest("Rectangle", new SelectTestFigureOptionListener(
				DriverFeature.getDriverManager(),
				driver -> ComplexCommandFactory.getRectangleCommand(driver, 120, 80).execute()
		));

		application.addTest("Triangle", new SelectTestFigureOptionListener(
				DriverFeature.getDriverManager(),
				driver -> ComplexCommandFactory.getTriangleCommand(driver, 120, 100).execute()
		));
	}

	/**
	 * Setup driver manager, and set default driver for application.
	 * 
	 * @param application Application context.
	 */
	private static void setupDrivers(Application application) {
		Job2dDriver loggerDriver = new LoggerDriver();
		DriverFeature.addDriver("Logger Driver", loggerDriver);
		DriverFeature.getDriverManager().setCurrentDriver(loggerDriver);

		Job2dDriver testDriver = new LineDrawerAdapter(DrawerFeature.getDrawerController());
		DriverFeature.addDriver("Buggy Simulator", testDriver);

		Job2dDriver specialDriver = new SpecialLineDrawerAdapter(DrawerFeature.getDrawerController());
		DriverFeature.addDriver("Special Simulator", specialDriver);

		CustomLineDrawerAdapter customDriver = new CustomLineDrawerAdapter();
		DriverFeature.addDriver("Custom Line Simulator", customDriver);
		setupLineParameters(application, customDriver);

		DriverFeature.updateDriverInfo();
	}
	private static void setupLineParameters(Application application, CustomLineDrawerAdapter driver) {
		application.addComponentMenu(CustomLineDrawerAdapter.class, "Custom Line", 0);

		application.addComponentMenuElement(CustomLineDrawerAdapter.class, "Color: Blue", (e) -> driver.setLineColor(java.awt.Color.BLUE));
		application.addComponentMenuElement(CustomLineDrawerAdapter.class, "Color: Red", (e) -> driver.setLineColor(java.awt.Color.RED));
		application.addComponentMenuElement(CustomLineDrawerAdapter.class, "Color: Black", (e) -> driver.setLineColor(java.awt.Color.BLACK));

		application.addComponentMenuElement(CustomLineDrawerAdapter.class, "Thickness: 1.0", (e) -> driver.setLineThickness(1.0f));
		application.addComponentMenuElement(CustomLineDrawerAdapter.class, "Thickness: 5.0", (e) -> driver.setLineThickness(5.0f));

		application.addComponentMenuElement(CustomLineDrawerAdapter.class, "Dotted: True", (e) -> driver.setDotted(true));
		application.addComponentMenuElement(CustomLineDrawerAdapter.class, "Dotted: False", (e) -> driver.setDotted(false));
	}

	/**
	 * Auxiliary routines to enable using Buggy Simulator.
	 * 
	 * @param application Application context.
	 */
	private static void setupDefaultDrawerVisibilityManagement(Application application) {
		DefaultDrawerFrame defaultDrawerWindow = DefaultDrawerFrame.getDefaultDrawerFrame();
		application.addComponentMenuElementWithCheckBox(DrawPanelController.class, "Default Drawer Visibility",
				new SelectChangeVisibleOptionListener(defaultDrawerWindow), true);
		defaultDrawerWindow.setVisible(false);
	}

	/**
	 * Setup menu for adjusting logging settings.
	 * 
	 * @param application Application context.
	 */
	private static void setupLogger(Application application) {
		application.addComponentMenu(Logger.class, "Logger", 0);
		application.addComponentMenuElement(Logger.class, "Clear log",
				(ActionEvent e) -> application.flushLoggerOutput());
		application.addComponentMenuElement(Logger.class, "Fine level", (ActionEvent e) -> logger.setLevel(Level.FINE));
		application.addComponentMenuElement(Logger.class, "Info level", (ActionEvent e) -> logger.setLevel(Level.INFO));
		application.addComponentMenuElement(Logger.class, "Warning level",
				(ActionEvent e) -> logger.setLevel(Level.WARNING));
		application.addComponentMenuElement(Logger.class, "Severe level",
				(ActionEvent e) -> logger.setLevel(Level.SEVERE));
		application.addComponentMenuElement(Logger.class, "OFF logging", (ActionEvent e) -> logger.setLevel(Level.OFF));
	}

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				Application app = new Application("2d jobs Visio");
				DrawerFeature.setupDrawerPlugin(app);
				setupDefaultDrawerVisibilityManagement(app);

				DriverFeature.setupDriverPlugin(app);
				setupDrivers(app);
				setupPresetTests(app);
				setupLogger(app);

				app.setVisibility(true);
			}
		});
	}
	private static void runCommandTest(Job2dDriver driver) {
		DriverCommand step1 = new SetPositionCommand(driver, -120, -120);
		DriverCommand step2 = new OperateToCommand(driver, 120, -120);
		DriverCommand step3 = new OperateToCommand(driver, 120, 120);
		DriverCommand step4 = new OperateToCommand(driver, -120, 120);
		DriverCommand step5 = new OperateToCommand(driver, -120, -120);

		step1.execute();
		step2.execute();
		step3.execute();
		step4.execute();
		step5.execute();
	}

}
