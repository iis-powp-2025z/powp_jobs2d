package edu.kis.powp.jobs2d.drivers.command;
import java.util.List;
import java.util.ArrayList;

public class ShapeFactory {  
    public ShapeFactory()
    {
    }

    public static List<DriverCommand> circle(){
        List<DriverCommand> cmds = new ArrayList<>();
        int centerX = 0, centerY = 0;
		int radius = 100;
		int segments = 100;
			
		cmds.add(new SetPositionCommand(centerX + radius, centerY));
		for (int i = 1; i <= segments; i++)
		{
			double angle = (2.0 * Math.PI * i) / segments;
			int x = (int) (centerX + radius * Math.cos(angle));
			int y = (int) (centerY + radius * Math.sin(angle));
			cmds.add(new OperateToCommand(x, y));
		}
        return cmds;
    }
    public static List<DriverCommand> square(){
        List<DriverCommand> cmds = new ArrayList<>();
		cmds.add(new SetPositionCommand(0, 0));
		cmds.add(new OperateToCommand(60, 0));
		cmds.add(new OperateToCommand(60, 60));
		cmds.add(new OperateToCommand(0, 60));
		cmds.add(new OperateToCommand(0, 0));
        return cmds;
    }
    public static List<DriverCommand> triangle(){
        List<DriverCommand> cmds = new ArrayList<>();
		cmds.add(new SetPositionCommand(0, 0));
		cmds.add(new OperateToCommand(60, -60));
		cmds.add(new OperateToCommand(120, 0));
		cmds.add(new OperateToCommand(0, 0));
        return cmds;
    }
}
