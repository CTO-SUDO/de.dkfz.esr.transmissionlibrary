

package de.dkfz.esr.transmissionlibrary.transmission.json;


import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class PatientRequest {

  protected String pid;
  protected String pidtype;
  protected String date;
  protected Boolean refresh;
  protected String user;

  public Boolean getRefresh() {
    return refresh;
  }

  public void setRefresh(Boolean refresh) {
    this.refresh = refresh;
  }

  public String getUser() {
    return user;
  }

  public void setUser(String user) {
    this.user = user;
  }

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

  public String getDate() {
    return date;
  }

  public void setDate(String date) {
    this.date = date;
  }

  public String toJSON() {
    Gson gson = new GsonBuilder().serializeNulls().disableHtmlEscaping().create();
    return gson.toJson(this);
  }
}
