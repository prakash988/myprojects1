package com.bcpraha.prj.psafs.bl.core.extsys.profleets;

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
 * Title: {@link BCcExternalProfleetsProvider}
 * </p>
 * <p>
 * Description: External profleets provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.05.2018 11:38
 */
@Service
public class BCcExternalProfleetsProvider extends BCcExternalCommonProvider implements BCiExternalProfleetsProvider,
		BCiExternalIfdbDerivedProvider {

	@Autowired
	private BCiExternalProfleetsExportProvider exportProvider;

	@Override
	protected BCnExternalSystemType getExternalSystemType() {
		return BCnExternalSystemType.PROFLEETS;
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedDataExportTypes() {
		return new BCnExternalSystemDataExportType[] {
				BCnExternalSystemDataExportType.PROFLEETS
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
				BCcExternalProfleetsConfiguration.getOutputPath(),
				BCnExternalSystemDataExportType.PROFLEETS,
				(aExportLogCommand, aDataExportType) -> exportProvider.exportData(
						aSessionUser,
						aMarketMandantId,
						aDataExportType,
						aExportLogCommand,
						aFileMap),
				BCcExternalProfleetsConfiguration.getArchiveDirectoryPath());
	}
}
