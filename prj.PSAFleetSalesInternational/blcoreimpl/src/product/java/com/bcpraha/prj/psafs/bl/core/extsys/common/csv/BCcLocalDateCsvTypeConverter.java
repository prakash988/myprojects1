package com.bcpraha.prj.psafs.bl.core.extsys.common.csv;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.util.datamng.parser.csv.converter.BCiCsvTypeConverter;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxParsingException;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;

/**
 * <p>
 * Title: {@link BCcLocalDateCsvTypeConverter}
 * </p>
 * <p>
 * Description: Date CSV type converter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vojtech Foret
 * @date 26.04.2019 14:47
 */
public class BCcLocalDateCsvTypeConverter implements BCiCsvTypeConverter<LocalDate> {

	private final Map<String, DateTimeFormatter> formats = new HashMap<>();
	private final Locale locale;

	/**
	 * Instantiates a new date csv type converter.
	 */
	public BCcLocalDateCsvTypeConverter() {
		this(BCsLocaleContextHolder.getLocale());
	}

	/**
	 * Instantiates a new date csv type converter.
	 *
	 * @param aLocale the locale
	 */
	public BCcLocalDateCsvTypeConverter(Locale aLocale) {
		if (aLocale == null) {
			throw new NullPointerException();
		}
		locale = aLocale;
	}

	@Override
	public LocalDate convert(String aValue, String[] aMetadata) {

		String[] valueFormats = aMetadata == null || (aMetadata.length == 1 && StringUtils.isEmpty(aMetadata[0])) ? new String[] {
				BCsDateTimeUtils.DEFAULT_DATE_FORMAT_PATTERN_WITHOUT_TIMEZONE
		} : aMetadata;

		LocalDate result = null;
		for (String metadata : valueFormats) {
			if (StringUtils.isEmpty(metadata)) {
				throw new IllegalStateException("Metadata string in Date column cannot be empty");
			}
			try {
				DateTimeFormatter format = formats.get(metadata);
				if (format == null) {
					format = DateTimeFormatter.ofPattern(metadata, locale);
					formats.put(metadata, format);
				}
				result = LocalDate.parse(aValue, format);
				break;
			}
			catch (DateTimeParseException e) {
				result = null;
			}
		}

		if (result == null) {
			throw new BCxParsingException("The Date string [" + aValue + "] could not have been parsed using any of the date formats! ["
					+ StringUtils.join(valueFormats, ", ") + "]", null);
		}

		return result;
	}
}
