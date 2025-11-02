package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import java.math.BigDecimal;

/**
 * <p>
 * Title: {@link BCcCustomerContractConditionCarModelBonusData}
 * </p>
 * <p>
 * Description: The customer contract condition car model bonus data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 29. 12. 2014 14:56:31
 * @version $Rev: $
 */
public class BCcCustomerContractConditionCarModelBonusData implements BCiCustomerContractConditionCarModelBonusData {

	private final boolean bonusFound;
	private final BigDecimal dependentValue;
	private final BigDecimal bonus;
	private final BigDecimal actionBonus;

	/**
	 * Constructs {@link BCcCustomerContractConditionCarModelBonusData}
	 * 
	 * @param aBonusFound indicates whether the bonus data is found
	 * @param aDependentValue the dependent value
	 * @param aBonus the bonus
	 * @param aActionBonus the action bonus
	 */
	public BCcCustomerContractConditionCarModelBonusData(
			boolean aBonusFound,
			BigDecimal aDependentValue,
			BigDecimal aBonus,
			BigDecimal aActionBonus) {
		super();
		bonusFound = aBonusFound;
		dependentValue = aDependentValue;
		bonus = aBonus;
		actionBonus = aActionBonus;
	}

	@Override
	public boolean isBonusFound() {
		return bonusFound;
	}

	@Override
	public BigDecimal getDependentValue() {
		return dependentValue;
	}

	@Override
	public BigDecimal getBonus() {
		return bonus;
	}

	@Override
	public BigDecimal getActionBonus() {
		return actionBonus;
	}

}
