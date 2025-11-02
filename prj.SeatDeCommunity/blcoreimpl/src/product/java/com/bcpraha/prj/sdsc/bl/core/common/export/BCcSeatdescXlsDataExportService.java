package com.bcpraha.prj.sdsc.bl.core.common.export;

import java.lang.reflect.InvocationTargetException;
import java.util.Date;
import java.util.List;

import com.bcpraha.common.util.export.excel.BCcXlsDataExportService;

/**
 * <p>
 * Title: {@link BCcSeatdescXlsDataExportService}
 * </p>
 * <p>
 * Description: Custom SEAT DE BM XLS export service implementation. This implementation makes sure
 * the format of the date is correct while reviewed in various editors (namely strapping it off of
 * its trailing milliseconds for MS Excel).
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date May 16, 2014 9:30:20 AM
 */
public class BCcSeatdescXlsDataExportService extends BCcXlsDataExportService {

	@Override
	protected Object resolvePropertyValue(Object aBean, String aPropertyName, List<String> aMapPropertyList) throws IllegalAccessException,
			InvocationTargetException, NoSuchMethodException {

		Object value = super.resolvePropertyValue(aBean, aPropertyName, aMapPropertyList);

		// If the value is a Date, truncate the trailing milliseconds (01.01.2014 23:59:59.999 ->
		// 01.01.2014 23:59:59.000)
		if (value instanceof Date) {
			Date d = (Date) value;
			d.setTime((d.getTime() / 1000) * 1000);
		}

		return value;
	}
}
