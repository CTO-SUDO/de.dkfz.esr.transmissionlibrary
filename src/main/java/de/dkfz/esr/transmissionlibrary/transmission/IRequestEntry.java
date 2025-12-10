

package de.dkfz.esr.transmissionlibrary.transmission;


/**
 * Interface for request entry objects that can be serialized to JSON.
 * Used for REST API request payloads.
 *
 * @author CTO SUDO
 */
public interface IRequestEntry {

  /**
   * Converts the request entry object to JSON format.
   *
   * @return a JSON string representation of this request entry
   */
  String toJSON();
}
