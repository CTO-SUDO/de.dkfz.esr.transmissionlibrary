

package de.dkfz.esr.transmissionlibrary.transmission;


import de.dkfz.esr.transmissionlibrary.transmission.json.ImporterTransmission;
import de.dkfz.esr.transmissionlibrary.exceptions.ESRException;
import de.dkfz.esr.transmissionlibrary.enums.transmission.TransmissionStatusEnum;
import de.dkfz.esr.transmissionlibrary.enums.transmission.TransmissionSubStatusEnum;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.util.List;
import org.jooq.exception.NoDataFoundException;

/**
 * Service interface for managing transmissions in the system.
 * Provides methods for querying, creating, updating, and deleting transmissions.
 *
 * <p>All operations are performed within a specific database schema context.
 * The service supports both regular transmissions and importer transmissions.
 *
 * @author DKFZ ESR
 */
public interface ITransmissionService {

  /**
   * Retrieves all transmissions from the specified schema.
   *
   * @param schema the database schema name
   * @return a list of all transmissions
   * @throws ParseException if there is an error parsing transmission data
   */
  List<ITransmission> getAllTransmissions(String schema) throws ParseException;

  /**
   * Retrieves transmissions filtered by organization, target system, status, and active flag.
   *
   * @param schema the database schema name
   * @param org the organization/project identifier (can be null for all)
   * @param target the target system identifier (can be null for all)
   * @param status the transmission status (can be null for all)
   * @param active whether to filter for active transmissions (can be null for all)
   * @return a list of filtered transmissions
   * @throws ParseException if there is an error parsing transmission data
   */
  List<ITransmission> getAllTransmissions(String schema, String org, String target,
      TransmissionStatusEnum status, Boolean active) throws ParseException;

  /**
   * Retrieves a single transmission by its ID.
   *
   * @param schema the database schema name
   * @param transmissionId the unique transmission identifier
   * @return the transmission object
   * @throws ParseException if there is an error parsing transmission data
   * @throws ESRException if there is a general system error
   * @throws NoDataFoundException if the transmission is not found
   */
  ITransmission getSingle(String schema, String transmissionId)
      throws ParseException, ESRException, NoDataFoundException;

  /**
   * Inserts a new transmission with a specified transmission ID.
   *
   * @param schema the database schema name
   * @param TransmissionId the transmission ID to use
   * @param org the organization/project identifier
   * @param target the target system identifier
   * @param dd the data dictionary identifier
   * @param priority the transmission priority
   * @param client the client identifier
   * @return the created transmission object
   * @throws ParseException if there is an error parsing transmission data
   * @throws ESRException if the insertion fails
   */
  ITransmission insertTransmissionWithId(String schema, String TransmissionId, String org,
      String target, String dd, Integer priority, String client)
      throws ParseException, ESRException;

  /**
   * Inserts a new transmission with default priority.
   *
   * @param schema the database schema name
   * @param org the organization/project identifier
   * @param target the target system identifier
   * @param dd the data dictionary identifier
   * @param client the client identifier
   * @return the created transmission object
   * @throws ParseException if there is an error parsing transmission data
   * @throws ESRException if the insertion fails
   */
  ITransmission insertTransmission(String schema, String org, String target,String dd,
      String client)
      throws ParseException, ESRException;

  /**
   * Inserts a new transmission with specified priority.
   *
   * @param schema the database schema name
   * @param org the organization/project identifier
   * @param target the target system identifier
   * @param dd the data dictionary identifier
   * @param priority the transmission priority
   * @param client the client identifier
   * @return the created transmission object
   * @throws ParseException if there is an error parsing transmission data
   * @throws ESRException if the insertion fails
   */
  ITransmission insertTransmission(String schema, String org, String target,String dd,
      Integer priority, String client)
      throws ParseException, ESRException;

  /**
   * Inserts a new transmission with specified status and substatus, using default priority.
   *
   * @param schema the database schema name
   * @param transmissionStatus the initial transmission status
   * @param transmissionSubStatusEnum the initial transmission substatus
   * @param org the organization/project identifier
   * @param target the target system identifier
   * @param dd the data dictionary identifier
   * @param client the client identifier
   * @return the created transmission object
   * @throws ParseException if there is an error parsing transmission data
   * @throws ESRException if the insertion fails
   */
  ITransmission insertTransmission(String schema, TransmissionStatusEnum transmissionStatus,
      TransmissionSubStatusEnum transmissionSubStatusEnum, String org,
      String target,String dd, String client) throws ParseException, ESRException;

  /**
   * Inserts a new transmission with specified status, substatus, and priority.
   *
   * @param schema the database schema name
   * @param transmissionStatus the initial transmission status
   * @param transmissionSubStatusEnum the initial transmission substatus
   * @param org the organization/project identifier
   * @param target the target system identifier
   * @param dd the data dictionary identifier
   * @param priority the transmission priority
   * @param client the client identifier
   * @return the created transmission object
   * @throws ParseException if there is an error parsing transmission data
   * @throws ESRException if the insertion fails
   */
  ITransmission insertTransmission(String schema, TransmissionStatusEnum transmissionStatus,
      TransmissionSubStatusEnum transmissionSubStatusEnum, String org,
      String target,String dd, Integer priority, String client) throws ParseException, ESRException;

  /**
   * Deletes a transmission from the database.
   *
   * @param schema the database schema name
   * @param transmission the transmission to delete
   */
  void deleteTransmission(String schema, ITransmission transmission);

  /**
   * Cancels a transmission by setting its status to cancelled.
   *
   * @param schema the database schema name
   * @param transmission the transmission to cancel
   * @return the updated transmission object
   * @throws ParseException if there is an error parsing transmission data
   * @throws ESRException if the cancellation fails
   */
  ITransmission cancelTransmission(String schema, ITransmission transmission)
      throws ParseException, ESRException;

  /**
   * Changes the priority of a transmission.
   *
   * @param schema the database schema name
   * @param transmission the transmission to update
   * @param priority the new priority value (used if replace is true)
   * @param replace if true, replaces the current priority with the new value
   * @param add if true, adds the priority value to the current priority
   * @param minus if true, subtracts the priority value from the current priority
   * @return the updated transmission object
   * @throws ParseException if there is an error parsing transmission data
   * @throws ESRException if the update fails
   */
  ITransmission changePriority(String schema, ITransmission transmission, Integer priority,
      boolean replace,
      boolean add, boolean minus) throws ParseException, ESRException;

  /**
   * Changes the status of a transmission.
   *
   * @param schema the database schema name
   * @param transmission the transmission to update
   * @param transmissionStatus the new status to set
   * @return the updated transmission object
   * @throws ParseException if there is an error parsing transmission data
   * @throws ESRException if the update fails
   */
  ITransmission changeStatus(String schema, ITransmission transmission,
      TransmissionStatusEnum transmissionStatus)
      throws ParseException, ESRException;

  /**
   * Changes the status of all transmissions matching the criteria within a date range.
   *
   * @param schema the database schema name
   * @param project the project/organization identifier (can be null)
   * @param system the target system identifier (can be null)
   * @param start the start date/time of the range
   * @param end the end date/time of the range
   * @param transmissionStatus the new status to set
   * @return true if at least one transmission was updated, false otherwise
   */
  boolean changeStatusBetweenDates(String schema, String project, String system,
      LocalDateTime start, LocalDateTime end,
      TransmissionStatusEnum transmissionStatus);

  /**
   * Changes the substatus of a transmission.
   *
   * @param schema the database schema name
   * @param transmission the transmission to update
   * @param transmissionSubStatus the new substatus to set
   * @return the updated transmission object
   * @throws ParseException if there is an error parsing transmission data
   * @throws ESRException if the update fails
   */
  ITransmission changeSubStatus(String schema, ITransmission transmission,
      TransmissionSubStatusEnum transmissionSubStatus) throws ParseException, ESRException;

  /**
   * Changes the substatus of an importer transmission.
   *
   * @param schema the database schema name
   * @param targetTransmission the importer transmission to update
   * @param transmissionStatus the new substatus to set
   * @return the updated importer transmission object
   * @throws ParseException if there is an error parsing transmission data
   */
  ImporterTransmission changeSubStatusForImporterTransmission(String schema,
      ImporterTransmission targetTransmission,
      TransmissionSubStatusEnum transmissionStatus) throws ParseException;

  /**
   * Inserts a new importer transmission with encryption key and file information.
   *
   * @param schema the database schema name
   * @param transmissionId the transmission ID
   * @param aesKey the AES encryption key
   * @param filename the filename associated with the transmission
   * @param org the organization/project identifier
   * @param system the target system identifier
   * @param dd the data dictionary identifier
   * @param numberOfFiles the number of files in this transmission
   * @param priority the transmission priority
   * @param clientId the client identifier
   * @return the created importer transmission object
   * @throws ParseException if there is an error parsing transmission data
   * @throws ESRException if the insertion fails
   */
  ITransmission insertImporterTransmission(String schema, String transmissionId, String aesKey,
      String filename, String org, String system,String dd,
      Integer numberOfFiles, Integer priority, String clientId)
      throws ParseException, ESRException;

  /**
   * Retrieves all importer transmissions from the specified schema.
   *
   * @param schema the database schema name
   * @return a list of all importer transmissions
   * @throws ParseException if there is an error parsing transmission data
   */
  List<ImporterTransmission> getAllImporterTransmissions(String schema) throws ParseException;

  /**
   * Retrieves importer transmissions filtered by organization, target system, status, and active flag.
   *
   * @param schema the database schema name
   * @param org the organization/project identifier (can be null for all)
   * @param system the target system identifier (can be null for all)
   * @param status the transmission status (can be null for all)
   * @param active whether to filter for active transmissions (can be null for all)
   * @return a list of filtered importer transmissions
   * @throws ParseException if there is an error parsing transmission data
   */
  List<ImporterTransmission> getAllImporterTransmissions(String schema, String org,
      String system,
      TransmissionStatusEnum status, Boolean active) throws ParseException;

  /**
   * Retrieves a single importer transmission by its ID.
   *
   * @param schema the database schema name
   * @param transmissionId the unique transmission identifier
   * @return the importer transmission object
   * @throws ParseException if there is an error parsing transmission data
   * @throws NoDataFoundException if the transmission is not found
   */
  ImporterTransmission getSingleImporterTransmission(String schema, String transmissionId)
      throws ParseException, NoDataFoundException;

  /**
   * Changes the status of an importer transmission.
   *
   * @param schema the database schema name
   * @param targetTransmission the importer transmission to update
   * @param transmissionStatus the new status to set
   * @return the updated importer transmission object
   * @throws ParseException if there is an error parsing transmission data
   */
  ImporterTransmission changeStatusForImporterTransmission(String schema,
      ImporterTransmission targetTransmission,
      TransmissionStatusEnum transmissionStatus) throws ParseException;

  /**
   * Retrieves the transmission with the highest priority for a specific system.
   *
   * @param schema the database schema name
   * @param system the target system identifier
   * @return the transmission with the highest priority, or null if none found
   * @throws ESRException if there is an error querying the database
   */
  ITransmission getTransmissionWithHighestPriorityForSystem(String schema, String system)
      throws ESRException;

  /**
   * Retrieves the transmission with the highest priority across all systems.
   *
   * @param schema the database schema name
   * @return the transmission with the highest priority, or null if none found
   * @throws ESRException if there is an error querying the database
   */
  ITransmission getTransmissionWithHighestPriority(String schema) throws ESRException;
}
