package com.bcpraha.prj.psafs.bl.core.extsys.fad;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.zip.ZipOutputStream;

import org.apache.commons.io.FileUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.io.BCiTemporaryFileManager;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonExportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalDefaultExportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalMarketMandantExportContextHolder;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.reclid.BCcExternalReclidConfiguration;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;

/**
 * <p>
 * Title: {@link BCcExternalFadExportProvider}
 * </p>
 * <p>
 * Description: External FAD export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.02.2023 15:23
 */
@Service
public class BCcExternalFadExportProvider extends BCcExternalCommonExportProvider implements BCiExternalFadExportProvider {

	@Autowired
	private BCcExternalFadFinancialApprovalExportProvider financialApprovalExportProvider;

	@Autowired
	private BCcExternalFadFinancialApprovalDocumentExportProvider financialApprovalDocumentExportProvider;

	@Override
	public BCiExternalExportResult exportData(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalSystemId,
			BCnExternalSystemDataExportType aExportType,
			BCiExternalExportLogCommand aExportLogCommand) {

		BCiExternalFadExportContextHolder exportContextHolder = resolveExportContextHolder(
				aSessionUser,
				aExternalSystemId,
				aExportType,
				aExportLogCommand);

		if (exportContextHolder == null) {
			return null;
		}

		BCiTemporaryFileManager temporaryFileManager = createTemporaryFileManager(
				"FAD",
				null,
				BCcExternalReclidConfiguration.getTempDirectoryPath());

		BCiExternalExportResult exportResult;
		try {
			File tempFile = temporaryFileManager.createTemporaryFile();

			try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(tempFile))) {
				financialApprovalExportProvider.exportData(aSessionUser, bos, exportContextHolder);
			}
			catch (Throwable aException) {
				throw new RuntimeException("Reclid export failed!", aException);
			}

			File tempZipFile = temporaryFileManager.createTemporaryFile();
			try (ZipOutputStream bos = new ZipOutputStream(new FileOutputStream(tempZipFile))) {
				financialApprovalDocumentExportProvider.exportData(bos, exportContextHolder);
			}
			catch (Throwable aException) {
				throw new RuntimeException("Document export failed!", aException);
			}

			File exportFile = createExportFile(BCcExternalFadConfiguration.getOutputPath(), BCcExternalFadConfiguration.getFileNamePattern());
			exportResult = createResult(exportContextHolder.getExternalSystemLogId(), tempFile, exportContextHolder.getExportedDataCount());

			FileUtils.copyFile(tempFile, exportFile);
			FileUtils.deleteQuietly(tempFile);

			File exportZipFile = createExportFile(
					BCcExternalFadConfiguration.getOutputPath(),
					BCcExternalFadConfiguration.getZipFileNamePattern());

			FileUtils.copyFile(tempZipFile, exportZipFile);
			FileUtils.deleteQuietly(tempZipFile);
		}
		catch (Throwable aException) {
			boolean success = performRollback(exportContextHolder, aException);
			String msg = success ? "Rollback has been successful" : "Rollback has failed. !";
			throw new RuntimeException("Data export has failed!" + msg + " [" + exportContextHolder.getExternalSystemLogId() + "]", aException);
		}

		return exportResult;
	}

	private BCiExternalExportResult createResult(BCcDataId aExternalSystemLogId, File aFile, Integer aProcessRecordCount) {

		BCiDocumentOTO documentOTO = updateExternalSystemExportLog(
				aExternalSystemLogId,
				aFile,
				aProcessRecordCount,
				"csv");

		return new BCcExternalDefaultExportResult(
				aExternalSystemLogId,
				documentOTO,
				aProcessRecordCount);
	}

	private boolean performRollback(BCiExternalFadExportContextHolder aExportContextHolder, Throwable aException) {

		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

		try {
			financialApprovalExportProvider.performRollback(aExportContextHolder);
			financialApprovalDocumentExportProvider.performRollback(aExportContextHolder);

			getTransactionalConcurrencyMediator().execute(() -> {
				BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
						aExportContextHolder.getExternalSystemLogId(),
						LockMode.PESSIMISTIC_WRITE);
				externalSystemDAO.deleteExternalSystemLog(externalSystemLogEO);

			}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Financial approval export ROLLBACK");

		}
		catch (Exception aE) {
			getLogger().error("Export data rollback has failed!", aE);
			return false;
		}

		return true;
	}

	@Override
	protected String formatFileName(String aFileName, int aCounter) {
		String result = formatFileNameWithTimestamp(aFileName, aCounter);
		return result;
	}

	private BCiExternalFadExportContextHolder resolveExportContextHolder(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalSystemId,
			BCnExternalSystemDataExportType aExportType,
			BCiExternalExportLogCommand aExportLogCommand) {

		BCiExternalFadExportContextHolder exportContextHolder = getTransactionalConcurrencyMediator().execute(() -> {

			BCiDaoManager daoManager = getDaoManager();
			BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

			List<BCcExternalSystemConfigurationEO> externalSystemConfigurationList = externalSystemDAO.getExternalSystemConfigurationList(
					aExternalSystemId,
					null,
					null, true,
					null);

			Set<BCcDataId> marketMandantIdSet = externalSystemConfigurationList.stream().filter(BCcExternalSystemConfigurationEO::isExportProcessingSupported)
					.map(BCiMarketMandantDependentEO::getMarketMandantId).collect(Collectors.toSet());

			if (marketMandantIdSet.isEmpty()) {
				return null;
			}

			BCcDataId externalSystemLogId = aExportLogCommand.logExport(
					aSessionUser.getUserId(),
					BCnExternalSystemOperationType.DATA_EXPORT,
					aExportType,
					0,
					null);

			return new BCcExternalFadExportContextHolder(externalSystemLogId, marketMandantIdSet);

		}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "FAD export - init");

		return exportContextHolder;

	}

	private static final class BCcExternalFadExportContextHolder extends BCcExternalMarketMandantExportContextHolder
			implements BCiExternalFadExportContextHolder {

		/**
		 * External export context holder
		 *
		 * @param aExternalSystemLogId external system log id
		 * @param aMarketMandantIdSet market mandant id set
		 */
		private BCcExternalFadExportContextHolder(
				BCcDataId aExternalSystemLogId,
				Set<BCcDataId> aMarketMandantIdSet) {
			super(
					aExternalSystemLogId,
					null,
					aMarketMandantIdSet,
					null,
					null,
					null,
					null,
					Collections.emptyMap());
		}

	}
}