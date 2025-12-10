package de.dkfz.esr.transmissionlibrary.exceptions;


/**
 * General exception class for system errors.
 * This is the base exception class used throughout the transmission library
 * to indicate various error conditions during transmission processing,
 * database operations, or REST API communication.
 *
 * @author CTO SUDO
 */
public class ESRException extends Exception {

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Instantiates a new form exception.
	 */
	public ESRException() {
		super("ESR Exception thrown");
	}

	/**
	 * Instantiates a new exception with the given message.
	 *
	 * @param message the message
	 */
	public ESRException(String message) {
		super(message);
	}

	/**
	 * Instantiates a new exception with the given cause.
	 *
	 * @param cause the underlying cause for this exception
	 */
	public ESRException(Throwable cause) {
		super(cause);
	}

	/**
	 * Instantiates a new exception with the given message and underlying cause.
	 *
	 * @param message the error message
	 * @param cause the underlying cause for this exception
	 */
	public ESRException(String message, Throwable cause) {
		super(message, cause);
	}
}
