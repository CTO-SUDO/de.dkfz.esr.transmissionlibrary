package de.dkfz.esr.transmissionlibrary.transmission.json;


import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.transmissionlibrary.transmission.ITransmissionCall;
import javax.ws.rs.core.Response;

/**
 * Response wrapper class for transmission operations.
 * Contains the response data, transmission ID, HTTP status, error information, and optional comment.
 *
 * <p>This class is used to wrap transmission data when receiving REST API responses.
 * It implements {@link ITransmissionCall} and extends {@link GsonClass} for JSON serialization.
 *
 * @param <T> the type of the response payload (typically a Transmission or related type)
 * @author CTO SUDO
 */
public class TransmissionResponse<T> extends GsonClass implements ITransmissionCall<T> {

  private String TransmissionId;
  private String error;
  private Response.Status httpStatus;
  private T response;
  private String _comment;
  private String apiKey;

  @Override
  public String getApiKey() {
    return apiKey;
  }

  @Override
  public void setApiKey(String apiKey) {
    this.apiKey = apiKey;
  }

  @Override
  public String get_comment() {
    return _comment;
  }

  @Override
  public void set_comment(String _comment) {
    this._comment = _comment;
  }

  @Override
  public String getTransmissionId() {
    return TransmissionId;
  }

  @Override
  public void setTransmissionId(String transmissionId) {
    TransmissionId = transmissionId;
  }

  public String getError() {
    return error;
  }

  public void setError(String error) {
    this.error = error;
  }

  public Response.Status getHttpStatus() {
    return httpStatus;
  }

  public void setHttpStatus(Response.Status httpStatus) {
    this.httpStatus = httpStatus;
  }

  public T getResponse() {
    return response;
  }

  public void setResponse(T response) {
    this.response = response;
  }
}
