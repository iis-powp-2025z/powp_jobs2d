package edu.kis.powp.jobs2d;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.util.logging.Level;
import java.util.logging.Logger;

import edu.kis.powp.appbase.Application;
import edu.kis.powp.jobs2d.drivers.adapter.Job2dDriverToDrawPanelControllerAdapter;
import edu.kis.powp.jobs2d.drivers.adapter.LineDrawerAdapter;
import edu.kis.powp.jobs2d.events.SelectTestCircleOptionListener;
import edu.kis.powp.jobs2d.events.SelectTestCommandFigureOptionListener;
import edu.kis.powp.jobs2d.events.SelectTestComplexCommandFigureOptionListener;
import edu.kis.powp.jobs2d.events.SelectTestComplexJoeFigureOptionListener;
import edu.kis.powp.jobs2d.events.SelectTestFigureJaneOptionListener;
import edu.kis.powp.jobs2d.events.SelectTestFigureJoe1OptionListener;
import edu.kis.powp.jobs2d.events.SelectTestFigureJoe2OptionListener;
import edu.kis.powp.jobs2d.events.SelectTestRectanglePointAndSizeOptionListener;
import edu.kis.powp.jobs2d.events.SelectTestRectangleTwoPointsOptionListener;
import edu.kis.powp.jobs2d.features.DrawerFeature;
import edu.kis.powp.jobs2d.features.DriverFeature;

public class TestJobs2dPatterns {
    private final static Logger logger = Logger.getLogger(Logger.GLOBAL_LOGGER_NAME);

    /**
     * Setup test concerning preset figures in context.
     * 
     * @param application Application context.
     */
    private static void setupPresetTests(Application application) {
        application.addTest("Figure Joe 1", new SelectTestFigureJoe1OptionListener(
                DriverFeature.getDriverManager()));

        application.addTest("Figure Joe 2", new SelectTestFigureJoe2OptionListener(
                DriverFeature.getDriverManager()));

        application.addTest("Figure Jane", new SelectTestFigureJaneOptionListener(
                DriverFeature.getDriverManager()));

        application.addTest("Test commands", new SelectTestCommandFigureOptionListener(
                DriverFeature.getDriverManager()));

        application.addTest("Complex command", new SelectTestComplexCommandFigureOptionListener(
                DriverFeature.getDriverManager()));

        application.addTest("Rectangle - 2 points", new SelectTestRectangleTwoPointsOptionListener(
                DriverFeature.getDriverManager()));

        application.addTest("Rectangle - point & size", new SelectTestRectanglePointAndSizeOptionListener(
                DriverFeature.getDriverManager()));

        application.addTest("Circle - center & radius", new SelectTestCircleOptionListener(
                DriverFeature.getDriverManager()));

        application.addTest("Joe figures - complex", new SelectTestComplexJoeFigureOptionListener(
                DriverFeature.getDriverManager()));
    }

    /**
     * Setup driver manager, and set default driver for application.
     * 
     * @param application Application context.
     */
    private static void setupDrivers(Application application) {
        Job2dDriver loggerDriver = new LoggerDriver();
        DriverFeature.setupDriverPlugin(application);
        DriverFeature.addDriver("Logger Driver", loggerDriver);
        DriverFeature.getDriverManager().setCurrentDriver(loggerDriver);

        Job2dDriver testDriver = new Job2dDriverToDrawPanelControllerAdapter(DrawerFeature.getDrawerController());
        DriverFeature.addDriver("Buggy Simulator", testDriver);

        Job2dDriver basicLineDriver = new LineDrawerAdapter(DrawerFeature.getDrawerController(),
                LineDrawerAdapter.LineMode.BASIC);
        DriverFeature.addDriver("Basic Line Simulator", basicLineDriver);

        Job2dDriver dottedLineDriver = new LineDrawerAdapter(DrawerFeature.getDrawerController(),
                LineDrawerAdapter.LineMode.DOTTED);
        DriverFeature.addDriver("Dotted Line Simulator", dottedLineDriver);

        Job2dDriver specialLineDriver = new LineDrawerAdapter(DrawerFeature.getDrawerController(),
                LineDrawerAdapter.LineMode.SPECIAL);
        DriverFeature.addDriver("Special Line Simulator", specialLineDriver);

        DriverFeature.updateDriverInfo();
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

                DriverFeature.setupDriverPlugin(app);
                setupDrivers(app);
                setupPresetTests(app);
                setupLogger(app);

                app.setVisibility(true);
            }
        });
    }

}
