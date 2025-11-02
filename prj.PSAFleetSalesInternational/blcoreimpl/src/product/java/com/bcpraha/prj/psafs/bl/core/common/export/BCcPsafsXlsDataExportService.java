package com.bcpraha.prj.psafs.bl.core.common.export;

import java.lang.reflect.InvocationTargetException;
import java.util.List;

import com.bcpraha.common.util.export.excel.BCcXlsDataExportService;

/**
 * <p>
 * Title: {@link BCcPsafsXlsDataExportService}
 * </p>
 * <p>
 * Description: Custom PSAFS XLS export service implementation. This implementation makes sure the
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
 * @version $Rev$
 * @date May 16, 2014 9:30:20 AM
 */
public class BCcPsafsXlsDataExportService extends BCcXlsDataExportService {

	@Override
	protected Object resolvePropertyValue(Object aBean, String aPropertyName, List<String> aMapPropertyList)
			throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {

		Object value = super.resolvePropertyValue(aBean, aPropertyName, aMapPropertyList);
		value = BCsPsafsDataExportServiceUtils.convertValue(value);

		return value;
	}
}
