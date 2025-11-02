package com.bcpraha.prj.sdsc.bl.core.common.export;

import java.lang.reflect.InvocationTargetException;
import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.util.export.excel.BCcSxssfDataExportService;

/**
 * <p>
 * Title: {@link BCcSeatdescSxssfDataExportService}
 * </p>
 * <p>
 * Description: SXSSF Data Export Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vojta
 * @date 14.05.2019 15:49
 */
public class BCcSeatdescSxssfDataExportService extends BCcSxssfDataExportService {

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

	@Override
	protected BCiResourceKey resolveTooManyRowsExceptionResourceKey(Long aCount) {
		return null;
	}

	@Override
	protected String getCreator() {
		return "SEAT Verkäufer Club";
	}
}
