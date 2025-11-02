package com.bcpraha.prj.psafs.bl.core.extsys.essor;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonExportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportResult;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalEssorExportProvider}
 * </p>
 * <p>
 * Description: External ESSOR export provider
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
 * @date 12. 2. 2014 12:24:49
 */
public interface BCiExternalEssorExportProvider extends BCiExternalCommonExportProvider {

	/**
	 * @param aSessionUser session user
	 * @param aExternalSystemId external system ID
	 * @param aDataExportType data export type
	 * @param aExportLogCommand export log command
	 * @param aProcessTask process task
	 * @return export result
	 */
	BCiExternalExportResult exportData(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalSystemId,
			BCnExternalSystemDataExportType aDataExportType,
			BCiExternalExportLogCommand aExportLogCommand,
			BCcProcessTask<BCcDataId> aProcessTask);

	/**
	 * @return supported export types
	 */
	BCnExternalSystemDataExportType[] getSupportedExportTypes();

}
