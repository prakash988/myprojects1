package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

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
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResultContext;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcExternalArcadProvider}
 * </p>
 * <p>
 * Description: External Arcad provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 3. 12. 2013 11:42:18
 */
@Service
public class BCcExternalArcadProvider extends BCcExternalCommonProvider implements BCiExternalArcadProvider {

	@Autowired
	private BCiExternalArcadActorImportProvider actorImportProvider;

	@Autowired
	private BCiExternalArcadAssignmentImportProvider assignmentImportProvider;

	@Autowired
	private BCiExternalArcadWebDacImportProvider webDacImportProvider;

	@Override
	protected BCnExternalSystemType getExternalSystemType() {
		return BCnExternalSystemType.ARCAD;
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
	public void importExternalData(BCiSessionUser aSessionUser, final BCcProcessTask<BCcDataId> aProcessTask) {
		importActorData(aSessionUser, aProcessTask);
		importAssigmentData(aSessionUser, aProcessTask);
		importWebDacData(aSessionUser, aProcessTask);
	}

	@Override
	public void importExternalActorData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {
		importActorData(aSessionUser, aProcessTask);
	}

	@Override
	public void importExternalActorAssignmentData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {
		importAssigmentData(aSessionUser, aProcessTask);
	}

	private void importActorData(BCiSessionUser aSessionUser, final BCcProcessTask<BCcDataId> aProcessTask) {

		BCiExternalSystemConfigurationResolver externalSystemConfigurationResolver = createExternalSystemConfigurationResolver();
		BCiExternalImportInitConfiguration<BCiExternalArcadActorImportResult> initConfiguration = actorImportProvider.resolveImportInitConfiguration();

		importDataFromFile(
				aSessionUser,
				aProcessTask,
				BCcExternalArcadConfiguration.getActorDataSourcePath(),
				BCcExternalArcadConfiguration.getActorFilePattern(),
				BCcExternalArcadConfiguration.getArchivePath(),
				"text/plain",
				BCcExternalArcadConfiguration.isUseTempDir(),
				BCcExternalArcadConfiguration.isRemoveProcessedFile(),
				false,
				initConfiguration.getProgressHolderResolver(),
				initConfiguration.getImportResultResolver(),
				(aInputStream, aProgressHolder, aImportResult, aExternalSystemLogCommand) -> actorImportProvider.importData(
						aSessionUser,
						externalSystemConfigurationResolver,
						aInputStream,
						aProgressHolder,
						aExternalSystemLogCommand,
						aImportResult),
				aImportResult -> actorImportProvider.afterImport(aSessionUser, aImportResult),
				null);

	}

	private void importAssigmentData(BCiSessionUser aSessionUser, final BCcProcessTask<BCcDataId> aProcessTask) {

		BCiExternalSystemConfigurationResolver externalSystemConfigurationResolver = createExternalSystemConfigurationResolver();
		BCiExternalImportInitConfiguration<BCiExternalArcadAssignmentImportResult> initConfiguration = assignmentImportProvider.resolveImportInitConfiguration();

		importDataFromFile(
				aSessionUser,
				aProcessTask,
				BCcExternalArcadConfiguration.getAssigmentDataSourcePath(),
				BCcExternalArcadConfiguration.getAssignmentFilePattern(),
				BCcExternalArcadConfiguration.getArchivePath(),
				"text/plain",
				BCcExternalArcadConfiguration.isUseTempDir(),
				BCcExternalArcadConfiguration.isRemoveProcessedFile(),
				false,
				initConfiguration.getProgressHolderResolver(),
				initConfiguration.getImportResultResolver(),
				(aInputStream, aProgressHolder, aImportResult, aExternalSystemLogCommand) -> assignmentImportProvider.importData(
						aSessionUser,
						externalSystemConfigurationResolver,
						aInputStream,
						aProgressHolder,
						aExternalSystemLogCommand,
						aImportResult),
				aImportResult -> assignmentImportProvider.afterImport(aSessionUser, aImportResult),
				null);

	}

	private void importWebDacData(BCiSessionUser aSessionUser, final BCcProcessTask<BCcDataId> aProcessTask) {

		BCiExternalSystemConfigurationResolver externalSystemConfigurationResolver = createExternalSystemConfigurationResolver();
		BCiExternalImportInitConfiguration<BCiExternalImportResult<BCiExternalImportResultContext>> initConfiguration = webDacImportProvider.resolveImportInitConfiguration();

		importDataFromFile(
				aSessionUser,
				aProcessTask,
				BCcExternalArcadConfiguration.getWebDacDataSourcePath(),
				BCcExternalArcadConfiguration.getWebDacFilePattern(),
				BCcExternalArcadConfiguration.getArchivePath(),
				"text/plain",
				BCcExternalArcadConfiguration.isUseTempDir(),
				BCcExternalArcadConfiguration.isRemoveProcessedFile(),
				false,
				initConfiguration.getProgressHolderResolver(),
				initConfiguration.getImportResultResolver(),
				(aInputStream, aProgressHolder, aImportResult, aExternalSystemLogCommand) -> webDacImportProvider.importData(
						aSessionUser,
						externalSystemConfigurationResolver,
						aInputStream,
						aProgressHolder,
						aExternalSystemLogCommand,
						aImportResult),
				aImportResult -> webDacImportProvider.afterImport(aSessionUser, aImportResult),
				null);

	}

	@Override
	public void updateExternalArcadData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {
		actorImportProvider.updateExternalArcadData(aSessionUser);
	}

	@Override
	public void exportInternalData(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId) {
		throw new UnsupportedOperationException("Method exportInternalData not supported.");
	}
}
