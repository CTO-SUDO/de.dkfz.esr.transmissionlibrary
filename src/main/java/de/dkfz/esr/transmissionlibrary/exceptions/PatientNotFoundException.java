package de.dkfz.esr.transmissionlibrary.exceptions;


/**
 * Exception thrown when a patient cannot be found in the system.
 * This exception is used when searching for a patient by pseudonym or patient ID fails.
 *
 * @author CTO SUDO
 */
public class PatientNotFoundException extends Exception {

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * Instantiates a new exception when a patient cannot be found.
	 *
	 * @param pid the patient identifier that was searched for
	 * @param pseudonyme the type of pseudonym or identifier used in the search
	 */
	public PatientNotFoundException(String pid, String pseudonyme) {
		super("Can not find a user with " + pseudonyme + " = '" + pid + "'.");
	}
}
