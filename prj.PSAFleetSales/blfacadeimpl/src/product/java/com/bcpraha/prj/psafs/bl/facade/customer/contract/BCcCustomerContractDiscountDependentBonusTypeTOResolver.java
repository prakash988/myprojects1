package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractBonusType;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelEO;

/**
 * <p>
 * Title: {@link BCcCustomerContractDiscountDependentBonusTypeTOResolver}
 * </p>
 * <p>
 * Description: The "discount dependent" resolver for different customer contract bonus types
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 26. 10. 2015 15:54:13
 * @version $Rev$
 */
@Component(value = BCiCustomerContractBonusTypeTOResolver.DISCOUNT_DEPENDENT_BONUS_TYPE_RESOLVER_BEAN_NAME)
public class BCcCustomerContractDiscountDependentBonusTypeTOResolver extends BCcCustomerContractBonusTypeTOResolver {

	@Override
	public BCnCustomerContractBonusType getCustomerContractBonusType() {
		return BCnCustomerContractBonusType.DISCOUNT_DEPENDENT_BONUS;
	}

	@Override
	public BigDecimal resolveDependentValue(Integer aCarCount, BigDecimal aDiscount) {
		return aDiscount;
	}

	@Override
	public BigDecimal resolveCustomerContractCarModelBonus(
			BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO,
			BigDecimal aDiscount) {

		if (aDiscount.compareTo(aCustomerContractCarModelBonusEO.getDiscount()) >= 0) {
			return aCustomerContractCarModelBonusEO.getBonus();
		}

		BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = aCustomerContractCarModelBonusEO.getCustomerContractConditionCarModel();
		BCiCustomerContractConditionCarModelBonusData customerContractConditionCarModelBonusData = resolveCustomerContractConditionCarModelBonus(
				customerContractConditionCarModelEO.getCustomerContractConditionCarModelId(),
				aDiscount,
				false);
		return customerContractConditionCarModelBonusData.getBonus();
	}

}
