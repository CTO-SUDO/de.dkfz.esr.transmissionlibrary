package de.dkfz.esr.transmissionlibrary.config;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.URLDeserializer;
import de.dkfz.esr.json_library.datetransformer.URLSerializer;
import java.net.URL;

public class ProxyPath extends GsonClass {

	@JsonSerialize(using = URLSerializer.class)
	@JsonDeserialize(using = URLDeserializer.class)
	private URL url;
	private String username;
	private String password;

	public ProxyPath(URL url, String username, String password) {
		this.url = url;
		this.username = username;
		this.password = password;
	}

	public ProxyPath() {
	}

	public URL getUrl() {
		return url;
	}

	public void setUrl(URL url) {
		this.url = url;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}
