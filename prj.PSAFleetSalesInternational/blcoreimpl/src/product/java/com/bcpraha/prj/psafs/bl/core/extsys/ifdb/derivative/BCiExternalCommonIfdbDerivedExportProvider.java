package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.derivative;

import java.io.File;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.BCiExternalIfdbExportMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalCommonIfdbDerivedExportProvider}
 * </p>
 * <p>
 * Description: External ifdb derived provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.11.2020 15:06
 */
public interface BCiExternalCommonIfdbDerivedExportProvider {

	/**
	 * Exports data
	 *
	 * @param aSessionUser session user
	 * @param aMarketMandantId external system configuration id
	 * @param aExportType data export type
	 * @param aExportLogCommand export log command
	 * @param aIfdbExportFileMap ifdb export file map
	 * @return export result
	 */
	BCiExternalExportResult exportData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			BCnExternalSystemDataExportType aExportType,
			BCiExternalExportLogCommand aExportLogCommand,
			Map<BCiExternalIfdbExportMetadata, File> aIfdbExportFileMap);

}
