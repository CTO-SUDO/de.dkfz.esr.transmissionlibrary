

package de.dkfz.esr.transmissionlibrary.rest;


import java.net.URI;
import javax.ws.rs.core.UriInfo;

/**
 * Utility class for building REST resource URIs.
 * Provides helper methods to construct URIs for REST endpoints based on resource classes.
 *
 * @author CTO SUDO
 */
public class ResourceUriBuilder {

  /**
   * Creates a URI for a REST resource class.
   *
   * @param resourcesClass the resource class
   * @param uriInfo the URI information from the request context
   * @return the constructed URI
   */
  public URI createResourceUri(Class<?> resourcesClass, UriInfo uriInfo) {
    return uriInfo.getBaseUriBuilder().path(resourcesClass).build();
  }

  /**
   * Creates a URI for a REST resource method with an ID parameter.
   *
   * @param resourcesClass the resource class
   * @param method the method name
   * @param id the resource ID
   * @param uriInfo the URI information from the request context
   * @return the constructed URI
   */
  public URI createResourceUri(Class<?> resourcesClass, String method, long id, UriInfo uriInfo) {
    return uriInfo.getBaseUriBuilder().path(resourcesClass).path(resourcesClass, method).build(id);
  }
}
