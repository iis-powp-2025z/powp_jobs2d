package edu.kis.powp.command.factory;

import edu.kis.powp.command.OperateToCommand;
import edu.kis.powp.command.SetPositionToCommand;

public class TriangleFactory implements CommandFactory {

    public void drawShapeCommand() {
        commands.addCommand(new SetPositionToCommand(-50, -50));
        commands.addCommand(new OperateToCommand(0, 50));
        commands.addCommand(new OperateToCommand(50, -50));
        commands.addCommand(new OperateToCommand(-50, -50));
    }
    
}
