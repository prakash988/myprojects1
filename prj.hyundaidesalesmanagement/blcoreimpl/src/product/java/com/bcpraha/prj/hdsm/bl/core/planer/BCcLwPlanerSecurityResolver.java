package com.bcpraha.prj.hdsm.bl.core.planer;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCcLwPlanerSecurityResolver}
 * </p>
 * <p>
 * Description: Dealer security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 4481 $
 * @date 6.3.2013 18:13:49
 */
@Service
public class BCcLwPlanerSecurityResolver extends BCcCommonSecurityResolver<BCnPlanerSecurityAction>
		implements BCiPlanerSecurityResolver {

	@Override
	public Class<BCnPlanerSecurityAction> getSecurityActionClass() {
		return BCnPlanerSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionBenutzer aSessionUser,
			Long aDataId,
			BCnPlanerSecurityAction aSecurityAction) {

//		if (BCnHaendlerSecurityAction.VIEW_HAENDLER.equals(aSecurityAction)) {
//			return resolveHaendlerViewingPermissionLevel(aSessionUser, aDataId);
//		}
//		else {
//			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
//		}

		return null;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionBenutzer aSessionUser, BCnPlanerSecurityAction aSecurityAction) {
		if (BCnPlanerSecurityAction.VIEW_PLANER_LIST.equals(aSecurityAction)) {
			return resolvePlanerListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnPlanerSecurityAction.VIEW_PLANER_DETAIL.equals(aSecurityAction)) {
			return resolvePlanerDetailViewingPermissionLevel(aSessionUser);
		}
		else if (BCnPlanerSecurityAction.LW_VIEW_PLANER_DETAIL.equals(aSecurityAction)) {
			return resolvePlanerDetailViewingPermissionLevel(aSessionUser);
		}
		else if (BCnPlanerSecurityAction.LW_VIEW_PLANER_LIST.equals(aSecurityAction)) {
			return resolvePlanerListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnPlanerSecurityAction.EXPORT_PLANER_LIST.equals(aSecurityAction)) {
			return resolvePlanerListExportPermissionLevel(aSessionUser);
		}
		else if (BCnPlanerSecurityAction.MODIFY_PLANER.equals(aSecurityAction)) {
			return this.resolveModifyPlanerPermissionLevel(aSessionUser);
		}
		else if (BCnPlanerSecurityAction.CREATE_AUSNAHMEGENEHMIGUNG.equals(aSecurityAction)) {
			return this.resolvePlanerCreateAusnahmegenehmigungPermissionLevel(aSessionUser);
		}
		else if (BCnPlanerSecurityAction.VIEW_AUSNAHMEGENEHMIGUNG.equals(aSecurityAction)) {
			return this.resolvePlanerViewAusnahmegenehmigungPermissionLevel(aSessionUser);
		}
		else if (BCnPlanerSecurityAction.MODIFY_JVZ.equals(aSecurityAction)) {
			return this.resolvePlanerModifyJvzPermissionLevel(aSessionUser);
		}
		else if (BCnPlanerSecurityAction.SEARCH_HAENDLER_IN_PORTLET.equals(aSecurityAction)) {
			return this.resolvePortletSearchHaendlerPermissionLevel(aSessionUser);
		}
		else if (BCnPlanerSecurityAction.PLANER_REPORT_GENERATION.equals(aSecurityAction)) {
			return this.resolvePlanerReportGenerationPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePlanerListViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnPlanerSecurityAction.VIEW_PLANER_LIST);
	}

	@Override
	public BCnPermissionLevel resolvePlanerDetailViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnPlanerSecurityAction.VIEW_PLANER_DETAIL);
	}

	@Override
	public BCnPermissionLevel resolvePlanerListExportPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnPlanerSecurityAction.EXPORT_PLANER_LIST);
	}

	@Override
	public BCnPermissionLevel resolveModifyPlanerPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnPlanerSecurityAction.MODIFY_PLANER);
	}

	@Override
	public BCnPermissionLevel resolvePlanerCreateAusnahmegenehmigungPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnPlanerSecurityAction.CREATE_AUSNAHMEGENEHMIGUNG);
	}

	@Override
	public BCnPermissionLevel resolvePlanerViewAusnahmegenehmigungPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnPlanerSecurityAction.VIEW_AUSNAHMEGENEHMIGUNG);
	}

	@Override
	public BCnPermissionLevel resolvePlanerModifyAusnahmegenehmigungPermissionLevel(BCiSessionBenutzer aSessionBenutzer, Boolean isHauptPoolingOrHauptDealerGroupOrSingle) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionBenutzer, BCnPlanerSecurityAction.MODIFY_AUSNAHMEGENEHMIGUNG);

		// only this haendler can modify AG: (It is Haupt-Pooling-Händler) OR (the dealer isn't in the Pool AND (It is Haupt-Händler of a dealer group OR It is a Single dealer))
		if (BCnPermissionLevel.ENABLED.equals(permissionLevel) && Boolean.FALSE.equals(isHauptPoolingOrHauptDealerGroupOrSingle))
		{
			permissionLevel = BCnPermissionLevel.HIDDEN;
		}

		return  permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePlanerModifyJvzPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnPlanerSecurityAction.MODIFY_JVZ);
	}

	@Override
	public BCnPermissionLevel resolvePortletSearchHaendlerPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnPlanerSecurityAction.SEARCH_HAENDLER_IN_PORTLET);
	}

	@Override
	public BCnPermissionLevel resolvePlanerReportGenerationPermissionLevel(BCiSessionBenutzer aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnPlanerSecurityAction.PLANER_REPORT_GENERATION);
	}

}
