package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnFinancialApprovalAuthorizationRequestFilterType}
 * </p>
 * <p>
 * Description: Financial approval authorization request filter type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.08.2022 16:37
 */
@PlEnum(generateConstants = true)
public enum BCnFinancialApprovalAuthorizationRequestFilterType {

	PENDING, OPEN, CLOSED
	/* HPTASK simon.kohout 09.08.2022 10:32 loclization */
}
