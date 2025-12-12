package edu.kis.powp.jobs2d.drivers.adapter;

import edu.kis.powp.jobs2d.AbstractDriver;
import edu.kis.powp.jobs2d.Job2dDriver;
import edu.kis.powp.jobs2d.features.DriverFeature;
import edu.kis.powp.jobs2d.magicpresets.FiguresJane;

public class FiguresJaneToJob2DriverAdapter extends AbstractDriver {
    private FiguresJaneToJob2DriverAdapter() {
        super(0, 0);
    }

    public static void draw() {
        FiguresJane.figureScript(new FiguresJaneToJob2DriverAdapter());
    }

    @Override
    public void operateTo(int x, int y) {
        Job2dDriver currentDriver = DriverFeature.getDriverManager().getCurrentDriver();
        currentDriver.setPosition(getX(), getY());
        currentDriver.operateTo(x, y);
        super.setPosition(x, y);
    }
}
