package de.dkfz.esr.transmissionlibrary.utility;


import de.dkfz.esr.transmissionlibrary.exceptions.ESRException;
import java.io.File;
import java.util.Objects;

/**
 *
 */
public class FileHelper {

	/**
	 * @param f
	 * @throws ESRException
	 */
	public static void delete(File f) throws ESRException {
		if (f.isDirectory()) {
			for (File c : Objects.requireNonNull(f.listFiles())) {
				delete(c);
			}
		}
		if (!f.delete()) {
			throw new ESRException("Failed to delete file: " + f);
		}
	}
}
