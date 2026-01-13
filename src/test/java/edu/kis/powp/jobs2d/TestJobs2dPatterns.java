package edu.kis.powp.jobs2d;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import edu.kis.legacy.drawer.panel.DefaultDrawerFrame;
import edu.kis.legacy.drawer.panel.DrawPanelController;
import edu.kis.legacy.drawer.shape.LineFactory;
import edu.kis.powp.appbase.Application;
import edu.kis.powp.command.*;
import edu.kis.powp.jobs2d.drivers.adapter.DrawerController;
import edu.kis.powp.jobs2d.drivers.adapter.DriverForDrawer;
import edu.kis.powp.jobs2d.events.SelectChangeVisibleOptionListener;
import edu.kis.powp.jobs2d.events.SelectTestFigureOptionListener;
import edu.kis.powp.jobs2d.features.DrawerFeature;
import edu.kis.powp.jobs2d.features.DriverFeature;
import edu.kis.powp.jobs2d.magicpresets.FiguresJoe;

public class TestJobs2dPatterns {

	private static final Logger logger =
			Logger.getLogger(Logger.GLOBAL_LOGGER_NAME);

	private static void setupPresetTests(Application application) {

		application.addTest(
				"Figure Joe 1",
				(ActionEvent e) ->
						FiguresJoe.figureScript1(DriverFeature.getDriverManager().getCurrentDriver()
						)
		);

		application.addTest(
				"Figure Joe 2",
				(ActionEvent e) ->
						FiguresJoe.figureScript2(DriverFeature.getDriverManager().getCurrentDriver()
				)
		);

		application.addTest("Command Pattern Test", (ActionEvent e) -> runCommandTest());

		application.addTest("Factory: Square", (ActionEvent e) -> {
			CommandFactory factory = new SquareFactory();
			DriverCommand command = factory.createCommand();
			command.execute(DriverFeature.getDriverManager().getCurrentDriver());
		});

		application.addTest("Factory: Triangle", (ActionEvent e) -> {
			CommandFactory factory = new TriangleFactory();
			DriverCommand command = factory.createCommand();
			command.execute(DriverFeature.getDriverManager().getCurrentDriver());
		});
	}

	private static void setupDrivers(Application application) {

		Job2dDriver loggerDriver = new LoggerDriver();
		DriverFeature.addDriver("Logger Driver", loggerDriver);
		DriverFeature.getDriverManager().setCurrentDriver(loggerDriver);
		Job2dDriver testDriver = new DriverForDrawer(DrawerFeature.getDrawerController());

		Job2dDriver specialLineDriver = new DrawerController(DrawerFeature.getDrawerController(), LineFactory.getSpecialLine());
		DriverFeature.addDriver("Special Line Driver", specialLineDriver);

		Job2dDriver dottedLineDriver = new DrawerController(DrawerFeature.getDrawerController(), LineFactory.getDottedLine());
		DriverFeature.addDriver("Dotted Line Driver", dottedLineDriver);

		DriverFeature.updateDriverInfo();
	}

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

	private static void runCommandTest() {
		Job2dDriver driver = DriverFeature.getDriverManager().getCurrentDriver();

		List<DriverCommand> commands = new ArrayList<>();
		commands.add(new SetPositionCommand(0, 0));
		commands.add(new OperateToCommand(0, 100));
		commands.add(new OperateToCommand(100, 100));
		commands.add(new OperateToCommand(100, 0));
		commands.add(new OperateToCommand(0, 0));

		ComplexCommand complexCommand = new ComplexCommand(commands);
		complexCommand.execute(driver);

	}
}
