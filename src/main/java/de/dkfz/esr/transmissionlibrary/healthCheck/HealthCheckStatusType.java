

package de.dkfz.esr.transmissionlibrary.healthCheck;


import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for statusType.
 *
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="statusType"&gt;
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&gt;
 *     &lt;enumeration value="OK"/&gt;
 *     &lt;enumeration value="Validation OK"/&gt;
 *     &lt;enumeration value="Validation Error"/&gt;
 *     &lt;enumeration value="General Error"/&gt;
 *     &lt;enumeration value="I/O Error"/&gt;
 *     &lt;enumeration value="Encrypting Error"/&gt;
 *     &lt;enumeration value="Health Check Error"/&gt;
 *   &lt;/restriction&gt;
 * &lt;/simpleType&gt;
 * </pre>
 */
@XmlType(name = "statusType")
@XmlEnum
public enum HealthCheckStatusType {

  OK("OK"),
  @XmlEnumValue("Validation OK")
  VALIDATION_OK("Validation OK"),
  @XmlEnumValue("Validation Error")
  VALIDATION_ERROR("Validation Error"),
  @XmlEnumValue("General Error")
  GENERAL_ERROR("General Error"),
  @XmlEnumValue("I/O Error")
  IO_ERROR("I/O Error"),
  @XmlEnumValue("Encrypting Error")
  ENCRYPTING_ERROR("Encrypting Error"),
  @XmlEnumValue("Health Check Error")
  HEALTH_CHECK_ERROR("Health Check Error");
  private final String value;

  HealthCheckStatusType(String v) {
    value = v;
  }

  public static HealthCheckStatusType fromValue(String v) {
    for (HealthCheckStatusType c : HealthCheckStatusType.values()) {
      if (c.value.equals(v)) {
        return c;
      }
    }
    throw new IllegalArgumentException(v);
  }

  public String value() {
    return value;
  }

}

