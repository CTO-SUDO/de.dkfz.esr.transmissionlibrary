package de.dkfz.esr.transmissionlibrary.transmission.json.monitor;


import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.transmissionlibrary.enums.monitor.ModuleEnum;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import de.dkfz.esr.transmissionlibrary.enums.transmission.TransmissionStatusEnum;
import de.dkfz.esr.transmissionlibrary.enums.transmission.TransmissionSubStatusEnum;
import de.dkfz.esr.json_library.GsonClass;
import java.time.LocalDateTime;

public class MonitorMessage<T> extends GsonClass {

  protected String project;
  protected String system;
  protected TransmissionStatusEnum status;
  protected TransmissionSubStatusEnum substatus;
  @JsonSerialize(using = LocalDateTimeSerializer.class)
  @JsonDeserialize(using = LocalDateTimeDeserializer.class)
  protected LocalDateTime timestamp;
  protected String transmissionid;
  protected String transmissionname;
  protected String modulname;
  protected ModuleEnum modultyp;
  protected String apikey;
  protected String modulversion;
  protected T additional_info;

  public String getProject() {
    return project;
  }

  public void setProject(String project) {
    this.project = project;
  }

  public String getSystem() {
    return system;
  }

  public void setSystem(String system) {
    this.system = system;
  }

  public TransmissionStatusEnum getStatus() {
    return status;
  }

  public void setStatus(TransmissionStatusEnum status) {
    this.status = status;
  }

  public TransmissionSubStatusEnum getSubstatus() {
    return substatus;
  }

  public void setSubstatus(
      TransmissionSubStatusEnum substatus) {
    this.substatus = substatus;
  }

  public LocalDateTime getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(LocalDateTime timestamp) {
    this.timestamp = timestamp;
  }

  public String getTransmissionid() {
    return transmissionid;
  }

  public void setTransmissionid(String transmissionid) {
    this.transmissionid = transmissionid;
  }

  public String getTransmissionname() {
    return transmissionname;
  }

  public void setTransmissionname(String transmissionname) {
    this.transmissionname = transmissionname;
  }

  public String getModulname() {
    return modulname;
  }

  public void setModulname(String modulname) {
    this.modulname = modulname;
  }

  public ModuleEnum getModultyp() {
    return modultyp;
  }

  public void setModultyp(ModuleEnum modultyp) {
    this.modultyp = modultyp;
  }

  public String getApikey() {
    return apikey;
  }

  public void setApikey(String apikey) {
    this.apikey = apikey;
  }

  public String getModulversion() {
    return modulversion;
  }

  public void setModulversion(String modulversion) {
    this.modulversion = modulversion;
  }

  public T getAdditional_info() {
    return additional_info;
  }

  public void setAdditional_info(T additional_info) {
    this.additional_info = additional_info;
  }
}
