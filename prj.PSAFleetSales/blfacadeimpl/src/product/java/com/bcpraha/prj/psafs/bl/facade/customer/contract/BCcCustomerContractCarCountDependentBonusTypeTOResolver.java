package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractBonusType;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelBonusEO;

/**
 * <p>
 * Title: {@link BCcCustomerContractCarCountDependentBonusTypeTOResolver}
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
@Component(value = BCiCustomerContractBonusTypeTOResolver.CAR_COUNT_DEPENDENT_BONUS_TYPE_RESOLVER_BEAN_NAME)
public class BCcCustomerContractCarCountDependentBonusTypeTOResolver extends BCcCustomerContractBonusTypeTOResolver {

	@Override
	public BCnCustomerContractBonusType getCustomerContractBonusType() {
		return BCnCustomerContractBonusType.CAR_COUNT_DEPENDENT_BONUS;
	}
	
	@Override
	public BigDecimal resolveDependentValue(Integer aCarCount, BigDecimal aDiscount) {
		return aCarCount == null ? null : BigDecimal.valueOf(aCarCount);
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
	public BigDecimal resolveCustomerContractCarModelBonus(
			BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO,
			BigDecimal aDiscount) {
		
		BigDecimal bonus = BCsCommonUtils.sumBigDecimals(aCustomerContractCarModelBonusEO.getBonus(), aCustomerContractCarModelBonusEO.getVolumeBonus());
		return bonus; 
	}

}
