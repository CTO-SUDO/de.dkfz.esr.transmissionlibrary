

package de.dkfz.esr.transmissionlibrary.transmission;


import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import de.dkfz.esr.json_library.GsonHelper;
import de.dkfz.esr.transmissionlibrary.enums.transmission.TransmissionStatusEnum;
import de.dkfz.esr.transmissionlibrary.enums.transmission.TransmissionSubStatusEnum;
import de.dkfz.esr.transmissionlibrary.exceptions.ESRException;
import de.dkfz.esr.transmissionlibrary.transmission.json.Transmission;
import de.dkfz.esr.transmissionlibrary.transmission.json.TransmissionRequest;
import de.dkfz.esr.transmissionlibrary.transmission.json.TransmissionResponse;
import de.dkfz.esr.transmissionlibrary.config.Proxy;
import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.LocalDateTime;
import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.Entity;
import javax.ws.rs.client.Invocation;
import javax.ws.rs.client.WebTarget;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import org.apache.http.client.utils.URIBuilder;
import org.glassfish.jersey.apache.connector.ApacheConnectorProvider;
import org.glassfish.jersey.client.ClientConfig;
import org.glassfish.jersey.client.ClientProperties;
import org.glassfish.jersey.client.RequestEntityProcessing;
import org.glassfish.jersey.jackson.internal.jackson.jaxrs.json.JacksonJsonProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Helper class for sending transmissions via REST API.
 * Provides functionality to configure HTTP clients with proxy support
 * and send transmission requests to remote systems.
 *
 * <p>This class handles the HTTP communication layer for transmission operations,
 * including proxy configuration and REST API calls to transmission endpoints.
 *
 * @author CTO SUDO
 */
public class TransmissionHelper {

  private final Logger logger = LoggerFactory.getLogger(TransmissionHelper.class);

  /** The web target for REST API calls */
  private final WebTarget target;

  /**
   * Creates a new TransmissionHelper with the specified proxy configuration and base path.
   *
   * @param proxy the proxy configuration (can be null if no proxy is needed)
   * @param path the base URL path for REST API calls
   * @throws ESRException if the helper cannot be initialized
   */
  public TransmissionHelper(Proxy proxy, String path) throws ESRException{
    try {
    target = getWebTarget(path, proxy);
    } catch (Exception e) {
      throw new ESRException("Error initializing TransmissionHelper.", e);
    }
  }

  /**
   * Creates a Jersey client configuration with optional proxy support.
   *
   * @param proxy the proxy configuration (can be null)
   * @return a configured ClientConfig instance
   * @throws IOException if there is an I/O error
   * @throws URISyntaxException if the proxy URL is malformed
   */
  public ClientConfig getClientConfigWithProxy(Proxy proxy) throws IOException, URISyntaxException {
    if(proxy == null || proxy.getHttps() == null || proxy.getHttps().getUrl() == null || proxy.getHttps().getUrl().getHost() == null || proxy.getHttps().getUrl().getHost().isEmpty()){
      ClientConfig config = new ClientConfig();
      config.property(ClientProperties.REQUEST_ENTITY_PROCESSING, RequestEntityProcessing.BUFFERED);
      config.register(JacksonJsonProvider.class);
      return config;
    }
    else{
      return getClientConfigWithProxy(proxy.getHttps().getUrl().getHost(), proxy.getHttps().getUrl().getPort(), proxy.getHttps().getUsername(), proxy.getHttps().getPassword());
    }
  }

  /**
   * Creates a Jersey client configuration with proxy authentication.
   *
   * @param proxyHost the proxy hostname
   * @param proxyPort the proxy port
   * @param username the proxy username for authentication
   * @param password the proxy password for authentication
   * @return a configured ClientConfig instance with proxy settings
   * @throws IOException if there is an I/O error
   * @throws URISyntaxException if the proxy URL is malformed
   */
  public ClientConfig getClientConfigWithProxy(String proxyHost, Integer proxyPort, String username, String password) throws IOException, URISyntaxException {
    ClientConfig config = new ClientConfig();
    config.connectorProvider(new ApacheConnectorProvider());
    config.register(JacksonJsonProvider.class);
    config.property(ClientProperties.REQUEST_ENTITY_PROCESSING, RequestEntityProcessing.BUFFERED);

    URIBuilder builder = new URIBuilder();
    builder.setScheme("https");
    builder.setHost(proxyHost);
    builder.setPort(proxyPort);
    URL url = builder.build().toURL();
    config.property(ClientProperties.PROXY_URI, url);
    config.property(ClientProperties.PROXY_USERNAME,username);
    config.property(ClientProperties.PROXY_PASSWORD,password);
    return config;
  }

  private WebTarget getWebTarget(String path, Proxy proxy) throws ESRException {
    try {
      Client client = ClientBuilder.newClient(getClientConfigWithProxy(proxy));
      return client.target(path.replace(" ", "%20"));
    } catch (Exception e) {
      throw new ESRException("Can not build Mainzelliste connection.");
    }
  }

  /**
   * Sends a transmission to a remote system via REST API.
   *
   * @param transmissionId the unique transmission identifier
   * @param clientId the client identifier
   * @param priority the transmission priority
   * @param system the target system identifier
   * @param organisation the organization/project identifier
   * @param dd the data dictionary identifier
   * @param date the transmission date/time
   * @param receiver_url the relative URL path for the receiver endpoint
   * @param apikey the API key for authentication
   * @throws ESRException if the transmission fails or the response indicates an error
   */
  public void sendTransmission(String transmissionId,
     String clientId, Integer priority, String system, String organisation, String dd, LocalDateTime date, String receiver_url, String apikey) throws ESRException {
    try {
        TransmissionRequest<Transmission> request = new TransmissionRequest<>();
      Transmission upload = new Transmission();
      request.setApiKey(apikey);
      request.setTransmissionId(transmissionId);

      upload.setTransmissionId(transmissionId);
      upload.setStatus(TransmissionStatusEnum.PROCESSING);
      upload.setSubStatus(TransmissionSubStatusEnum.JSON_DATA);
      upload.setProject(organisation);
      upload.setPriority(priority);
      upload.setTargetSystem(system);
      upload.setLink("" ,"");
      upload.setDate(date);
      upload.setClientId(clientId);
      upload.setDd(dd);

      request.setRequest(upload);

        Gson gson = GsonHelper.get().getNewGson();
      Invocation.Builder invocationBuilder
          = target.path(receiver_url).request(MediaType.APPLICATION_JSON);
        Response response = invocationBuilder.post(Entity.json(request.toJSON()));

      if (!(response.getStatus() == 202 || response.getStatus() == 200)) {
        logger
            .error("Error code:" + response.getStatus()+".");
        throw new ESRException(
            "Start Transmission returned with code " + response.getStatus() + ".");
      }
      else{
        Type type = new TypeToken<TransmissionResponse<Transmission>>() {}.getType();
        TransmissionResponse<Transmission> tr = gson.fromJson(response.readEntity(String.class),type);
        logger.info("Transmission succeded with transmission Id: " + tr.getTransmissionId());
      }
    } catch (Exception e) {
      throw new ESRException("Error while calling target worker", e);
    }
  }
}


