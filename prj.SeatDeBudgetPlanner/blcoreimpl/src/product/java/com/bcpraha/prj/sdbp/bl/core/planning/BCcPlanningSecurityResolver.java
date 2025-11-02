package com.bcpraha.prj.sdbp.bl.core.planning;

import java.util.HashSet;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetType;
import com.bcpraha.prj.sdbp.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcSystemConfigurationEO;

/**
 * <p>
 * Title: {@link BCcPlanningSecurityResolver}
 * </p>
 * <p>
 * Description: Planning Security Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 25.08.2021 15:48
 */
@Service
public class BCcPlanningSecurityResolver extends BCcCommonSecurityResolver<BCnPlanningSecurityAction>
		implements BCiPlanningSecurityResolver {

	@Override
	public Class<BCnPlanningSecurityAction> getSecurityActionClass() {
		return BCnPlanningSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDataId,
			BCnPlanningSecurityAction aSecurityAction) {

		if (BCnPlanningSecurityAction.CREATE_MONTHLY_PLANNING_INSTRUMENT_INPUT.equals(aSecurityAction)) {
			return resolveMonthlyPlanningInstrumentInputCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPlanningSecurityAction.MODIFY_MONTHLY_PLANNING_INSTRUMENT_INPUT.equals(aSecurityAction)) {
			return resolveMonthlyPlanningInstrumentInputModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPlanningSecurityAction.CREATE_FORECAST_PLANNING_INSTRUMENT_INPUT.equals(aSecurityAction)) {
			return resolveForecastPlanningInstrumentInputCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPlanningSecurityAction.MODIFY_FORECAST_PLANNING_INSTRUMENT_INPUT.equals(aSecurityAction)) {
			return resolveForecastPlanningInstrumentInputModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPlanningSecurityAction.TOGGLE_PLANNING_SHEET_FAVOURITE_FLAG.equals(aSecurityAction)) {
			return resolvePlanningSheetFavouriteFlagTogglingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPlanningSecurityAction.VISIT_PLANNING_SHEET.equals(aSecurityAction)) {
			return resolvePlanningSheetVisitingPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnPlanningSecurityAction aSecurityAction) {
		if (BCnPlanningSecurityAction.VIEW_PLANNING_DATA.equals(aSecurityAction)) {
			return resolvePlanningDataViewingPermissionLevel(aSessionUser);
		}
		else if (BCnPlanningSecurityAction.CREATE_PLANNING_YEAR.equals(aSecurityAction)) {
			return resolvePlanningYearCreationPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePlanningDataViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPlanningSecurityAction.VIEW_PLANNING_DATA);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePlanningYearCreationPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPlanningSecurityAction.CREATE_PLANNING_YEAR);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMonthlyPlanningInstrumentInputCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMonthlyPlanningInstrumentId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPlanningSecurityAction.CREATE_MONTHLY_PLANNING_INSTRUMENT_INPUT);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMonthlyPlanningInstrumentInputModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPlanningInstrumentInputId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPlanningSecurityAction.MODIFY_MONTHLY_PLANNING_INSTRUMENT_INPUT);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForecastPlanningInstrumentInputCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aForecastPlanningInstrumentId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPlanningSecurityAction.CREATE_FORECAST_PLANNING_INSTRUMENT_INPUT);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForecastPlanningInstrumentInputModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPlanningInstrumentInputId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPlanningSecurityAction.MODIFY_FORECAST_PLANNING_INSTRUMENT_INPUT);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePlanningSheetFavouriteFlagTogglingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPlanningSheetId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPlanningSecurityAction.TOGGLE_PLANNING_SHEET_FAVOURITE_FLAG);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePlanningSheetVisitingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPlanningSheetId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPlanningSecurityAction.VISIT_PLANNING_SHEET);

		return permissionLevel;
	}

	@Override
	public BCiPlanningSecurityCondition resolvePlanningSecurityCondition(BCiSessionUser aSessionUser) {

		Set<BCnPlanningSheetType> planningSheetTypeSet = new HashSet<>();
		Set<BCnPlanningInstrumentType> planningInstrumentTypeSet = new HashSet<>();

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration();

		if (systemConfigurationEO.isPotentialVolumePlanningSupported()) {
			planningSheetTypeSet.add(BCnPlanningSheetType.POTENTIAL_VOLUME);
			planningInstrumentTypeSet.add(BCnPlanningInstrumentType.POTENTIAL_BASED_VOLUME_PLANNING);
		}
		if (systemConfigurationEO.isVolumeForecastPlanningSupported()) {
			planningSheetTypeSet.add(BCnPlanningSheetType.VOLUME);
			planningInstrumentTypeSet.add(BCnPlanningInstrumentType.VOLUME_FORECAST);
		}

		return new BCcPlanningSecurityCondition(planningSheetTypeSet, planningInstrumentTypeSet);
	}
}
