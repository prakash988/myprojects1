package com.bcpraha.prj.psafs.bl.core.extsys.fad;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportResult;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalFadExportProvider}
 * </p>
 * <p>
 * Description: External FAD export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.02.2023 15:22
 */
public interface BCiExternalFadExportProvider {

	/**
	 * Exports data
	 *
	 * @param aSessionUser session user
	 * @param aExternalSystemId the identifier of the external system
	 * @param aExportType data export type
	 * @param aExportLogCommand export log command
	 * @return export result
	 */
	BCiExternalExportResult exportData(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalSystemId,
			BCnExternalSystemDataExportType aExportType,
			BCiExternalExportLogCommand aExportLogCommand);

}
