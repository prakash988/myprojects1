package com.bcpraha.prj.sdbp.pl.to.planning.monetary.action;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnPromoteActionBaseTabOperationType}
 * </p>
 * <p>
 * Description: Promote action base tab operation type (used only to generate metadata for PL usage)
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.05.2020 11:27
 */
@PlEnum(generateConstants = true)
public enum BCnPromoteActionBaseTabOperationType {

	PROMOTE_ACTION_CREATION,
	PROMOTE_ACTION_MODIFICATION,
	PROMOTE_ACTION_COPYING,
	PROMOTE_ACTION_VERSION_CREATION,
	PROMOTE_ACTION_VERSION_COPYING
}
