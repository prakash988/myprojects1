package com.bcpraha.prj.sdsc.bl.facade.to.prize;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnPrizeAcceptanceDecisionType}
 * </p>
 * <p>
 * Description: Prize acceptance type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.05.2019 11:21
 */
@PlEnum(generateConstants = true)
public enum BCnPrizeAcceptanceDecisionType {

	ACCEPT,
	REFUSE,
	PARTIAL_ACCEPTANCE

}
