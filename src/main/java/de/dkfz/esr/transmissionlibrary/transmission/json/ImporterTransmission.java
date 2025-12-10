

package de.dkfz.esr.transmissionlibrary.transmission.json;


import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import de.dkfz.esr.transmissionlibrary.enums.transmission.TransmissionStatusEnum;
import de.dkfz.esr.transmissionlibrary.enums.transmission.TransmissionSubStatusEnum;
import java.time.LocalDateTime;

/**
 * Specialized transmission class for importer operations.
 * Extends {@link Transmission} and adds fields for encrypted file imports,
 * including AES encryption key, filename, and number of files.
 *
 * <p>This class is used for transmissions that involve importing encrypted files
 * from external systems.
 *
 * @author CTO SUDO
 */
public class ImporterTransmission extends Transmission {

  @JsonSerialize(using = LocalDateTimeSerializer.class)
  @JsonDeserialize(using = LocalDateTimeDeserializer.class)
  private String aesKey;
  private String filename;
  private Integer numberOfFiles;
  private String clientId;

  public ImporterTransmission() {

  }

  public ImporterTransmission(String transmissionId, String aesKey, String filename,
      TransmissionStatusEnum status,
      String targetSystem, String organisation, String dd,
      Integer numberOfFiles, String clientId, LocalDateTime date, String serverUrl, String webContextPath) {
    super(transmissionId,status,TransmissionSubStatusEnum.UPLOAD, targetSystem, organisation, dd, 0, date, serverUrl, webContextPath);
    setAesKey(aesKey);
    setFilename(filename);
    setNumberOfFiles(numberOfFiles);
    setClientId(clientId);
  }

  public String getClientId() {
    return clientId;
  }

  public void setClientId(String clientId) {
    this.clientId = clientId;
  }

  public Integer getNumberOfFiles() {
    return numberOfFiles;
  }

  public void setNumberOfFiles(Integer numberOfFiles) {
    this.numberOfFiles = numberOfFiles;
  }

  public String getAesKey() {
    return aesKey;
  }

  public void setAesKey(String aesKey) {
    this.aesKey = aesKey;
  }

  public String getFilename() {
    return filename;
  }

  public void setFilename(String filename) {
    this.filename = filename;
  }


}
