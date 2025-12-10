package de.dkfz.esr.transmissionlibrary.transmission;


import de.dkfz.esr.transmissionlibrary.transmission.json.TransmissionResponse;
import de.dkfz.esr.transmissionlibrary.enums.transmission.TransmissionStatusEnum;
import javax.ws.rs.core.Response;

public class RestServiceUtilitis {

  public static Response handleTransmissionError(Exception eAll, Response.Status status,
      String transmissionId, String apiKey) {
    TransmissionResponse response = new TransmissionResponse();
    response.setError(eAll.toString());
    response.setTransmissionId(transmissionId);
    response.setHttpStatus(status);
    response.setApiKey(apiKey);
    response.set_comment("An error occured. Please try again or contact the administrator.");
    return Response.status(status).entity(response).build();
  }

  public static Response handleTransmissionError(String message, Response.Status status,
      String transmissionId, String apiKey) {
    TransmissionResponse response = new TransmissionResponse();
    response.setError(message);
    response.setTransmissionId(transmissionId);
    response.setHttpStatus(status);
    response.setApiKey(apiKey);
    response.set_comment("An error occured. Please try again or contact the administrator.");
    return Response.status(status).entity(response).build();
  }

  public static Response handleTransmissionError(String message, Response.Status status,
      String transmissionId, String comment, String apiKey) {
    TransmissionResponse response = new TransmissionResponse();
    response.setError(message);
    response.setTransmissionId(transmissionId);
    response.setHttpStatus(status);
    response.setApiKey(apiKey);
    response.set_comment(comment);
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

  public static Response noStatusFound(String transmissionId, String apiKey) {
    TransmissionResponse tr = new TransmissionResponse();
    tr.setError("Status not valid");
    tr.setHttpStatus(Response.Status.NOT_FOUND);
    tr.setTransmissionId(transmissionId);
    return Response.status(Response.Status.NOT_FOUND).entity(tr).build();
  }

  public static Response noOrganisationFound(String transmissionId, String apiKey) {
    TransmissionResponse tr = new TransmissionResponse();
    tr.setError("Organisation not valid");
    tr.setHttpStatus(Response.Status.NOT_FOUND);
    tr.setTransmissionId(transmissionId);
    return Response.status(Response.Status.NOT_FOUND).entity(tr).build();
  }

  public static Response noSystemFound(String transmissionId, String url, String apiKey) {
    TransmissionResponse tr = new TransmissionResponse();
    tr.setError("System Id not valid");
    tr.setHttpStatus(Response.Status.NOT_FOUND);
    tr.set_comment(
        "Please check the url '" + url + "/api/systems"
            + "' for an overview of all system Id's.");
    tr.setTransmissionId(transmissionId);
    return Response.status(Response.Status.NOT_FOUND).entity(tr).build();
  }
}
