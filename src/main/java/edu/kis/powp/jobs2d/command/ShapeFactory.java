package edu.kis.powp.jobs2d.command;

public class ShapeFactory {
    public static ComplexCommand createRectangle(int x, int y, int width, int height) {
        ComplexCommand command = new ComplexCommand();
        command.addCommand(new SetPositionCommand(x, y));
        command.addCommand(new OperateToCommand(x + width, y));
        command.addCommand(new OperateToCommand(x + width, y + height));
        command.addCommand(new OperateToCommand(x, y + height));
        command.addCommand(new OperateToCommand(x, y));
        return command;
    }
}