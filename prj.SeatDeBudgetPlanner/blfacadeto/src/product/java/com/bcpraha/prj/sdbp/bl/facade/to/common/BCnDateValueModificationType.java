package com.bcpraha.prj.sdbp.bl.facade.to.common;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnDateValueModificationType}
 * </p>
 * <p>
 * Description: Date value modification type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vojtech Foret
 * @date 21.05.2019 12:29
 */

@PlEnum(generateConstants = true)
public enum BCnDateValueModificationType {
	ABSOLUTE,
	DELTA
}
