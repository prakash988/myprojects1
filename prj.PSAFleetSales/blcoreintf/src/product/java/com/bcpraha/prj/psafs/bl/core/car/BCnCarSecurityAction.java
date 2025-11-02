package com.bcpraha.prj.psafs.bl.core.car;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnCarSecurityAction}
 * </p>
 * <p>
 * Description: Car security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 28. 2. 2014 8:03:29
 */
public enum BCnCarSecurityAction implements BCiSecurityAction {

	VIEW_RETAIL_CAR_OVERVIEW,

	VIEW_CAR_BONUS_APPLICATION_OVERVIEW,

	VIEW_CAR_BONUS_APPLICATION_LIST,
	EXPORT_CAR_BONUS_APPLICATION_LIST,
	VIEW_CAR_BONUS_APPLICATION,
	CREATE_CAR_BONUS_APPLICATION,
	MODIFY_CAR_BONUS_APPLICATION,
	DELETE_CAR_BONUS_APPLICATION,
	GENERATE_CAR_BONUS_APPLICATION_REPORT,
	UPDATE_CAR_BONUS_APPLICATIONS,

	VIEW_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_LIST,
	EXPORT_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_LIST,

	VIEW_EXTERNAL_CAR_LIST,
	EXPORT_EXTERNAL_CAR_LIST,


}
