package com.bcpraha.prj.psafs.bl.core.extsys.profleets;

import java.io.IOException;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonExportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportResult;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalProfleetsExportProvider}
 * </p>
 * <p>
 * Description: External profleets data provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.05.2018 9:41
 */
public interface BCiExternalProfleetsExportProvider extends BCiExternalCommonExportProvider {

	/**
	 * @param aSessionUser session user
	 * @param aMandant mandant
	 * @param aExportLogCommand export log command
	 * @param aExternalSystemId external system id
	 * @param aExternalSystemDataExportType external export type
	 * @return export result
	 */
	BCiExternalExportResult exportData(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			BCiExternalExportLogCommand aExportLogCommand,
			BCcDataId aExternalSystemId,
			BCnExternalSystemDataExportType aExternalSystemDataExportType);

	/**
	 * /**
	 * Sends exported files to external system
	 *
	 * @throws IOException the exception
	 */
	void uploadExportedDataToExternalSystem() throws IOException;

}
