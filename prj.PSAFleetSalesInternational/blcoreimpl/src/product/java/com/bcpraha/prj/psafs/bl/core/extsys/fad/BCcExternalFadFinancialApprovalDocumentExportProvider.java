package com.bcpraha.prj.psafs.bl.core.extsys.fad;

import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonExportProvider;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcExternalFinancialApprovalDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcExternalFinancialApprovalDocumentLogEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;

/**
 * <p>
 * Title: {@link BCcExternalFadFinancialApprovalDocumentExportProvider}
 * </p>
 * <p>
 * Description: FAD Financial approval document export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.02.2023 16:42
 */
@Service
public class BCcExternalFadFinancialApprovalDocumentExportProvider extends BCcExternalCommonExportProvider {

	/**
	 * @param aZipOutputStream zip output stream
	 * @param aExportContextHolder export context holder
	 */
	public void exportData(ZipOutputStream aZipOutputStream, BCiExternalFadExportContextHolder aExportContextHolder) {

		List<BCcDataId> dataIdList = getTransactionalConcurrencyMediator().execute(
				() -> resolveExportedEntityIdList(aExportContextHolder, true, null),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"EXPORT");

		AtomicInteger processedRecordCount = new AtomicInteger(0);
		if (!dataIdList.isEmpty()) {
			BCiDaoManager daoManager = getDaoManager();
			BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
			BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

			executeInBatch(dataIdList, aBuffer -> {
				BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
						aExportContextHolder.getExternalSystemLogId(),
						LockMode.NONE);

				for (BCcDataId dataId : aBuffer) {
					BCcExternalFinancialApprovalDocumentEO externalFinancialApprovalDocumentEO = financeDAO.getExternalFinancialApprovalDocument(
							dataId,
							LockMode.PESSIMISTIC_WRITE);

					BCcFinancialApprovalDocumentEO financialApprovalDocumentEO = externalFinancialApprovalDocumentEO.getFinancialApprovalDocument();
					BCcDocumentEO documentEO = financialApprovalDocumentEO.getDocument();
					byte[] resourceData = BCsCommonDaoUtils.decodeResourceBinaryData(documentEO.getResourceData());

					String externalFinancialApprovalDocumentIdent = resolveExternalFinancialApprovalDocumentIdent(externalFinancialApprovalDocumentEO);
					String fileName = externalFinancialApprovalDocumentIdent + ".xlsx";
					if (documentEO.getChangeDate() != null) {
						fileName += "_" + BCsCommonUtils.formatDateTime(
								documentEO.getChangeDate(),
								"yyyyMMddHHmmss",
								BCsLocaleContextHolder.getTimeZone(),
								BCsLocaleContextHolder.getLocale());
					}

					ZipEntry entry = new ZipEntry(fileName);
					try {
						aZipOutputStream.putNextEntry(entry);
						aZipOutputStream.write(resourceData);
						aZipOutputStream.closeEntry();

					}
					catch (Throwable aException) {
						throw new IllegalStateException("Dealsheet file write failed!", aException);
					}

					externalFinancialApprovalDocumentEO.setExportRequired(false);
					externalFinancialApprovalDocumentEO.setExternalDataIdent(externalFinancialApprovalDocumentIdent);

					BCcExternalFinancialApprovalDocumentLogEO externalFinancialApprovalDocumentLogEO = new BCcExternalFinancialApprovalDocumentLogEO();
					externalFinancialApprovalDocumentLogEO.setExternalFinancialApprovalDocument(externalFinancialApprovalDocumentEO);
					externalFinancialApprovalDocumentLogEO.setExternalSystemLog(externalSystemLogEO);
					financeDAO.insertExternalFinancialApprovalDocumentLog(externalFinancialApprovalDocumentLogEO);

					externalFinancialApprovalDocumentEO.setLastExternalExportLog(externalFinancialApprovalDocumentLogEO);

					processedRecordCount.addAndGet(1);
				}
			}, 20);
		}

		aExportContextHolder.incrementExportedDataCount(processedRecordCount.get());
		createExternalSystemLogItem(aExportContextHolder.getExternalSystemLogId(), null, "DS", processedRecordCount.get());

	}

	private String resolveExternalFinancialApprovalDocumentIdent(BCcExternalFinancialApprovalDocumentEO aFinancialApprovalDocumentEO) {
		if (StringUtils.isNotEmpty(aFinancialApprovalDocumentEO.getExternalDataIdent())) {
			return aFinancialApprovalDocumentEO.getExternalDataIdent();
		}
		BCcFinancialApprovalDocumentEO financialApprovalDocumentEO = aFinancialApprovalDocumentEO.getFinancialApprovalDocument();
		BCcFinancialApprovalEO financialApprovalEO = financialApprovalDocumentEO.getFinancialApproval();

		Set<String> identSet = financialApprovalEO.getFinancialApprovalDocumentCollection().stream().flatMap(e -> e.getExternalFinancialApprovalDocumentCollection().stream())
				.filter(e -> BCsObjectUtils.objectsEqual(e.getExternalSystem(), aFinancialApprovalDocumentEO.getExternalSystem()))
				.map(BCcExternalFinancialApprovalDocumentEO::getExternalDataIdent)
				.filter(StringUtils::isNotEmpty)
				.collect(Collectors.toSet());

		String identBase = "DS" + "_" + financialApprovalEO.getFinancialApprovalCode() + "_";
		String newIdent;
		int i = 0;
		do {
			newIdent = identBase + String.format("%02d", ++i);
		}
		while (identSet.contains(newIdent));

		return newIdent;
	}

	private List<BCcDataId> resolveExportedEntityIdList(
			BCiExternalFadExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aExternalSystemLogId) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		List<BCcDataId> externalFinancialApprovalIdList = financeDAO.getExternalFinancialApprovalDocumentIdList(
				aExportContextHolder.getMarketMandantIdSet(),
				BCnExternalSystemType.FINANCIAL_APPROVAL_DATALAKE.getItemCode(),
				aIsExportRequired,
				aExternalSystemLogId);
		return externalFinancialApprovalIdList;
	}

	/**
	 * Performs rollback
	 *
	 * @param aExportContextHolder holder
	 */
	public void performRollback(BCiExternalFadExportContextHolder aExportContextHolder) {

		List<BCcDataId> dataIdList = getTransactionalConcurrencyMediator().execute(
				() -> resolveExportedEntityIdList(aExportContextHolder, null, aExportContextHolder.getExternalSystemLogId()),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"EXPORT - ROLLBACK");

		if (!dataIdList.isEmpty()) {
			executeInBatch(dataIdList, aBuffer -> {

				BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();
				BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
						aExportContextHolder.getExternalSystemLogId(),
						LockMode.NONE);
				BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

				for (BCcDataId dataId : aBuffer) {

					BCcExternalFinancialApprovalDocumentEO externalFinancialApprovalDocumentEO = financeDAO.getExternalFinancialApprovalDocument(
							dataId,
							LockMode.PESSIMISTIC_WRITE);

					BCcExternalFinancialApprovalDocumentLogEO lastExternalExportLogEO = externalFinancialApprovalDocumentEO.getLastExternalExportLog();
					if (BCsObjectUtils.objectsEqual(lastExternalExportLogEO.getExternalSystemLog(), externalSystemLogEO)) {
						externalFinancialApprovalDocumentEO.setExportRequired(true);
					}

					externalFinancialApprovalDocumentEO.getExternalLogCollection().stream().filter(e -> BCsObjectUtils.objectsEqual(
									e.getExternalSystemLog(),
									externalSystemLogEO))
							.findFirst()
							.ifPresent(financeDAO::deleteExternalFinancialApprovalDocumentLog);
				}

			}, 100);

		}
	}

}
