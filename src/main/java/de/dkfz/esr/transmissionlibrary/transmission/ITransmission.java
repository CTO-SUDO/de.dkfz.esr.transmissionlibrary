

package de.dkfz.esr.transmissionlibrary.transmission;


import de.dkfz.esr.transmissionlibrary.enums.transmission.TransmissionStatusEnum;
import de.dkfz.esr.transmissionlibrary.enums.transmission.TransmissionSubStatusEnum;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Core interface representing a transmission object in the system.
 * A transmission represents a data transfer task between systems with status tracking,
 * priority management, and metadata.
 *
 * <p>Transmissions are serializable and can be converted to JSON format for REST communication.
 * They contain information about the target system, project/organization, priority,
 * status, and scheduling information.
 *
 * @author DKFZ ESR
 */
public interface ITransmission extends Serializable {

  /**
   * Gets the name of the transmission.
   *
   * @return the transmission name
   */
  String getTransmissionName();

  /**
   * Sets the name of the transmission.
   *
   * @param transmissionName the transmission name to set
   */
  void setTransmissionName(String transmissionName);

  /**
   * Gets the priority of the transmission. Higher values indicate higher priority.
   *
   * @return the priority value, or null if not set
   */
  Integer getPriority();

  /**
   * Sets the priority of the transmission.
   *
   * @param priority the priority value to set
   */
  void setPriority(Integer priority);

  /**
   * Gets the REST API link (Call object) for this transmission.
   *
   * @param serverUrl the server URL
   * @param webContextPath the web context path
   * @return a Call object representing the REST endpoint for this transmission
   */
  Call getLink(String serverUrl, String webContextPath);

  /**
   * Sets the REST API link for this transmission.
   *
   * @param serverUrl the server URL
   * @param webContextPath the web context path
   */
  void setLink(String serverUrl, String webContextPath);

  /**
   * Gets the target system identifier where this transmission should be sent.
   *
   * @return the target system identifier
   */
  String getTargetSystem();

  /**
   * Sets the target system identifier.
   *
   * @param targetSystem the target system identifier
   */
  void setTargetSystem(String targetSystem);

  /**
   * Gets the project or organization identifier associated with this transmission.
   *
   * @return the project/organization identifier
   */
  String getProject();

  /**
   * Sets the project or organization identifier.
   *
   * @param project the project/organization identifier
   */
  void setProject(String project);

  /**
   * Gets the unique transmission identifier.
   *
   * @return the transmission ID
   */
  String getTransmissionId();

  /**
   * Sets the transmission identifier and automatically updates the REST link.
   *
   * @param transmissionId the transmission ID to set
   * @param serverUrl the server URL for link generation
   * @param webContextPath the web context path for link generation
   */
  void setTransmissionId(String transmissionId, String serverUrl, String webContextPath);

  /**
   * Gets the current status of the transmission.
   *
   * @return the transmission status enum value
   */
  TransmissionStatusEnum getStatus();

  /**
   * Sets the status of the transmission.
   *
   * @param status the status to set
   */
  void setStatus(TransmissionStatusEnum status);

  /**
   * Gets the current substatus of the transmission (provides more detailed status information).
   *
   * @return the transmission substatus enum value
   */
  TransmissionSubStatusEnum getSubStatus();

  /**
   * Sets the substatus of the transmission.
   *
   * @param subStatus the substatus to set
   */
  void setSubStatus(TransmissionSubStatusEnum subStatus);

  /**
   * Gets the date/time when the transmission was created or last modified.
   *
   * @return the date/time of the transmission
   */
  LocalDateTime getDate();

  /**
   * Sets the date/time of the transmission.
   *
   * @param date the date/time to set
   */
  void setDate(LocalDateTime date);

  /**
   * Gets the client identifier associated with this transmission.
   *
   * @return the client ID
   */
  String getClientId();

  /**
   * Sets the client identifier.
   *
   * @param clientId the client ID to set
   */
  void setClientId(String clientId);

  /**
   * Converts the transmission object to JSON format.
   *
   * @return a JSON string representation of this transmission
   */
  String toJSON();

  /**
   * Gets the DD (data dictionary) identifier.
   *
   * @return the DD identifier
   */
  String getDd();

  /**
   * Sets the DD (data dictionary) identifier.
   *
   * @param dd the DD identifier to set
   */
  void setDd(String dd);

}
