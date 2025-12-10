package de.dkfz.esr.transmissionlibrary.transmission;


/**
 * Interface for transmission call objects that contain transmission ID,
 * API key, and optional comments for REST API communication.
 *
 * @param <T> the type parameter (currently unused)
 * @author CTO SUDO
 */
public interface ITransmissionCall<T> {

  /**
   * Gets the transmission ID associated with this call.
   *
   * @return the transmission ID
   */
  String getTransmissionId();

  /**
   * Sets the transmission ID for this call.
   *
   * @param transmissionId the transmission ID to set
   */
  void setTransmissionId(String transmissionId);

  /**
   * Gets the comment associated with this transmission call.
   *
   * @return the comment string
   */
  String get_comment();

  /**
   * Sets the comment for this transmission call.
   *
   * @param _comment the comment to set
   */
  void set_comment(String _comment);

  /**
   * Gets the API key used for authentication in REST calls.
   *
   * @return the API key
   */
  String getApiKey();

  /**
   * Sets the API key for authentication.
   *
   * @param apiKey the API key to set
   */
  void setApiKey(String apiKey);

}
