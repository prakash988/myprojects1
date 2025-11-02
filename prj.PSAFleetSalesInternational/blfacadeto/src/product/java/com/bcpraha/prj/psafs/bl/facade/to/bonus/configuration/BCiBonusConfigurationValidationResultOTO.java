package com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusValueType;

/**
 * <p>
 * Title: {@link BCiBonusConfigurationValidationResultOTO}
 * </p>
 * <p>
 * Description: Bonus configuration validation result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.07.2021 14:27
 */
@PlTO
public interface BCiBonusConfigurationValidationResultOTO extends BCiOutputDataObject {

	/**
	 * Indicates that the validation was successful
	 *
	 * @return <code>true</code> if the validation passed; <code>false</code> otherwise
	 */
	boolean isSuccess();

	/**
	 * The message with the validation result if the validation was not successful
	 *
	 * @return message
	 */
	String getMessage();

	/**
	 * @return the bonus value type
	 */
	@NotNull
	BCnBonusValueType getBonusValueType();

	/* Field securities */

	/**
	 * Indicates whether "current paid volume" field is visible or not
	 *
	 * @return permission level for "current paid volume" field visibility
	 */
	BCnPermissionLevel getCurrentPaidVolumeFieldPermissionLevel();

	/**
	 * Indicates whether "price per car" field can be modified or not
	 *
	 * @return permission level for "price per car" field modification
	 */
	BCnPermissionLevel getPricePerCarFieldPermissionLevel();

	/**
	 * Indicates whether the bonus car model list is visible or not
	 *
	 * @return permission level for the bonus car model list visibility
	 */
	BCnPermissionLevel getViewBonusCarModelListPermissionLevel();

}
