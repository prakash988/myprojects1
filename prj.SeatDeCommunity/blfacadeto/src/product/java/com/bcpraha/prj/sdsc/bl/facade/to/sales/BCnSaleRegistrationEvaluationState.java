package com.bcpraha.prj.sdsc.bl.facade.to.sales;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnSaleRegistrationEvaluationState}
 * </p>
 * <p>
 * Description: Sale registration state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2672 $
 * @date 21.1.2011 14:24:01
 */
@PlEnum(generateConstants = true)
public enum BCnSaleRegistrationEvaluationState {
	VALID_WITH_ASSIGNED_POINTS,
	VALID_WITHOUT_ASSIGNED_POINTS,
	INVALID,
	NOT_RELEVANT
}
