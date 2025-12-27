package edu.kis.powp.jobs2d.command.factory;

import edu.kis.powp.jobs2d.command.ComplexCommand;
import edu.kis.powp.jobs2d.command.DriverCommand;
import edu.kis.powp.jobs2d.command.OperateToCommand;
import edu.kis.powp.jobs2d.command.SetPositionCommand;

import java.util.ArrayList;
import java.util.List;

/**
 * Produces reusable rectangle commands parameterized by start corner and size.
 */
public final class RectangleCommandFactory {
    private RectangleCommandFactory() {
    }

    public static ComplexCommand rectangle(int startX, int startY, int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Rectangle dimensions must be positive");
        }
        List<DriverCommand> commands = new ArrayList<>();
        int rightX = startX + width;
        int topY = startY + height;
        commands.add(new SetPositionCommand(startX, startY));
        commands.add(new OperateToCommand(rightX, startY));
        commands.add(new OperateToCommand(rightX, topY));
        commands.add(new OperateToCommand(startX, topY));
        commands.add(new OperateToCommand(startX, startY));
        return new ComplexCommand(commands);
    }
}

