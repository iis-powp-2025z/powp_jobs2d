package edu.kis.powp.jobs2d.command.factory;

import edu.kis.powp.jobs2d.command.ComplexCommand;
import edu.kis.powp.jobs2d.command.DriverCommand;
import edu.kis.powp.jobs2d.command.OperateToCommand;
import edu.kis.powp.jobs2d.command.SetPositionCommand;

import java.util.ArrayList;
import java.util.List;

public final class CircleCommandFactory {
    private static final int SEGMENTS = 60;

    private CircleCommandFactory() {
    }

    public static ComplexCommand circle(int centerX, int centerY, int radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be positive");
        }

        List<DriverCommand> commands = new ArrayList<>(SEGMENTS + 1);
        double angleStep = (2 * Math.PI) / SEGMENTS;
        int startX = centerX + radius;
        int startY = centerY;

        commands.add(new SetPositionCommand(startX, startY));
        for (int i = 1; i < SEGMENTS; i++) {
            double angle = i * angleStep;
            int x = centerX + (int) Math.round(radius * Math.cos(angle));
            int y = centerY + (int) Math.round(radius * Math.sin(angle));
            commands.add(new OperateToCommand(x, y));
        }
        commands.add(new OperateToCommand(startX, startY));
        return new ComplexCommand(commands);
    }
}

