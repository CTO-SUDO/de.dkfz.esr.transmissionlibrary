package de.dkfz.esr.transmissionlibrary.transmission.json;


import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class PatientResponse<T> {

  protected String pid;
  protected String pidtype;
  protected T values;

  public String getPid() {
    return pid;
  }

  public void setPid(String pid) {
    this.pid = pid;
  }

  public String getPidtype() {
    return pidtype;
  }

  public void setPidtype(String pidtype) {
    this.pidtype = pidtype;
  }

  public T getValues() {
    return values;
  }

  public void setValues(T values) {
    this.values = values;
  }

  public String toJSON() {
    Gson gson = new GsonBuilder().serializeNulls().disableHtmlEscaping().create();
    return gson.toJson(this);
  }
}
