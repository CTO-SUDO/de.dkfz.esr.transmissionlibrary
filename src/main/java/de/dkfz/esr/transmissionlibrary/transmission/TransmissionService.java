
package de.dkfz.esr.transmissionlibrary.transmission;


import de.dkfz.esr.transmissionlibrary.enums.transmission.TransmissionStatusEnum;
import de.dkfz.esr.transmissionlibrary.enums.transmission.TransmissionSubStatusEnum;
import de.dkfz.esr.transmissionlibrary.transmission.json.ImporterTransmission;
import de.dkfz.esr.transmissionlibrary.transmission.json.Transmission;
import de.dkfz.esr.transmissionlibrary.exceptions.ESRException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import org.jooq.DSLContext;
import org.jooq.DeleteQuery;
import org.jooq.Record;
import org.jooq.Result;
import org.jooq.SelectQuery;
import org.jooq.UpdateQuery;
import org.jooq.exception.NoDataFoundException;
import org.jooq.impl.DSL;

/**
 * Implementation of {@link ITransmissionService} that provides database-backed
 * transmission management using JOOQ for database operations.
 *
 * <p>This service handles all CRUD operations for transmissions and importer transmissions,
 * including querying, inserting, updating status, changing priority, and canceling transmissions.
 * All operations are performed within a specific database schema context.
 *
 * @author CTO SUDO
 */
public class TransmissionService implements ITransmissionService {

  /** The JOOQ DSL context for database operations */
  private final DSLContext context;
  /** The server URL for generating transmission links */
  private final String serverUrl;
  /** The web context path for generating transmission links */
  private final String webContextPath;

  /**
   * Creates a new TransmissionService instance.
   *
   * @param context the JOOQ DSL context for database operations
   * @param serverUrl the server URL for generating transmission REST links
   * @param webContextPath the web context path for generating transmission REST links
   */
  public TransmissionService(DSLContext context, String serverUrl,
      String webContextPath) {
    this.context = context;
    this.webContextPath = webContextPath;
    this.serverUrl = serverUrl;
  }

  private ITransmission parseStatusFromRecord(Record record) throws ParseException {
    ITransmission ts = new Transmission();
    if (record.getValue("transmissionid") != null) {
      ts.setTransmissionId(record.getValue("transmissionid").toString(), serverUrl, webContextPath);
    } else {
      ts.setTransmissionId("", serverUrl, webContextPath);
    }
    if (record.getValue("status") != null) {
      ts.setStatus(TransmissionStatusEnum.getEnumByName(record.getValue("status").toString()));
    } else {
      ts.setStatus(TransmissionStatusEnum.ERROR);
    }
    if (record.getValue("substatus") != null) {
      ts.setSubStatus(
          TransmissionSubStatusEnum.getEnumByName(record.getValue("substatus").toString()));
    } else {
      ts.setSubStatus(
          TransmissionSubStatusEnum.ERROR);
    }
    if (record.getValue("project") != null) {
      ts.setProject(record.getValue("project").toString());
    } else {
      ts.setProject("No project not found.");
    }
    if (record.getValue("system") != null) {
      ts.setTargetSystem(record.getValue("system").toString());
    } else {
      ts.setTargetSystem("No system found.");
    }
    if (record.getValue("priority") != null) {
      ts.setPriority(Integer.parseInt(record.getValue("priority").toString()));
    } else {
      ts.setPriority(0);
    }
    if (record.getValue("clientid") != null) {
      ts.setClientId(record.getValue("clientid").toString());
    } else {
      ts.setClientId("");
    }
    if (record.getValue("dd") != null) {
      ts.setDd(record.getValue("dd").toString());
    } else {
      ts.setDd("");
    }
    if (record.getValue("date") != null) {
      try{
      DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
      ts.setDate(LocalDateTime.parse(record.getValue("date").toString(),dtf));
      }
      catch(DateTimeParseException e){
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        ts.setDate(LocalDateTime.parse(record.getValue("date").toString().split("\\.")[0],dtf));
      }
    } else {
      ts.setDate(null);
    }
    return ts;
  }

  private ImporterTransmission parseStatusFromRecordForImporter(Record record)
      throws ParseException {
    ImporterTransmission ts = new ImporterTransmission();
    if (record.getValue("transmissionid") != null) {
      ts.setTransmissionId(record.getValue("transmissionid").toString());
    } else {
      ts.setTransmissionId("");
    }
    if (record.getValue("status") != null) {
      ts.setStatus(TransmissionStatusEnum.getEnumByName(record.getValue("status").toString()));
    } else {
      ts.setStatus(TransmissionStatusEnum.ERROR);
    }
    if (record.getValue("substatus") != null) {
      ts.setSubStatus(
          TransmissionSubStatusEnum.getEnumByName(record.getValue("substatus").toString()));
    } else {
      ts.setSubStatus(
          TransmissionSubStatusEnum.ERROR);
    }
    if (record.getValue("project") != null) {
      ts.setProject(record.getValue("project").toString());
    } else {
      ts.setProject("No project found.");
    }
    if (record.getValue("system") != null) {
      ts.setTargetSystem(record.getValue("system").toString());
    } else {
      ts.setTargetSystem("No system found.");
    }
    if (record.getValue("dd") != null) {
      ts.setDd(record.getValue("dd").toString());
    } else {
      ts.setDd(null);
    }
    if (record.getValue("priority") != null) {
      ts.setPriority(Integer.parseInt(record.getValue("priority").toString()));
    } else {
      ts.setPriority(0);
    }
    if (record.getValue("date") != null) {
      String date = record.getValue("date").toString();
      String shortDate =date.split("\\.")[0];
      try{
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        ts.setDate(LocalDateTime.parse(shortDate,dtf));
      }
      catch(DateTimeParseException e){
       try{
         DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
         ts.setDate(LocalDateTime.parse(record.getValue("date").toString(),dtf));
       }
       catch(DateTimeParseException e2){
         DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSS");
         ts.setDate(LocalDateTime.parse(record.getValue("date").toString(),dtf));
       }
      }
    }
    if (record.getValue("aeskey") != null) {
      ts.setAesKey(record.getValue("aeskey").toString());
    } else {
      ts.setAesKey("");
    }
    if (record.getValue("numberoffiles") != null) {
      ts.setNumberOfFiles(Integer.parseInt(record.getValue("numberoffiles").toString()));
    } else {
      ts.setNumberOfFiles(0);
    }
    if (record.getValue("filename") != null) {
      ts.setFilename(record.getValue("filename").toString());
    } else {
      ts.setFilename("");
    }
    if (record.getValue("clientid") != null) {
      ts.setClientId(record.getValue("clientid").toString());
    } else {
      ts.setClientId("");
    }
    return ts;
  }

  @Override
  public List<ImporterTransmission> getAllImporterTransmissions(String schema)
      throws ParseException {
    return getAllImporterTransmissions(schema, null, null, null, null);
  }

  @Override
  public List<ITransmission> getAllTransmissions(String schema) throws ParseException {
    return getAllTransmissions(schema, null, null, null, null);
  }

  @Override
  public ITransmission insertImporterTransmission(String schema, String transmissionId,
      String aesKey, String filename, String org,
      String system, String dd, Integer numberOfFiles, Integer priority, String clientId)
      throws ParseException {
    Result r = context.insertInto(DSL.table(schema + ".transmission"))
        .set(DSL.field("transmissionid"), transmissionId)
        .set(DSL.field("status"), TransmissionStatusEnum.WAITING.name())
        .set(DSL.field("substatus"), TransmissionSubStatusEnum.JSON_DATA.name())
        .set(DSL.field("aesKey"), aesKey)
        .set(DSL.field("filename"), filename)
        .set(DSL.field("numberoffiles"), numberOfFiles)
        .set(DSL.field("clientid"), clientId)
        .set(DSL.field("project"), org)
        .set(DSL.field("system"), system)
        .set(DSL.field("priority"), priority)
        .set(DSL.field("dd"),dd)
        .returning(DSL.field("transmissionid")).fetch();
    transmissionId = r.getValues("transmissionid").get(0).toString();
    return getSingle(schema, transmissionId);
  }

  @Override
  public List<ImporterTransmission> getAllImporterTransmissions(String schema,
      String org, String system,
      TransmissionStatusEnum status, Boolean active) throws ParseException {
    List<ImporterTransmission> list = new ArrayList<>();
    SelectQuery query = context.selectQuery();
    query.addFrom(DSL.table(schema + ".transmission"));
    if (org != null) {
      query.addConditions(DSL.field("project").like(org));
    }
    if (system != null) {
      query.addConditions(DSL.field("system").like(system));
    }
    if (active != null && active) {
      query.addConditions(DSL.field("status").like(TransmissionStatusEnum.PROCESSING.name())
          .or(DSL.field("status").like(TransmissionStatusEnum.WAITING.name())));
    }
    if (status != null) {
      query.addConditions(DSL.field("status").like(status.name()));
    }
    Result<Record> result = query.fetch();
    for (Record r : result) {
      ImporterTransmission ts = parseStatusFromRecordForImporter(r);
      list.add(ts);
    }
    return list;
  }

  @Override
  public List<ITransmission> getAllTransmissions(String schema, String org,
      String system,
      TransmissionStatusEnum status, Boolean active) throws ParseException {
    List<ITransmission> list = new ArrayList<>();
    SelectQuery query = context.selectQuery();
    query.addFrom(DSL.table(schema + ".transmission"));
    if (org != null) {
      query.addConditions(DSL.field("project").like(org));
    }
    if (system != null) {
      query.addConditions(DSL.field("system").like(system));
    }
    if (active != null && active) {
      query.addConditions(DSL.field("status").like(TransmissionStatusEnum.PROCESSING.name())
          .or(DSL.field("status").like(TransmissionStatusEnum.WAITING.name())));
    }
    if (status != null) {
      query.addConditions(DSL.field("status").like(status.name()));
    }
    Result<Record> result = query.fetch();
    for (Record r : result) {
      ITransmission ts = parseStatusFromRecord(r);
      list.add(ts);
    }
    return list;
  }

  @Override
  public ITransmission getSingle(String schema, String transmissionId)
      throws ParseException, NoDataFoundException {

    Record record = context.select().from(schema + ".transmission")
        .where("transmissionid = '" + transmissionId + "'").fetchSingle();
    return parseStatusFromRecord(record);
  }

  @Override
  public ImporterTransmission getSingleImporterTransmission(String schema, String transmissionId)
      throws ParseException, NoDataFoundException {

    Record record = context.select().from(schema + ".transmission")
        .where("transmissionid = '" + transmissionId + "'").fetchSingle();
    return parseStatusFromRecordForImporter(record);
  }

  @Override
  public ITransmission insertTransmission(String schema, String org, String system, String dd,
      String client)
      throws ParseException, ESRException {
    return insertTransmission(schema, TransmissionStatusEnum.WAITING,
        TransmissionSubStatusEnum.WAITING,
        org, system, dd, 0, client);
  }

  @Override
  public ITransmission insertTransmission(String schema, String org, String system, String dd,
      Integer priority, String client) throws ParseException, ESRException {
    return insertTransmission(schema, TransmissionStatusEnum.WAITING,
        TransmissionSubStatusEnum.WAITING,
        org, system, dd, priority, client);
  }

  @Override
  public ITransmission insertTransmission(String schema, TransmissionStatusEnum transmissionStatus,
      TransmissionSubStatusEnum transmissionSubStatusEnum, String org,
      String system, String dd, String client) throws ParseException, ESRException {
    return insertTransmission(schema, transmissionStatus, transmissionSubStatusEnum, org, system, dd,
        0, client);
  }

  @Override
  public ITransmission insertTransmission(String schema, TransmissionStatusEnum transmissionStatus,
      TransmissionSubStatusEnum transmissionSubStatusEnum, String org,
      String system, String dd, Integer priority, String client) throws ParseException, ESRException {
    Result r = context.insertInto(DSL.table(schema + ".transmission"))
        .set(DSL.field("status"), transmissionStatus.name())
        .set(DSL.field("substatus"), transmissionSubStatusEnum.name())
        .set(DSL.field("system"), system)
        .set(DSL.field("priority"), priority)
        .set(DSL.field("clientid"), client)
        .set(DSL.field("dd"),dd)
        .set(DSL.field("project"), org).returning(DSL.field("transmissionid")).fetch();
    String transmissionId = r.getValues("transmissionid").get(0).toString();
    return getSingle(schema, transmissionId);
  }

  @Override
  public ITransmission insertTransmissionWithId(String schema, String TransmissionId,
      String org, String system, String dd, Integer priority, String client)
      throws ParseException {
    Result r = context.insertInto(DSL.table(schema + ".transmission"))
        .set(DSL.field("transmissionid"), TransmissionId)
        .set(DSL.field("status"), TransmissionStatusEnum.WAITING.name())
        .set(DSL.field("substatus"), TransmissionStatusEnum.WAITING.name())
        .set(DSL.field("system"), system)
        .set(DSL.field("priority"), priority)
        .set(DSL.field("clientid"), client)
        .set(DSL.field("dd"),dd)
        .set(DSL.field("project"), org).returning(DSL.field("transmissionid")).fetch();
    String transmissionId = r.getValues("transmissionid").get(0).toString();
    return getSingle(schema, transmissionId);
  }

  @Override
  public void deleteTransmission(String schema, ITransmission targetTransmission) {
    DeleteQuery query = context.deleteQuery(DSL.table(schema + ".transmission"));
    query.addConditions(
        DSL.field("transmissionid").like(targetTransmission.getTransmissionId()));
    query.execute();
  }

  @Override
  public ITransmission cancelTransmission(String schema, ITransmission targetTransmission)
      throws ParseException {
    UpdateQuery query = context.updateQuery(DSL.table(schema + ".transmission"));
    query.addConditions(
        DSL.field("transmissionid").like(targetTransmission.getTransmissionId()));
    query.addValue(DSL.field("status"), TransmissionStatusEnum.CANCELED.name());
    query.execute();
    return getSingle(schema, targetTransmission.getTransmissionId());
  }

  @Override
  public ITransmission changePriority(String schema, ITransmission targetTransmission,
      Integer priority,
      boolean replace,
      boolean add, boolean minus) throws ParseException {
    UpdateQuery query = context.updateQuery(DSL.table(schema + ".transmission"));
    query.addConditions(
        DSL.field("transmissionid").like(targetTransmission.getTransmissionId()));
    if (replace) {
      query.addValue(DSL.field("priority"), priority);
    } else if (add) {
      query.addValue(DSL.field("priority"), targetTransmission.getPriority() + priority);
    } else if (minus) {
      query.addValue(DSL.field("priority"), targetTransmission.getPriority() - priority);
    }
    query.execute();
    return getSingle(schema, targetTransmission.getTransmissionId());
  }

  @Override
  public ITransmission changeStatus(String schema, ITransmission targetTransmission,
      TransmissionStatusEnum transmissionStatus) throws ParseException {
    UpdateQuery query = context.updateQuery(DSL.table(schema + ".transmission"));
    query.addConditions(
        DSL.field("transmissionid").like(targetTransmission.getTransmissionId()));
    query.addValue(DSL.field("status"), transmissionStatus.name());
    query.addValue(DSL.field("date"), Timestamp.valueOf(LocalDateTime.now()));
    query.execute();
    return getSingle(schema, targetTransmission.getTransmissionId());
  }

  @Override
  public boolean changeStatusBetweenDates(String schema, String project, String system,
      LocalDateTime start, LocalDateTime end,
      TransmissionStatusEnum transmissionStatus) {
    UpdateQuery query = context.updateQuery(DSL.table(schema + ".transmission"));
    query.addConditions(
        DSL.field("system").like(system));
    query.addConditions(
        DSL.field("project").like(project));
    query.addConditions(
        DSL.field("date").between(start, end));
    query.addValue(DSL.field("status"), transmissionStatus.name());
    query.execute();
    return true;
  }

  @Override
  public ImporterTransmission changeStatusForImporterTransmission(String schema,
      ImporterTransmission targetTransmission,
      TransmissionStatusEnum transmissionStatus) throws ParseException {
    UpdateQuery query = context.updateQuery(DSL.table(schema + ".transmission"));
    query.addConditions(
        DSL.field("transmissionid").like(targetTransmission.getTransmissionId()));
    query.addValue(DSL.field("status"), transmissionStatus.name());
    query.execute();
    return getSingleImporterTransmission(schema, targetTransmission.getTransmissionId());
  }

  @Override
  public ImporterTransmission changeSubStatusForImporterTransmission(String schema,
      ImporterTransmission targetTransmission,
      TransmissionSubStatusEnum transmissionStatus) throws ParseException {
    UpdateQuery query = context.updateQuery(DSL.table(schema + ".transmission"));
    query.addConditions(
        DSL.field("transmissionid").like(targetTransmission.getTransmissionId()));
    query.addValue(DSL.field("substatus"), transmissionStatus.name());
    query.execute();
    return getSingleImporterTransmission(schema, targetTransmission.getTransmissionId());
  }

  @Override
  public ITransmission changeSubStatus(String schema, ITransmission targetTransmission,
      TransmissionSubStatusEnum transmissionSubStatus) throws ParseException {
    UpdateQuery query = context.updateQuery(DSL.table(schema + ".transmission"));
    query.addConditions(
        DSL.field("transmissionid").like(targetTransmission.getTransmissionId()));
    query.addValue(DSL.field("substatus"), transmissionSubStatus.name());
    query.execute();
    return getSingle(schema, targetTransmission.getTransmissionId());
  }

  @Override
  public ITransmission getTransmissionWithHighestPriorityForSystem(String schema,
      String system)
      throws ESRException {
    try {
      List<ITransmission> waitingList = getAllTransmissions(schema, null, system,
          TransmissionStatusEnum.WAITING, false);
      if (waitingList != null && waitingList.size() <= 0) {
        return null;
      }
      ITransmission t = null;
      assert waitingList != null;
      for (ITransmission nextT : waitingList) {
        if (t == null) {
          t = nextT;
        } else if (t.getPriority() < nextT.getPriority() || (
            t.getPriority().equals(nextT.getPriority())
                && t.getDate().isBefore(nextT.getDate()))) {
          t = nextT;
        }
      }
      return t;
    } catch (Exception e) {
      throw new ESRException("An error occured while reading Transmissions from Database");
    }
  }

  @Override
  public ITransmission getTransmissionWithHighestPriority(String schema)
      throws ESRException {
    try {
      List<ITransmission> waitingList = getAllTransmissions(schema, null, null,
          TransmissionStatusEnum.WAITING, false);
      if (waitingList != null && waitingList.size() <= 0) {
        return null;
      }
      ITransmission t = null;
      assert waitingList != null;
      for (ITransmission nextT : waitingList) {
        if (t == null) {
          t = nextT;
        } else if (t.getPriority() < nextT.getPriority() || (
            t.getPriority().equals(nextT.getPriority())
                && t.getDate().isBefore(nextT.getDate()))) {
          t = nextT;
        }
      }
      return t;
    } catch (Exception e) {
      throw new ESRException("An error occured while reading Transmissions from Database");
    }
  }

  public ImporterTransmission getImporterTransmissionWithHighestPriorityForSystem(String schema,
      String system)
      throws ESRException {
    try {
      List<ImporterTransmission> waitingList = getAllImporterTransmissions(schema, null, system,
          TransmissionStatusEnum.WAITING, false);
      if (waitingList != null && waitingList.size() <= 0) {
        return null;
      }
      ImporterTransmission t = null;
      assert waitingList != null;
      for (ImporterTransmission nextT : waitingList) {
        if (t == null) {
          t = nextT;
        } else if (t.getPriority() < nextT.getPriority() || (
            t.getPriority().equals(nextT.getPriority())
                && t.getDate().isBefore(nextT.getDate()))) {
          t = nextT;
        }
      }
      return t;
    } catch (Exception e) {
      throw new ESRException("An error occured while reading Transmissions from Database");
    }
  }

  public boolean isOneProcessing(String schema) {
    try {
      context.select().from(schema + ".transmission")
          .where("status = 'PROCESSING'").fetchSingle();
      return true;
    } catch (NoDataFoundException e) {
      return false;
    }

  }
}
