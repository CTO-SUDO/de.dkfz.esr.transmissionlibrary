
package de.dkfz.esr.transmissionlibrary.healthCheck;


import java.io.IOException;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.HashMap;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.protocol.HttpContext;

public class HealthCheckUtil {

  /**
   * @param healthCheck
   */
  public static void sendHealthCheck(HealthCheck healthCheck) throws JAXBException {
    HashMap<String, Object> data;
    String xml = unmarshallMe(healthCheck);
    xml = unmarshallMe(healthCheck);
    HttpRequestRetryHandler hack = new HttpRequestRetryHandler() {
      @Override
      public boolean retryRequest(IOException exception, int executionCount, HttpContext context) {
        return executionCount <= 3;
      }
    };
  }

  /**
   * @param messageText
   * @param type
   * @return
   */
  public static HealthCheck.Status createStatus(String messageText, String trace,
      HealthCheckStatusType type) {
    HealthCheckErrorMessage message = new HealthCheckErrorMessage();
    message.setLanguage("en");
    message.setDesignation(messageText);
    message.setDefinition(trace);
    HealthCheck.Status report = new HealthCheck.Status();
    report.setType(type);
    report.getErrorText().add(message);
    return report;
  }

  /**
   * @param e
   * @param type
   * @return
   */
  public static HealthCheck.Status createStatus(Exception e, HealthCheckStatusType type) {
    return createStatus(e.getMessage(), Arrays.toString(e.getStackTrace()), type);
  }


  /**
   * @param DTOObject
   * @return
   * @throws JAXBException
   */
  public static String unmarshallMe(Object DTOObject) throws JAXBException {
    JAXBContext jaxbContext = JAXBContext.newInstance(HealthCheckFactory.class);
    Marshaller jaxbMarshaller = jaxbContext.createMarshaller();
    jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
    jaxbMarshaller.setProperty(Marshaller.JAXB_ENCODING, "UTF-8");
    StringWriter sw = new StringWriter();
    jaxbMarshaller.marshal(DTOObject, sw);
    return sw.toString();
  }
}
