package com.bcpraha.prj.psafs.bl.core.extsys.fad;

import java.io.File;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import java.util.function.BiFunction;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.fad.BCcAbstractExternalFadFinancialApprovalDocumentImportProvider.BCcExternalFadImportResult;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;

/**
 * <p>
 * Title: {@link BCcExternalFadProvider}
 * </p>
 * <p>
 * Description: Financial approval datalake
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.02.2023 11:36
 */
@Service
public class BCcExternalFadProvider extends BCcExternalCommonProvider implements BCiExternalFadProvider {

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	private BCiExternalFadExportScheduler deltaExportScheduler;

	@Autowired
	private BCiExternalFadExportProvider exportProvider;

	@Autowired
	private BCcExternalFadFinancialApprovalOpportunityIdentifiedDocumentImportProvider externalFadFinancialApprovalOpportunityIdentifiedDocumentImportProvider;

	@Autowired
	private BCcExternalFadFinancialApprovalReferenceIdentifiedDocumentImportProvider externalFadFinancialApprovalReferenceIdentifiedDocumentImportProvider;

	@Override
	protected void initializeProvider() {
		super.initializeProvider();

		BCcDataId externalSystemId = getExternalSystemId();
		deltaExportScheduler = getApplicationContext().getBean(
				BCcExternalFadExportScheduler.class,
				externalSystemId);
	}

	@Override
	protected BCnExternalSystemType getExternalSystemType() {
		return BCnExternalSystemType.FINANCIAL_APPROVAL_DATALAKE;
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedDataExportTypes() {
		return new BCnExternalSystemDataExportType[] {
				BCnExternalSystemDataExportType.FINANCIAL_APPROVAL,
		};
	}

	@Override
	public void importExternalData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {

		importOpportunityExternalData(aSessionUser, aProcessTask);
		importReferenceExternalData(aSessionUser, aProcessTask);
	}

	private void importOpportunityExternalData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {

		String inputPath = BCcExternalFadConfiguration.getOpportunityIdentifiedDealsheetsInputPath();
		importExternalData(aSessionUser, inputPath, externalFadFinancialApprovalOpportunityIdentifiedDocumentImportProvider, aProcessTask);
	}

	private void importReferenceExternalData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {
		String inputPath = BCcExternalFadConfiguration.getReferenceIdentifiedDealsheetsInputPath();
		importExternalData(aSessionUser, inputPath, externalFadFinancialApprovalReferenceIdentifiedDocumentImportProvider, aProcessTask);
	}

	private void importExternalData(
			BCiSessionUser aSessionUser,
			String aInputPath,
			BCiExternalFadFinancialApprovalDocumentImportProvider aImportProvider,
			BCcProcessTask<BCcDataId> aProcessTask) {

		if (StringUtils.isEmpty(aInputPath)) {
			return;
		}

		Set<Path> resourcePathSet = BCsCommonUtils.getResourcePathSet(aInputPath);
		Path path = resourcePathSet.stream().filter(e -> {
					File file = new File(e.toString());
					return file.isDirectory();
				}).findFirst()
				.orElse(null);

		if (path == null) {
			log.warn("Input directory does not exist!");
			return;
		}

		if (resourcePathSet.size() > 1) {
			throw new IllegalStateException("Multiple directory defined!");
		}

		importFile(
				aSessionUser,
				"FAD dealsheet import",
				null,
				false,
				false,
				path,
				(aDataId, aBCiExternalImportSourceMetadataResolver) -> new BCcExternalFadImportResult(aDataId, log),
				(aPath, aBCiExternalImportResult) -> {

					File file = new File(aPath.toString());
					if (!file.isDirectory()) {
						throw new IllegalStateException("Input is not directory!");
					}

					aImportProvider.importData(
							aSessionUser,
							file,
							aBCiExternalImportResult,
							(aResult) -> updateExternalSystemImportLog(aResult, false),
							aProcessTask);
				}, aResult -> aImportProvider.afterImport(aSessionUser, aResult, aProcessTask));
	}

	@Override
	public void exportInternalData(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId) {
		throw new UnsupportedOperationException("Import operation is not supported");
	}

	@Override
	public void exportInternalData(BCiSessionUser aSessionUser) {
		exportData(
				aSessionUser,
				true,
				BCcExternalFadConfiguration.getOutputPath(),
				BCnExternalSystemDataExportType.FINANCIAL_APPROVAL,
				(aExportLogCommand, aDataExportType) -> exportProvider.exportData(
						aSessionUser,
						getExternalSystemId(),
						aDataExportType,
						aExportLogCommand),
				BCcExternalFadConfiguration.getArchiveDirectoryPath());
	}

	@Override
	public void scheduleInternalDataExport(BCiSessionUser aSessionUser) {

		BCiExternalFadExportScheduler fullExportScheduler = createFullExportScheduler();
		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCsConcurrencyUtils.executeInPagedBatch(
				(BiFunction<BCcDataId, Integer, List<BCcDataId>>) financeDAO::getFinancialApprovalIdList,
				aFinancialApprovalId -> {
					fullExportScheduler.scheduleFinancialApprovalExport(aFinancialApprovalId);
					getLogger().debug("Financial approval export scheduling : [" + aFinancialApprovalId + "]!");
				},
				500,
				50,
				getTransactionalOptimisticConcurrencyMediator(), BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);

	}

	@Override
	public void notifyExternalSystem(BCnExternalSystemNotificationType aNotificationType, BCcDataId aDataId) {
		if (aDataId == null) {
			/* HPTASK simon.kohout 27.02.2023 15:06  */
			return;
		}

		if (BCnExternalSystemNotificationType.FINANCIAL_APPROVAL_UPDATE.equals(aNotificationType)) {
			deltaExportScheduler.scheduleFinancialApprovalExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.FINANCIAL_APPROVAL_DOCUMENT_UPDATE.equals(aNotificationType)) {
			deltaExportScheduler.scheduleFinancialApprovalDocumentExport(aDataId);
		}
		else {
			throw new IllegalArgumentException("Unsupported notification [" + aNotificationType + "]!");
		}
	}

	@Override
	public Set<BCnExternalSystemNotificationType> getSupportedNotificationTypeSet() {
		return Set.of(
				BCnExternalSystemNotificationType.FINANCIAL_APPROVAL_UPDATE,
				BCnExternalSystemNotificationType.FINANCIAL_APPROVAL_DOCUMENT_UPDATE);
	}

	private BCiExternalFadExportScheduler createFullExportScheduler() {

		BCiExternalFadExportScheduler externalIfdbExportScheduler = getApplicationContext().getBean(
				BCcExternalFadInitExportScheduler.class,
				getExternalSystemId());

		return externalIfdbExportScheduler;
	}
}
