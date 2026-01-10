package edu.kis.powp.jobs2d;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.util.logging.Level;
import java.util.logging.Logger;

import edu.kis.legacy.drawer.panel.DefaultDrawerFrame;
import edu.kis.legacy.drawer.panel.DrawPanelController;
import edu.kis.legacy.drawer.shape.LineFactory;
import edu.kis.powp.appbase.Application;
import edu.kis.powp.jobs2d.command.ComplexCommand;
import edu.kis.powp.jobs2d.command.CompoundCommandCollector;
import edu.kis.powp.jobs2d.command.ShapeFactory;
import edu.kis.powp.jobs2d.drivers.AbstractDriverAdapter;
import edu.kis.powp.jobs2d.drivers.LineDrawerAdapter;
import edu.kis.powp.jobs2d.drivers.adapter.LineAdapterPlotter;
import edu.kis.powp.jobs2d.drivers.adapter.MyAdapter;
import edu.kis.powp.jobs2d.events.SelectChangeVisibleOptionListener;
import edu.kis.powp.jobs2d.events.SelectTestFigureOptionListener;
import edu.kis.powp.jobs2d.features.DrawerFeature;
import edu.kis.powp.jobs2d.features.DriverFeature;
import edu.kis.powp.jobs2d.magicpresets.FiguresJane;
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
		application.addTest("Figure Joe 2", e -> FiguresJoe.figureScript2(DriverFeature.getDriverManager().getCurrentDriver()));
		application.addTest("Figure Jane 1", e -> {
    	application.addTest("FiguresJoe 1 (Captured to Command)", f -> { CompoundCommandCollector collector = new CompoundCommandCollector();
    edu.kis.powp.jobs2d.magicpresets.FiguresJoe.figureScript1(collector);    ComplexCommand capturedCommand = collector.getComplexCommand();    capturedCommand.execute(DriverFeature.getDriverManager().getCurrentDriver());});
    Job2dDriver currentDriver = DriverFeature.getDriverManager().getCurrentDriver();
    
   
    AbstractDriverAdapter janeAdapter = new AbstractDriverAdapter(currentDriver);
    
  
    FiguresJane.figureScript(janeAdapter);
});
application.addTest("Rectangle Command Test", e -> {
    ComplexCommand rect = ShapeFactory.createRectangle(-100, -100, 200, 200);
    rect.execute(DriverFeature.getDriverManager().getCurrentDriver());
});
	}

	/**
	 * Setup driver manager, and set default driver for application.
	 * 
	 * @param application Application context.
	 */
	private static void setupDrivers(Application application) {

	DrawPanelController drawerController = DrawerFeature.getDrawerController();


	Job2dDriver targetDriver = new LineAdapterPlotter(drawerController);


	DriverFeature.addDriver("Line Simulator", targetDriver);
		Job2dDriver loggerDriver = new LoggerDriver();
		DriverFeature.addDriver("Logger Driver", loggerDriver);
		DriverFeature.getDriverManager().setCurrentDriver(loggerDriver);

		Job2dDriver testDriver = new MyAdapter();
		DriverFeature.addDriver("Buggy Simulator", testDriver);

		DriverFeature.updateDriverInfo();

		
	Job2dDriver specialLineDriver = new LineDrawerAdapter(
    DrawerFeature.getDrawerController(), 
    LineFactory.getSpecialLine() 
);
DriverFeature.addDriver("Special Line Simulator", specialLineDriver); 


Job2dDriver dottedLineDriver = new LineDrawerAdapter(
    DrawerFeature.getDrawerController(), 
    LineFactory.getDottedLine()
);
DriverFeature.addDriver("Dotted Line Simulator", dottedLineDriver); 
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
		defaultDrawerWindow.setVisible(true);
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
