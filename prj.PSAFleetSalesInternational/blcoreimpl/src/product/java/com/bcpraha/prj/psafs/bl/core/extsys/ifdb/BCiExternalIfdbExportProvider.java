package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportLogCommand;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalIfdbExportProvider}
 * </p>
 * <p>
 * Description: External IFDB export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.10.2020 18:42
 */
public interface BCiExternalIfdbExportProvider {

	/**
	 * Exports data
	 *
	 * @param aSessionUser session user
	 * @param aMarketMandantId external system configuration id
	 * @param aExternalSystemId the identifier of the external system
	 * @param aExportType data export type
	 * @param aExportLogCommand export log command
	 * @return export result
	 */
	BCiExternalIfdbExportResult exportData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			BCcDataId aExternalSystemId,
			BCnExternalSystemDataExportType aExportType,
			BCiExternalExportLogCommand aExportLogCommand);

}
