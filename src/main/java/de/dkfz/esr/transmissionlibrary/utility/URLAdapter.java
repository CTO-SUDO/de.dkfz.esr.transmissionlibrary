

package de.dkfz.esr.transmissionlibrary.utility;


import javax.xml.bind.annotation.adapters.XmlAdapter;
import java.net.MalformedURLException;
import java.net.URL;

/**
 * Adapter for converting xml entries to {@link java.net.URL}
 *
 */
public class URLAdapter extends XmlAdapter<String, URL> {

	/**
	 * Convert a string type to a {@link java.net.URL} type.
	 *
	 * @param value
	 *            The string to be converted. Can be null.
	 * @return String
	 * @throws MalformedURLException
	 */
	public URL unmarshal(String value) throws MalformedURLException {
		String url = value;

		if (url.split("://").length == 1) {

			String protocoll = "http";
			String[] splitURL = url.split(":");

			try {
				if (splitURL.length == 2 && 443 == Integer.parseInt(splitURL[1].split("/")[0])) {
					protocoll = "https";
				}
			} catch (NumberFormatException e) {
				throw new MalformedURLException();
			}

			url = protocoll + "://" + url;

		}

		return new URL(url.replaceAll("/$", ""));
	}

	/**
	 * Convert a {@link java.net.URL} type to a string type.
	 *
	 * @param value
	 *            The {@link java.net.URL} to be converted. Can be null.
	 * @return String
	 */
	public String marshal(URL value) {
		if (value == null) {
			return null;
		}
		return value.toString();
	}

}
