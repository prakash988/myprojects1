package com.bcpraha.prj.psafs.bl.core.extsys.dialog;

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
 * Title: {@link BCcExternalDialogProvider}
 * </p>
 * <p>
 * Description: BCcExternalDialogProvider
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
@Service
public class BCcExternalDialogProvider extends BCcExternalCommonProvider implements BCiExternalDialogProvider {

	@Autowired
	private BCiExternalDialogExportProvider externalDialogExportProvider;

	@Override
	protected BCnExternalSystemType getExternalSystemType() {
		return BCnExternalSystemType.DIALOG;
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedDataExportTypes() {
		return new BCnExternalSystemDataExportType[] {
				BCnExternalSystemDataExportType.DIALOG,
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
				BCcExternalDialogConfiguration.getOutputPath(),
				BCnExternalSystemDataExportType.DIALOG,
				(aExportLogCommand, aDataExportType) -> externalDialogExportProvider.exportData(
						aSessionUser,
						aMarketMandantId,
						getExternalSystemId(),
						aDataExportType,
						aExportLogCommand),
				BCcExternalDialogConfiguration.getArchiveDirectoryPath());
	}

	@Override
	public void notifyExternalSystem(BCnExternalSystemNotificationType aNotificationType, BCcDataId aDataId) {
		throw new IllegalArgumentException("Unsupporrted notification type [" + aNotificationType + "]");
	}
}
