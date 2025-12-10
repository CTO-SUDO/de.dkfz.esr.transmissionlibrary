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


import com.google.gson.Gson;
import de.dkfz.esr.json_library.GsonHelper;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

/**
 *
 */
public class JSON_Reader {

	private static JSON_Reader instance;

	/**
	 *
	 */
	public JSON_Reader() {
	}

	public static JSON_Reader get() {
		if (instance == null) {
			instance = new JSON_Reader();
		}
		return instance;
	}

	public <T> T readJson(String full_path, Class<T> clazz)
			throws IOException {
		File file =new File(full_path);
		String input = new String(Files.readAllBytes(file.toPath()));
		return GsonHelper.get().getNewGson().fromJson(input, clazz);
	}

	public <T> T readJson(String filename, Class<T> clazz, String prefix, String fallback)
			throws IOException {
		File file =	FileFinderUtil.findFile(filename, prefix, fallback);
		String input = new String(Files.readAllBytes(file.toPath()));
		return GsonHelper.get().getNewGson().fromJson(input, clazz);
	}

}
