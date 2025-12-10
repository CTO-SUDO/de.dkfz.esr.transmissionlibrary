package de.dkfz.esr.transmissionlibrary.transmission;


import de.dkfz.esr.transmissionlibrary.exceptions.ESRException;
import java.sql.Connection;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.jooq.DSLContext;
import org.jooq.Record;
import org.jooq.Result;
import org.jooq.SelectQuery;
import org.jooq.impl.DSL;
import org.quartz.Scheduler;
import org.quartz.SchedulerFactory;

/**
 * Abstract base class for transmission schedulers.
 * Provides common functionality for creating and recreating schedules from database information.
 *
 * <p>This class implements the {@link ITransmissionScheduler} interface and provides
 * helper methods for parsing schedule information from database records.
 *
 * @author CTO SUDO
 */
public abstract class ATransmissionScheduler implements ITransmissionScheduler {

  public void recreateSchedulesFromDatabase(SchedulerFactory factory, Connection con)
      throws ESRException {
    try {
      Collection<Scheduler> sched = factory.getAllSchedulers();
      for (Scheduler s : sched) {
        s.clear();
      }
      createSchedulesFromDatabase(factory, con);
    } catch (Exception e) {
      throw new ESRException("Error while creating schedules.", e);
    }
  }

  protected List<ScheduleInfo> getSchedulesFromDatabase(String schema, DSLContext con)
      throws ParseException {
    List<ScheduleInfo> list = new ArrayList<>();
    SelectQuery<Record> query = con.selectQuery();
    query.addFrom(DSL.table(schema + ".scheduler"));
    Result<Record> result = query.fetch();
    for (Record r : result) {
      ScheduleInfo ts = parseSschedulerFromRecord(r);
      list.add(ts);
    }
    return list;
  }

  protected ScheduleInfo parseSschedulerFromRecord(Record record) throws ParseException {
    ScheduleInfo si = new ScheduleInfo();
    si.setSchedulerId(Integer.parseInt(record.getValue("schedulerid").toString()));
      DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
      si.setDate(LocalDateTime.parse(record.getValue("date").toString().subSequence(0,"yyyy-MM-dd HH:mm:ss".length()),dtf));
    Integer month = record.getValue("month") == null ? null
        : Integer.parseInt(record.getValue("month").toString());
    si.setMonth(month);
    Integer dayofweek = record.getValue("dayofweek") == null ? null
        : Integer.parseInt(record.getValue("dayofweek").toString());
    si.setDayofweek(dayofweek);
    Integer dayofmonth = record.getValue("dayofmonth") == null ? null
        : Integer.parseInt(record.getValue("dayofmonth").toString());
    si.setDayofmonth(dayofmonth);
    Integer hour = record.getValue("hour") == null ? null
        : Integer.parseInt(record.getValue("hour").toString());
    si.setHour(hour);
    Integer minute = record.getValue("minute") == null ? null
        : Integer.parseInt(record.getValue("minute").toString());
    si.setMinute(minute);
    Integer second = record.getValue("second") == null ? null
        : Integer.parseInt(record.getValue("second").toString());
    si.setSecond(second);
    Integer year = record.getValue("year") == null ? null
        : Integer.parseInt(record.getValue("year").toString());
    si.setYear(year);
    String systemid = record.getValue("systemid") == null ? null
        : record.getValue("systemid").toString();
    si.setSystem(systemid);
    return si;
  }
}
