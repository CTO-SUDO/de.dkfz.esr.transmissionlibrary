

package de.dkfz.esr.transmissionlibrary.healthCheck;


import javax.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each Java content interface and Java element interface
 * generated in the de.dth.dto.de.dth.rest.library.healthCheck package.
 * <p>An ObjectFactory allows you to programatically
 * construct new instances of the Java representation for XML content. The Java representation of
 * XML content can consist of schema derived interfaces and classes representing the binding of
 * schema type definitions, element declarations and model groups.  Factory methods for each of
 * these are provided in this class.
 */
@XmlRegistry
public class HealthCheckFactory {


  /**
   * Create a new ObjectFactory that can be used to create new instances of schema derived classes
   * for package: de.dth.dto.de.dth.rest.library.healthCheck
   */
  public HealthCheckFactory() {
  }

  /**
   * Create an instance of {@link HealthCheck }
   */
  public HealthCheck createHealthCheck() {
    return new HealthCheck();
  }

  /**
   * Create an instance of {@link HealthCheck.Status }
   */
  public HealthCheck.Status createHealthCheckStatus() {
    return new HealthCheck.Status();
  }

}
