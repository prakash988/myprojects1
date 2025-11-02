package com.bcpraha.prj.psafs.bl.core.customer.contract;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelBonusEO;

/**
 * <p>
 * Title: {@link BCiCustomerContractBonusTypeResolver}
 * </p>
 * <p>
 * Description: The resolver for different customer contract bonus types
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 26. 10. 2015 15:48:00
 * @version $Rev$
 */
public interface BCiCustomerContractBonusTypeResolver {

	String DISCOUNT_DEPENDENT_BONUS_TYPE_RESOLVER_BEAN_NAME = "customerContractDiscountDependentBonusTypeResolver";
	String CAR_COUNT_DEPENDENT_BONUS_TYPE_RESOLVER_BEAN_NAME = "customerContractCarCountDependentBonusTypeResolver";

	/**
	 * Resolves the dependent value from the customer contract car model bonus EO
	 * 
	 * @param aCustomerContractCarModelBonusEO The customer contract car model bonus EO
	 * @return the dependent value
	 */
	BigDecimal resolveDependentValue(BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO);

	/**
	 * Finds customer contract condition car model bonus records for the given car model
	 * 
	 * @param aCustomerContractConditionCarModelId the identifier of the customer contract condition
	 *        car model
	 * @param aDependentValue Dependent value (discount or car count - depending on the customer
	 *        contract type)
	 * @param aOnlyDefault Only default record will be considered
	 * @return found record or <code>null</code>
	 */
	BCcCustomerContractConditionCarModelBonusEO findCustomerContractConditionCarModelBonus(
			BCcDataId aCustomerContractConditionCarModelId,
			BigDecimal aDependentValue,
			boolean aOnlyDefault);

}
