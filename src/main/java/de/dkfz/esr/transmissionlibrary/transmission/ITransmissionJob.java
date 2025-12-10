package de.dkfz.esr.transmissionlibrary.transmission;


import org.quartz.Job;

/**
 * This interface represents a transmission job for a quartz scheduler. Every inherit class have to
 * implement the org.quartz.Job methods and a startTransmissions Method.
 */
public interface ITransmissionJob extends Job {

  /**
   * Starts a transission quartz job for a specific system.
   *
   * @param system a specific system, which is connected with the transmission.
   */
  void startTransmissions(String system);
}
