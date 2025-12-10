package de.dkfz.esr.transmissionlibrary.config;

import de.dkfz.esr.json_library.GsonClass;
import java.util.List;

public class EMailService extends GsonClass {
	private String host;
	private String smtp_port;
	private String from;
	private String to;
	private List<String> reply_addresses;

	public String getHost() {
		return host;
	}

	public void setHost(String host) {
		this.host = host;
	}

	public String getSmtp_port() {
		return smtp_port;
	}

	public void setSmtp_port(String smtp_port) {
		this.smtp_port = smtp_port;
	}

	public String getFrom() {
		return from;
	}

	public void setFrom(String from) {
		this.from = from;
	}

	public String getTo() {
		return to;
	}

	public void setTo(String to) {
		this.to = to;
	}

	public List<String> getReply_addresses() {
		return reply_addresses;
	}

	public void setReply_addresses(List<String> reply_addresses) {
		this.reply_addresses = reply_addresses;
	}

	public EMailService() {
	}

	public EMailService(String host, String smtp_port, String from, String to,
			List<String> reply_addresses) {
		this.host = host;
		this.smtp_port = smtp_port;
		this.from = from;
		this.to = to;
		this.reply_addresses = reply_addresses;
	}
}
