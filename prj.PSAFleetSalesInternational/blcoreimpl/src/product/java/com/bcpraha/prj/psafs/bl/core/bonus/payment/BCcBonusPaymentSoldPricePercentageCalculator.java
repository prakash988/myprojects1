package com.bcpraha.prj.psafs.bl.core.bonus.payment;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusLevelEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleEO;

/**
 * <p>
 * Title: {@link BCcBonusPaymentSoldPricePercentageCalculator}
 * </p>
 * <p>
 * Description: Bonus payment sold price percentage calculator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.04.2022 14:09
 */
@Component
public class BCcBonusPaymentSoldPricePercentageCalculator extends BCcCommonBonusPaymentPerCarCalculator {

	@Override
	protected BigDecimal resolveBonusPaymentAmount(BCcBonusLevelEO aBonusLevelEO, BCcSaleEO aSaleEO) {
		return BCsCommonUtils.multiplyBigDecimals(aSaleEO.getEffectiveInvoiceAmount(), aBonusLevelEO.getBonusValue(), 2, true);
	}

	@Override
	protected BigDecimal resolveBonusCalculationBaseAmount(BCcBonusLevelEO aBonusLevelEO, BCcSaleEO aSaleEO) {
		return aSaleEO.getEffectiveInvoiceAmount();
	}

	@Override
	protected BigDecimal resolveBonusCalculationBasePercentage(BCcBonusLevelEO aBonusLevelEO, BCcSaleEO aSaleEO) {
		return aBonusLevelEO.getBonusValue();
	}

}
