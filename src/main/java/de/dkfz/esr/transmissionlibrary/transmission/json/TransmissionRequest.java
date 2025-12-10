package de.dkfz.esr.transmissionlibrary.transmission.json;


import de.dkfz.esr.transmissionlibrary.transmission.ITransmissionCall;
import de.dkfz.esr.json_library.GsonClass;

/**
 * Request wrapper class for transmission operations.
 * Contains the transmission object, transmission ID, API key, and optional comment.
 *
 * <p>This class is used to wrap transmission data when sending REST API requests.
 * It implements {@link ITransmissionCall} and extends {@link GsonClass} for JSON serialization.
 *
 * @param <T> the type of the request payload (typically a Transmission or related type)
 * @author CTO SUDO
 */
public class TransmissionRequest<T> extends GsonClass implements ITransmissionCall<T> {

  private String _comment;
  private T request;
  private String transmissionId;
  private String apiKey;

  public TransmissionRequest() {
  }

  public TransmissionRequest(String transmissionId, T request, String comment) {
    setTransmissionId(transmissionId);
    setRequest(request);
    set_comment(comment);
  }

  public String getApiKey() {
    return apiKey;
  }

  public void setApiKey(String apiKey) {
    this.apiKey = apiKey;
  }

  @Override
  public String get_comment() {
    return _comment;
  }

  @Override
  public void set_comment(String comment) {
    this._comment = comment;
  }

  public T getRequest() {
    return request;
  }

  public void setRequest(T request) {
    this.request = request;
  }

  @Override
  public String getTransmissionId() {
    return transmissionId;
  }

  @Override
  public void setTransmissionId(String transmissionId) {
    this.transmissionId = transmissionId;
  }
}
