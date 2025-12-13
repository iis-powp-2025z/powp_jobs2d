package edu.kis.powp.jobs2d.command;

import edu.kis.powp.jobs2d.Job2dDriver;

/**
 * Command abstraction for deferred Job2dDriver actions.
 */
@FunctionalInterface
public interface DriverCommand {
    void execute(Job2dDriver driver);
}

