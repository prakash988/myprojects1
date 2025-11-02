package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import java.math.BigDecimal;

import org.springframework.context.ApplicationContext;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.context.BCsApplicationContext;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractBonusType;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;

/**
 * <p>
 * Title: {@link BCcCustomerContractBonusTypeTOResolver}
 * </p>
 * <p>
 * Description: The abstract resolver for different customer contract bonus types
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 26. 10. 2015 15:53:07
 * @version $Rev$
 */
public abstract class BCcCustomerContractBonusTypeTOResolver extends BCcCommonTOResolver implements BCiCustomerContractBonusTypeTOResolver {

	/**
	 * Gets the strategy according to the customer contract bonus type
	 * 
	 * @param aCustomerContractBonusType the customer contract bonus type
	 * @return the resolver
	 */
	public static BCiCustomerContractBonusTypeTOResolver getResolver(BCnCustomerContractBonusType aCustomerContractBonusType) {

		String beanName;
		if (BCnCustomerContractBonusType.DISCOUNT_DEPENDENT_BONUS.equals(aCustomerContractBonusType)) {
			beanName = BCiCustomerContractBonusTypeTOResolver.DISCOUNT_DEPENDENT_BONUS_TYPE_RESOLVER_BEAN_NAME;
		}
		else if (BCnCustomerContractBonusType.CAR_COUNT_DEPENDENT_BONUS.equals(aCustomerContractBonusType)) {
			beanName = BCiCustomerContractBonusTypeTOResolver.CAR_COUNT_DEPENDENT_BONUS_TYPE_RESOLVER_BEAN_NAME;
		}
		else {
			throw new IllegalArgumentException("Unknown customer contract bonus type [" + aCustomerContractBonusType + "]!");
		}

		ApplicationContext applicationContext = BCsApplicationContext.getApplicationContext();
		BCiCustomerContractBonusTypeTOResolver customerContractBonusTypeResolver = applicationContext.getBean(
				beanName,
				BCiCustomerContractBonusTypeTOResolver.class);
		return customerContractBonusTypeResolver;
	}

	/**
	 * Gets the strategy according to the customer contract condition 
	 * 
	 * @param aCustomerContractConditionEO the customer contract condition 
	 * @return the resolver
	 */
	public static BCiCustomerContractBonusTypeTOResolver getResolver(BCcCustomerContractConditionEO aCustomerContractConditionEO) {

		BCcCustomerContractTypeEO customerContractTypeEO = aCustomerContractConditionEO.getCustomerContractType();

		return getResolver(customerContractTypeEO.getCustomerContractBonusType());
	}

	/**
	 * Gets the strategy according to the customer contract condition car model
	 * 
	 * @param aCustomerContractConditionCarModelEO the customer contract condition car model
	 * @return the resolver
	 */
	public static BCiCustomerContractBonusTypeTOResolver getResolver(
			BCcCustomerContractConditionCarModelEO aCustomerContractConditionCarModelEO) {

		BCcCustomerContractConditionEO customerContractConditionEO = aCustomerContractConditionCarModelEO.getCustomerContractCondition();

		return getResolver(customerContractConditionEO);
	}

	@Override
	public final BigDecimal resolveDependentValue(BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO) {
		return resolveDependentValue(aCustomerContractCarModelBonusEO.getCarCount(), aCustomerContractCarModelBonusEO.getDiscount());
	}

	@Override
	public BCcCustomerContractConditionCarModelBonusEO findCustomerContractConditionCarModelBonus(
			BCcDataId aCustomerContractConditionCarModelId,
			BigDecimal aDependentValue,
			boolean aOnlyDefault) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerContractConditionCarModelBonusEO customerContractConditionCarModelBonusEO = customerDAO.findCustomerContractConditionCarModelBonus(
				aCustomerContractConditionCarModelId,
				aDependentValue,
				aOnlyDefault);
		return customerContractConditionCarModelBonusEO;
	}

	@Override
	public final BCiCustomerContractConditionCarModelBonusData resolveCustomerContractConditionCarModelBonus(
			BCcDataId aCustomerContractConditionCarModelId,
			BigDecimal aDependentValue,
			boolean aOnlyDefault) {

		if (!aOnlyDefault && (aDependentValue == null)) {
			return new BCcCustomerContractConditionCarModelBonusData(false, null, null, null);
		}

		BCcCustomerContractConditionCarModelBonusEO customerContractConditionCarModelBonusEO = findCustomerContractConditionCarModelBonus(
				aCustomerContractConditionCarModelId,
				aDependentValue,
				aOnlyDefault);
		if (customerContractConditionCarModelBonusEO == null) {
			return new BCcCustomerContractConditionCarModelBonusData(false, null, null, null);
		}

		return new BCcCustomerContractConditionCarModelBonusData(
				true,
				customerContractConditionCarModelBonusEO.getDependentValueFrom(),
				customerContractConditionCarModelBonusEO.getBonus(),
				customerContractConditionCarModelBonusEO.getActionBonus());
	}

}
