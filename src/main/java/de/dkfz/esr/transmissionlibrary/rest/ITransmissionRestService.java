package de.dkfz.esr.transmissionlibrary.rest;


import de.dkfz.esr.transmissionlibrary.transmission.json.Transmission;
import de.dkfz.esr.transmissionlibrary.transmission.json.TransmissionRequest;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.PATCH;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

public interface ITransmissionRestService extends IRestService {

  /**
   * The implementation of this method should return all transmissions of the software with their
   * status. If there is any error while reading or writing the statii, this method should return an
   * internal server error.
   *
   * @return a response with an ACCEPTED status and all statii in json format or a response with
   * INTERNAL_SERVER_ERROR status and no additional json.
   */
  @Path("/transmissions")
  @GET
  @Produces({MediaType.APPLICATION_JSON})
  Response getTransmissions();

  /**
   * The implementation of this method should return all transmissions of the software with their
   * status.
   * <p>
   * If the request contains a specific transmission ID, this method should only return information
   * to the submitted transmission.
   * <p>
   * If there is any error while reading or writing the statii, this method should return an
   * internal server error.
   * <p>
   * If there is an error in the TransmissionRequest, this method should return a response with
   * NOT_FOUND status and information about the error.
   *
   * @param transmissionRequest transmissionRequest with or without a specific transmission ID.
   * @return a response with an ACCEPTED and information to one or more transmissions or the statii
   * NOT_FOUND or INTERNAL_SERVER_ERROR with detailed information to the failures request.
   */
  @Path("/transmissions")
  @POST
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces({MediaType.APPLICATION_JSON})
  Response getTransmissions(TransmissionRequest<Transmission> transmissionRequest);

  /**
   * This method should enter a new transmission to schedule for the software and return a ACCEPTED
   * response with the detailed informations of the new transmission including her ID.
   * <p>
   * If the request is not well formed or there is no matching transmission, the method return a
   * BAD_REQUEST response.
   * <p>
   * If the insert failed in another way, the method should return a INTERNAL_SERVER_ERROR
   * response.
   *
   * @param transmissionRequest request with all needed information for a new transmission, for
   *                            example the status.
   * @return the new created transmission in an ACCEPTED response or if an error occures a
   * BAD_REQUEST or INTERNAL_SERVER_ERROR response.
   */
  @POST
  @Path("/transmissions/insert")
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces({MediaType.APPLICATION_JSON})
  Response insertTransmission(TransmissionRequest<Transmission> transmissionRequest);

  /**
   * Some transmissions contain a internal priority to manage the scheduling. This method should be
   * implemented to change this priority.
   * <p>
   * If the request is not well formed or there is no matching transmission, the method return a
   * BAD_REQUEST response.
   * <p>
   * If the change failed in another way, the method should return a INTERNAL_SERVER_ERROR
   * response.
   *
   * @param transmissionRequest request with the transmission to change and her new priority as
   *                            json.
   * @return the changed transmission in an ACCEPTED response or if an error occures a BAD_REQUEST
   * or INTERNAL_SERVER_ERROR response.
   */
  @PATCH
  @Path("/transmissions/priority")
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces({MediaType.APPLICATION_JSON})
  Response changeTransmissionPriority(TransmissionRequest<Transmission> transmissionRequest);

  /**
   * This method should remove a transmission from the internal saved transmissions of the
   * software.
   * <p>
   * If the request is not well formed or there is no matching transmission, the method return a
   * BAD_REQUEST response.
   * <p>
   * If the deletion failed in another way, the software have to return a INTERNAL_SERVER_ERROR
   * response.
   * <p>
   * If the transmission is running at the moment of the deletion. The software should return a
   * PROCESSING response and don't delete the transmission.
   *
   * @param transmissionRequest a TransmissionRequest with the transmission ID in json format.
   * @return the changed transmission within an ACCEPTED response or if an error occures a
   * PROCESSING, BAD_REQUEST or INTERNAL_SERVER_ERROR response.
   */
  @PATCH
  @Path("/transmissions/cancel")
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces({MediaType.APPLICATION_JSON})
  Response cancelTransmission(TransmissionRequest<Transmission> transmissionRequest);

  /**
   * This method should return all statii for the transmission with their description as xml.
   *
   * @return an string formated as xml with all possible statii.
   */
  @Path("/status")
  @GET
  @Produces(MediaType.APPLICATION_XML)
  String getAllStatusXML();

  /**
   * This method should return all statii for the transmission with their description as ACCEPTED
   * response with json.
   *
   * @return ACCEPTED response with json containing the statii.
   */
  @Path("/status")
  @GET
  @Produces(MediaType.APPLICATION_JSON)
  Response getAllStatusJSON();
}
