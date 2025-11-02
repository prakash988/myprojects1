package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.io.InputStream;
import java.util.Collections;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcExternalFpcProvider}
 * </p>
 * <p>
 * Description: Fiat product catalog (FPC) provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2023 13:24
 */
@Service
public class BCcExternalFpcProvider extends BCcExternalCommonProvider implements BCiExternalFpcProvider {

	@Autowired
	private BCiExternalFpcImportProvider importProvider;

	@Override
	protected BCnExternalSystemType getExternalSystemType() {
		return BCnExternalSystemType.PRODUCT_CATALOG;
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
	public void importExternalData(
			BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {

		BCiExternalSystemConfigurationResolver externalSystemConfigurationResolver = getApplicationContext().getBean(
				BCiExternalSystemConfigurationResolver.class, getExternalSystemId());
		BCiExternalImportInitConfiguration<BCiExternalFpcImportResult> initConfiguration = importProvider.resolveImportInitConfiguration();

		importDataFromFile(
				aSessionUser,
				aProcessTask,
				BCcExternalFpcConfiguration.getInputPath(),
				BCcExternalFpcConfiguration.getFilePattern(),
				BCcExternalFpcConfiguration.getArchivePath(),
				"text/plain",
				BCcExternalFpcConfiguration.isUseTempDir(),
				BCcExternalFpcConfiguration.isRemoveProcessedFile(),
				false,
				initConfiguration.getProgressHolderResolver(),
				initConfiguration.getImportResultResolver(),
				(InputStream aInputStream, BCiProgressHolder aProgressHolder, BCiExternalFpcImportResult aImportResult, BCiExternalImportLogCommand<BCiExternalFpcImportResult> aExternalSystemLogCommand) ->
						importProvider.importData(
								aSessionUser,
								externalSystemConfigurationResolver,
								aInputStream,
								aProgressHolder,
								aExternalSystemLogCommand,
								aImportResult),
				null,
				aFpcImportResults -> importProvider.afterImport(
						aSessionUser,
						getExternalSystemId(),
						aFpcImportResults,
						() -> createExternalSystemLog(aSessionUser.getUserId(), BCnExternalSystemOperationType.DATA_IMPORT, null, null, null)));

		;
	}

	@Override
	public void exportInternalData(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId) {
		throw new UnsupportedOperationException("Method exportInternalData not supported.");
	}

}
