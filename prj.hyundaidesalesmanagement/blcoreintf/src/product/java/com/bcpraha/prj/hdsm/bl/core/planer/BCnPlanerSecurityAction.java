package com.bcpraha.prj.hdsm.bl.core.planer;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnPlanerSecurityAction}
 * </p>
 * <p>
 * Description: Dealer security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 9.2.2013 19:12:18
 * @version $Rev: 3409 $
 */
public enum BCnPlanerSecurityAction implements BCiSecurityAction {

	VIEW_PLANER_LIST,
	VIEW_PLANER_DETAIL,

	SEARCH_HAENDLER_IN_PORTLET,

	EXPORT_PLANER_LIST,
	PLANER_REPORT_GENERATION,

	MODIFY_PLANER,

  MODIFY_JVZ,

	CREATE_AUSNAHMEGENEHMIGUNG,
	VIEW_AUSNAHMEGENEHMIGUNG,
	MODIFY_AUSNAHMEGENEHMIGUNG,

	LW_VIEW_PLANER_LIST,
	LW_VIEW_PLANER_DETAIL,

	AUSSTELLUNGSFAHRZEUG_VIEW_PLANER_LIST,
	AUSSTELLUNGSFAHRZEUG_VIEW_PLANER_DETAIL

}
