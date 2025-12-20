package edu.kis.powp.jobs2d.drivers.factory;

import java.util.List;

import edu.kis.powp.jobs2d.drivers.command.ComplexCommand;
import edu.kis.powp.jobs2d.drivers.command.OperateToCommand;
import edu.kis.powp.jobs2d.drivers.command.SetPositionCommand;

public class RectangleCommandFactory {

    public static ComplexCommand makeFromTwoPoints(int x1, int y1, int x2, int y2) {
        ComplexCommand command = new ComplexCommand(List.of(
                new SetPositionCommand(x1, y1),
                new OperateToCommand(x2, y1),
                new OperateToCommand(x2, y2),
                new OperateToCommand(x1, y2),
                new OperateToCommand(x1, y1)));
        return command;
    }

    public static ComplexCommand makeFromPointAndSize(int x, int y, int width, int height) {
        return makeFromTwoPoints(x, y, x + width, y + height);
    }
}
