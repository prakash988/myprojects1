package com.bcpraha.prj.psafs.bl.core.customer.contract;

import java.math.BigDecimal;

/**
 * <p>
 * Title: {@link BCcContractConditionBonusValue}
 * </p>
 * <p>
 * Description: Contract condition bonus value implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date Jul 24, 2014 10:58:17 AM
 * @version $Rev$
 */
public class BCcContractConditionBonusValue implements BCiContractConditionBonusValue {

	private final BigDecimal bonus;
	private final BigDecimal actionBonus;
	private boolean isDefault;

	/**
	 * Constructs {@link BCcContractConditionBonusValue}
	 * 
	 * @param aBonus bonus value
	 * @param aActionBonus action bonus value
	 * @param aDefault is default?
	 */
	public BCcContractConditionBonusValue(BigDecimal aBonus, BigDecimal aActionBonus, boolean aDefault) {
		bonus = aBonus;
		actionBonus = aActionBonus;
		isDefault = aDefault;
	}

	@Override
	public BigDecimal getBonus() {
		return bonus;
	}

	@Override
	public BigDecimal getActionBonus() {
		return actionBonus;
	}

	@Override
	public boolean isDefault() {
		return isDefault;
	}

	@Override
	public void setDefault(boolean aDefault) {
		isDefault = aDefault;
	}
}
