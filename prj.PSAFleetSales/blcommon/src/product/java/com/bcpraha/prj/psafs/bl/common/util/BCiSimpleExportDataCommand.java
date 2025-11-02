package com.bcpraha.prj.psafs.bl.common.util;

import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.util.export.BCiExportDataCommand;

/**
 * <p>
 * Title: {@link BCiSimpleExportDataCommand}
 * </p>
 * <p>
 * Description: Simple export data command to be used in lambdas.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @date 30. 5. 2016 10:22:55
 * @version $Rev$
 */
@FunctionalInterface
public interface BCiSimpleExportDataCommand extends BCiExportDataCommand<BCiExportDataFilterITO<?>> {

	@Override
	default Long getCount(BCiExportDataFilterITO<?> aFilter) {
		return 0L;
	}
}
