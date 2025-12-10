package de.dkfz.esr.transmissionlibrary.config;

import de.dkfz.esr.json_library.GsonClass;
import java.util.List;

public class Base extends GsonClass {

	private String name;
	private String apiKey;
	private List<String> authorized_apiKeys;

	private Boolean keycloak;
	private Boolean maintenance;

	public Boolean getMaintenance() {
		return maintenance;
	}

	public void setMaintenance(Boolean maintenance) {
		this.maintenance = maintenance;
	}

	public Boolean getKeycloak() {
		return keycloak !=  null ? keycloak : false;
	}

	public void setKeycloak(Boolean keycloak) {
		this.keycloak = keycloak;
	}

	public Base() {
	}

	public Base(String name, String apiKey, List<String> authorized_apiKeys,
			Boolean keycloak, Boolean maintenance) {
		this.name = name;
		this.apiKey = apiKey;
		this.authorized_apiKeys = authorized_apiKeys;
		this.keycloak = keycloak;
		this.maintenance = maintenance;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getApiKey() {
		return apiKey;
	}

	public void setApiKey(String apiKey) {
		this.apiKey = apiKey;
	}

	public List<String> getAuthorized_apiKeys() {
		return authorized_apiKeys;
	}

	public void setAuthorized_apiKeys(List<String> authorized_apiKeys) {
		this.authorized_apiKeys = authorized_apiKeys;
	}
}
