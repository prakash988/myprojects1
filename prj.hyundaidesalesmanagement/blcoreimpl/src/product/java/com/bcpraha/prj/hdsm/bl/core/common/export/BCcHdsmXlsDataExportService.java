package com.bcpraha.prj.hdsm.bl.core.common.export;

import java.lang.reflect.InvocationTargetException;
import java.util.Date;
import java.util.List;

import com.bcpraha.common.util.export.excel.BCcXlsDataExportService;

/**
 * <p>
 * Title: {@link BCcHdsmXlsDataExportService}
 * </p>
 * <p>
 * Description: Custom HDSM XLS export service implementation. This implementation makes sure the
 * format of the date is correct while reviewed in various editors (namely strapping it off of its
 * trailing milliseconds for MS Excel).
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date May 16, 2014 9:30:20 AM
 * @version $Rev$
 */
public class BCcHdsmXlsDataExportService extends BCcXlsDataExportService {

	@Override
	protected Object resolvePropertyValue(Object aBean, String aPropertyName, List<String> aMapPropertyList) throws IllegalAccessException,
			InvocationTargetException, NoSuchMethodException {

		Object value = super.resolvePropertyValue(aBean, aPropertyName, aMapPropertyList);

		// If the value is a Date, truncate the trailing milliseconds (01.01.2014 23:59:59.999 ->
		// 01.01.2014 23:59:59.000)
		if (value instanceof Date) {
			Date d = (Date) value;
			//d.setTime((d.getTime() / 1000) * 1000);
			return new Date((d.getTime() / 1000) * 1000);
		}

		return value;
	}
}
