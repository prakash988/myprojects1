package com.bcpraha.prj.psafs.bl.facade.to.bonus.base;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiBonusValidationResultOTO}
 * </p>
 * <p>
 * Description: Bonus validation result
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
public interface BCiBonusValidationResultOTO extends BCiOutputDataObject {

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
	 * @return permission level for payment date field
	 */
	BCnPermissionLevel getPaymentDateFieldPermissionLevel(); //bonus typ Lump ->available

	/**
	 * @return permission level for total amount field
	 */
	BCnPermissionLevel getTotalAmountFieldPermissionLevel();

}
