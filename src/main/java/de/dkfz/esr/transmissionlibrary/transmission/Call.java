package de.dkfz.esr.transmissionlibrary.transmission;


/**
 * Represents a REST API call descriptor with HATEOAS-style link information.
 * Contains the relationship type, URL, HTTP method, content type, and optional JSON payload.
 *
 * @author CTO SUDO
 */
public class Call {

  /** The relationship type of the link (e.g., "Transmission: 12345") */
  public String rel;
  /** The URL endpoint for the REST call */
  public String href;
  /** The content type (e.g., "application/json") */
  public String type;
  /** The HTTP method (e.g., "GET", "POST", "PATCH") */
  public String method;
  /** The JSON payload object for the request */
  public Object json;

  /**
   * Creates a new empty Call object.
   */
  public Call() {
  }

  /**
   * Creates a new Call object with all properties set.
   *
   * @param rel the relationship type
   * @param href the URL endpoint
   * @param type the content type
   * @param method the HTTP method
   * @param json the JSON payload object
   */
  public Call(String rel, String href, String type, String method, Object json) {
    setHref(href);
    setJson(json);
    setMethod(method);
    setRel(rel);
    setType(type);
  }

  /**
   * Gets the relationship type of the link.
   *
   * @return the relationship type
   */
  public String getRel() {
    return rel;
  }

  /**
   * Sets the relationship type of the link.
   *
   * @param rel the relationship type to set
   */
  public void setRel(String rel) {
    this.rel = rel;
  }

  /**
   * Gets the URL endpoint for the REST call.
   *
   * @return the URL endpoint
   */
  public String getHref() {
    return href;
  }

  /**
   * Sets the URL endpoint for the REST call.
   *
   * @param href the URL endpoint to set
   */
  public void setHref(String href) {
    this.href = href;
  }

  /**
   * Gets the content type.
   *
   * @return the content type
   */
  public String getType() {
    return type;
  }

  /**
   * Sets the content type.
   *
   * @param type the content type to set
   */
  public void setType(String type) {
    this.type = type;
  }

  /**
   * Gets the HTTP method.
   *
   * @return the HTTP method
   */
  public String getMethod() {
    return method;
  }

  /**
   * Sets the HTTP method.
   *
   * @param method the HTTP method to set
   */
  public void setMethod(String method) {
    this.method = method;
  }

  /**
   * Gets the JSON payload object.
   *
   * @return the JSON payload object
   */
  public Object getJson() {
    return json;
  }

  /**
   * Sets the JSON payload object.
   *
   * @param json the JSON payload object to set
   */
  public void setJson(Object json) {
    this.json = json;
  }
}
