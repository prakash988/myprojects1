package com.bcpraha.prj.psafs.bl.core.extsys.ft;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportResult;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalFtExportProvider}
 * </p>
 * <p>
 * Description: External FT export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.11.2022 15:18
 */
public interface BCiExternalFtExportProvider {

	/**
	 * Exports data
	 *
	 * @param aSessionUser session user
	 * @param aMarketMandantId market mandant id
	 * @param aExternalSystemId the identifier of the external system
	 * @param aExportType data export type
	 * @param aExportLogCommand export log command
	 * @return export result
	 */
	BCiExternalExportResult exportData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			BCcDataId aExternalSystemId,
			BCnExternalSystemDataExportType aExportType,
			BCiExternalExportLogCommand aExportLogCommand);

}
