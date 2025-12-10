

package de.dkfz.esr.transmissionlibrary.utility;


import com.thoughtworks.xstream.XStream;
import de.dkfz.esr.transmissionlibrary.transmission.json.TransmissionResponse;
import java.util.HashMap;
import java.util.Map;
import javax.ws.rs.core.Response;

public class RestServiceHelper {

  private static RestServiceHelper instance;

  private RestServiceHelper() {
  }

  public static RestServiceHelper get() {
    if (instance == null) {
      instance = new RestServiceHelper();
    }
    return instance;
  }

  public Map<String, String> getVersionJson(String version) {
    Map<String, String> versionMap = new HashMap<>();
    versionMap.put("version", version);
    return versionMap;
  }

  public String getVersionXML(String version) {
    Map<String, String> versionMap = new HashMap<>();
    versionMap.put("version", version);
    XStream magicApi = new XStream();
    magicApi.registerConverter(new MapEntryConverter());
    magicApi.alias("version", Map.class);
    String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n";
    xml += magicApi.toXML(versionMap);
    return xml;
  }

  public <T> TransmissionResponse<T> getAcceptedTransmissionResponse(
      String transmissionId, String apiKey, T object) {
    TransmissionResponse<T> tRes = new TransmissionResponse<>();
    tRes.setHttpStatus(Response.Status.ACCEPTED);
    tRes.setTransmissionId(transmissionId);
    tRes.set_comment("Request accepted");
    tRes.setResponse(object);
    tRes.setApiKey(apiKey);
    return tRes;
  }
}
