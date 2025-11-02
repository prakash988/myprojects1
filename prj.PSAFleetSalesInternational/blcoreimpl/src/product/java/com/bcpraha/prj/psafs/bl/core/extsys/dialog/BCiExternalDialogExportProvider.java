package com.bcpraha.prj.psafs.bl.core.extsys.dialog;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportResult;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalDialogExportProvider}
 * </p>
 * <p>
 * Description: ExternalDialogD5gf031ExportProvider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12.01.2023 15:42
 */
public interface BCiExternalDialogExportProvider {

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
