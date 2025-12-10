/*
  Copyright (C) 2016 Medizinische Informatik in der Translationalen Onkologie,
  Deutsches Krebsforschungszentrum in Heidelberg

  This program is free software; you can redistribute it and/or modify it under
  the terms of the GNU Affero General Public License as published by the Free
  Software Foundation; either version 3 of the License, or (at your option) any
  later version.

  This program is distributed in the hope that it will be useful, but WITHOUT
  ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
  FOR A PARTICULAR PURPOSE. See the GNU General Public License for more
  details.

  You should have received a copy of the GNU Affero General Public License
  along with this program; if not, see http://www.gnu.org/licenses.

  Additional permission under GNU GPL version 3 section 7:

  If you modify this Program, or any covered work, by linking or combining it
  with Jersey (https://jersey.java.net) (or a modified version of that
  library), containing parts covered by the terms of the General Public
  License, version 2.0, the licensors of this Program grant you additional
  permission to convey the resulting work.
 */
package de.dkfz.esr.transmissionlibrary.utility;


import java.util.List;
import java.util.Optional;

/**
 *
 */
public class Util {

	private static Util instance;

	/**
	 *
	 */
	public Util() {
	}

	/**
	 * @return
	 */
	public static Util get() {
		if (instance == null) {
			instance = new Util();
		}
		return instance;
	}

	/**
	 * @param string
	 * @return
	 */
	public static String upperCaseFirstChar(String string) {
		if (string == null || string.length() == 0) {
			return string;
		}

		char[] c = string.toCharArray();
		c[0] = Character.toUpperCase(c[0]);
		string = new String(c);

		return string;
	}

	/**
	 * @param filename
	 * @return
	 */
	public static Optional<String> getFileExtension(String filename) {
		return Optional.ofNullable(filename)
				.filter(f -> f.contains("."))
				.map(f -> f.substring(filename.lastIndexOf(".") + 1));
	}

	/**
	 * @param foreignApiKey
	 * @param acceptedApiKeys
	 * @return
	 */
	public boolean validateApiKey(String foreignApiKey, List<String> acceptedApiKeys) {
		return acceptedApiKeys.contains(foreignApiKey);
	}
}
