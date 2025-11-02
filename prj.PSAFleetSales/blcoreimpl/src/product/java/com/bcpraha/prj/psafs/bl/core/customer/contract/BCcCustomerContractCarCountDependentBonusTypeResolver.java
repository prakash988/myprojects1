package com.bcpraha.prj.psafs.bl.core.customer.contract;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractBonusType;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelBonusEO;

/**
 * <p>
 * Title: {@link BCcCustomerContractCarCountDependentBonusTypeResolver}
 * </p>
 * <p>
 * Description: The "car count dependent" resolver for different customer contract bonus types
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
@Component(value = BCiCustomerContractBonusTypeResolver.CAR_COUNT_DEPENDENT_BONUS_TYPE_RESOLVER_BEAN_NAME)
public class BCcCustomerContractCarCountDependentBonusTypeResolver extends BCcCustomerContractBonusTypeResolver {

	@Override
	public BigDecimal resolveDependentValue(BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO) {
		Integer carCount = aCustomerContractCarModelBonusEO.getCarCount();
		return carCount == null ? null : BigDecimal.valueOf(carCount);
	}

	@Override
	public BCcCustomerContractConditionCarModelBonusEO findCustomerContractConditionCarModelBonus(
			BCcDataId aCustomerContractConditionCarModelId,
			BigDecimal aDependentValue,
			boolean aOnlyDefault) {
		
		BCcCustomerContractConditionCarModelBonusEO customerContractConditionCarModelBonusEO = super.findCustomerContractConditionCarModelBonus(aCustomerContractConditionCarModelId, aDependentValue, aOnlyDefault);
		if (customerContractConditionCarModelBonusEO == null) {
			return null;
		}
		
		if (aOnlyDefault) {
			throw new IllegalStateException("The default values are not supported for the bonus type [" + getCustomerContractBonusType() + "]!");
		}
		
		return customerContractConditionCarModelBonusEO; 
	}

	@Override
	protected BCnCustomerContractBonusType getCustomerContractBonusType() {
		return BCnCustomerContractBonusType.CAR_COUNT_DEPENDENT_BONUS;
	}
	
}
