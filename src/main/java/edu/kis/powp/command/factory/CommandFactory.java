package edu.kis.powp.command.factory;

import java.util.ArrayList;
import java.util.List;

import edu.kis.powp.command.ComplexComand;
import edu.kis.powp.command.DriverCommand;
import edu.kis.powp.command.OperateToCommand;
import edu.kis.powp.command.SetPositionToCommand;

public class CommandFactory {


    public static DriverCommand getRectangle(){

        List<DriverCommand> commands = new ArrayList<>();

        commands.add(new SetPositionToCommand(-50, -25));
        commands.add(new OperateToCommand(50, -25));
        commands.add(new OperateToCommand(50, 25));
        commands.add(new OperateToCommand(-50, 25));
        commands.add(new OperateToCommand(-50, -25));
        
        return new ComplexComand(commands);
    }

    public static DriverCommand getTriangle(){
        
        List<DriverCommand> commands = new ArrayList<>();

        commands.add(new SetPositionToCommand(-50, -50));
        commands.add(new OperateToCommand(0, 50));
        commands.add(new OperateToCommand(50, -50));
        commands.add(new OperateToCommand(-50, -50));

        return new ComplexComand(commands);
    }

}
