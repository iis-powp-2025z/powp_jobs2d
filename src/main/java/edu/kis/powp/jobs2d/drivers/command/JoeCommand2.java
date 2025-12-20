package edu.kis.powp.jobs2d.drivers.command;

import edu.kis.powp.jobs2d.Job2dDriver;
import edu.kis.powp.jobs2d.magicpresets.FiguresJoe;

public class JoeCommand2 implements DriverCommand {

  @Override
  public void execute(Job2dDriver driver) {
    FiguresJoe.figureScript2(driver);
  }
  
}
