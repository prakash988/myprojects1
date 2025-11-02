package com.bcpraha.prj.psafs.bl.core.extsys.ft;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcExternalFtProvider}
 * </p>
 * <p>
 * Description: External FT provider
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
@Service
public class BCcExternalFtProvider extends BCcExternalCommonProvider implements BCiExternalFtProvider {

	@Autowired
	private BCiExternalFtExportProvider externalFtExportProvider;

	@Override
	protected BCnExternalSystemType getExternalSystemType() {
		return BCnExternalSystemType.FINANCIAL_TEAM;
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedDataExportTypes() {
		return new BCnExternalSystemDataExportType[] {
				BCnExternalSystemDataExportType.FINANCIAL_TEAM,
		};
	}

	@Override
	public Set<BCnExternalSystemNotificationType> getSupportedNotificationTypeSet() {
		return Set.of();
	}

	@Override
	public void importExternalData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {
		throw new UnsupportedOperationException("Import operation is not supported");
	}

	@Override
	public void exportInternalData(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId) {

		exportData(
				aSessionUser,
				true,
				BCcExternalFtConfiguration.getOutputPath(),
				BCnExternalSystemDataExportType.FINANCIAL_TEAM,
				(aExportLogCommand, aDataExportType) -> externalFtExportProvider.exportData(
						aSessionUser,
						aMarketMandantId,
						getExternalSystemId(),
						aDataExportType,
						aExportLogCommand),
				BCcExternalFtConfiguration.getArchiveDirectoryPath());
	}

	@Override
	public void notifyExternalSystem(BCnExternalSystemNotificationType aNotificationType, BCcDataId aDataId) {
		throw new IllegalArgumentException("Unsupporrted notification type [" + aNotificationType + "]");
	}
}
