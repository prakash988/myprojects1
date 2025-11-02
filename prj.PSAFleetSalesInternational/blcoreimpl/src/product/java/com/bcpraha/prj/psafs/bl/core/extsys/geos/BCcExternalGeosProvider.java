package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.io.InputStream;
import java.util.Collections;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcExternalGeosProvider}
 * </p>
 * <p>
 * Description: External Geos provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.07.2018 14:10
 */
@Service
public class BCcExternalGeosProvider extends BCcExternalCommonProvider implements BCiExternalGeosProvider {

	@Autowired
	private BCiExternalGeosImportProvider importProvider;

	@Override
	protected BCnExternalSystemType getExternalSystemType() {
		return BCnExternalSystemType.GEOS;
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedDataExportTypes() {
		return new BCnExternalSystemDataExportType[0];
	}

	@Override
	public Set<BCnExternalSystemNotificationType> getSupportedNotificationTypeSet() {
		return Collections.emptySet();
	}

	@Override
	public void importExternalData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {

		BCiExternalSystemConfigurationResolver externalSystemConfigurationResolver = getApplicationContext().getBean(
				BCiExternalSystemConfigurationResolver.class, getExternalSystemId());
		BCiExternalImportInitConfiguration<BCiExternalGeosImportResult> initConfiguration = importProvider.resolveImportInitConfiguration(
				aSessionUser);

		importDataFromFile(
				aSessionUser,
				aProcessTask,
				BCcExternalGeosConfiguration.getInputPath(),
				BCcExternalGeosConfiguration.getFilePrefix(),
				BCcExternalGeosConfiguration.getArchiveDirectoryPath(),
				"text/plain",
				BCcExternalGeosConfiguration.isUseTempDir(),
				BCcExternalGeosConfiguration.isRemoveProcessedFiled(),
				true,
				initConfiguration.getProgressHolderResolver(),
				initConfiguration.getImportResultResolver(),
				(InputStream aInputStream, BCiProgressHolder aProgressHolder, BCiExternalGeosImportResult aImportResult, BCiExternalImportLogCommand<BCiExternalGeosImportResult> aExternalSystemLogCommand) ->
						importProvider.importData(
								aSessionUser,
								externalSystemConfigurationResolver,
								aInputStream,
								aProgressHolder,
								aExternalSystemLogCommand,
								aImportResult),
				null,
				aImportResultSet -> importProvider.afterImport(aSessionUser, aImportResultSet));

	}

	@Override
	public void exportInternalData(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId) {
		throw new UnsupportedOperationException("Method exportInternalData not supported.");
	}
}
