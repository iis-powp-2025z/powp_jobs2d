package edu.kis.powp.jobs2d.command.factory;

import edu.kis.powp.jobs2d.command.ComplexCommand;
import edu.kis.powp.jobs2d.drivers.adapter.FiguresJoeCommandAdapter;
import edu.kis.powp.jobs2d.magicpresets.FiguresJoe;

public final class FiguresJoeCommandFactory {
    private FiguresJoeCommandFactory() {
    }

    public static ComplexCommand figureScript1() {
        return FiguresJoeCommandAdapter.capture(FiguresJoe::figureScript1);
    }

    public static ComplexCommand figureScript2() {
        return FiguresJoeCommandAdapter.capture(FiguresJoe::figureScript2);
    }
}
