package edu.kis.powp.jobs2d.drivers.command;

public class FigureFactory {
    public static ComplexCommand createRectangle(int x, int y, int width, int height) {
        ComplexCommand rectangle = new ComplexCommand();

        rectangle.addCommand(new SetPositionCommand(x, y));
        rectangle.addCommand(new OperateToCommand(x + width, y));
        rectangle.addCommand(new OperateToCommand(x + width, y + height));
        rectangle.addCommand(new OperateToCommand(x, y + height));
        rectangle.addCommand(new OperateToCommand(x, y));

        return rectangle;
    }

    public static ComplexCommand createCircle(int centerX, int centerY, int radius, int segments) {
        ComplexCommand circle = new ComplexCommand();

        double angleStep = 2 * Math.PI / segments;

        for(int i = 0; i < segments; i++) {
            double angle = i * angleStep;

            int x = (int) (centerX + radius * Math.cos(angle));
            int y = (int) (centerY + radius * Math.sin(angle));

            if(i == 0){
                circle.addCommand(new SetPositionCommand(x, y));
            }
            else {
                circle.addCommand(new OperateToCommand(x, y));
            }
        }

        return circle;
    }
}
