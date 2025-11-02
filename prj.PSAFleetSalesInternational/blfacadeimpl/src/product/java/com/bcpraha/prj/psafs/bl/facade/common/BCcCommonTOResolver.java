package com.bcpraha.prj.psafs.bl.facade.common;

import java.util.Date;
import java.util.function.Consumer;
import java.util.function.Supplier;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalProviderManager;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemNotifier;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCiBusinessCodeGeneratorProvider;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;

/**
 * <p>Title: {@link BCcCommonTOResolver}</p>
 * <p>Description: Common TO resolver</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev:$
 * @date 19.3.2013 22:04:19
 */
public abstract class BCcCommonTOResolver {

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	@Autowired
	private BCiExternalProviderManager externalProviderManager;

	@Autowired
	private BCiExternalSystemNotifier externalSystemNotifier;

	@Autowired
	private BCiBusinessCodeGeneratorProvider businessCodeGeneratorProvider;

	/**
	 * @return business code generator provider
	 */
	protected final BCiBusinessCodeGeneratorProvider getBusinessCodeGeneratorProvider() {
		return businessCodeGeneratorProvider;
	}

	/**
	 * @return dao manager
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

	/**
	 * @return transactional concurrency mediator
	 */
	protected final BCiTransactionalConcurrencyMediator getTransactionalConcurrencyMediator() {
		return transactionalConcurrencyMediator;
	}

	/**
	 * @return external provider manager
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

	protected BCcDataModificationContext createModificationContext(BCiSessionUser aSessionUser) {
		return new BCcDataModificationContext(aSessionUser, getDaoManager());
	}

	protected final <T> boolean updateValue(T aNewValue, T aOldValue, Consumer<T> aSetter, boolean aIsChanged) {
		return BCsCommonUtils.updateValue(aNewValue, aOldValue, aSetter, aIsChanged);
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

}
