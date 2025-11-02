package com.bcpraha.prj.psafs.bl.core.customer.contract;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractBonusType;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;

/**
 * <p>
 * Title: {@link BCcCustomerContractDiscountDependentBonusTypeResolver}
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
@Component(value = BCiCustomerContractBonusTypeResolver.DISCOUNT_DEPENDENT_BONUS_TYPE_RESOLVER_BEAN_NAME)
public class BCcCustomerContractDiscountDependentBonusTypeResolver extends BCcCustomerContractBonusTypeResolver {

	@Override
	public BigDecimal resolveDependentValue(BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO) {
		return aCustomerContractCarModelBonusEO.getDiscount();
	}

	@Override
	protected BCnCustomerContractBonusType getCustomerContractBonusType() {
		return BCnCustomerContractBonusType.DISCOUNT_DEPENDENT_BONUS;
	}

}
