

package de.dkfz.esr.transmissionlibrary.utility;


import de.dkfz.esr.transmissionlibrary.transmission.json.TransmissionResponse;
import de.dkfz.esr.transmissionlibrary.enums.transmission.TransmissionStatusEnum;
import javax.ws.rs.core.Response;

public class RestServiceUtilitis {

  public static Response handleTransmissionError(Exception eAll, Response.Status status,
      String transmissionId) {
    TransmissionResponse response = new TransmissionResponse();
    response.setError(eAll.getMessage());
    response.setTransmissionId(transmissionId);
    response.setHttpStatus(status);
    response.set_comment("An error occured. Please try again or contact the administrator.");
    return Response.status(status).entity(response).build();
  }

  public static Response handleTransmissionError(String message, Response.Status status,
      String transmissionId) {
    TransmissionResponse response = new TransmissionResponse();
    response.setError(message);
    response.setTransmissionId(transmissionId);
    response.setHttpStatus(status);
    response.set_comment("An error occured. Please try again or contact the administrator.");
    return Response.status(status).entity(response).build();
  }

  public static TransmissionStatusEnum checkStatus(String status) {
    try {
      TransmissionStatusEnum s = TransmissionStatusEnum.getEnumByName(status);
      return s;
    } catch (IllegalArgumentException e) {
      return null;
    }
  }

  public static Response noStatusFound(String transmissionId) {
    TransmissionResponse tr = createResponse("Status not valid", Response.Status.NOT_FOUND,
        transmissionId);
    return Response.status(Response.Status.NOT_FOUND).entity(tr).build();
  }

  public static Response noOrganisationFound(String transmissionId) {
    TransmissionResponse tr = createResponse("Organisation not valid", Response.Status.NOT_FOUND,
        transmissionId);
    return Response.status(Response.Status.NOT_FOUND).entity(tr).build();
  }

  private static TransmissionResponse createResponse(String error, Response.Status status,
      String transmissionId) {
    TransmissionResponse tr = new TransmissionResponse();
    tr.setError(error);
    tr.setHttpStatus(status);
    tr.setTransmissionId(transmissionId);
    return tr;
  }

  public static Response noSystemFound(String transmissionId, String url) {
    TransmissionResponse tr = createResponse("System Id not valid", Response.Status.NOT_FOUND,
        transmissionId);
    tr.set_comment(
        "Please check the url '" + url + "/api/systems"
            + "' for an overview of all system Id's.");
    return Response.status(Response.Status.NOT_FOUND).entity(tr).build();
  }
}
