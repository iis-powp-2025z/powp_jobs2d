package edu.kis.powp.jobs2d.drivers.factory;

import edu.kis.powp.jobs2d.drivers.command.JoeCommand1;
import edu.kis.powp.jobs2d.drivers.command.JoeCommand2;

public class JoeCommandFactory {
    public static JoeCommand1 makeFigure1() {
        return new JoeCommand1();
    }

    public static JoeCommand2 makeFigure2() {
        return new JoeCommand2();
    }
}
