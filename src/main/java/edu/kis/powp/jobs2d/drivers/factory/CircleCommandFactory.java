package edu.kis.powp.jobs2d.drivers.factory;

import java.util.ArrayList;
import java.util.List;

import edu.kis.powp.jobs2d.drivers.command.ComplexCommand;
import edu.kis.powp.jobs2d.drivers.command.DriverCommand;
import edu.kis.powp.jobs2d.drivers.command.OperateToCommand;
import edu.kis.powp.jobs2d.drivers.command.SetPositionCommand;

public class CircleCommandFactory {

    public static ComplexCommand makeFromCenterRadius(int centerX, int centerY, int radius, int numPoints) throws IllegalArgumentException {
        if (numPoints < 3) {
            throw new IllegalArgumentException("To draw a circle `numPoints` must be at least 3.");
        }
        
        List<DriverCommand> commands = new ArrayList<DriverCommand>();
        
        commands.add(new SetPositionCommand(centerX + radius, centerY));

        final double angleStep = Math.PI * 2 / numPoints;
        for (double step = 1; step < numPoints; step++) {
            double x = centerX + radius * Math.cos(step * angleStep);
            double y = centerY + radius * Math.sin(step * angleStep);
            commands.add(new OperateToCommand((int) Math.round(x), (int) Math.round(y)));
        }

        commands.add(new OperateToCommand(centerX + radius, centerY));

        return new ComplexCommand(commands);
    }
}
