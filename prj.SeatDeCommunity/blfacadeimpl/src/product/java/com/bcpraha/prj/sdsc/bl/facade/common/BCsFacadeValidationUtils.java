package com.bcpraha.prj.sdsc.bl.facade.common;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;
import static com.bcpraha.common.util.common.BCsExceptionFactory.validationException;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;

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

		validateDuplicity(
				aDataEO,
				aValue,
				(e) -> {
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
}
