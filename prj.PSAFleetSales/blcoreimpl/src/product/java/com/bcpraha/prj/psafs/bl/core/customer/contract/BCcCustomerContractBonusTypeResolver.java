package com.bcpraha.prj.psafs.bl.core.customer.contract;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.context.BCsApplicationContext;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractBonusType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelBonusEO;

/**
 * <p>
 * Title: {@link BCcCustomerContractBonusTypeResolver}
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
public abstract class BCcCustomerContractBonusTypeResolver implements BCiCustomerContractBonusTypeResolver {

	@Autowired
	private BCiDaoManager daoManager;

	/**
	 * Gets the strategy according to the customer contract bonus type
	 * 
	 * @param aCustomerContractBonusType the customer contract bonus type
	 * @return the strategy
	 */
	public static BCiCustomerContractBonusTypeResolver getResolver(BCnCustomerContractBonusType aCustomerContractBonusType) {

		String beanName;
		if (BCnCustomerContractBonusType.DISCOUNT_DEPENDENT_BONUS.equals(aCustomerContractBonusType)) {
			beanName = BCiCustomerContractBonusTypeResolver.DISCOUNT_DEPENDENT_BONUS_TYPE_RESOLVER_BEAN_NAME;
		}
		else if (BCnCustomerContractBonusType.CAR_COUNT_DEPENDENT_BONUS.equals(aCustomerContractBonusType)) {
			beanName = BCiCustomerContractBonusTypeResolver.CAR_COUNT_DEPENDENT_BONUS_TYPE_RESOLVER_BEAN_NAME;
		}
		else {
			throw new IllegalArgumentException("Unknown customer contract bonus type [" + aCustomerContractBonusType + "]!");
		}

		ApplicationContext applicationContext = BCsApplicationContext.getApplicationContext();
		BCiCustomerContractBonusTypeResolver customerContractBonusTypeResolver = applicationContext.getBean(
				beanName,
				BCiCustomerContractBonusTypeResolver.class);
		return customerContractBonusTypeResolver;
	}

	@Override
	public BCcCustomerContractConditionCarModelBonusEO findCustomerContractConditionCarModelBonus(
			BCcDataId aCustomerContractConditionCarModelId,
			BigDecimal aDependentValue,
			boolean aOnlyDefault) {

		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCcCustomerContractConditionCarModelBonusEO customerContractConditionCarModelBonusEO = customerDAO.findCustomerContractConditionCarModelBonus(
				aCustomerContractConditionCarModelId,
				aDependentValue,
				aOnlyDefault);
		return customerContractConditionCarModelBonusEO;
	}

	/**
	 * @return the associated customer contract bonus type
	 */
	protected abstract BCnCustomerContractBonusType getCustomerContractBonusType();
	
}
