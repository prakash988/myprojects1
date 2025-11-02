package com.bcpraha.prj.psafs.bl.core.customer.contract;

import java.math.BigDecimal;

import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelBonusEO;

/**
 * <p>
 * Title: {@link BCiCustomerContractBonusDataResolver}
 * </p>
 * <p>
 * Description: customer contract bonus data resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/4/2019 2:35 PM
 */
public interface BCiCustomerContractBonusDataResolver {

	String USE_BETTER_CUSTOMER_CONTRACT_BONUS_DATA_RESOLVER_BEAN_NAME = "customerContractBonusDataResolverBetter";
	String USE_NEW_CUSTOMER_CONTRACT_BONUS_DATA_RESOLVER_BEAN_NAME = "customerContractBonusDataResolverUseNew";
	String COPY_PREVIOUS_CUSTOMER_CONTRACT_BONUS_DATA_RESOLVER_BEAN_NAME = "customerContractBonusDataResolverCopyPervious";

	/**
	 * @param aOriginalCustomerContractCarModelBonusEO original customer contract car model bonus
	 * @param aOriginalCustomerContractConditionCarModelBonusEO original customer contract condition car model bonus
	 * @param aNewCustomerContractConditionCarModelBonusEO new customer contract condition car model bonus
	 * @param aCarCount car count
	 * @param aDiscount discount
	 * @return customer contract bonus data
	 */
	BCiCustomerContractBonusData resolveCustomerContractBonusData(
			BCcCustomerContractCarModelBonusEO aOriginalCustomerContractCarModelBonusEO,
			BCcCustomerContractConditionCarModelBonusEO aOriginalCustomerContractConditionCarModelBonusEO,
			BCcCustomerContractConditionCarModelBonusEO aNewCustomerContractConditionCarModelBonusEO,
			Integer aCarCount,
			BigDecimal aDiscount);
}
