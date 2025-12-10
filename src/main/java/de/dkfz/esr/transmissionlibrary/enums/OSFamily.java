

package de.dkfz.esr.transmissionlibrary.enums;



/**
 * The OS family describes the operating system family in an easier way than
 * "os.name" from the system properties.
 *
 */
public enum OSFamily {
	LINUX, WINDOWS, MAC, UNKNOWN;

	public static OSFamily getCurrent() {
		String osName = System.getProperty("os.name");

		if(osName.toLowerCase().startsWith("windows")) {
			return OSFamily.WINDOWS;
		}

		if(osName.toLowerCase().equals("linux")) {
			return OSFamily.LINUX;
		}

		if(osName.toLowerCase().startsWith("mac os")) {
			return OSFamily.MAC;
		}

		return OSFamily.UNKNOWN;
	}
}
