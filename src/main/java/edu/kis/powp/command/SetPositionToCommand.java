package edu.kis.powp.command;
import edu.kis.powp.jobs2d.Job2dDriver;

public class SetPositionToCommand implements DriverCommand {
    private final int x;
    private final int y;

    public SetPositionToCommand(int x, int y) {

        this.x = x;
        this.y = y;
    }

    @Override
    public void execute(Job2dDriver jobs2dDriver) {
        jobs2dDriver.setPosition(x, y);
    }
    
}
