package com.bcpraha.prj.psafs.pl.format;

import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;

/**
 * <p>
 * Title: {@link BCcDateFormatHelper}
 * </p>
 * <p>
 * Description: Date format helper used by configuration routines.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.zakutny
 * @date 4.4.2013 15:24:21
 * @version $Rev:$
 */
public class BCcDateFormatHelper {

	private final DateFormat dateFormat;

	/**
	 * @param aDateFormat date format instance
	 */
	public BCcDateFormatHelper(DateFormat aDateFormat) {
		dateFormat = aDateFormat;
	}

	/**
	 * @param aDate date source to be parsed
	 * @return date instance or null if an exception was thrown
	 */
	public Date parse(String aDate) {
		try {
			return this.dateFormat.parse(aDate);
		}
		catch (ParseException e) {
			return null;
		}
	}

}
