package com.bcpraha.prj.psafs.bl.core.extsys.dialog;

import java.util.Collection;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantExportContextHolder;

/**
 * <p>
 * Title: {@link BCiExternalDialogExportContextHolder}
 * </p>
 * <p>
 * Description: BCiExternalDialogExportContextHolder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.01.2023 8:52
 */
public interface BCiExternalDialogExportContextHolder extends BCiExternalMarketMandantExportContextHolder {

	/**
	 * @return export file name pattern
	 */
	String getExportFileNamePattern();

	/**
	 * @return export date
	 */
	Date getExportDate();

	/**
	 * @return previous export date
	 */
	Date getPreviousExportDate();

	/**
	 * @return sale date
	 */
	BCcDateRange getSaleDate();

	/**
	 * @return external system log id set
	 */
	Collection<BCcDataId> getRelevantExternalSystemLogIdCollection();

}
