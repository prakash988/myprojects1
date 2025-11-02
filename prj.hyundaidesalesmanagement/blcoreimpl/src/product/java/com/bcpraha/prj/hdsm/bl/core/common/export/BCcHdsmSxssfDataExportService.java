package com.bcpraha.prj.hdsm.bl.core.common.export;

import java.lang.reflect.InvocationTargetException;
import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.util.export.excel.BCcSxssfDataExportService;

/**
 * <p>
 * Title: {@link BCcHdsmSxssfDataExportService}
 * </p>
 * <p>
 * Description: BCcHdsmSxssfDataExportService
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 5/25/2020 10:43 AM
 */
public class BCcHdsmSxssfDataExportService extends BCcSxssfDataExportService {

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

	@Override
	protected int getDataBufferSize(BCiDataFilterITO<?> aDataFilter) {
		return 1000;
	}

	@Override
	protected String getCreator() {
		return "Hyundai Motor Deutschland GmbH";
	}

	@Override
	protected BCiResourceKey resolveTooManyRowsExceptionResourceKey(Long aCount) {
		return null;
	}
}
