
package de.dkfz.esr.transmissionlibrary.transmission;


import de.dkfz.esr.transmissionlibrary.exceptions.ESRException;
import java.sql.Connection;
import org.quartz.SchedulerFactory;

/**
 * This class represents a transmission scheduler.
 */
public interface ITransmissionScheduler {

  /**
   * Should implement a method to recreate the used scheduler from the informations within the
   * worker database.
   */
  void recreateSchedulesFromDatabase(SchedulerFactory factory, Connection con) throws ESRException;

  /**
   * Should implement a method to create the used scheduler from the informations within the worker
   * database.
   */
  void createSchedulesFromDatabase(SchedulerFactory factory, Connection con) throws ESRException;
}
