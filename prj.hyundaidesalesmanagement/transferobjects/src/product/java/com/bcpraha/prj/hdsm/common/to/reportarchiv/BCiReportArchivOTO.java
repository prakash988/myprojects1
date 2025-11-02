package com.bcpraha.prj.hdsm.common.to.reportarchiv;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiReportArchivOTO}
 * </p>
 * <p>
 * Description: Report archiv Browse OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/22/2019 5:36 PM
 */
@PlTO
public interface BCiReportArchivOTO extends BCiBaseDataListOTO<BCiReportArchivItemOTO> {

	/**
	 * Indicates whether a list of Report Archiv can be exported
	 *
	 * @return permission level for the user list exporting
	 */
	BCnPermissionLevel getReportArchivListExportPermissionLevel();
}
