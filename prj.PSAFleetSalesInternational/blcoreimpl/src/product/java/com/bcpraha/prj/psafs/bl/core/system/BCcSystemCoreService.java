package com.bcpraha.prj.psafs.bl.core.system;

import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiFunction;
import java.util.function.Consumer;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.psafs.bl.core.common.BCiParallelStreamProvider;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;

/**
 * <p>
 * Title: {@link BCcSystemCoreService}
 * </p>
 * <p>
 * Description: System core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 16.3.2013 21:00:27
 */
@Service
public class BCcSystemCoreService extends BCcCommonCoreService implements BCiSystemCoreService {

	private static final char TRANSACTION_CODE_DELIMITER = '-';
	private static final int CLEAN_DATA_BUFFER_SIZE = 100;

	private static final int HISTORIC_DATA_MAX_AGE_IN_DAYS = 365;

	private static final int DONE_TASK_MAX_AGE_IN_DAYS = 14;

	private static final int ERROR_TASK_MAX_AGE_IN_DAYS = 30;

	@Autowired
	private BCcSystemConfigurationHelper systemConfigurationHelper;

	@Autowired
	private BCiParallelStreamProvider parallelStreamProvider;

	@Override
	public void cleanDatabase(int aTemporaryDataMaxAge) {

		Date createEndDate = resolveEndDate(aTemporaryDataMaxAge);

		releaseExternalSystemLogDocuments(createEndDate);

		cleanTemporaryDocuments(createEndDate);
		cleanTransactions(createEndDate);
		cleanTasks();
	}

	/**
	 * Clean old temporary documents
	 *
	 * @param aCreateEndDate The end date filter
	 */
	private void cleanTemporaryDocuments(Date aCreateEndDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		deleteInBuffer(
				(aStartIndex, aRecordCount) -> resourceDAO.getDocumentList(
						null, aCreateEndDate, null, true, aStartIndex, aRecordCount),
				resourceDAO::deleteDocument,
				CLEAN_DATA_BUFFER_SIZE);
	}

	/**
	 * Clean old transactions
	 *
	 * @param aCreateEndDate The end date filter
	 */
	private void cleanTransactions(Date aCreateEndDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		deleteInBuffer(
				(aStartIndex, aRecordCount) -> systemDAO.getTransactionList(null, aCreateEndDate, false, aStartIndex, aRecordCount),
				systemDAO::deleteTransaction,
				CLEAN_DATA_BUFFER_SIZE);
	}

	/**
	 * Clean old tasks
	 */
	private void cleanTasks() {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		Date doneTaskPerformedAtEndDate = resolveEndDateFromDays(DONE_TASK_MAX_AGE_IN_DAYS);

		deleteInBuffer(
				(aStartIndex, aRecordCount) -> systemDAO.getTaskList(
						null,
						BCnTaskState.DONE,
						BCcDateRange.of(null, doneTaskPerformedAtEndDate),
						aStartIndex,
						aRecordCount),
				systemDAO::deleteTask,
				CLEAN_DATA_BUFFER_SIZE);

		Date errorTaskPerformedAtEndDate = resolveEndDateFromDays(ERROR_TASK_MAX_AGE_IN_DAYS);
		deleteInBuffer(
				(aStartIndex, aRecordCount) -> systemDAO.getTaskList(
						null,
						BCnTaskState.ERROR,
						BCcDateRange.of(null, errorTaskPerformedAtEndDate),
						aStartIndex,
						aRecordCount),
				systemDAO::deleteTask,
				CLEAN_DATA_BUFFER_SIZE);
	}

	@Override
	public void cleanHistoryData() {

		Date createEndDate = resolveEndDateFromDays(HISTORIC_DATA_MAX_AGE_IN_DAYS);

		BCiDaoManager daoManager = getDaoManager();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		parallelStreamProvider.executeParallelOperations(Arrays.asList(BCnExternalSystemType.values()), aExternalSystemType -> {
			deleteInBuffer(
					(aStartIndex, aRecordCount) -> externalSystemDAO.getExternalSystemLogList(
							null,
							aExternalSystemType.getItemCode(),
							null,
							null,
							null,
							createEndDate,
							null,
							true,
							aStartIndex,
							aRecordCount),
					externalSystemDAO::deleteExternalSystemLog,
					10);

		}, aExternalSystemType -> "External system log deletaion - " + aExternalSystemType.getName());

	}

	private void releaseExternalSystemLogDocuments(Date aCreateEndDate) {
		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

		deleteInBuffer(
				(aStartIndex, aRecordCount) -> externalSystemDAO.getExternalSystemLogList(
						null,
						null, null,
						null,
						null,
						aCreateEndDate,
						true,
						null,
						aStartIndex,
						aRecordCount),
				aExternalSystemLogEO -> {
					aExternalSystemLogEO.setDocument(null);
				},
				CLEAN_DATA_BUFFER_SIZE);
	}

	/**
	 * Resolves end date
	 *
	 * @param aTemporaryDataMaxAge Max age in hours when the temporary data are stored in the database
	 * @return "create" end date
	 */
	private Date resolveEndDate(int aTemporaryDataMaxAge) {
		Date endDate = BCsDateTimeUtils.createCurrentDate();
		endDate = BCsDateTimeUtils.add(endDate, -BCsDateTimeUtils.MILLISECONDS_PER_HOUR * aTemporaryDataMaxAge);
		return endDate;
	}

	/**
	 * Resolves end date
	 *
	 * @param aTemporaryDataMaxAge Max age in days when the temporary data are stored in the database
	 * @return "create" end date
	 */
	private Date resolveEndDateFromDays(int aTemporaryDataMaxAge) {
		Date endDate = BCsDateTimeUtils.createCurrentDate();
		endDate = BCsDateTimeUtils.add(endDate, -BCsDateTimeUtils.MILLISECONDS_PER_DAY * aTemporaryDataMaxAge);
		return endDate;
	}

	@Override
	public BCnUserRole resolveUserRole(BCcDataId aMarketId, BCcDataId aMandantId, BCcDataId aUserId) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);

		BCnUserRole currentUserRole = null;
		Collection<BCcUserRoleEO> userRoleCollection = userEO.getUserRoleCollection();
		for (BCcUserRoleEO userRoleEO : userRoleCollection) {
			if (BCsObjectUtils.objectsEqual(aMarketId, userRoleEO.getMarketId())
					&& BCsObjectUtils.objectsEqual(aMandantId, userRoleEO.getMandantId())) {
				currentUserRole = userRoleEO.getUserRoleDefinition().getUserRole();
				break;
			}
		}

		return currentUserRole;
	}

	@Override
	public boolean resolveUserRoleExists(
			BCcDataId aMarketId,
			BCcDataId aUserId,
			Boolean aIsConfidentialDataAccessible,
			Collection<BCnUserRole> aUserRoleCollection) {

		if (aUserRoleCollection == null) {
			return false;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);

		Collection<BCcUserRoleEO> userRoleCollection = userEO.getUserRoleCollection();
		for (BCcUserRoleEO userRoleEO : userRoleCollection) {
			if (!BCsObjectUtils.objectsEqual(aMarketId, userRoleEO.getMarketId())) {
				boolean noRestrictionExist = userRoleEO.getUserRoleMarketRestrictionCollection().stream()
						.noneMatch(e -> BCsObjectUtils.objectsEqual(e.getMarketId(), aMarketId));
				if (noRestrictionExist) {
					continue;
				}
			}
			if (aIsConfidentialDataAccessible != null && aIsConfidentialDataAccessible != userRoleEO.isConfidentialDataAccessible()) {
				continue;
			}

			for (BCnUserRole userRole : aUserRoleCollection) {
				if (BCsObjectUtils.objectsEqual(userRole, userRoleEO.getUserRoleDefinition().getUserRole())) {
					return true;
				}
			}
		}

		return false;
	}

	@Override
	public String generateTransactionCode(BCnTransactionContext aTransactionContext, BCcDataId aDataId) {

		if (aTransactionContext == null) {
			throw new IllegalArgumentException("Missing the transaction context!");
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		String transactionCode = aTransactionContext.getItemCode()
				+ TRANSACTION_CODE_DELIMITER
				+ (aDataId == null ? "null" : aDataId.toString())
				+ TRANSACTION_CODE_DELIMITER
				+ BCsCommonUtils.formatDateTime(
				currentDate,
				"yyyyMMddhhmmssSSS",
				BCsCommonConsts.DEFAULT_TIME_ZONE,
				BCsCommonConsts.DEFAULT_LOCALE);

		return transactionCode;
	}

	@Override
	public void validateTransactionCode(String aTransactionCode, BCnTransactionContext aTransactionContext, BCcDataId aDataId) {
		if (aTransactionCode == null) {
			throw new IllegalArgumentException("Missing the transaction code!");
		}
		if (aTransactionContext == null) {
			throw new IllegalArgumentException("Missing the transaction context!");
		}

		String[] values = StringUtils.split(aTransactionCode, TRANSACTION_CODE_DELIMITER);
		if (values.length != 3) {
			throw new IllegalArgumentException("Invalid transaction code!");
		}

		BCnTransactionContext parsedTransactionContext = BCnTransactionContext.findItem(values[0]);
		if (!BCsObjectUtils.objectsEqual(parsedTransactionContext, aTransactionContext)) {
			throw new IllegalArgumentException("Invalid transaction code (transaction context)!");
		}

		BCcDataId parsedDataId = "null".equals(values[1]) ? null : new BCcDataId(values[1]);
		if (!BCsObjectUtils.objectsEqual(parsedDataId, aDataId)) {
			throw new IllegalArgumentException("Invalid transaction code (dataId)!");
		}
	}

	private <T extends BCcCommonPersistentEO> void deleteInBuffer(
			BiFunction<Integer, Integer, List<T>> aItemSupplier,
			Consumer<T> aItemConsumer,
			int aBufferSize) {

		deleteInBuffer(aItemSupplier, e -> {
			if (e == null) {
				return false;
			}
			aItemConsumer.accept(e);
			return true;
		}, aBufferSize);
	}

	private <T extends BCcCommonPersistentEO> void deleteInBuffer(
			BiFunction<Integer, Integer, List<T>> aItemSupplier,
			BCiTemporaryDataDeletionFunction<T> aItemConsumer,
			int aBufferSize) {

		Boolean cont;
		AtomicInteger skippedItemCounter = new AtomicInteger(0);

		do {
			final int curr = skippedItemCounter.get();
			cont = getTransactionalConcurrencyMediator().execute(
					() -> {
						List<T> list = aItemSupplier.apply(curr, aBufferSize);
						if (list.isEmpty()) {
							return false;
						}

						long skippedItemCount = list.stream().map(aItemConsumer::deleteTemporaryData).filter(e -> !e).count();
						skippedItemCounter.addAndGet(((Long) skippedItemCount).intValue());

						return true;
					},
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Buffered operation - startIndex: [" + curr + "], entryCount: [" + aBufferSize + "]");
		}
		while (Boolean.TRUE.equals(cont));
	}

	@Override
	public void clearSystemConfigurationCaches() {
		systemConfigurationHelper.evictCache();
	}

	@FunctionalInterface
	private interface BCiTemporaryDataDeletionFunction<T extends BCcCommonPersistentEO> {

		/**
		 * @param aTemporaryData temporary data
		 * @return true if data are deleted or false if the record is skipped
		 */
		boolean deleteTemporaryData(T aTemporaryData);
	}

}
