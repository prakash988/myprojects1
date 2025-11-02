package com.bcpraha.prj.sdsc.bl.core.community.report;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiReportSecurityResolver}
 * </p>
 * <p>
 * Description: Report security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.10.2017 14:03
 */
public interface BCiReportSecurityResolver extends BCiCommonSecurityResolver<BCnReportSecurityAction> {

	/**
	 * Resolves permission level for the community statistics report generation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the community statistics report generation
	 */
	BCnPermissionLevel resolveCommunityStatisticsReportGenerationPermissionLevel(BCiSessionUser aSessionUser);

}
