package com.bcpraha.prj.sdsc.bl.facade.to.system;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnSystemNotificationType}
 * </p>
 * <p>
 * Description: System notification type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.06.2019 14:02
 */
@PlEnum(generateConstants = true)
public enum BCnSystemNotificationType {
	ACTIVITY,
	INFO,
	SUCCESS,
	WARNING
}
