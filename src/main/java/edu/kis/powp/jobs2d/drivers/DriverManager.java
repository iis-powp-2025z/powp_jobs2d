package edu.kis.powp.jobs2d.drivers;

import java.util.ArrayList;
import java.util.List;

import edu.kis.powp.jobs2d.Job2dDriver;
import edu.kis.powp.jobs2d.LoggerDriver;

/**
 * Driver manager provides means to setup the driver. It also enables other
 * components and features of the application to react on configuration changes.
 */
public class DriverManager {

	private Job2dDriver currentDriver = new LoggerDriver();
	private final List<DriverManagerSubscriber> subscribers = new ArrayList<>();

	public synchronized void addSubscriber(DriverManagerSubscriber subscriber) {
		subscribers.add(subscriber);
	}

	/**
	 * @param driver Set the driver as current.
	 */
	public synchronized void setCurrentDriver(Job2dDriver driver) {
		currentDriver = driver;
		notifySubscribers();
	}

	/**
	 * @return Current driver.
	 */
	public synchronized Job2dDriver getCurrentDriver() {
		return currentDriver;
	}

	private void notifySubscribers() {
		for (DriverManagerSubscriber subscriber : new ArrayList<>(subscribers)) {
			subscriber.update();
		}
	}
}
