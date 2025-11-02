package com.bcpraha.prj.sdsc.bl.core.community.report;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcReportSecurityResolver}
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
 * @date 17.10.2017 14:06
 */
@Service
public class BCcReportSecurityResolver extends BCcCommonSecurityResolver<BCnReportSecurityAction> implements BCiReportSecurityResolver {

	@Override
	public Class<BCnReportSecurityAction> getSecurityActionClass() {
		return BCnReportSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aDataId, BCnReportSecurityAction aSecurityAction) {
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCnReportSecurityAction aSecurityAction) {
		if (BCnReportSecurityAction.GENERATE_COMMUNITY_STATISTICS_REPORT.equals(aSecurityAction)) {
			return resolveCommunityStatisticsReportGenerationPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveCommunityStatisticsReportGenerationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnReportSecurityAction.GENERATE_COMMUNITY_STATISTICS_REPORT);

		return permissionLevel;
	}
}
