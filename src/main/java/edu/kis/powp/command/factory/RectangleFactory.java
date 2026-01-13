package edu.kis.powp.command.factory;

import edu.kis.powp.command.OperateToCommand;
import edu.kis.powp.command.SetPositionToCommand;

public class RectangleFactory implements CommandFactory {
    
    public void drawShapeCommand() {
        commands.addCommand(new SetPositionToCommand(-50, -25));
        commands.addCommand(new OperateToCommand(50, -25));
        commands.addCommand(new OperateToCommand(50, 25));
        commands.addCommand(new OperateToCommand(-50, 25));
        commands.addCommand(new OperateToCommand(-50, -25));
    }
}
