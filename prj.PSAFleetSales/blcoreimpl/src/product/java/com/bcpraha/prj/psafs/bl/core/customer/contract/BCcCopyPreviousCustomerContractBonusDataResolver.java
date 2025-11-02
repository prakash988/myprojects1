package com.bcpraha.prj.psafs.bl.core.customer.contract;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelBonusEO;

/**
 * <p>
 * Title: {@link BCcCopyPreviousCustomerContractBonusDataResolver}
 * </p>
 * <p>
 * Description: customer contract bonus data resolver copy previous
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/7/2019 2:52 PM
 */
@Component(value = BCiCustomerContractBonusDataResolver.COPY_PREVIOUS_CUSTOMER_CONTRACT_BONUS_DATA_RESOLVER_BEAN_NAME)
public class BCcCopyPreviousCustomerContractBonusDataResolver extends BCcCustomerContractBonusDataResolver {

	@Override
	public BCiCustomerContractBonusData resolveCustomerContractBonusData(
			BCcCustomerContractCarModelBonusEO aOriginalCustomerContractCarModelBonusEO,
			BCcCustomerContractConditionCarModelBonusEO aOriginalCustomerContractConditionCarModelBonusEO,
			BCcCustomerContractConditionCarModelBonusEO aNewCustomerContractConditionCarModelBonusEO,
			Integer aCarCount,
			BigDecimal aDiscount) {

		Integer carCount = aOriginalCustomerContractCarModelBonusEO.getCarCount();
		BigDecimal discount = aOriginalCustomerContractCarModelBonusEO.getDiscount();

		BigDecimal bonus = aOriginalCustomerContractCarModelBonusEO.getBonus();
		BigDecimal volumeBonus = aOriginalCustomerContractCarModelBonusEO.getVolumeBonus();
		BigDecimal actionBonus = aOriginalCustomerContractCarModelBonusEO.getActionBonus();

		String carModelComment = aOriginalCustomerContractCarModelBonusEO.getCarModelComment();
		String bonusComment = aOriginalCustomerContractCarModelBonusEO.getBonusComment();

		return new BCcCustomerContractBonusData(carModelComment, carCount, discount, bonus, volumeBonus, actionBonus, bonusComment);
	}
}
