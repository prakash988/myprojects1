package com.bcpraha.prj.psafs.bl.core.extsys.bodistri;

import java.io.File;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.BCiExternalIfdbExportMetadata;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.derivative.BCiExternalIfdbDerivedProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcExternalBoDistriProvider}
 * </p>
 * <p>
 * Description: External BO Distri provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.11.2020 10:28
 */
@Service
public class BCcExternalBoDistriProvider extends BCcExternalCommonProvider implements BCiExternalBoDistriProvider,
		BCiExternalIfdbDerivedProvider {

	@Autowired
	private BCiExternalBoDistriExportProvider exportProvider;

	@Override
	protected BCnExternalSystemType getExternalSystemType() {
		return BCnExternalSystemType.BO_DISTRI;
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedDataExportTypes() {
		return new BCnExternalSystemDataExportType[] {
				BCnExternalSystemDataExportType.BO_DISTRI
		};
	}

	@Override
	public Set<BCnExternalSystemNotificationType> getSupportedNotificationTypeSet() {
		return Collections.emptySet();
	}

	@Override
	public void importExternalData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {
		throw new UnsupportedOperationException("Method importExternalData is not supported.");
	}

	@Override
	public void exportInternalData(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId) {
		throw new UnsupportedOperationException("Method exportInternalData not supported.");
	}

	@Override
	public void exportInternalData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			Map<BCiExternalIfdbExportMetadata, File> aFileMap) {

		exportData(
				aSessionUser,
				true,
				BCcExternalBoDistriConfiguration.getOutputPath(),
				BCnExternalSystemDataExportType.BO_DISTRI,
				(aExportLogCommand, aDataExportType) -> exportProvider.exportData(
						aSessionUser,
						aMarketMandantId,
						aDataExportType,
						aExportLogCommand,
						aFileMap),
				BCcExternalBoDistriConfiguration.getArchiveDirectoryPath());

	}
}
