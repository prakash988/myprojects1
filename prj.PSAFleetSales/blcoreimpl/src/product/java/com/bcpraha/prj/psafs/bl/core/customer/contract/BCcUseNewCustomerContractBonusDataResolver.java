package com.bcpraha.prj.psafs.bl.core.customer.contract;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelBonusEO;

/**
 * <p>
 * Title: {@link BCcUseNewCustomerContractBonusDataResolver}
 * </p>
 * <p>
 * Description: customer contract bonus data resolver use new
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/7/2019 2:51 PM
 */
@Component(value = BCiCustomerContractBonusDataResolver.USE_NEW_CUSTOMER_CONTRACT_BONUS_DATA_RESOLVER_BEAN_NAME)
public class BCcUseNewCustomerContractBonusDataResolver extends BCcCustomerContractBonusDataResolver {

	@Override
	public BCiCustomerContractBonusData resolveCustomerContractBonusData(
			BCcCustomerContractCarModelBonusEO aOriginalCustomerContractCarModelBonusEO,
			BCcCustomerContractConditionCarModelBonusEO aOriginalCustomerContractConditionCarModelBonusEO,
			BCcCustomerContractConditionCarModelBonusEO aNewCustomerContractConditionCarModelBonusEO,
			Integer aCarCount,
			BigDecimal aDiscount) {

		Integer carCount;
		BigDecimal discount;
		BigDecimal bonus;
		BigDecimal volumeBonus;
		BigDecimal actionBonus;
		String carModelComment;
		String bonusComment;

		if (aNewCustomerContractConditionCarModelBonusEO != null) {
			carCount = aCarCount;
			discount = aDiscount;
			bonus = aNewCustomerContractConditionCarModelBonusEO.getBonus();
			actionBonus = aNewCustomerContractConditionCarModelBonusEO.getActionBonus();
			volumeBonus = null;
			carModelComment = null;
			bonusComment = null;
		}
		else {
			carCount = aOriginalCustomerContractCarModelBonusEO.getCarCount();
			discount = aOriginalCustomerContractCarModelBonusEO.getDiscount();
			bonus = aOriginalCustomerContractCarModelBonusEO.getBonus();
			actionBonus = aOriginalCustomerContractCarModelBonusEO.getActionBonus();
			volumeBonus = aOriginalCustomerContractCarModelBonusEO.getVolumeBonus();
			carModelComment = aOriginalCustomerContractCarModelBonusEO.getCarModelComment();
			bonusComment = aOriginalCustomerContractCarModelBonusEO.getBonusComment();
		}

		return new BCcCustomerContractBonusData(carModelComment, carCount, discount, bonus, volumeBonus, actionBonus, bonusComment);

	}
}
