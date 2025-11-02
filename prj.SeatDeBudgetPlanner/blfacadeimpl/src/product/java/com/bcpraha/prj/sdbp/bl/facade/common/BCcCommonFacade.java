package com.bcpraha.prj.sdbp.bl.facade.common;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Supplier;

import org.hibernate.LockMode;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.dao.OptimisticLockingFailureException;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.common.async.BCiAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.common.facade.BCcAbstractCommonFacade;
import com.bcpraha.common.spring.orm.async.BCiTransactionalAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.export.BCiDataExportExecutor;
import com.bcpraha.common.util.grid.config.BCsGridConfigUtils;
import com.bcpraha.common.util.report.BCiDataReportExecutor;
import com.bcpraha.common.util.validation.BCsValidationUtils;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.sdbp.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionCoreService;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.bl.core.system.BCiSystemCoreService;
import com.bcpraha.prj.sdbp.bl.core.system.BCnTransactionContext;
import com.bcpraha.prj.sdbp.bl.facade.common.logging.BCcEventLoggingScheduler;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserSessionEO;

/**
 * <p>
 * Title: {@link BCcCommonFacade}
 * </p>
 * <p>
 * Description: Common facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev:$
 * @date 4.2.2013 11:00:32
 */

public abstract class BCcCommonFacade extends BCcAbstractCommonFacade implements ApplicationContextAware {

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiTransactionalAsyncProcessTaskExecutor transactionalAsyncProcessExecutor;

	@Autowired
	private BCiAsyncProcessTaskExecutor asyncProcessExecutor;

	@Autowired
	private BCiDataReportExecutor<BCcDataId> dataReportExecutor;

	@Autowired
	private BCiDataExportExecutor<BCcDataId> dataExportExecutor;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	@Autowired
	private BCcEventLoggingScheduler eventLoggingScheduler;

	@Autowired
	private BCiSessionCoreService sessionCoreService;

	@Autowired
	private BCiSystemCoreService systemCoreService;

	private ApplicationContext applicationContext;

	/**
	 * Constructs {@link BCcCommonFacade}
	 */
	public BCcCommonFacade() {
		super();
	}

	/* Supportive services */

	/**
	 * Gets core com.bcpraha.prj.sdbp.bl.facade.session
	 *
	 * @return core com.bcpraha.prj.sdbp.bl.facade.session
	 */
	protected final BCiSessionUser getSessionUser() {
		return sessionCoreService.getSessionUser();
	}

	/**
	 * Gets DAO manager
	 *
	 * @return DAO manager
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

	/**
	 * Gets transactional asynchronous process executor
	 *
	 * @return transactional asynchronous process executor
	 */
	protected final BCiTransactionalAsyncProcessTaskExecutor getTransactionalAsyncProcessExecutor() {
		return transactionalAsyncProcessExecutor;
	}

	/**
	 * Gets asynchronous process executor
	 *
	 * @return asynchronous process executor
	 */
	protected final BCiAsyncProcessTaskExecutor getAsyncProcessExecutor() {
		return asyncProcessExecutor;
	}

	/**
	 * @return data report executor
	 */
	protected final BCiDataReportExecutor<BCcDataId> getDataReportExecutor() {
		return dataReportExecutor;
	}

	/**
	 * @return the data export executor
	 */
	protected BCiDataExportExecutor<BCcDataId> getDataExportExecutor() {
		return dataExportExecutor;
	}

	/**
	 * @return transaction concurrency mediator
	 */
	protected final BCiTransactionalConcurrencyMediator getTransactionalConcurrencyMediator() {
		return transactionalConcurrencyMediator;
	}

	/**
	 * @return event logging scheduler
	 */
	protected final BCcEventLoggingScheduler getEventLoggingScheduler() {
		return eventLoggingScheduler;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public final void setApplicationContext(ApplicationContext aApplicationContext) throws BeansException {
		this.applicationContext = aApplicationContext;
	}

	/**
	 * @return the applicationContext
	 */
	protected final ApplicationContext getApplicationContext() {
		return applicationContext;
	}

	protected void modifyGridConfiguration(
			BCiGridConfigurationOTO aGridConfiguration,
			Set<String> aFieldNameSet,
			Set<String> aExcludedFieldNameSet,
			Set<String> aHiddenFieldNameSet) {

		BCsGridConfigUtils.modifyGridConfiguration(aGridConfiguration, aFieldNameSet, aExcludedFieldNameSet, aHiddenFieldNameSet);
	}

	/**
	 * Validates the mandatory fields
	 *
	 * @param <T> Input data object
	 * @param aDataITO Data object
	 * @param aMandatoryFieldNameList The list of mandatory field names
	 */
	protected <T extends BCiInputDataObject> void validateMandatoryFields(T aDataITO, List<String> aMandatoryFieldNameList) {

		List<String> invalidFieldNameList = BCsValidationUtils.validateMandatoryFields(aDataITO, aMandatoryFieldNameList);
		if (!invalidFieldNameList.isEmpty()) {
			StringBuilder buffer = new StringBuilder();
			for (String fieldName : invalidFieldNameList) {
				if (buffer.length() > 0) {
					buffer.append(", ");
				}
				buffer.append(fieldName);
			}

			throw new BCxInvalidDataException("The following mandatory fields have to be filled: " + buffer + "!");
		}
	}

	protected final <T> boolean updateValue(T aNewValue, T aOldValue, Consumer<T> aSetter, boolean aIsChanged) {
		return BCsCommonUtils.updateValue(aNewValue, aOldValue, aSetter, aIsChanged);
	}

	/**
	 * Validates and updates a field value
	 *
	 * @param <T> the type of the value
	 * @param aNewValue New value
	 * @param aOldValue Old value
	 * @param aRequired Indicates whether the field is mandatory
	 * @param aFieldModificationPermissionLevelSupplier Permission level supplier
	 * @param aFieldName Name of the field
	 * @param aNewValueConsumer the new value consumer (a field setter method)
	 * @param aIsChanged IsChanged flag
	 */
	protected <T> boolean validateAndUpdateValue(
			T aNewValue,
			T aOldValue,
			boolean aRequired,
			Supplier<BCnPermissionLevel> aFieldModificationPermissionLevelSupplier,
			String aFieldName,
			Consumer<T> aNewValueConsumer,
			boolean aIsChanged) {

		return BCsFacadeValidationUtils.validateAndUpdateValue(
				aNewValue,
				aOldValue,
				aRequired,
				aFieldModificationPermissionLevelSupplier,
				aFieldName,
				aNewValueConsumer,
				aIsChanged);
	}

	/**
	 * Validates a field value
	 *
	 * @param <T> Data type
	 * @param aNewValue New value
	 * @param aOldValue Old value
	 * @param aRequired Indicates whether the field is mandatory
	 * @param aFieldModificationPermissionLevel Permission level
	 * @param aFieldName Name of the field
	 */
	protected <T> void validateValue(
			T aNewValue,
			T aOldValue,
			boolean aRequired,
			BCnPermissionLevel aFieldModificationPermissionLevel,
			String aFieldName) {

		BCsFacadeValidationUtils.validateValue(aNewValue, aOldValue, aRequired, aFieldModificationPermissionLevel, aFieldName);
	}

	/**
	 * Validates a field value
	 *
	 * @param <T> Data type
	 * @param aNewValue New value
	 * @param aOldValue Old value
	 * @param aRequired Indicates whether the field is mandatory
	 * @param aFieldModificationPermissionLevelSupplier Permission level supplier
	 * @param aFieldName Name of the field
	 */
	protected <T> void validateValue(
			T aNewValue,
			T aOldValue,
			boolean aRequired,
			Supplier<BCnPermissionLevel> aFieldModificationPermissionLevelSupplier,
			String aFieldName) {

		BCsFacadeValidationUtils.validateValue(aNewValue, aOldValue, aRequired, aFieldModificationPermissionLevelSupplier, aFieldName);
	}

	/**
	 * Validates the transaction
	 *
	 * @param aSessionUser the session user
	 * @param aTransactionEO the transaction
	 * @param aTransactionContext the transaction context
	 * @param aDataId the identifier of the data
	 */
	protected void validateTransaction(
			BCiSessionUser aSessionUser,
			BCcTransactionEO aTransactionEO,
			BCnTransactionContext aTransactionContext,
			BCcDataId aDataId) {

		if (aTransactionEO == null) {
			return;
		}

		BCcUserSessionEO userSessionEO = aTransactionEO.getUserSession();
		if (!BCsObjectUtils.objectsEqual(userSessionEO.getUserSessionId(), aSessionUser.getUserSessionId())) {
			throw new IllegalArgumentException("Invalid transaction user context!");
		}

		String transactionCode = aTransactionEO.getTransactionCode();
		systemCoreService.validateTransactionCode(transactionCode, aTransactionContext, aDataId);
	}

	/**
	 * Validates the transaction
	 *
	 * @param aSessionUser the session user
	 * @param aTransactionId the transaction identifier
	 * @param aTransactionContext the transaction context
	 * @param aDataId the identifier of the data
	 */
	protected void validateTransaction(
			BCiSessionUser aSessionUser,
			BCcDataId aTransactionId,
			BCnTransactionContext aTransactionContext,
			BCcDataId aDataId) {

		if (aTransactionId == null) {
			return;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.NONE);

		validateTransaction(aSessionUser, transactionEO, aTransactionContext, aDataId);
	}

	/**
	 * Creates the new transaction
	 *
	 * @param aSessionUser the session user
	 * @param aTransactionContext the transaction context
	 * @param aDataId the identifier of the data
	 * @return the new transaction
	 */
	protected BCcTransactionEO createTransaction(BCiSessionUser aSessionUser, BCnTransactionContext aTransactionContext, BCcDataId aDataId) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcUserSessionEO userSessionEO = systemDAO.getUserSession(aSessionUser.getUserSessionId(), LockMode.NONE);
		String transactionCode = systemCoreService.generateTransactionCode(aTransactionContext, aDataId);

		BCcTransactionEO transactionEO = new BCcTransactionEO();
		transactionEO.setUserSession(userSessionEO);
		transactionEO.setTransactionCode(transactionCode);

		transactionEO = systemDAO.insertTransaction(transactionEO);
		return transactionEO;
	}

	/**
	 * Validates optimistic locking within the transaction
	 *
	 * @param aDataEO the data EO
	 * @param aTransactionOriginalChangeTimestamp the original timestamp stored in the transaction entity
	 */
	protected void validateTransactionOptimisticLocking(BCcCommonPersistentEO aDataEO, Long aTransactionOriginalChangeTimestamp) {

		if (!BCsObjectUtils.objectsEqual(aDataEO.getChangeTimestamp(), aTransactionOriginalChangeTimestamp)) {
			throw new OptimisticLockingFailureException("The record [" + aDataEO.getDataId()
					+ "] was updated or deleted by another transaction! The original timestamp [" + aTransactionOriginalChangeTimestamp
					+ "], changed timestamp [" + aDataEO.getChangeTimestamp() + "]!");
		}
	}

	/**
	 * Validates value range (e.g. dates)
	 *
	 * @param aValue value
	 * @param aDateRange date range
	 * @param aFieldName field name
	 */
	protected void validateDateRangeRange(Date aValue, BCcDateRange aDateRange, String aFieldName) {
		if (aValue == null) {
			return;
		}

		BCsFacadeValidationUtils.validateValueRange(
				aValue,
				aDateRange != null ? aDateRange.getStartDate() : null,
				aDateRange != null ? aDateRange.getEndDate() : null,
				aFieldName);
	}

	/**
	 * Normalizes the "valid since" value
	 *
	 * @param aSessionUser the session user
	 * @param aValidSince the valid since value
	 * @param aStartOfMonth start of month
	 * @return normalized value
	 */
	protected Date normalizeValidSince(BCiSessionUser aSessionUser, Date aValidSince, boolean aStartOfMonth) {

		if (aValidSince == null) {
			return null;
		}

		Calendar calendar = Calendar.getInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());

		calendar.setTime(aValidSince);
		if (aStartOfMonth) {
			BCsDateTimeUtils.resolveStartOfMonth(calendar);
		}
		else {
			BCsDateTimeUtils.resolveStartOfDay(calendar);
		}

		BCsDateTimeUtils.clearCalendarMillis(calendar);
		Date validSince = calendar.getTime();

		return validSince;

	}

	/**
	 * Normalizes the "valid until" value
	 *
	 * @param aSessionUser the session user
	 * @param aValidUntil the valid until value
	 * @param aEndOfMonth end of month
	 * @return normalized value
	 */
	protected Date normalizeValidUntil(BCiSessionUser aSessionUser, Date aValidUntil, boolean aEndOfMonth) {

		if (aValidUntil == null) {
			return null;
		}

		Calendar calendar = Calendar.getInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());

		calendar.setTime(aValidUntil);
		if (aEndOfMonth) {
			BCsDateTimeUtils.resolveEndOfMonth(calendar);
		}
		else {
			BCsDateTimeUtils.resolveEndOfDay(calendar);
		}

		BCsDateTimeUtils.clearCalendarMillis(calendar);
		Date validUntil = calendar.getTime();

		return validUntil;
	}

	/**
	 * Creates modification context
	 *
	 * @param aSessionUser session user
	 * @return modification context
	 */
	protected BCcDataModificationContext createModificationContext(BCiSessionUser aSessionUser) {
		return new BCcDataModificationContext(aSessionUser, getDaoManager());
	}

}
