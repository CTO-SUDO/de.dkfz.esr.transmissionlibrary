package de.dkfz.esr.transmissionlibrary.utility;


import java.nio.file.Path;
import java.nio.file.Paths;
import javax.xml.bind.annotation.adapters.XmlAdapter;

/**
 *
 */
public class PathAdapter extends XmlAdapter<String, Path> {

	/**
	 *
	 */
	public PathAdapter() {
	}

	/**
	 * @param value
	 * @return
	 */
	public String marshal(Path value) {
		return value == null ? null : value.toString();
	}

	/**
	 * @param value
	 * @return
	 */
	public Path unmarshal(String value) {
		return value != null ? Paths.get(value.trim()) : null;
	}
}
