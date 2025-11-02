package com.bcpraha.prj.psafs.bl.core.extsys.fad;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionSynchronizationAdapter;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCcProgressHolder;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.common.BCsFileUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalDocumentOriginType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalPropertyType;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemNotifier;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcAbstractExternalImportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResultContext;
import com.bcpraha.prj.psafs.bl.core.resource.BCsResourceUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcExternalFinancialApprovalDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcExternalFinancialApprovalDocumentLogEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalDocumentTypeEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcAbstractExternalFadFinancialApprovalDocumentImportProvider}
 * </p>
 * <p>
 * Description: external fad import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 29.03.2023 13:07
 */
@Service
public abstract class BCcAbstractExternalFadFinancialApprovalDocumentImportProvider extends BCcExternalCommonImportProvider
		implements BCiExternalFadFinancialApprovalDocumentImportProvider {

	private static final int BUFFER_THRESHOLD = 10;

	@Autowired
	private BCiExternalSystemNotifier externalSystemNotifier;

	@Override
	public void importData(
			BCiSessionUser aSessionUser,
			File aRoot,
			BCiExternalFadImportResult aImportResult,
			Consumer<BCiExternalFadImportResult> aUpdateExternalSystemImportLog,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCcDataId externalSystemLogId = aImportResult.getExternalSystemLogId();

		File[] files = aRoot.listFiles();
		if (files == null || files.length < 1) {
			return;
		}
		Set<File> fileSetToDelete = new HashSet<>(Arrays.asList(files));

		List<Pair<File, File>> pairFileList = resolveFilePairList(aRoot);

		BCiProgressHolder progressHolder = aProcessTask != null ? new BCcProgressHolder(aProcessTask, pairFileList.size()) : null;

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCsConcurrencyUtils.executeInBatch(
				pairFileList,
				aPairList -> {
					BCcUserEO currentUserEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
					BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
							externalSystemLogId,
							LockMode.NONE);

					BCcFinancialApprovalDocumentTypeEO dealSheetFinancialApprovalDocumentType = financeDAO.getDealSheetFinancialApprovalDocumentType();

					ArrayList<Pair<File, File>> savedFiles = new ArrayList<>();
					aPairList.forEach(aPair -> {
						File mainFile = aPair.getLeft();
						String normalizedFileName = normalizeFileName(mainFile.getName());

						List<BCcFinancialApprovalEO> financialApprovalList = financeDAO.getFinancialApprovalList(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								Pair.of(getFinancialApprovalPropertyType(), normalizedFileName));

						if (financialApprovalList == null || financialApprovalList.isEmpty()) {
							aImportResult.appendWarning(
									null,
									"Financial approval with " + getPropertyName() + " property with value [" + normalizedFileName + "] not found!");
							fileSetToDelete.remove(mainFile);
						}
						else {
							boolean isSaved = saveDocuments(
									externalSystemLogEO,
									aPair.getRight(),
									dealSheetFinancialApprovalDocumentType,
									currentUserEO,
									currentDate,
									financialApprovalList,
									aImportResult);

							if (isSaved) {
								savedFiles.add(aPair);
							}
							else {
								fileSetToDelete.remove(mainFile);
							}
						}

						if (progressHolder != null) {
							progressHolder.update();
						}

					});

					if (BCcExternalFadConfiguration.isDeleteImportedFiles()) {
						afterCommitDeleteFiles(savedFiles, aImportResult);
					}
					aUpdateExternalSystemImportLog.accept(aImportResult);
				},
				BUFFER_THRESHOLD,
				getTransactionalConcurrencyMediator(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);

		aImportResult.getFileSetToDelete().addAll(fileSetToDelete);
	}

	protected abstract String normalizeFileName(String aFileName);

	protected abstract BCnFinancialApprovalPropertyType getFinancialApprovalPropertyType();

	protected abstract String getPropertyName();

	private List<Pair<File, File>> resolveFilePairList(File aFile) {

		ArrayList<Pair<File, File>> fileList = new ArrayList<>();
		File[] files = aFile.listFiles();
		if (files != null) {
			for (File file : files) {

				List<File> allFiles = findAllFiles(file);

				List<Pair<File, File>> pairList = allFiles.stream().map(aFile1 -> Pair.of(
						file,
						aFile1)).collect(Collectors.toList());

				fileList.addAll(pairList);
			}
		}
		return fileList;
	}

	private List<File> findAllFiles(File aFile) {

		if (aFile == null) {
			return Collections.emptyList();
		}
		else if (aFile.isDirectory()) {
			List<File> fileList = new ArrayList<>();
			File[] files = aFile.listFiles();
			if (files != null) {
				for (File file : files) {
					fileList.addAll(findAllFiles(file));
				}
			}
			return fileList;
		}
		else {
			return Collections.singletonList(aFile);
		}
	}

	private boolean saveDocuments(
			BCcExternalSystemLogEO aExternalSystemLogEO,
			File aFile,
			BCcFinancialApprovalDocumentTypeEO aDealSheetFinancialApprovalDocumentType,
			BCcUserEO aCurrentUserEO,
			Date aCurrentDate,
			List<BCcFinancialApprovalEO> aFinancialApprovalList,
			BCiExternalFadImportResult aImportResult) {

		boolean saved = true;
		for (BCcFinancialApprovalEO financialApprovalEO : aFinancialApprovalList) {
			try {
				byte[] bytes = FileUtils.readFileToByteArray(aFile);
				BCiDocumentOTO documentOTO = createDocumentOTO(bytes, aFile.getName());
				BCcDocumentEO documentEO = BCsResourceUtils.insertDocument(getDaoManager(), documentOTO, false);

				BCcFinancialApprovalDocumentEO financialApprovalDocumentEO = findDocument(financialApprovalEO, aFile.getName());
				if (financialApprovalDocumentEO == null) {
					financialApprovalDocumentEO = createDocument(
							aFile,
							documentEO,
							financialApprovalEO,
							aDealSheetFinancialApprovalDocumentType,
							aExternalSystemLogEO,
							aCurrentUserEO,
							aCurrentDate);
					aImportResult.incrementInsertedRecordCount(null);
				}
				else {
					updateDocument(aFile, documentEO, financialApprovalDocumentEO, aExternalSystemLogEO, aCurrentUserEO, aCurrentDate);
					aImportResult.incrementUpdatedRecordCount(null);
				}

				externalSystemNotifier.notifyExternalSystem(
						BCnExternalSystemNotificationType.FINANCIAL_APPROVAL_DOCUMENT_UPDATE,
						financialApprovalDocumentEO.getFinancialApprovalDocumentId());
			}
			catch (IOException aE) {
				aImportResult.incrementFailedRecordCount(null);
				aImportResult.appendError(null, "Document saving failed!", aE);
				saved = false;
			}
		}
		return saved;
	}

	private BCcFinancialApprovalDocumentEO findDocument(BCcFinancialApprovalEO aFinancialApprovalEO, String aName) {

		return aFinancialApprovalEO.getFinancialApprovalDocumentCollection().stream()
				.filter(aFinancialApprovalDocumentEO -> {

					if (!aFinancialApprovalDocumentEO.getDocument().getDocumentName().equals(aName)) {
						return false;
					}
					if (!aFinancialApprovalDocumentEO.getFinancialApprovalDocumentType().isDealSheet()) {
						return false;
					}

					Collection<BCcExternalFinancialApprovalDocumentEO> externalFinancialApprovalDocumentCollection =
							aFinancialApprovalDocumentEO.getExternalFinancialApprovalDocumentCollection();

					if (externalFinancialApprovalDocumentCollection.size() != 1) {
						return false;
					}

					return externalFinancialApprovalDocumentCollection.stream()
							.allMatch(aExternalFinancialApprovalDocument ->
									aExternalFinancialApprovalDocument.getExternalLogCollection().stream()
											.allMatch(aExternalLog -> BCnExternalSystemOperationType.DATA_IMPORT.equals(aExternalLog.getExternalSystemLog().getOperationType()))
							);
				}).findAny().orElse(null);
	}

	private void updateDocument(
			File aFile,
			BCcDocumentEO aDocumentEO,
			BCcFinancialApprovalDocumentEO aFinancialApprovalDocumentEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCcUserEO aCurrentUserEO,
			Date aCurrentDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		aFinancialApprovalDocumentEO.setDocument(aDocumentEO);
		aFinancialApprovalDocumentEO.setCreatedBy(aCurrentUserEO);
		aFinancialApprovalDocumentEO.setCreatedAt(aCurrentDate);

		ArrayList<BCcExternalFinancialApprovalDocumentEO> externalFinancialApprovalDocumentList =
				new ArrayList<>(aFinancialApprovalDocumentEO.getExternalFinancialApprovalDocumentCollection());

		BCcExternalFinancialApprovalDocumentEO externalFinancialApprovalDocumentEO = externalFinancialApprovalDocumentList.get(0);
		externalFinancialApprovalDocumentEO.setExternalSystem(aExternalSystemLogEO.getExternalSystem());
		externalFinancialApprovalDocumentEO.setExternalDataChangedAt(new Date(aFile.lastModified()));

		BCcExternalFinancialApprovalDocumentLogEO newExternalFinancialApprovalDocumentLogEO = new BCcExternalFinancialApprovalDocumentLogEO();
		newExternalFinancialApprovalDocumentLogEO.setExternalSystemLog(aExternalSystemLogEO);
		newExternalFinancialApprovalDocumentLogEO.setExternalFinancialApprovalDocument(externalFinancialApprovalDocumentEO);

		financeDAO.insertExternalFinancialApprovalDocumentLog(newExternalFinancialApprovalDocumentLogEO);
	}

	private BCcFinancialApprovalDocumentEO createDocument(
			File aFile,
			BCcDocumentEO aDocumentEO,
			BCcFinancialApprovalEO aFinancialApprovalEO,
			BCcFinancialApprovalDocumentTypeEO aDealSheetFinancialApprovalDocumentType,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCcUserEO aCurrentUserEO,
			Date aCurrentDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalDocumentEO newFinancialApprovalDocumentEO = new BCcFinancialApprovalDocumentEO();
		newFinancialApprovalDocumentEO.setFinancialApproval(aFinancialApprovalEO);
		newFinancialApprovalDocumentEO.setFinancialApprovalDocumentType(aDealSheetFinancialApprovalDocumentType);
		newFinancialApprovalDocumentEO.setOriginType(BCnFinancialApprovalDocumentOriginType.USER);
		newFinancialApprovalDocumentEO.setDocument(aDocumentEO);
		newFinancialApprovalDocumentEO.setCreatedBy(aCurrentUserEO);
		newFinancialApprovalDocumentEO.setCreatedAt(aCurrentDate);

		BCcFinancialApprovalDocumentEO financialApprovalDocumentEO = financeDAO.insertFinancialApprovalDocument(
				newFinancialApprovalDocumentEO);

		BCcExternalFinancialApprovalDocumentEO newExternalFinancialApprovalDocumentEO = new BCcExternalFinancialApprovalDocumentEO();
		newExternalFinancialApprovalDocumentEO.setExternalSystem(aExternalSystemLogEO.getExternalSystem()); /* HPTASK marketa.jarkovska 04.04.2023 9:58 is it right */
		newExternalFinancialApprovalDocumentEO.setFinancialApprovalDocument(financialApprovalDocumentEO);
		newExternalFinancialApprovalDocumentEO.setMarketMandant(aFinancialApprovalEO.getMarketMandant());
		newExternalFinancialApprovalDocumentEO.setExternalDataIdent(null);
		newExternalFinancialApprovalDocumentEO.setExternalDataChangedAt(new Date(aFile.lastModified()));
		newExternalFinancialApprovalDocumentEO.setExportRequired(false);
		newExternalFinancialApprovalDocumentEO.setLastExternalExportLog(null);

		BCcExternalFinancialApprovalDocumentEO externalFinancialApprovalDocumentEO = financeDAO.insertExternalFinancialApprovalDocument(
				newExternalFinancialApprovalDocumentEO);

		BCcExternalFinancialApprovalDocumentLogEO newExternalFinancialApprovalDocumentLogEO = new BCcExternalFinancialApprovalDocumentLogEO();
		newExternalFinancialApprovalDocumentLogEO.setExternalSystemLog(aExternalSystemLogEO);
		newExternalFinancialApprovalDocumentLogEO.setExternalFinancialApprovalDocument(externalFinancialApprovalDocumentEO);

		financeDAO.insertExternalFinancialApprovalDocumentLog(newExternalFinancialApprovalDocumentLogEO);

		return financialApprovalDocumentEO;
	}

	private BCiDocumentOTO createDocumentOTO(byte[] aData, String aName) {

		BCigdDocumentOTO newDoc = new BCcgdDocumentOTO();
		newDoc.setDocumentData(aData);
		newDoc.setDocumentExtension(BCsFileUtils.getFileExtension(aName));
		newDoc.setDocumentName(BCsFileUtils.getFileName(aName));
		return newDoc;
	}

	private void afterCommitDeleteFiles(
			List<Pair<File, File>> aFileList,
			BCiExternalFadImportResult aImportResult) {

		TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {

			@Override
			public void afterCommit() {

				for (Pair<File, File> pair : aFileList) {
					File file = pair.getRight();
					boolean isDeleted = file.delete();
					if (!isDeleted) {
						File mainFile = pair.getLeft();
						aImportResult.getFileSetToDelete().remove(mainFile);
						aImportResult.appendWarning(null, "File " + file.getName() + "] deletion failed!");
					}
				}
			}
		});
	}

	@Override
	public void afterImport(BCiSessionUser aSessionUser, BCiExternalFadImportResult aImportResult, BCcProcessTask<BCcDataId> aProcessTask) {
		if (!BCcExternalFadConfiguration.isDeleteImportedFiles()) {
			return;
		}
		Set<File> fileSetToDelete = aImportResult.getFileSetToDelete();
		BCiProgressHolder progressHolder = new BCcProgressHolder(aProcessTask, fileSetToDelete == null ? 0 : fileSetToDelete.size(), 0);
		if (fileSetToDelete != null) {
			for (File file : fileSetToDelete) {
				boolean isDeleted = deleteEmptyDirectories(file);
				if (!isDeleted) {
					aImportResult.appendWarning(null, "File [" + file.getName() + "] is not empty!");
				}
				progressHolder.update();
			}
		}
	}

	private boolean deleteEmptyDirectories(File aFile) {
		if (aFile.isDirectory()) {
			boolean isEmpty = true;
			File[] files = aFile.listFiles();
			if (files != null) {
				for (File file : files) {
					isEmpty = deleteEmptyDirectories(file);
				}
			}
			if (isEmpty) {
				return aFile.delete();
			}
			else {
				return false;
			}
		}
		else {
			return false;
		}
	}

	public static final class BCcExternalFadImportResult extends BCcAbstractExternalImportResult<BCiExternalImportResultContext>
			implements BCiExternalFadImportResult {

		private Map<BCcDataId, BCiExternalImportResultContext> resultContextMap;
		private final Set<File> fileSetToDelete;

		private static final String DATA_CONTEXT_CODE = "FAD";

		/**
		 * @param aExternalLogId log id
		 * @param aLogger logger
		 */
		public BCcExternalFadImportResult(BCcDataId aExternalLogId, Logger aLogger) {
			super(aExternalLogId, aLogger);
			fileSetToDelete = new HashSet<>();
		}

		@Override
		public BCiExternalImportResultContext resolveResultContext(BCcDataId aMarketId, BCcDataId aMarketMandantId, String aDataContextCode) {
			if (!BCsObjectUtils.objectsEqual(DATA_CONTEXT_CODE, aDataContextCode)) {
				throw new IllegalArgumentException("Invalid context!");
			}

			return resolveResultContext(aMarketMandantId);
		}

		@Override
		public BCiExternalImportResultContext resolveResultContext(BCcDataId aMarketMandantId) {
			if (resultContextMap == null) {
				resultContextMap = new HashMap<>();
			}

			BCiExternalImportResultContext context = resultContextMap.computeIfAbsent(
					aMarketMandantId,
					marketMandantId -> new BCcFadImportResultContext(aMarketMandantId, DATA_CONTEXT_CODE));

			return context;
		}

		@Override
		public Set<File> getFileSetToDelete() {
			return fileSetToDelete;
		}

		@Override
		protected BCiExternalImportResultContext createTotalContext() {
			return resolveResultContext(null);
		}
	}

	private static final class BCcFadImportResultContext implements BCiExternalImportResultContext {

		private final BCcDataId marketMandantId;
		private final String dataContextCode;

		private BCcFadImportResultContext(BCcDataId aMarketMandantId, String aDataContextCode) {
			marketMandantId = aMarketMandantId;
			dataContextCode = aDataContextCode;
		}

		@Override
		public BCcDataId getMarketId() {
			return null;
		}

		@Override
		public BCcDataId getMarketMandantId() {
			return marketMandantId;
		}

		@Override
		public String getDataContextCode() {
			return dataContextCode;
		}

		@Override
		public boolean equals(Object aOther) {
			if (this == aOther) {
				return true;
			}
			if (aOther == null || getClass() != aOther.getClass()) {
				return false;
			}
			BCcFadImportResultContext that = (BCcFadImportResultContext) aOther;
			return Objects.equals(dataContextCode, that.dataContextCode);
		}

		@Override
		public int hashCode() {
			return Objects.hash(dataContextCode);
		}
	}
}
