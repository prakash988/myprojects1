package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerContractValidationResultOTO}
 * </p>
 * <p>
 * Description: Customer contract valid result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 17. 1. 2014 11:42:20
 */
@PlTO
public interface BCiCustomerContractValidationResultOTO extends BCiOutputDataObject {

	/**
	 * Indicates that the validation was successful
	 *
	 * @return <code>true</code> if the validation passed; <code>false</code> otherwise
	 */
	boolean isSuccess();

	/**
	 * Gets the validation result type. Not NULL if the {{@link #isSuccess()}} is false
	 *
	 * @return the validation result type
	 */
	BCnCustomerContractValidationResultType getValidationResultType();

	/**
	 * The message with the validation result if the validation was not successful
	 *
	 * @return message
	 */
	String getMessage();

	/**
	 * Indicates that the reload of the customer contract bonus is necessary
	 *
	 * @return <code>true</code> if the customer contract bonus has been changed; <code>false</code>
	 * 		otherwise
	 */
	boolean isCustomerContractBonusReloadNecessary();

	/**
	 * Gets the customer contract bonus if the {@link #isBusinessCustomerNumberRequired()} is
	 * <code>true</code>
	 *
	 * @return the customer contract bonus or <code>null</code>
	 */
	BCiCustomerContractBonusOTO getCustomerContractBonus();

	/**
	 * Indicates whether new business customer number is required
	 *
	 * @return <code>true</code> if the new business customer number is required; <code>false</code>
	 * 		otherwise
	 */
	boolean isBusinessCustomerNumberRequired();

	/**
	 * Indicates whether there are more contract conditions which covers the contract period. The flag
	 * has sense only in case of customer contract creation.
	 *
	 * @return <code>true</code> if there are more contract conditions ... <code>false</code>
	 * 		otherwise
	 */
	boolean isMoreCustomerContractConditionsAvailable();

	/**
	 * @return the additional data for the case when there are more customer contract conditions available; otherwise returns <code>null</code>
	 */
	@Valid
	BCiMoreCustomerContractConditionsDataOTO getMoreCustomerContractConditionsData();

	/**
	 * Gets the assumed customer contract bonus
	 *
	 * @return the assumed customer contract bonus or <code>null</code>
	 */
	@Valid
	BCiCustomerContractBonusOTO getAssumedCustomerContractBonus();

}
