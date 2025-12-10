package de.dkfz.esr.transmissionlibrary.utility;


import java.sql.Date;
import java.time.LocalDate;
import org.jooq.Converter;

/**
 *
 */
public class SQLLocalDateConverter implements Converter<Date, LocalDate> {

	@Override
	public LocalDate from(Date t) {
		return t == null ? null : LocalDate.parse(t.toString());
	}

	@Override
	public Date to(LocalDate u) {
		return u == null ? null : Date.valueOf(u.toString());
	}

	@Override
	public Class<Date> fromType() {
		return Date.class;
	}

	@Override
	public Class<LocalDate> toType() {
		return LocalDate.class;
	}
}
