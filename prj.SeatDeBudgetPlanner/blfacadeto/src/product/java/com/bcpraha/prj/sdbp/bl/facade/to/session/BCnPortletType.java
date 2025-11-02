package com.bcpraha.prj.sdbp.bl.facade.to.session;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnPortletType}
 * </p>
 * <p>
 * Description: Portlet type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 996 $
 * @date 22.10.2014 6:56:47
 */
@PlEnum(generateConstants = true)
public enum BCnPortletType {

	PUBLISHED_PROMOTE_ACTION,
	PROMOTE_ACTION_VERSION,
	PROMOTE_ACTION_STATISTICS,
	BASELINE_BUDGET,
	BUDGET_ANALYSIS,
	POTENTIAL_VOLUME_PLAN

}
