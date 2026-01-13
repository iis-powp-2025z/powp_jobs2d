package edu.kis.powp.command.factory;

import java.util.ArrayList;

import edu.kis.powp.command.ComplexComand;
import edu.kis.powp.command.DriverCommand;

public interface CommandFactory {

    ComplexComand commands = new ComplexComand(new ArrayList<DriverCommand>());
    
    void drawShapeCommand();    
}
