package com.bcpraha.prj.psafs.bl.facade.common;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Supplier;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.OptimisticLockingFailureException;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.grid.BCiGridConfigSortOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.common.async.BCiAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.common.facade.BCcAbstractCommonFacade;
import com.bcpraha.common.spring.orm.async.BCiTransactionalAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator.BCnCommandType;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.export.BCiDataExportExecutor;
import com.bcpraha.common.util.grid.config.BCsGridConfigUtils;
import com.bcpraha.common.util.validation.BCsValidationUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.core.common.BCiParallelStreamProvider;
import com.bcpraha.prj.psafs.bl.core.common.BCiTransactionalOptimisticConcurrencyMediator;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalProviderManager;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemNotifier;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCiBusinessCodeGeneratorProvider;
import com.bcpraha.prj.psafs.bl.core.system.BCiSystemCoreService;
import com.bcpraha.prj.psafs.bl.core.system.BCnTransactionContext;
import com.bcpraha.prj.psafs.bl.core.task.BCiTaskManager;
import com.bcpraha.prj.psafs.bl.facade.common.report.BCiPsafsDataReportExecutor;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserSessionEO;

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

public abstract class BCcCommonFacade extends BCcAbstractCommonFacade {

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiTransactionalAsyncProcessTaskExecutor transactionalAsyncProcessExecutor;

	@Autowired
	private BCiAsyncProcessTaskExecutor asyncProcessExecutor;

	@Autowired
	private BCiDataExportExecutor<BCcDataId> dataExportExecutor;

	@Autowired
	private BCiPsafsDataReportExecutor dataReportExecutor;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	@Autowired
	private BCiTransactionalOptimisticConcurrencyMediator transactionalOptimisticConcurrencyMediator;

	@Autowired
	private BCiTransactionalModificationExecutor transactionalModificationExecutor;

	@Autowired
	private BCiParallelStreamProvider parallelStreamProvider;

	@Autowired
	private BCiExternalProviderManager externalProviderManager;

	@Autowired
	private BCiExternalSystemNotifier externalSystemNotifier;

	@Autowired
	private BCiSessionCoreService sessionCoreService;

	@Autowired
	private BCiSystemCoreService systemCoreService;

	@Autowired
	private BCiBusinessCodeGeneratorProvider businessCodeGeneratorProvider;

	@Autowired
	private BCiTaskManager taskManager;

	/**
	 * Constructs {@link BCcCommonFacade}
	 */
	public BCcCommonFacade() {
		super();
	}

	/* Supportive services */

	/**
	 * Gets core session
	 *
	 * @return core session
	 */
	protected final BCiSessionUser getSessionUser() {
		BCiSessionUser sessionUser = sessionCoreService.getSessionUser();
		return sessionUser;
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
	 * Gets external provider manager
	 *
	 * @return provider manager
	 */
	protected final BCiExternalProviderManager getExternalProviderManager() {
		return externalProviderManager;
	}

	/**
	 * @return the externalSystemNotificationService
	 */
	protected final BCiExternalSystemNotifier getExternalSystemNotifier() {
		return externalSystemNotifier;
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
	 * Gets data export executor
	 *
	 * @return data export executor
	 */
	protected final BCiDataExportExecutor<BCcDataId> getDataExportExecutor() {
		return dataExportExecutor;
	}

	/**
	 * @return the data report executor
	 */
	protected final BCiPsafsDataReportExecutor getDataReportExecutor() {
		return dataReportExecutor;
	}

	/**
	 * @return the transactionalConcurrencyMediator
	 */
	protected final BCiTransactionalConcurrencyMediator getTransactionalConcurrencyMediator() {
		return transactionalConcurrencyMediator;
	}

	/**
	 * @return the transactionalConcurrencyMediator
	 */
	protected final BCiTransactionalOptimisticConcurrencyMediator getTransactionalOptimisticConcurrencyMediator() {
		return transactionalOptimisticConcurrencyMediator;
	}

	/**
	 * @return transactional modification executor
	 */
	protected final BCiTransactionalModificationExecutor getTransactionalModificationExecutor() {
		return transactionalModificationExecutor;
	}

	/**
	 * @return parallel stream
	 */
	protected final BCiParallelStreamProvider getParallelStreamProvider() {
		return parallelStreamProvider;
	}

	/**
	 * @return business code generator provider
	 */
	protected final BCiBusinessCodeGeneratorProvider getBusinessCodeGeneratorProvider() {
		return businessCodeGeneratorProvider;
	}

	/**
	 * @return task manager
	 */
	protected final BCiTaskManager getTaskManager() {
		return taskManager;
	}

	/**
	 * @see BCsGridConfigUtils#modifyGridConfiguration(BCiGridConfigurationOTO, Set, Set, Set)
	 */
	protected void modifyGridConfiguration(
			BCiGridConfigurationOTO aGridConfigurationOTO,
			Set<String> aFieldNameSet,
			Set<String> aExcludedFieldNameSet,
			Set<String> aHiddenFieldNameSet) {

		BCsGridConfigUtils.modifyGridConfiguration(aGridConfigurationOTO, aFieldNameSet, aExcludedFieldNameSet, aHiddenFieldNameSet);
	}

	/**
	 * Modifies the grid configuration (sort order)
	 *
	 * @param aGridConfigurationOTO the grid configuration OTO
	 * @param aDefaultGridConfigSortOTO the default grid config sort
	 */
	protected void modifyGridConfiguration(BCiGridConfigurationOTO aGridConfigurationOTO, BCiGridConfigSortOTO aDefaultGridConfigSortOTO) {
		aGridConfigurationOTO.getSort().clear();
		aGridConfigurationOTO.getSort().add(aDefaultGridConfigSortOTO);
	}

	/**
	 * Resolves whether the market grid field (column) is hidden or not (general condition)
	 *
	 * @param aSessionUser the session user
	 * @return true, if the market grid field is hidden
	 */
	protected boolean resolveIsMarketGridFieldHidden(BCiSessionUser aSessionUser) {
		return !aSessionUser.isCurrentMarketInternational();
	}

	/**
	 * Resolves whether the mandant grid field (column) is hidden or not (general condition)
	 *
	 * @param aSessionUser the session user
	 * @return true, if the mandant grid field is hidden
	 */
	protected boolean resolveIsMandantGridFieldHidden(BCiSessionUser aSessionUser) {
		return aSessionUser.getCurrentMandantId() != null;
	}

	/**
	 * Appends market and/or mandant grids fields to the hidden field name set. If the passed "set" is null and one the fields is marked as hidden, the method creates new HashSet
	 *
	 * @param aSessionUser the session user
	 * @param aHiddenFieldNameSet the hidden field name set
	 * @param aMarketGridFieldName Field name
	 * @param aMandantGridFieldName Field name
	 * @return the passed or new "Set"
	 */
	protected Set<String> appendHiddenMarketAndMandantGridFields(
			BCiSessionUser aSessionUser,
			Set<String> aHiddenFieldNameSet,
			String aMarketGridFieldName,
			String aMandantGridFieldName) {

		Set<String> hiddenFieldNameSet = aHiddenFieldNameSet;

		if (StringUtils.isNotEmpty(aMarketGridFieldName)) {
			boolean hidden = resolveIsMarketGridFieldHidden(aSessionUser);
			if (hidden) {
				if (hiddenFieldNameSet == null) {
					hiddenFieldNameSet = new HashSet<>();
				}
				hiddenFieldNameSet.add(aMarketGridFieldName);
			}
		}

		if (StringUtils.isNotEmpty(aMandantGridFieldName)) {
			boolean hidden = resolveIsMandantGridFieldHidden(aSessionUser);
			if (hidden) {
				if (hiddenFieldNameSet == null) {
					hiddenFieldNameSet = new HashSet<>();
				}
				hiddenFieldNameSet.add(aMandantGridFieldName);
			}
		}

		return hiddenFieldNameSet;
	}

	/**
	 * Resolves default market for given user/conditions
	 *
	 * @param aSessionUser the session user
	 * @param aMarketCondition the market condition
	 * @return default market or null if it is not possible to conclusively decide the market
	 */
	protected BCcMarketEO resolveDefaultMarket(BCiSessionUser aSessionUser, BCiMarketCondition aMarketCondition) {

		BCcDataId marketId;
		if (aMarketCondition.getMarketIdSet().contains(aSessionUser.getCurrentMarketId())) {
			marketId = aSessionUser.getCurrentMarketId();
		}
		else if (aMarketCondition.getMarketIdSet().size() == 1) {
			marketId = aMarketCondition.getMarketIdSet().iterator().next();
		}
		else {
			return null;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketEO marketEO = systemDAO.getMarket(marketId);

		return marketEO;
	}

	/**
	 * Resolves default mandant for the user/selected market and given conditions
	 *
	 * @param aSessionUser the session user
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aMarketEO the market
	 * @return mandant or null if it is not possible to conclusively decide the mandant
	 */
	protected BCcMandantEO resolveDefaultMandant(
			BCiSessionUser aSessionUser,
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcMarketEO aMarketEO) {

		if (aMarketEO == null) {
			return null;
		}

		Map<BCcDataId, Set<BCcDataId>> marketMandantIdMap = aMarketMandantCondition.getMarketMandantIdMap();
		if (!marketMandantIdMap.containsKey(aMarketEO.getMarketId())) {
			return null;
		}

		Set<BCcDataId> mandantIdSet = marketMandantIdMap.get(aMarketEO.getMarketId());
		if (mandantIdSet == null || mandantIdSet.isEmpty()) {
			return null;
		}

		BCcDataId mandantId;
		if (mandantIdSet.contains(aSessionUser.getCurrentMandantId())) {
			mandantId = aSessionUser.getCurrentMandantId();
		}
		else if (mandantIdSet.size() == 1) {
			mandantId = mandantIdSet.iterator().next();
		}
		else {
			return null;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMandantEO mandantEO = systemDAO.getMandant(mandantId);

		return mandantEO;
	}

	/**
	 * {@link BCsFacadeValidationUtils#validateMarketContext(BCiMarketCondition, BCcMarketEO)}
	 */
	protected void validateMarket(BCiMarketCondition aMarketCondition, BCcMarketEO aMarketEO) {
		BCsFacadeValidationUtils.validateMarketContext(aMarketCondition, aMarketEO);
	}

	/**
	 * @see BCsFacadeValidationUtils#validateMarketMandantContext(BCiMarketMandantCondition, BCcMarketMandantEO)
	 */
	protected void validateMarketMandant(BCiMarketMandantCondition aMarketMandantCondition, BCcMarketMandantEO aMarketMandantEO) {
		BCsFacadeValidationUtils.validateMarketMandantContext(aMarketMandantCondition, aMarketMandantEO);
	}

	protected Integer resolveDefaultYearList(List<Integer> aYearList) {

		if (aYearList == null || aYearList.isEmpty()) {
			return null;
		}

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());
		int currentYear = calendar.get(Calendar.YEAR);

		Integer year;
		if (aYearList.contains(currentYear)) {
			year = currentYear;
		}
		else {
			year = aYearList.stream()
					.max(Comparator.naturalOrder())
					.orElseThrow(IllegalStateException::new);
		}

		return year;
	}

	/***
	 * @param aUserId Identifier of the user
	 * @return the username for filters
	 */
	protected String resolveFilterUserName(BCcDataId aUserId) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);

		String userName = BCsCommonUtils.resolveDisplayName(userEO.getFirstName(), userEO.getLastName());
		return userName;
	}

	/**
	 * Validates the mandatory fields
	 *
	 * @param <T> Data type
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

			throw new BCxInvalidDataException("The following mandatory fields have to filled: " + buffer + "!");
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
	 * Validates date
	 *
	 * @param aValue value
	 * @param aMinimalValue minimal value
	 * @param aMaximalValue maximal value
	 * @param aFieldName field name
	 */
	protected void validateDate(Date aValue, Date aMinimalValue, Date aMaximalValue, String aFieldName) {
		BCsFacadeValidationUtils.validateValueRange(aValue, aMinimalValue, aMaximalValue, aFieldName);
	}

	/**
	 * Normalizes the "valid since" date (time = beginning of the day)
	 *
	 * @param aValidSince the valid since
	 * @return normalized date
	 */
	protected Date normalizeValidSince(Date aValidSince) {

		Date normalizedValidSince = BCsCommonUtils.normalizeValidSince(aValidSince);
		return normalizedValidSince;
	}

	/**
	 * Normalizes the "valid since" date (time = beginning of the day)
	 *
	 * @param aValidSince the valid since
	 * @param aDayOffset number of days to add
	 * @return normalized date
	 */
	protected Date normalizeValidSince(Date aValidSince, Integer aDayOffset) {
		return BCsCommonUtils.normalizeValidSince(aValidSince, aDayOffset);
	}

	/**
	 * Normalizes the "valid until" date (time = end of the day)
	 *
	 * @param aValidUntil the valid until
	 * @return normalized date
	 */
	protected Date normalizeValidUntil(Date aValidUntil) {

		Date normalizedValidUntil = BCsCommonUtils.normalizeValidUntil(aValidUntil);
		return normalizedValidUntil;
	}

	/**
	 * Normalizes the "valid until" date (time = beginning of the day)
	 *
	 * @param aValidUntil the valid until
	 * @param aDayOffset number of days to add
	 * @return normalized date
	 */
	protected Date normalizeValidUntil(Date aValidUntil, Integer aDayOffset) {
		return BCsCommonUtils.normalizeValidUntil(aValidUntil, aDayOffset);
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

	/**
	 * @param aRestrictedSalesAreaTypeCollection restriction
	 * @param aSalesAreaTypeCollection default sales areas
	 * @return supported sales area type list
	 */
	protected List<BCnSalesAreaType> resolveSupportedSalesAreaTypeList(
			Collection<BCnSalesAreaType> aRestrictedSalesAreaTypeCollection,
			Collection<BCnSalesAreaType> aSalesAreaTypeCollection) {

		List<BCnSalesAreaType> salesAreaTypeList;
		if (aRestrictedSalesAreaTypeCollection == null && aSalesAreaTypeCollection == null) {
			return Collections.emptyList();
		}

		if (aRestrictedSalesAreaTypeCollection == null) {
			salesAreaTypeList = new ArrayList<>(aSalesAreaTypeCollection);
		}
		else if (aSalesAreaTypeCollection == null) {
			salesAreaTypeList = new ArrayList<>(aRestrictedSalesAreaTypeCollection);
		}
		else {
			salesAreaTypeList = new ArrayList<>(aSalesAreaTypeCollection);
			salesAreaTypeList.retainAll(aRestrictedSalesAreaTypeCollection);
		}

		return salesAreaTypeList;
	}

	/**
	 * Resolves if validation message is confirmed or not
	 *
	 * @param aConfirmedMessageList confirmed message list
	 * @param aMessageCode message code
	 * @return true if message is already confirmed
	 */
	/* HPTASK simon.kohout 13.02.2024 14:18 can we generalize the "skippable"/"confirmation" message handling even more?  */
	protected boolean resolveIsMessageConfirmed(List<String> aConfirmedMessageList, String aMessageCode) {
		return BCsCommonUtils.resolveIsMessageConfirmed(aConfirmedMessageList, aMessageCode);
	}

	/**
	 * Validates the transaction
	 *
	 * @param aSessionUser the session user
	 * @param aTransactionEO the transaction
	 * @param aTransactionContext the transaction context
	 * @param aParentTransactionId the parent transaction id
	 * @param aDataId the identifier of the data
	 */
	protected void validateTransaction(
			BCiSessionUser aSessionUser,
			BCcTransactionEO aTransactionEO,
			BCnTransactionContext aTransactionContext,
			BCcDataId aParentTransactionId,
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

		BCcDataId parentTransactionId =
				aTransactionEO.getParentTransaction() != null ? aTransactionEO.getParentTransaction().getTransactionId() : null;
		if (!BCsObjectUtils.objectsEqual(parentTransactionId, aParentTransactionId)) {
			throw new IllegalArgumentException("Invalid parent transaction!");
		}
	}

	/**
	 * Validates the transaction
	 *
	 * @param aSessionUser the session user
	 * @param aTransactionId the transaction identifier
	 * @param aTransactionContext the transaction context
	 * @param aParentTransactionId the parent transaction id
	 * @param aDataId the identifier of the data
	 */
	protected void validateTransaction(
			BCiSessionUser aSessionUser,
			BCcDataId aTransactionId,
			BCnTransactionContext aTransactionContext,
			BCcDataId aParentTransactionId,
			BCcDataId aDataId) {

		if (aTransactionId == null) {
			return;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.NONE);

		validateTransaction(aSessionUser, transactionEO, aTransactionContext, aParentTransactionId, aDataId);
	}

	/**
	 * Creates the new transaction
	 *
	 * @param aSessionUser the session user
	 * @param aTransactionContext the transaction context
	 * @param aParentTransactionId the parent transaction id
	 * @param aDataId the identifier of the data
	 * @return the new transaction
	 */
	protected BCcTransactionEO createTransaction(
			BCiSessionUser aSessionUser,
			BCnTransactionContext aTransactionContext,
			BCcDataId aParentTransactionId,
			BCcDataId aDataId) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcTransactionEO parentTransactionEO = null;
		if (aParentTransactionId != null) {
			parentTransactionEO = systemDAO.getTransaction(aParentTransactionId, LockMode.NONE);
		}

		BCcUserSessionEO userSessionEO = systemDAO.getUserSession(aSessionUser.getUserSessionId(), LockMode.NONE);
		String transactionCode = systemCoreService.generateTransactionCode(aTransactionContext, aDataId);

		BCcTransactionEO transactionEO = new BCcTransactionEO();
		transactionEO.setUserSession(userSessionEO);
		transactionEO.setTransactionCode(transactionCode);
		transactionEO.setParentTransaction(parentTransactionEO);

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

		validateOptimisticLocking(aDataEO, aTransactionOriginalChangeTimestamp);
	}

	/**
	 * Validates optimistic locking
	 *
	 * @param aDataEO the data EO
	 * @param aOriginalChangeTimestamp the original timestamp
	 */
	protected void validateOptimisticLocking(BCcCommonPersistentEO aDataEO, Long aOriginalChangeTimestamp) {

		if (!BCsObjectUtils.objectsEqual(aDataEO.getChangeTimestamp(), aOriginalChangeTimestamp)) {
			throw new OptimisticLockingFailureException("The record [" + aDataEO.getDataId()
					+ "] was updated or deleted by another transaction! The original timestamp [" + aOriginalChangeTimestamp
					+ "], changed timestamp [" + aDataEO.getChangeTimestamp() + "]!");
		}
	}

	protected void executeInBatch(Collection<BCcDataId> aDataIdSet, Consumer<List<BCcDataId>> aFunction, int aBufferThreshold) {
		BCsConcurrencyUtils.executeInBatch(
				aDataIdSet,
				aFunction,
				aBufferThreshold,
				getTransactionalConcurrencyMediator(),
				BCnCommandType.NO_TRANSACTIONAL_COMMAND);
	}
}
