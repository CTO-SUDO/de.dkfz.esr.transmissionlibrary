package de.dkfz.esr.transmissionlibrary.config;

import de.dkfz.esr.json_library.GsonClass;

public class File extends GsonClass {
	private String name;
	private String sha;

	public File(String name, String sha) {
		this.name = name;
		this.sha = sha;
	}

	public File() {
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSha() {
		return sha;
	}

	public void setSha(String sha) {
		this.sha = sha;
	}
}
