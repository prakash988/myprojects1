package com.bcpraha.prj.sdbp.bl.core.car;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnCarSecurityAction}
 * </p>
 * <p>
 * Description: Car Security Action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 07.06.2021 10:24
 */
public enum BCnCarSecurityAction implements BCiSecurityAction {

	VIEW_CAR_LIST,
	EXPORT_CAR_LIST,
	BULK_MODIFY_CAR_DATA,

	VIEW_CAR,
	VIEW_CAR_BASIC_DATA,
	VIEW_CAR_ORDER_DATA,
	VIEW_CAR_PLANNING_DATA,
	MODIFY_CAR_PLANNING_DATA

}
