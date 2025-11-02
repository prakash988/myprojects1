package com.bcpraha.prj.psafs.bl.core.bonus.sales;

import java.util.Set;
import java.util.stream.Collectors;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusExclusionConditionType;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExclusionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleEO;

/**
 * <p>
 * Title: {@link BCcCustomerBasedBonusExclusion}
 * </p>
 * <p>
 * Description: Bonus exclusion
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.03.2022 10:19
 */
public class BCcCustomerBasedBonusExclusion extends BCcCommonBonusExclusion {

	private final Set<BCcDataId> customerIdSet;

	/**
	 * @param aBonusExclusionEO bonus exclusion
	 */
	public BCcCustomerBasedBonusExclusion(BCcBonusExclusionEO aBonusExclusionEO) {
		super(aBonusExclusionEO);
		customerIdSet = aBonusExclusionEO.getBonusExcludedCustomerCollection().stream()
				.map(e -> e.getCustomer().getCustomerId())
				.collect(Collectors.toSet());
	}

	@Override
	public boolean validateExclusion(BCcSaleEO aSaleEO) {

		BCnBonusExclusionConditionType bonusExclusionConditionType = getBonusExclusionConditionType();

		if (BCnBonusExclusionConditionType.CUSTOMER.equals(bonusExclusionConditionType)
				|| BCnBonusExclusionConditionType.CUSTOMER_SUBSIDIARY.equals(bonusExclusionConditionType)) {
			BCcCustomerEO customerEO = aSaleEO.getEffectiveCustomer();
			return customerEO == null || !customerIdSet.contains(customerEO.getCustomerId());
		}
		if (BCnBonusExclusionConditionType.LEASER.equals(bonusExclusionConditionType)) {
			BCcCustomerEO leaserCustomerEO = aSaleEO.getEffectiveLeaserCustomer();
			return leaserCustomerEO == null || !customerIdSet.contains(leaserCustomerEO.getCustomerId());
		}
		else {
			throw new IllegalArgumentException("Unsupported sale condition [" + bonusExclusionConditionType + "]");
		}
	}
}
