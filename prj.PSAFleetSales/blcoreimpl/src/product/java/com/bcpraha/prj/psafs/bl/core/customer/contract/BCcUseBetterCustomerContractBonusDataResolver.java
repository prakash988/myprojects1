package com.bcpraha.prj.psafs.bl.core.customer.contract;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelBonusEO;

/**
 * <p>
 * Title: {@link BCcUseBetterCustomerContractBonusDataResolver}
 * </p>
 * <p>
 * Description: customer contract bonus data resolver better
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
@Component(value = BCiCustomerContractBonusDataResolver.USE_BETTER_CUSTOMER_CONTRACT_BONUS_DATA_RESOLVER_BEAN_NAME)
public class BCcUseBetterCustomerContractBonusDataResolver extends BCcCustomerContractBonusDataResolver {

	@Override
	public BCiCustomerContractBonusData resolveCustomerContractBonusData(
			BCcCustomerContractCarModelBonusEO aOriginalCustomerContractCarModelBonusEO,
			BCcCustomerContractConditionCarModelBonusEO aOriginalCustomerContractConditionCarModelBonusEO,
			BCcCustomerContractConditionCarModelBonusEO aNewCustomerContractConditionCarModelBonusEO,
			Integer aCarCount,
			BigDecimal aDiscount) {

		BigDecimal bonus;
		BigDecimal actionBonus;
		bonus = aNewCustomerContractConditionCarModelBonusEO == null ? null : aNewCustomerContractConditionCarModelBonusEO.getBonus();
		actionBonus = aNewCustomerContractConditionCarModelBonusEO == null ? null
				: aNewCustomerContractConditionCarModelBonusEO.getActionBonus();

		String carModelComment;
		String bonusComment;

		if (resolveBonusChangedManually(aOriginalCustomerContractConditionCarModelBonusEO, aOriginalCustomerContractCarModelBonusEO)) {
			carModelComment = null;
			bonusComment = null;

			if (BCsObjectUtils.compare(aOriginalCustomerContractCarModelBonusEO.getBonus(), bonus, false) > 0) {
				bonus = aOriginalCustomerContractCarModelBonusEO.getBonus();
			}
			if (BCsObjectUtils.compare(aOriginalCustomerContractCarModelBonusEO.getActionBonus(), actionBonus, false) > 0) {
				actionBonus = aOriginalCustomerContractCarModelBonusEO.getActionBonus();
			}
		}
		else {
			carModelComment = aOriginalCustomerContractCarModelBonusEO.getCarModelComment();
			bonusComment = aOriginalCustomerContractCarModelBonusEO.getBonusComment();
		}

		return new BCcCustomerContractBonusData(carModelComment, aCarCount, aDiscount, bonus, null, actionBonus, bonusComment);
	}
}
