package com.bcpraha.prj.psafs.bl.facade.to.bonus.base;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnBonusModificationStep}
 * </p>
 * <p>
 * Description: Bonus modification step
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.07.2021 16:57
 */
@PlEnum(generateConstants = true)
public enum BCnBonusModificationStep {

	BONUS_CUSTOMER_RECIPIENT_MODIFICATION,
	BONUS_CONFIGURATION_MODIFICATION,
	BONUS_EXCLUSIONS_MODIFICATION,
	BONUS_PAYMENT_MODIFICATION

}
