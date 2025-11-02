package com.bcpraha.prj.psafs.bl.core.bonus.payment;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusLevelEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleEO;

/**
 * <p>
 * Title: {@link BCcBonusPaymentPricePercentageCalculator}
 * </p>
 * <p>
 * Description: Bonus payment price percentage calculator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.04.2022 14:08
 */
@Component
public class BCcBonusPaymentPricePercentageCalculator extends BCcCommonBonusPaymentPerCarCalculator {

	@Override
	protected BigDecimal resolveBonusPaymentAmount(BCcBonusLevelEO aBonusLevelEO, BCcSaleEO aSaleEO) {
		return BCsCommonUtils.multiplyBigDecimals(aSaleEO.getEffectiveCataloguePrice(), aBonusLevelEO.getBonusValue(), 2, true);
	}

	@Override
	protected BigDecimal resolveBonusCalculationBaseAmount(BCcBonusLevelEO aBonusLevelEO, BCcSaleEO aSaleEO) {
		return aSaleEO.getEffectiveCataloguePrice();
	}

	@Override
	protected BigDecimal resolveBonusCalculationBasePercentage(BCcBonusLevelEO aBonusLevelEO, BCcSaleEO aSaleEO) {
		return aBonusLevelEO.getBonusValue();
	}
}
