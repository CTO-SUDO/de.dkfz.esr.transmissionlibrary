

package de.dkfz.esr.transmissionlibrary.transmission;


import de.dkfz.esr.transmissionlibrary.transmission.json.TransmissionResponse;
import de.dkfz.esr.transmissionlibrary.transmission.json.UploadTransmission;
import de.dkfz.esr.transmissionlibrary.transmission.json.Transmission;
import de.dkfz.esr.transmissionlibrary.transmission.json.TransmissionRequest;

/**
 * Factory class for creating transmission-related objects.
 * Provides factory methods for creating Transmission, TransmissionResponse,
 * UploadTransmission, and TransmissionRequest instances.
 *
 * @param <T> the type parameter (currently unused)
 * @author CTO SUDO
 */
public class TransmissionFactory<T> {

  /**
   * Creates a new TransmissionFactory instance.
   */
  public TransmissionFactory() {

  }

  /**
   * Creates a new Transmission object.
   *
   * @return a new Transmission instance
   */
  public Transmission createTransmission() {
    return new Transmission();
  }

  /**
   * Creates a new TransmissionResponse object.
   *
   * @return a new TransmissionResponse instance
   */
  public TransmissionResponse createTransmissionResponse() {
    return new TransmissionResponse();
  }

  /**
   * Creates a new UploadTransmission object.
   *
   * @return a new UploadTransmission instance
   */
  public UploadTransmission createUploadTransmission() {
    return new UploadTransmission();
  }

  /**
   * Creates a new TransmissionRequest object.
   *
   * @return a new TransmissionRequest instance
   */
  public TransmissionRequest createTransmissionRequest() {
    return new TransmissionRequest();
  }
}
