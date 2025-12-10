

package de.dkfz.esr.transmissionlibrary.healthCheck;


import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for anonymous complex type.
 *
 * <p>The following schema fragment specifies the expected content contained within this class.
 *
 * <pre>
 * &lt;complexType&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="status" maxOccurs="unbounded"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="type" type="{http://schema.mitro.dth.de/config/disTypes}statusType"/&gt;
 *                   &lt;element name="errorText" type="{http://schema.mitro.dth.de/config/disTypes}errorMessage" maxOccurs="unbounded" minOccurs="0"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "status"
})
@XmlRootElement(name = "de/dth/dis/transmission/healthCheck")
public class HealthCheck {

  @XmlElement(required = true)
  protected List<HealthCheck.Status> status;

  /**
   * Gets the value of the status property.
   *
   * <p>
   * This accessor method returns a reference to the live list, not a snapshot. Therefore any
   * modification you make to the returned list will be present inside the JAXB object. This is why
   * there is not a <CODE>set</CODE> method for the status property.
   *
   * <p>
   * For example, to add a new item, do as follows:
   * <pre>
   *    getStatus().add(newItem);
   * </pre>
   *
   *
   * <p>
   * Objects of the following type(s) are allowed in the list {@link HealthCheck.Status }
   */
  public List<HealthCheck.Status> getStatus() {
    if (status == null) {
      status = new ArrayList<HealthCheck.Status>();
    }
    return this.status;
  }


  /**
   * <p>Java class for anonymous complex type.
   *
   * <p>The following schema fragment specifies the expected content contained within this class.
   *
   * <pre>
   * &lt;complexType&gt;
   *   &lt;complexContent&gt;
   *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
   *       &lt;sequence&gt;
   *         &lt;element name="type" type="{http://schema.mitro.dth.de/config/disTypes}statusType"/&gt;
   *         &lt;element name="errorText" type="{http://schema.mitro.dth.de/config/disTypes}errorMessage" maxOccurs="unbounded" minOccurs="0"/&gt;
   *       &lt;/sequence&gt;
   *     &lt;/restriction&gt;
   *   &lt;/complexContent&gt;
   * &lt;/complexType&gt;
   * </pre>
   */
  @XmlAccessorType(XmlAccessType.FIELD)
  @XmlType(name = "", propOrder = {
      "type",
      "errorText"
  })
  public static class Status {

    @XmlElement(required = true)
    @XmlSchemaType(name = "string")
    protected HealthCheckStatusType type;
    protected List<HealthCheckErrorMessage> errorText;

    /**
     * Gets the value of the type property.
     *
     * @return possible object is {@link HealthCheckStatusType }
     */
    public HealthCheckStatusType getType() {
      return type;
    }

    /**
     * Sets the value of the type property.
     *
     * @param value allowed object is {@link HealthCheckStatusType }
     */
    public void setType(HealthCheckStatusType value) {
      this.type = value;
    }

    /**
     * Gets the value of the errorText property.
     *
     * <p>
     * This accessor method returns a reference to the live list, not a snapshot. Therefore any
     * modification you make to the returned list will be present inside the JAXB object. This is
     * why there is not a <CODE>set</CODE> method for the errorText property.
     *
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getErrorText().add(newItem);
     * </pre>
     *
     *
     * <p>
     * Objects of the following type(s) are allowed in the list {@link HealthCheckErrorMessage }
     */
    public List<HealthCheckErrorMessage> getErrorText() {
      if (errorText == null) {
        errorText = new ArrayList<HealthCheckErrorMessage>();
      }
      return this.errorText;
    }

  }

}

