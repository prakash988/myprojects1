package com.bcpraha.prj.sdbp.bl.core.planning.volume;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSheetState;
import com.bcpraha.prj.sdbp.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSheetEO;

/**
 * <p>
 * Title: {@link BCcPotentialVolumePlanningSecurityResolver}
 * </p>
 * <p>
 * Description: Potential volume planning security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.09.2021 13:58
 */
@Service
public class BCcPotentialVolumePlanningSecurityResolver extends BCcCommonSecurityResolver<BCnPotentialVolumePlanningSecurityAction>
		implements BCiPotentialVolumePlanningSecurityResolver {

	@Override
	public Class<BCnPotentialVolumePlanningSecurityAction> getSecurityActionClass() {
		return BCnPotentialVolumePlanningSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDataId,
			BCnPotentialVolumePlanningSecurityAction aSecurityAction) {

		if (BCnPotentialVolumePlanningSecurityAction.CREATE_POTENTIAL_VOLUME_PLAN.equals(aSecurityAction)) {
			return resolvePotentialVolumePlanCreationPermissionLevel(aSessionUser, aDataId);
		}
		if (BCnPotentialVolumePlanningSecurityAction.VIEW_POTENTIAL_VOLUME_PLAN.equals(aSecurityAction)) {
			return resolvePotentialVolumePlanViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPotentialVolumePlanningSecurityAction.VIEW_POTENTIAL_VOLUME_PLAN_TOTAL_DATA.equals(aSecurityAction)) {
			return resolvePotentialVolumePlanTotalDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPotentialVolumePlanningSecurityAction.VIEW_POTENTIAL_VOLUME_PLAN_SECTION_DATA.equals(aSecurityAction)) {
			return resolvePotentialVolumePlanningSectionDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPotentialVolumePlanningSecurityAction.CREATE_POTENTIAL_VOLUME_PLAN_SECTION.equals(aSecurityAction)) {
			return resolvePotentialVolumePlanningSectionCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPotentialVolumePlanningSecurityAction.MODIFY_POTENTIAL_VOLUME_PLAN_SECTION_DATA.equals(aSecurityAction)) {
			return resolvePotentialVolumePlanningSectionModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPotentialVolumePlanningSecurityAction.DELETE_POTENTIAL_VOLUME_PLAN_SECTION.equals(aSecurityAction)) {
			return resolvePotentialVolumePlanningSectionDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPotentialVolumePlanningSecurityAction.VALIDATE_POTENTIAL_VOLUME_PLAN.equals(aSecurityAction)) {
			return resolvePotentialVolumePlanValidationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPotentialVolumePlanningSecurityAction.PUBLISH_POTENTIAL_VOLUME_PLAN.equals(aSecurityAction)) {
			return resolvePotentialVolumePlanPublishingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPotentialVolumePlanningSecurityAction.FREEZE_POTENTIAL_VOLUME_PLAN.equals(aSecurityAction)) {
			return resolvePotentialVolumePlanFreezingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPotentialVolumePlanningSecurityAction.CALCULATE_POTENTIAL_VOLUME_PLAN_DATA.equals(aSecurityAction)) {
			return resolvePotentialVolumePlanDataCalculationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPotentialVolumePlanningSecurityAction.GENERATE_POTENTIAL_VOLUME_PLAN_REPORT.equals(aSecurityAction)) {
			return resolvePotentialVolumePlanReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}

	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCnPotentialVolumePlanningSecurityAction aSecurityAction) {
		if (BCnPotentialVolumePlanningSecurityAction.VIEW_POTENTIAL_VOLUME_PLAN_OVERVIEW.equals(aSecurityAction)) {
			return resolvePotentialVolumePlanOverviewViewingPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePotentialVolumePlanOverviewViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPotentialVolumePlanningSecurityAction.VIEW_POTENTIAL_VOLUME_PLAN_OVERVIEW);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePotentialVolumePlanCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPlanningInstrumentInputId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPotentialVolumePlanningSecurityAction.CREATE_POTENTIAL_VOLUME_PLAN);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		List<BCcPlanningSheetEO> planningSheetList = planningDAO.getPlanningSheetList(aPlanningInstrumentInputId);

		List<BCnDataSourceType> dataSourceTypeList = new ArrayList<>(BCsCommonConsts.SUPPORTED_POTENTIAL_VOLUME_PLANNING__DATA_SOURCE_TYPES);
		planningSheetList.stream().filter(e -> BCnPlanningSheetType.POTENTIAL_VOLUME.equals(e.getPlanningSheetType()))
				.map(BCcPlanningSheetEO::getDataSourceType)
				.forEach(dataSourceTypeList::remove);

		if (dataSourceTypeList.isEmpty()) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePotentialVolumePlanViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSheetId) {

		BCnPermissionLevel permissionLevel = resolvePotentialVolumePlanPermissionLevel(
				aSessionUser,
				BCnPotentialVolumePlanningSecurityAction.VIEW_POTENTIAL_VOLUME_PLAN,
				aPotentialVolumePlanningSheetId,
				null,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePotentialVolumePlanTotalDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSheetId) {

		BCnPermissionLevel permissionLevel = resolvePotentialVolumePlanPermissionLevel(
				aSessionUser,
				BCnPotentialVolumePlanningSecurityAction.VIEW_POTENTIAL_VOLUME_PLAN_TOTAL_DATA,
				aPotentialVolumePlanningSheetId,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePotentialVolumePlanningSectionDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialPlanningSectionId) {

		BCnPermissionLevel permissionLevel = resolvePotentialVolumePlanPermissionLevel(
				aSessionUser,
				BCnPotentialVolumePlanningSecurityAction.VIEW_POTENTIAL_VOLUME_PLAN_SECTION_DATA,
				null,
				aPotentialPlanningSectionId,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePotentialVolumePlanningSectionCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSheetId) {

		BCnPermissionLevel permissionLevel = resolvePotentialVolumePlanPermissionLevel(
				aSessionUser,
				BCnPotentialVolumePlanningSecurityAction.CREATE_POTENTIAL_VOLUME_PLAN_SECTION,
				aPotentialVolumePlanningSheetId,
				null,
				Set.of(BCnPotentialVolumePlanningSheetState.NOT_PUBLISHED),
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePotentialVolumePlanningSectionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSectionId) {

		BCnPermissionLevel permissionLevel = resolvePotentialVolumePlanPermissionLevel(
				aSessionUser,
				BCnPotentialVolumePlanningSecurityAction.MODIFY_POTENTIAL_VOLUME_PLAN_SECTION_DATA,
				null,
				aPotentialVolumePlanningSectionId,
				Set.of(BCnPotentialVolumePlanningSheetState.NOT_PUBLISHED),
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePotentialVolumePlanningSectionDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSectionId) {

		BCnPermissionLevel permissionLevel = resolvePotentialVolumePlanPermissionLevel(
				aSessionUser,
				BCnPotentialVolumePlanningSecurityAction.DELETE_POTENTIAL_VOLUME_PLAN_SECTION,
				null,
				aPotentialVolumePlanningSectionId,
				Set.of(BCnPotentialVolumePlanningSheetState.NOT_PUBLISHED),
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePotentialVolumePlanFreezingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSheetId) {

		BCnPermissionLevel permissionLevel = resolvePotentialVolumePlanPermissionLevel(
				aSessionUser,
				BCnPotentialVolumePlanningSecurityAction.FREEZE_POTENTIAL_VOLUME_PLAN,
				aPotentialVolumePlanningSheetId,
				null,
				Set.of(BCnPotentialVolumePlanningSheetState.NOT_PUBLISHED),
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePotentialVolumePlanPublishingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSheetId) {

		BCnPermissionLevel permissionLevel = resolvePotentialVolumePlanPermissionLevel(
				aSessionUser,
				BCnPotentialVolumePlanningSecurityAction.PUBLISH_POTENTIAL_VOLUME_PLAN,
				aPotentialVolumePlanningSheetId,
				null,
				Set.of(BCnPotentialVolumePlanningSheetState.NOT_PUBLISHED, BCnPotentialVolumePlanningSheetState.FROZEN),
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePotentialVolumePlanValidationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSheetId) {

		BCnPermissionLevel permissionLevel = resolvePotentialVolumePlanPermissionLevel(
				aSessionUser,
				BCnPotentialVolumePlanningSecurityAction.VALIDATE_POTENTIAL_VOLUME_PLAN,
				aPotentialVolumePlanningSheetId,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePotentialVolumePlanDataCalculationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSheetId) {

		BCnPermissionLevel permissionLevel = resolvePotentialVolumePlanPermissionLevel(
				aSessionUser,
				BCnPotentialVolumePlanningSecurityAction.CALCULATE_POTENTIAL_VOLUME_PLAN_DATA,
				aPotentialVolumePlanningSheetId,
				null,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePotentialVolumePlanReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSheetId) {

		BCnPermissionLevel permissionLevel = resolvePotentialVolumePlanPermissionLevel(
				aSessionUser,
				BCnPotentialVolumePlanningSecurityAction.GENERATE_POTENTIAL_VOLUME_PLAN_REPORT,
				aPotentialVolumePlanningSheetId,
				null,
				null,
				false);

		return permissionLevel;
	}

	private BCnPermissionLevel resolvePotentialVolumePlanPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnPotentialVolumePlanningSecurityAction aSecurityAction,
			BCcDataId aPotentialVolumePlanningSheetId,
			BCcDataId aPotentialVolumePlanningSectionId,
			Set<BCnPotentialVolumePlanningSheetState> aPotentialVolumePlanningSheetStateSet,
			boolean aWritableAccess) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				aSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = null;
		if (aPotentialVolumePlanningSheetId != null) {
			potentialVolumePlanningSheetEO = resolvePotentialVolumePlanningSheet(aPotentialVolumePlanningSheetId);
			permissionLevel = validatePotentialVolumePlanningSheetAccess(aSessionUser, potentialVolumePlanningSheetEO, aWritableAccess);

			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}
		}

		if (aPotentialVolumePlanningSectionId != null) {
			BCcPotentialVolumePlanningSectionEO potentialVolumePlanningSectionEO = resolvePotentialVolumePlanningSection(
					aPotentialVolumePlanningSectionId);
			permissionLevel = validatePotentialVolumePlanningSectionAccess(aSessionUser, potentialVolumePlanningSectionEO, aWritableAccess);

			if (potentialVolumePlanningSheetEO != null && BCsObjectUtils.objectsEqual(
					potentialVolumePlanningSectionEO,
					potentialVolumePlanningSectionEO.getPotentialVolumePlanningSheet())) {
				throw new IllegalArgumentException("Invalid sheet/section combination [" + potentialVolumePlanningSheetEO.getPlanningSheetId() + ","
						+ potentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionId() + "]");
			}

			potentialVolumePlanningSheetEO = potentialVolumePlanningSectionEO.getPotentialVolumePlanningSheet();
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}
		}

		if (potentialVolumePlanningSheetEO != null && aPotentialVolumePlanningSheetStateSet != null) {
			if (!aPotentialVolumePlanningSheetStateSet.contains(potentialVolumePlanningSheetEO.getPotentialVolumePlanningSheetState())) {
				permissionLevel = BCnPermissionLevel.HIDDEN;
			}
		}

		return permissionLevel;
	}

	private BCcPotentialVolumePlanningSectionEO resolvePotentialVolumePlanningSection(BCcDataId aPotentialVolumePlanningSectionId) {
		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();
		BCcPotentialVolumePlanningSectionEO potentialVolumePlanningSectionEO = planningDAO.getPotentialVolumePlanningSection(
				aPotentialVolumePlanningSectionId,
				LockMode.NONE);
		return potentialVolumePlanningSectionEO;
	}

	private BCcPotentialVolumePlanningSheetEO resolvePotentialVolumePlanningSheet(BCcDataId aPotentialVolumePlanningSheetId) {
		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();
		BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = planningDAO.getPotentialVolumePlanningSheet(
				aPotentialVolumePlanningSheetId,
				LockMode.NONE);
		return potentialVolumePlanningSheetEO;
	}

	private BCnPermissionLevel validatePotentialVolumePlanningSectionAccess(
			BCiSessionUser aSessionUser,
			BCcPotentialVolumePlanningSectionEO aPotentialVolumePlanningSectionEO,
			boolean aWritableAccess) {

		return validatePotentialVolumePlanningSheetAccess(
				aSessionUser,
				aPotentialVolumePlanningSectionEO.getPotentialVolumePlanningSheet(),
				aWritableAccess);
	}

	private BCnPermissionLevel validatePotentialVolumePlanningSheetAccess(
			BCiSessionUser aSessionUser,
			BCcPotentialVolumePlanningSheetEO aPotentialVolumePlanningSheetEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCnSecurityAccessType.WRITABLE;

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

}
