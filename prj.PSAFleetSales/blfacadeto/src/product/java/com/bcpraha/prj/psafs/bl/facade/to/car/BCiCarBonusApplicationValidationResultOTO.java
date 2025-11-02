package com.bcpraha.prj.psafs.bl.facade.to.car;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractSpecialBonusOTO;

/**
 * <p>
 * Title: {@link BCiCarBonusApplicationValidationResultOTO}
 * </p>
 * <p>
 * Description: Car bonus application validation result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.12.2018 15:16
 */
@PlTO
public interface BCiCarBonusApplicationValidationResultOTO extends BCiOutputDataObject {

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
	@Valid
	BCiMessageOTO getMessage();

	/**
	 * @return the dealer
	 */
	BCiKeyValueOTO<BCcDataId, String> getDealer();

	/**
	 * @return the car order
	 */
	BCiKeyValueOTO<String, String> getCarOrder();

	/**
	 * @return the found external car data
	 */
	@Valid
	BCiExternalCarInfoOTO getExternalCar();

	/**
	 * @return the customer contract car model
	 */
	@Valid
	BCiCustomerContractCarModelOTO getCustomerContractCarModel();

	/**
	 * @return the list of available customer contract special bonuses
	 */
	@Valid
	List<BCiCustomerContractSpecialBonusOTO> getAvailableCustomerContractSpecialBonusList();

}
