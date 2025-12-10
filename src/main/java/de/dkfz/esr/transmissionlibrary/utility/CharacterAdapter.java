package de.dkfz.esr.transmissionlibrary.utility;


import javax.xml.bind.annotation.adapters.XmlAdapter;

/**
 *
 */
public class CharacterAdapter extends XmlAdapter<String, Character> {

	/**
	 * @param v
	 * @return
	 * @throws Exception
	 */
	@Override
	public Character unmarshal(String v) throws Exception {
		return v.charAt(0);
	}

	/**
	 * @param v
	 * @return
	 * @throws Exception
	 */
	@Override
	public String marshal(Character v) throws Exception {
		return new String(new char[]{v});
	}
}
