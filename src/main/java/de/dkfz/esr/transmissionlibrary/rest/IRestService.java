package de.dkfz.esr.transmissionlibrary.rest;


import java.util.Map;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

/**
 * This interface have to be implemented by all DIS components, which should communicate with each
 * other. It represents a bunch of standardized methods to represent default actions like user
 * information or transmission handling.
 */
public interface IRestService {

  /**
   * The implementation of this method should return the version of the running software as json.
   *
   * @return a map with the key "version" and the value for the version number. The Map structure
   * just there to interpret the response as a json on client side.
   */
  @Path("/version")
  @GET
  @Produces(MediaType.APPLICATION_JSON)
  Map<String, String> versionJSON();

  /**
   * The implementation of this method should return the version of the running software as xml
   *
   * @return a string with their version number as xml format.
   */
  @Path("/version")
  @GET
  @Produces(MediaType.APPLICATION_XML)
  String versionXML();

  /**
   * The implementation of this method should return the schema of the json response files including
   * descriptions.
   *
   * @return a response with an ACCEPTED status and the structure of other JSON responses.
   */
  @Path("/responseSchema")
  @GET
  @Consumes({MediaType.APPLICATION_JSON})
  @Produces({MediaType.APPLICATION_JSON})
  Response getResponseSchema();

  /**
   * The implementation of this method should return the schema of the json request files including
   * descriptions.
   *
   * @return a response with an ACCEPTED status and the structure of other JSON requests.
   */
  @Path("/requestSchema")
  @GET
  @Produces({MediaType.APPLICATION_JSON})
  Response getRequestSchema();
}
