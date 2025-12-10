package de.dkfz.esr.transmissionlibrary.utility;


import de.dkfz.esr.transmissionlibrary.exceptions.ESRException;
import java.util.Properties;
import javax.mail.Address;
import javax.mail.Message;
import javax.mail.Message.RecipientType;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import org.apache.commons.lang3.StringUtils;

public class MailService {

  private static MailService instance;

  private MailService() {
  }

  public static MailService get() {
    if (instance == null) {
      instance = new MailService();
    }
    return instance;
  }

  public void sendEmailWithMultipleReceiver(String from, String host, String smtpPort, String[] to, String[] bcc,
      String mailtext, String subject, String[] replyTo, String proxy, String proxy_port) throws ESRException {
    try {
      if (to != null && to.length>0) {
        Properties properties = System.getProperties();
        properties.setProperty("mail.smtp.host", host);
        properties.put("mail.smtp.port", smtpPort);
        properties.put("mail.smtp.auth", false);
        properties.put("mail.smtp.starttls.enable", false);
      if(proxy != null && StringUtils.isNoneBlank(proxy, proxy_port)){
        properties.put("mail.smtp.proxy.host", proxy);
        properties.put("mail.smtp.proxy.port", proxy_port);
      }
        Session session = Session.getDefaultInstance(properties);
        MimeMessage message = new MimeMessage(session);
        message.setFrom(new InternetAddress(from));
          for (String a : to){
            message.addRecipient(Message.RecipientType.TO, new InternetAddress(a));
          }
       if(bcc != null){
         for (String a : bcc){
           message.addRecipient(RecipientType.BCC, new InternetAddress(a));
         }
       }
        message.setSubject(subject);
        if(replyTo != null){
          Address[] addresses = new Address[replyTo.length];
          int i=0;
          for (String a : replyTo){
            addresses[i] = new InternetAddress(a);
          }
          message.setReplyTo(addresses);
        }
        message.setText(mailtext);
        Transport tr;
        tr = session.getTransport("smtp");
        tr.connect();
        tr.sendMessage(message, message.getAllRecipients());
        tr.close();
      }
    } catch (Exception mex) {
      throw new ESRException("Error sending mail.",mex);
    }
  }

  public void sendEmail(String from, String host, String smtpPort, String to, String mailtext, String subject, String[] replyTo, String proxy, String proxy_port) throws ESRException {
    if (to != null) {
      String[] receiver = new String[1];
      receiver[0] = to;
      sendEmailWithMultipleReceiver(from, host, smtpPort, receiver, null, mailtext, subject, replyTo, proxy, proxy_port);
    }
  }

}
