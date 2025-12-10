
package de.dkfz.esr.transmissionlibrary.transmission;


import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import java.time.LocalDateTime;

/**
 * This class represents a single schedule with all relevant information to use a scheduler.
 * <p>
 * The fields are used for scheduling jobs. For example Cron or Quartz Jobs.
 */
public class ScheduleInfo {

  private Integer schedulerId;
  private String system;
  @JsonSerialize(using = LocalDateTimeSerializer.class)
  @JsonDeserialize(using = LocalDateTimeDeserializer.class)
  private LocalDateTime date;
  private Integer second;
  private Integer minute;
  private Integer hour;
  private Integer dayofweek;
  private Integer dayofmonth;
  private Integer month;
  private Integer year;

  /**
   * Constructs an empty scheduler.
   */
  public ScheduleInfo() {

  }

  /**
   * Constructs a scheduler and initialize all data fields with the param values.
   *
   * @param schedulerId Id for the scheduler
   * @param system      System for the scheduled task
   * @param date        Date of entry
   * @param second      Seconds of the schedule time
   * @param minute      Minute of the schedule time
   * @param hour        Hour of the schedule time
   * @param dayofweek   Day in the week of the schedule time
   * @param dayofmonth  Day in month of the schedule time
   * @param month       Month of the schedule time
   * @param year        Year of the schedule time
   */
  public ScheduleInfo(Integer schedulerId, String system, LocalDateTime date, Integer second,
      Integer minute, Integer hour, Integer dayofweek, Integer dayofmonth, Integer month,
      Integer year) {
    setSchedulerId(schedulerId);
    setDate(date);
    setMonth(month);
    setDayofweek(dayofweek);
    setHour(hour);
    setMinute(minute);
    setSecond(second);
    setYear(year);
    setSystem(system);
    setDayofmonth(dayofmonth);
  }

  /**
   * Return the day of month.
   *
   * @return number
   */
  public Integer getDayofmonth() {
    return dayofmonth;
  }

  /**
   * Set the day of month. The parameter have to be null or 1<= dayofmonth <=31
   *
   * @param dayofmonth Day of month
   */
  public void setDayofmonth(Integer dayofmonth) {
    assert (dayofmonth == null || (dayofmonth >= 1 && dayofmonth <= 31));
    this.dayofmonth = dayofmonth;
  }

  /**
   * Return the Id of the scheduler.
   *
   * @return Id.
   */
  public Integer getSchedulerId() {
    return schedulerId;
  }

  /**
   * Set the scheduler Id.
   *
   * @param schedulerId Id for the scheduler.
   */
  public void setSchedulerId(Integer schedulerId) {
    this.schedulerId = schedulerId;
  }

  /**
   * Return the system (taret or source) that is targeted by the scheduled job.
   *
   * @return SystemIdEnum.
   */
  public String getSystem() {
    return system;
  }

  /**
   * Set a system (source or target) that is targeted by the scheduled job.
   *
   * @param system SystemIdEnum.
   */
  public void setSystem(String system) {
    this.system = system;
  }

  /**
   * Return the creation date of the schedule.
   *
   * @return Date of schedule.
   */
  public LocalDateTime getDate() {
    return date;
  }

  /**
   * Set the date of the schedule.
   *
   * @param date Date for schedule.
   */
  public void setDate(LocalDateTime date) {
    this.date = date;
  }

  /**
   * Return the second for the schedule.
   *
   * @return Second.
   */
  public Integer getSecond() {
    return second;
  }

  /**
   * Set second. The parameter have to be null or 0<= second <=59
   *
   * @param second Second.
   */
  public void setSecond(Integer second) {
    assert (second == null || (second >= 0 && second <= 59));
    this.second = second;
  }

  /**
   * Return the minute for the schedule.
   *
   * @return Minute.
   */
  public Integer getMinute() {
    return minute;
  }

  /**
   * Set minute. The parameter have to be null or 0<= minute <=59
   *
   * @param minute Minutes.
   */
  public void setMinute(Integer minute) {
    assert (minute == null || (minute >= 0 && minute <= 59));
    this.minute = minute;
  }

  /**
   * Return the hour for the schedule.
   *
   * @return Hour.
   */
  public Integer getHour() {
    return hour;
  }

  /**
   * Set minutes. The parameter have to be null or 0<= hour <=23
   *
   * @param hour Hour.
   */
  public void setHour(Integer hour) {
    assert (hour == null || (hour >= 0 && hour <= 23));
    this.hour = hour;
  }

  /**
   * Return the day of the week for the schedule.
   *
   * @return Day of the week.
   */
  public Integer getDayofweek() {
    return dayofweek;
  }

  /**
   * Set day of the week. The parameter have to be null or 0<= dayofweek <=6
   *
   * @param dayofweek Day of the week.
   */
  public void setDayofweek(Integer dayofweek) {
    assert (dayofweek == null || (dayofweek >= 0 && dayofweek <= 6));
    this.dayofweek = dayofweek;
  }

  /**
   * Return the month for the schedule.
   *
   * @return month.
   */
  public Integer getMonth() {
    return month;
  }

  /**
   * Set month. The parameter have to be null or 1<= month <=12
   *
   * @param month Month.
   */
  public void setMonth(Integer month) {
    assert (month == null || (month >= 1 && month <= 12));
    this.month = month;
  }

  /**
   * Return the year for the schedule.
   *
   * @return Year.
   */
  public Integer getYear() {
    return year;
  }

  /**
   * Set year.
   *
   * @param year Year.
   */
  public void setYear(Integer year) {
    this.year = year;
  }
}
