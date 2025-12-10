package de.dkfz.esr.transmissionlibrary.caller;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import de.dkfz.esr.transmissionlibrary.transmission.json.TransmissionResponse;
import de.dkfz.esr.transmissionlibrary.exceptions.ESRException;
import de.dkfz.esr.json_library.GsonHelper;
import de.dkfz.esr.transmissionlibrary.enums.monitor.ModuleEnum;
import de.dkfz.esr.transmissionlibrary.enums.transmission.TransmissionStatusEnum;
import de.dkfz.esr.transmissionlibrary.enums.transmission.TransmissionSubStatusEnum;
import de.dkfz.esr.transmissionlibrary.transmission.json.Transmission;
import de.dkfz.esr.transmissionlibrary.transmission.json.monitor.MonitorMessage;
import de.dkfz.esr.transmissionlibrary.config.Proxy;
import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.LocalDateTime;
import java.util.HashMap;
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

public class MonitorCaller<T> {

  private final Logger logger = LoggerFactory.getLogger(MonitorCaller.class);

  private final WebTarget target;


  public MonitorCaller(Proxy proxy, String path) throws ESRException{
    try {
      this.target = getWebTarget(path, proxy);
    } catch (Exception e) {
      throw new ESRException("Error initializing TransmissionHelper.", e);
    }
  }


  public MonitorCaller(WebTarget target){
      this.target = target;
  }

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

  public void sendMonitorMessage(Transmission transmission, HashMap<String, String> additionalInfo,
      TransmissionStatusEnum status,
      TransmissionSubStatusEnum substatus, ModuleEnum modul, String version, String monitor_url, String apikey, String name) throws ESRException {
    MonitorCaller<HashMap<String, String>> mc = new MonitorCaller<>(target);
    if (mc.checkMonitorRunning(
        monitor_url)) {
      MonitorMessage<HashMap<String, String>> mm = mc.createMonitorMessage(transmission.getTransmissionId(),
          transmission.getTransmissionName(),
          transmission.getProject(),
          transmission.getTargetSystem(), apikey,
          name,
          modul, version,
          status, substatus,
          LocalDateTime.now(),
          additionalInfo);

      mc.sendMessageToMonitor(mm, monitor_url);
    } else {
      logger.warn("Can not contact monitor.");
    }
  }

  public boolean checkMonitorRunning(String monitorVersionUrl) {
    logger.info("Performing Monitor API health check.");

    try {
      if (monitorVersionUrl == null) {
        logger.warn(
            "Health check: No monitor health check url configured. Cannot check if monitor is running.");
        return false;
      } else {
        logger.debug(
            "Health check: Checking if Importer is running by checking for a response from '"
                + monitorVersionUrl + "'.");

          Invocation.Builder invocationBuilder
              = target.path(monitorVersionUrl).request(MediaType.APPLICATION_XML);
          Response response = invocationBuilder.get();

            if (response.getStatus() ==200) {
              logger.debug(
                  "Importer health check url responded with status 200 (OK): " + response.readEntity(String.class));
              return true;
            } else {
              logger.debug(
                  "Importer health check url responded with status " + response.getStatus() + ".");
            }
        logger.error("Importer does not seem to be running.");
      }
    } catch (Exception boo) {
      logger.info("Could not check if Importer is running: " + boo.getMessage());
    }
    return false;
  }

  public MonitorMessage<T> createMonitorMessage(String transmissionId,
      String transmissionName,
      String project, String system, String apiKey, String modulName,
      ModuleEnum modulType, String modulVersion,
      TransmissionStatusEnum status, TransmissionSubStatusEnum subStatus, LocalDateTime date,
      T additionalInfo) {
    MonitorMessage<T> mm = new MonitorMessage<>();
    mm.setTransmissionid(transmissionId);
    mm.setTransmissionname(transmissionName);
    mm.setProject(project);
    mm.setSystem(system);
    mm.setApikey(apiKey);
    mm.setModulname(modulName);
    mm.setModultyp(modulType);
    mm.setModulversion(modulVersion);
    mm.setStatus(status);
    mm.setSubstatus(subStatus);
    mm.setTimestamp(date);
    mm.setAdditional_info(additionalInfo);
    return mm;
  }

  public void sendMessageToMonitor(MonitorMessage<T> monitorMessage,
      String monitorRestUrl) throws ESRException {
    try {

      Invocation.Builder invocationBuilder
          = target.path(monitorRestUrl).request(MediaType.APPLICATION_JSON);
      Response response = invocationBuilder.post(Entity.json(monitorMessage));

      Gson gson = GsonHelper.get().getNewGson();

      Type type = new TypeToken<TransmissionResponse<MonitorMessage<T>>>() {
      }.getType();
      TransmissionResponse<MonitorMessage<T>> tr = gson.fromJson(response.readEntity(String.class),type);
      if (response.getStatus() != 202) {
        logger
            .error("Error code:" +  response.getStatus() + " with error: " + tr.getError() + ".");
        throw new ESRException(
            "Monitor returned with code " +  response.getStatus() + " with error: " + tr.getError()
                + ".");
      } else {
        logger.info("Monitor call succeded with transmission Id: " + tr.getTransmissionId());
      }
    } catch (Exception e) {
      throw new ESRException("Error while calling monitor", e);
    }
  }
}
