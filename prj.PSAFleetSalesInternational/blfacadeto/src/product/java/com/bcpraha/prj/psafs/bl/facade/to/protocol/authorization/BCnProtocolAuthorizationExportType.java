package com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnProtocolAuthorizationExportType}
 * </p>
 * <p>
 * Description: Protocol authorization export type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.12.2021 12:47
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolAuthorizationExportType {
	ALL,
	FILTERED
}
