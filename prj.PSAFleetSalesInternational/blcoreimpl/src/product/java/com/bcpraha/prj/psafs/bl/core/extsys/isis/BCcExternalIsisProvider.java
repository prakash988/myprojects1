package com.bcpraha.prj.psafs.bl.core.extsys.isis;

import java.util.Collections;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcExternalIsisProvider}
 * </p>
 * <p>
 * Description: External isis provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/30/2022 3:31 PM
 */
@Service
public class BCcExternalIsisProvider extends BCcExternalCommonProvider implements BCiExternalIsisProvider{

	@Autowired
	private BCiExternalIsisImportProvider importProvider;

	@Override
	protected BCnExternalSystemType getExternalSystemType() {
		return BCnExternalSystemType.ISIS;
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
		BCiExternalSystemConfigurationResolver externalSystemConfigurationResolver = createExternalSystemConfigurationResolver();
		BCiExternalImportInitConfiguration<BCiExternalIsisImportResult> initConfiguration = importProvider.resolveImportInitConfiguration(
		);

		importDataFromFile(
				aSessionUser,
				aProcessTask,
				BCcExternalIsisConfiguration.getInputPath(),
				BCcExternalIsisConfiguration.getFilePattern(),
				BCcExternalIsisConfiguration.getArchivePath(),
				"text/plain",
				BCcExternalIsisConfiguration.isUseTempDir(),
				BCcExternalIsisConfiguration.isRemoveProcessedFile(),
				false,
				initConfiguration.getProgressHolderResolver(),
				initConfiguration.getImportResultResolver(),
				(aInputStream, aProgressHolder, aImportResult, aExternalSystemLogCommand) -> importProvider.importData(
						aSessionUser,
						externalSystemConfigurationResolver,
						aInputStream,
						aProgressHolder,
						aExternalSystemLogCommand, aImportResult),
				aImportResult -> importProvider.afterImport(aSessionUser, aImportResult),
				null);
	}

	@Override
	public void exportInternalData(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId) {
		throw new UnsupportedOperationException("Method exportInternalData not supported.");
	}
}
