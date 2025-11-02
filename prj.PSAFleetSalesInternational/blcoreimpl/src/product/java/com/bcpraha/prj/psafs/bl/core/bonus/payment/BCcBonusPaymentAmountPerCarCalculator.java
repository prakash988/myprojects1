package com.bcpraha.prj.psafs.bl.core.bonus.payment;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusLevelEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleEO;

/**
 * <p>
 * Title: {@link BCcBonusPaymentAmountPerCarCalculator}
 * </p>
 * <p>
 * Description: Bonus payment amount per car calculator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.04.2022 14:03
 */
@Component
public class BCcBonusPaymentAmountPerCarCalculator extends BCcCommonBonusPaymentPerCarCalculator implements BCiBonusPaymentCalculator {

	@Override
	protected BigDecimal resolveBonusPaymentAmount(BCcBonusLevelEO aBonusLevelEO, BCcSaleEO aSaleEO) {
		return aBonusLevelEO.getBonusValue();
	}

}
