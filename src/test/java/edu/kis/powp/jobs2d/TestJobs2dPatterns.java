package edu.kis.powp.jobs2d;

import java.awt.EventQueue;
import java.awt.Desktop.Action;
import java.awt.event.ActionEvent;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

import edu.kis.legacy.drawer.panel.DefaultDrawerFrame;
import edu.kis.legacy.drawer.panel.DrawPanelController;
import edu.kis.legacy.drawer.shape.LineFactory;
import edu.kis.powp.appbase.Application;
import edu.kis.powp.jobs2d.drivers.SelectLineOptionListener;
import edu.kis.powp.command.ComplexComand;
import edu.kis.powp.command.OperateToCommand;
import edu.kis.powp.command.SetPositionToCommand;
import edu.kis.powp.command.factory.CommandFactory;
import edu.kis.powp.command.factory.RectangleFactory;
import edu.kis.powp.command.factory.TriangleFactory;
import edu.kis.powp.jobs2d.drivers.adapter.LineDrawerAdapter;
import edu.kis.powp.jobs2d.events.SelectChangeVisibleOptionListener;
import edu.kis.powp.jobs2d.events.SelectTestFigureOptionListener;
import edu.kis.powp.jobs2d.features.DrawerFeature;
import edu.kis.powp.jobs2d.features.DriverFeature;
import edu.kis.powp.jobs2d.magicpresets.FiguresJoe;

public class TestJobs2dPatterns {
	private final static Logger logger = Logger.getLogger(Logger.GLOBAL_LOGGER_NAME);

	/**
	 * Setup test concerning preset figures in context.
	 * 
	 * @param application Application context.
	 */
	private static void setupPresetTests(Application application) {
		SelectTestFigureOptionListener selectTestFigureOptionListener = new SelectTestFigureOptionListener(
				DriverFeature.getDriverManager());

		application.addTest("Figure Joe 1", selectTestFigureOptionListener);
		application.addTest("Figure Joe 2", event ->{
			FiguresJoe.figureScript2(DriverFeature.getDriverManager().getCurrentDriver());
		});
		
		application.addTest("Set and Operate To Commands Test", (ActionEvent event) -> {
			Job2dDriver driver = DriverFeature.getDriverManager().getCurrentDriver();
			SetPositionToCommand setPositionTo = new SetPositionToCommand(50,50);
			setPositionTo.execute(driver);
			OperateToCommand operateTo = new OperateToCommand(100,100);
			operateTo.execute(driver);
			SetPositionToCommand setPositionTo2 = new SetPositionToCommand(0,0);
			setPositionTo2.execute(driver);
			OperateToCommand operateTo2 = new OperateToCommand(50,0);
			operateTo2.execute(driver);
		});
		application.addTest("Triangle Factory", (ActionEvent event)-> {
			Job2dDriver driver = DriverFeature.getDriverManager().getCurrentDriver();
			CommandFactory triangle = new TriangleFactory();
			triangle.drawShapeCommand();
			ComplexComand commands = CommandFactory.commands;
			commands.execute(driver);
		});
		application.addTest("Rectangle Factory", (ActionEvent event)-> {
			Job2dDriver driver = DriverFeature.getDriverManager().getCurrentDriver();
			CommandFactory rectangle = new RectangleFactory();
			rectangle.drawShapeCommand();
			ComplexComand commands = CommandFactory.commands;
			commands.execute(driver);
		});
	}

	/**
	 * Setup driver manager, and set default driver for application.
	 * 
	 * @param application Application context.
	 */
	private static void setupDrivers(Application application) {
		Job2dDriver regularLineDriver = new LineDrawerAdapter(LineFactory.getBasicLine(), DrawerFeature.getDrawerController());
        DriverFeature.addDriver("Regular Line", regularLineDriver);
        Job2dDriver dottedLineDriver = new LineDrawerAdapter(LineFactory.getDottedLine(), DrawerFeature.getDrawerController());
        DriverFeature.addDriver("Dotted Line", dottedLineDriver);
        Job2dDriver specialLineDriver = new LineDrawerAdapter(LineFactory.getSpecialLine(), DrawerFeature.getDrawerController());
        DriverFeature.addDriver("Special Line", specialLineDriver);

        LineDrawerAdapter currentAdapter = (LineDrawerAdapter) regularLineDriver;
        application.addComponentMenu(LineDrawerAdapter.class, "Drivers");
        application.addComponentMenuElement(LineDrawerAdapter.class, "Basic Line",
                new SelectLineOptionListener(currentAdapter, LineFactory.getBasicLine()));
        application.addComponentMenuElement(LineDrawerAdapter.class, "Dotted Line",
                new SelectLineOptionListener(currentAdapter, LineFactory.getDottedLine()));
        application.addComponentMenuElement(LineDrawerAdapter.class, "Special Line",
                new SelectLineOptionListener(currentAdapter, LineFactory.getSpecialLine()));

        DriverFeature.updateDriverInfo();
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

}
