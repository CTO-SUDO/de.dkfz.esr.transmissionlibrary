

package de.dkfz.esr.transmissionlibrary.healthCheck;


import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for errorMessage complex type.
 *
 * <p>The following schema fragment specifies the expected content contained within this class.
 *
 * <pre>
 * &lt;complexType name="errorMessage"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="definition" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="designation" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="language" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "errorMessage", propOrder = {
    "definition",
    "designation",
    "language"
})
public class HealthCheckErrorMessage {

  protected String definition;
  protected String designation;
  protected String language;

  /**
   * Gets the value of the definition property.
   *
   * @return possible object is {@link String }
   */
  public String getDefinition() {
    return definition;
  }

  /**
   * Sets the value of the definition property.
   *
   * @param value allowed object is {@link String }
   */
  public void setDefinition(String value) {
    this.definition = value;
  }

  /**
   * Gets the value of the designation property.
   *
   * @return possible object is {@link String }
   */
  public String getDesignation() {
    return designation;
  }

  /**
   * Sets the value of the designation property.
   *
   * @param value allowed object is {@link String }
   */
  public void setDesignation(String value) {
    this.designation = value;
  }

  /**
   * Gets the value of the language property.
   *
   * @return possible object is {@link String }
   */
  public String getLanguage() {
    return language;
  }

  /**
   * Sets the value of the language property.
   *
   * @param value allowed object is {@link String }
   */
  public void setLanguage(String value) {
    this.language = value;
  }

}
