package com.bcpraha.prj.psafs.bl.facade.common;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;
import static com.bcpraha.common.util.common.BCsExceptionFactory.validationException;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiDataOriginDependentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketDependentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;

/**
 * <p>
 * Title: {@link BCsFacadeValidationUtils}
 * </p>
 * <p>
 * Description: Facade validation utilities
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 06.09.2020 22:23
 */
public final class BCsFacadeValidationUtils {

	/**
	 * Validates the market context
	 *
	 * @param aMarketCondition market condition
	 * @param aMarketEO market EO to be validated
	 */
	public static void validateMarketContext(BCiMarketCondition aMarketCondition, BCcMarketEO aMarketEO) {

		Set<BCcDataId> marketIdSet = aMarketCondition.getMarketIdSet();
		if (!marketIdSet.contains(aMarketEO.getMarketId())) {
			throw new IllegalArgumentException("Invalid market [" + aMarketEO.getMarketId() + "]!");
		}
	}

	/**
	 * Validates the market context
	 *
	 * @param aMarketEO The market context
	 * @param aMarketDependentEO the market dependent EO to be validated
	 */
	public static void validateMarketContext(
			BCcMarketEO aMarketEO,
			BCiMarketDependentEO aMarketDependentEO) {

		if (!BCsObjectUtils.objectsEqual(aMarketEO, aMarketDependentEO.getMarket())) {
			throw new IllegalArgumentException("Invalid market [" + aMarketDependentEO.getMarketId() + "]!");
		}
	}

	/**
	 * Validates the market mandant context
	 *
	 * @param aMarketMandantCondition The market mandant condition
	 * @param aMarketMandantEO the market mandant EO to be validated
	 */
	public static void validateMarketMandantContext(BCiMarketMandantCondition aMarketMandantCondition, BCcMarketMandantEO aMarketMandantEO) {

		Map<BCcDataId, Set<BCcDataId>> marketMandantIdMap = aMarketMandantCondition.getMarketMandantIdMap();

		if (!marketMandantIdMap.containsKey(aMarketMandantEO.getMarketId())) {
			throw new IllegalArgumentException("Invalid market [" + aMarketMandantEO.getMarketId() + "]!");
		}

		Set<BCcDataId> mandantIdSet = marketMandantIdMap.get(aMarketMandantEO.getMarketId());
		if (mandantIdSet != null && !mandantIdSet.contains(aMarketMandantEO.getMandantId())) {
			throw new IllegalArgumentException("Invalid mandant [" + aMarketMandantEO.getMandantId() + "]!");
		}
	}

	/**
	 * Validates the market mandant context
	 *
	 * @param aMarketEO The market context
	 * @param aMandantEO The mandant context
	 * @param aMarketMandantEO the market mandant EO to be validated
	 */
	public static void validateMarketMandantContext(BCcMarketEO aMarketEO, BCcMandantEO aMandantEO, BCcMarketMandantEO aMarketMandantEO) {

		if (!BCsObjectUtils.objectsEqual(aMarketEO, aMarketMandantEO.getMarket())) {
			throw new IllegalArgumentException("Invalid market [" + aMarketMandantEO.getMarketId() + "]!");
		}

		if (!BCsObjectUtils.objectsEqual(aMandantEO, aMarketMandantEO.getMandant())) {
			throw new IllegalArgumentException("Invalid mandant [" + aMarketMandantEO.getMandantId() + "]!");
		}
	}

	/**
	 * Validates the market mandant context
	 *
	 * @param aMarketEO The market context
	 * @param aMandantEO The mandant context
	 * @param aMarketMandantDependentEO the market mandant dependent EO to be validated
	 */
	public static void validateMarketMandantContext(
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCiMarketMandantDependentEO aMarketMandantDependentEO) {
		validateMarketMandantContext(aMarketEO, aMandantEO, aMarketMandantDependentEO.getMarketMandant());
	}

	/**
	 * Validates the market mandant context
	 *
	 * @param aMarketMandantEO The market mandant context
	 * @param aMarketMandantDependentEO the market mandant dependent EO to be validated
	 */
	public static void validateMarketMandantContext(
			BCcMarketMandantEO aMarketMandantEO,
			BCiMarketMandantDependentEO aMarketMandantDependentEO) {
		validateMarketMandantContext(aMarketMandantEO.getMarket(), aMarketMandantEO.getMandant(), aMarketMandantDependentEO.getMarketMandant());
	}

	/**
	 * Validates the data origin context
	 *
	 * @param aOriginType The data origin context
	 * @param aDataOriginDependentEO the data origin dependent EO to be validated
	 * @param aAllowMigratedDataForApplicationOrigin allow migrated data for application origin
	 * @param aAllowApplicationDataForMigratedOrigin allow application data for migrated origin
	 */
	public static void validateDataOriginContext(
			BCnDataOriginType aOriginType,
			BCiDataOriginDependentEO aDataOriginDependentEO,
			boolean aAllowMigratedDataForApplicationOrigin,
			boolean aAllowApplicationDataForMigratedOrigin) {

		Set<BCnDataOriginType> compatibleOriginTypeSet = getCompatibleOriginTypeSet(
				aOriginType,
				aAllowMigratedDataForApplicationOrigin,
				aAllowApplicationDataForMigratedOrigin);
		if (!compatibleOriginTypeSet.contains(aDataOriginDependentEO.getOriginType())) {
			throw new IllegalArgumentException("Invalid data origin [" + aDataOriginDependentEO.getOriginType() + "]!");
		}
	}

	/**
	 * Gets the compatible origin types for given origin
	 *
	 * @param aDataOriginDependentEO the data origin dependent EO
	 * @param aAllowMigratedDataForApplicationOrigin allow migrated data for application origin
	 * @param aAllowApplicationDataForMigratedOrigin allow application data for migrated origin
	 * @return the set of compatible origin types
	 */
	public static Set<BCnDataOriginType> getCompatibleOriginTypeSet(
			BCiDataOriginDependentEO aDataOriginDependentEO,
			boolean aAllowMigratedDataForApplicationOrigin,
			boolean aAllowApplicationDataForMigratedOrigin) {
		return getCompatibleOriginTypeSet(
				aDataOriginDependentEO == null ? null : aDataOriginDependentEO.getOriginType(),
				aAllowMigratedDataForApplicationOrigin,
				aAllowApplicationDataForMigratedOrigin);
	}

	/**
	 * Gets the compatible origin types for given origin
	 *
	 * @param aOriginType the origin type
	 * @param aAllowMigratedDataForApplicationOrigin allow migrated data for application origin
	 * @param aAllowApplicationDataForMigratedOrigin allow application data for migrated origin
	 * @return the set of compatible origin types
	 */
	public static Set<BCnDataOriginType> getCompatibleOriginTypeSet(
			BCnDataOriginType aOriginType,
			boolean aAllowMigratedDataForApplicationOrigin,
			boolean aAllowApplicationDataForMigratedOrigin) {
		if (aOriginType == null) {
			return aAllowMigratedDataForApplicationOrigin
					? Set.of(BCnDataOriginType.APPLICATION, BCnDataOriginType.MIGRATION_ACTIVE_DATA, BCnDataOriginType.MIGRATION_HISTORICAL_DATA)
					: Set.of(BCnDataOriginType.APPLICATION);
		}
		else if (aOriginType.isMigration()) {
			return aAllowApplicationDataForMigratedOrigin
					? Set.of(BCnDataOriginType.APPLICATION, BCnDataOriginType.MIGRATION_ACTIVE_DATA, BCnDataOriginType.MIGRATION_HISTORICAL_DATA)
					: Arrays.stream(BCnDataOriginType.values()).filter(BCnDataOriginType::isMigration).collect(Collectors.toSet());
		}
		else {
			return aAllowMigratedDataForApplicationOrigin
					? Set.of(BCnDataOriginType.APPLICATION, BCnDataOriginType.MIGRATION_ACTIVE_DATA, BCnDataOriginType.MIGRATION_HISTORICAL_DATA)
					: Set.of(BCnDataOriginType.APPLICATION);
		}
	}

	/**
	 * Validates sales area type
	 *
	 * @param aSalesAreaEO sales area EO
	 * @param aSupportedSalesAreaTypeCollection supported sales areas
	 */
	public static void validateSalesAreaType(BCcSalesAreaEO aSalesAreaEO, Collection<BCnSalesAreaType> aSupportedSalesAreaTypeCollection) {
		if (aSupportedSalesAreaTypeCollection == null) {
			return;
		}
		if (!aSupportedSalesAreaTypeCollection.contains(aSalesAreaEO.getSalesAreaType())) {
			throw new IllegalArgumentException(
					"The sales area [" + aSalesAreaEO.getSalesAreaName() + "] has invalid type as expected [" + aSalesAreaEO.getSalesAreaType()
							+ "]!");
		}
	}

	/**
	 * Validates a duplicity
	 *
	 * @param <T> Entity object data type
	 * @param <U> Value data type
	 * @param aDataEO Data / Entity object
	 * @param aValue the tested value
	 * @param aFindFunction the "find" function
	 * @param aErrorMessageKey the localization key for the error message. The message should contain the parameter for the tested value
	 * @param aFieldName The name of the field (TO metadata)
	 */
	public static <T extends BCcCommonPersistentEO, U> void validateDuplicity(
			T aDataEO,
			U aValue,
			Function<U, List<T>> aFindFunction,
			BCiResourceKey aErrorMessageKey,
			String aFieldName) {

		if (aValue == null) {
			throw new IllegalArgumentException("The value has to be specified");
		}

		List<T> foundDataList = aFindFunction.apply(aValue);

		if (foundDataList == null || foundDataList.isEmpty()) {
			return;
		}

		if (foundDataList.size() == 1 && foundDataList.contains(aDataEO)) {
			return;
		}

		String message = BCsLocalizator.getText(
				aErrorMessageKey,
				aValue);
		throw aFieldName != null
				? validationException(aFieldName, message, BCnMessageType.WARNING)
				: localizableException(message, BCnMessageType.WARNING);
	}

	/**
	 * Validates a duplicity
	 *
	 * @param <T> Entity object data type
	 * @param <U> Value data type
	 * @param aDataEO Data / Entity object
	 * @param aValue the tested value
	 * @param aFindFunction the "find" function
	 * @param aErrorMessageKey the localization key for the error message. The message should contain the parameter for the tested value
	 * @param aFieldName The name of the field (TO metadata)
	 */
	public static <T extends BCcCommonPersistentEO, U> void validateDuplicity2(
			T aDataEO,
			U aValue,
			Function<U, T> aFindFunction,
			BCiResourceKey aErrorMessageKey,
			String aFieldName) {

		validateDuplicity(aDataEO,
				aValue, (e) -> {
					T data = aFindFunction.apply(e);
					if (data == null) {
						return null;
					}
					return Collections.singletonList(data);
				},
				aErrorMessageKey,
				aFieldName);
	}

	/**
	 * Resolves a unique value
	 *
	 * @param <T> Entity object data type
	 * @param <U> Value data type
	 * @param aDataEO Data / Entity object
	 * @param aValue the tested value
	 * @param aFindFunction the "find" function
	 * @param aValueCreationFunction the "value creation" function
	 * @return unique value
	 */
	public static <T, U> U resolveUniqueValue(
			T aDataEO,
			U aValue,
			Function<U, List<T>> aFindFunction,
			BiFunction<U, Integer, U> aValueCreationFunction) {

		if (aValue == null) {
			throw new IllegalArgumentException("The value has to be specified");
		}

		return BCsCommonUtils.resolveUniqueValue(
				aValue,
				aUniqueValue -> {
					List<T> foundDataList = aFindFunction.apply(aUniqueValue);
					if (foundDataList == null || foundDataList.isEmpty()) {
						return false;
					}
					if (foundDataList.size() == 1 && foundDataList.contains(aDataEO)) {
						return false;
					}
					return true;
				},
				aValueCreationFunction);
	}

	/**
	 * Validates value range (e.g. dates)
	 *
	 * @param aValue value
	 * @param aMinimalValue minimal value
	 * @param aMaximalValue maximal value
	 * @param aFieldName field name
	 * @param <T> value type
	 */
	public static <T extends Comparable<T>> void validateValueRange(T aValue, T aMinimalValue, T aMaximalValue, String aFieldName) {
		if (aValue == null) {
			return;
		}

		if (aMinimalValue != null && aValue.compareTo(aMinimalValue) < 0) {
			throw new BCxInvalidDataException(
					"The \"" + aFieldName + "\" is not valid! The [" + aValue + "] can not be lesser then [" + aMinimalValue + "]");
		}

		if (aMaximalValue != null && aValue.compareTo(aMaximalValue) > 0) {
			throw new BCxInvalidDataException(
					"The \"" + aFieldName + "\" is not valid! The [" + aValue + "] can not be greater then [" + aMaximalValue + "]");
		}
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
	 * @return true if the value has been changed
	 */
	public static <T> boolean validateAndUpdateValue(
			T aNewValue,
			T aOldValue,
			boolean aRequired,
			Supplier<BCnPermissionLevel> aFieldModificationPermissionLevelSupplier,
			String aFieldName,
			Consumer<T> aNewValueConsumer,
			boolean aIsChanged) {

		validateValue(aNewValue, aOldValue, aRequired, aFieldModificationPermissionLevelSupplier, aFieldName);

		boolean changed = BCsCommonUtils.resolveValueChanged(aNewValue, aOldValue, true);
		if (changed) {
			aNewValueConsumer.accept(aNewValue);
		}

		return changed || aIsChanged;
	}

	/**
	 * Validates a field value
	 *
	 * @param <T> the type of the value
	 * @param aNewValue New value
	 * @param aOldValue Old value
	 * @param aRequired Indicates whether the field is mandatory
	 * @param aFieldModificationPermissionLevel Permission level
	 * @param aFieldName Name of the field
	 */
	public static <T> void validateValue(
			T aNewValue,
			T aOldValue,
			boolean aRequired,
			BCnPermissionLevel aFieldModificationPermissionLevel,
			String aFieldName) {

		validateValue(aNewValue, aOldValue, aRequired, () -> aFieldModificationPermissionLevel, aFieldName);
	}

	/**
	 * Validates a field value
	 *
	 * @param <T> The data type
	 * @param aNewValue New value
	 * @param aOldValue Old value
	 * @param aRequired Indicates whether the field is mandatory
	 * @param aFieldModificationPermissionLevelSupplier Permission level supplier
	 * @param aFieldName Name of the field
	 */
	public static <T> void validateValue(
			T aNewValue,
			T aOldValue,
			boolean aRequired,
			Supplier<BCnPermissionLevel> aFieldModificationPermissionLevelSupplier,
			String aFieldName) {

		BCxInvalidDataException exception = validateValueNotThrowing(
				aNewValue,
				aOldValue,
				aRequired,
				aFieldModificationPermissionLevelSupplier,
				aFieldName);
		if (exception != null) {
			throw exception;
		}
	}

	/**
	 * Validates a field value
	 *
	 * @param <T> The data type
	 * @param aNewValue New value
	 * @param aOldValue Old value
	 * @param aRequired Indicates whether the field is mandatory
	 * @param aFieldModificationPermissionLevelSupplier Permission level supplier
	 * @param aFieldName Name of the field
	 * @return exception to be raised/ignored
	 */
	public static <T> BCxInvalidDataException validateValueNotThrowing(
			T aNewValue,
			T aOldValue,
			boolean aRequired,
			Supplier<BCnPermissionLevel> aFieldModificationPermissionLevelSupplier,
			String aFieldName) {

		if (((aNewValue == null) || (aNewValue instanceof Collection && ((Collection<?>) aNewValue).isEmpty())) && (aRequired)) {
			return new BCxInvalidDataException("The \"" + aFieldName + "\" is mandatory field!");
		}

		boolean valueChanged = BCsCommonUtils.resolveValueChanged(aNewValue, aOldValue, false);
		if (valueChanged) {
			BCnPermissionLevel permissionLevel = aFieldModificationPermissionLevelSupplier.get();
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return new BCxInvalidDataException("The \"" + aFieldName + "\" can't be modified!");
			}
		}

		return null;
	}

	/**
	 * Validates a field modification
	 *
	 * @param aFieldChanged Indicates whether the field was changed
	 * @param aFieldModificationPermissionLevelSupplier Permission level supplier
	 * @param aFieldName Name of the field
	 */
	public static void validateFieldModificationPermissionLevel(
			boolean aFieldChanged,
			Supplier<BCnPermissionLevel> aFieldModificationPermissionLevelSupplier,
			String aFieldName) {

		BCxInvalidDataException exception = validateValueNotThrowing(
				aFieldChanged,
				false,
				false,
				aFieldModificationPermissionLevelSupplier,
				aFieldName);
		if (exception != null) {
			throw exception;
		}
	}

}
