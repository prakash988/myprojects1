package com.bcpraha.prj.psafs.bl.facade.to.extsys;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnC1stWorkflowType}
 * </p>
 * <p>
 * Description: C1st workflow
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.01.2021 14:24
 */
@PlEnum(generateConstants = true)
public enum BCnC1stWorkflowType {
	HOME,
	CUSTOMER_PROTOCOLS,
	PROTOCOL_SOLICITATION,
	PROTOCOL,
	LOGOUT
}
