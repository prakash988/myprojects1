package com.bcpraha.prj.sdbp.bl.core.planning;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiPlanningSecurityResolver}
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
 * @date 25.08.2021 13:37
 */
public interface BCiPlanningSecurityResolver extends BCiCommonSecurityResolver<BCnPlanningSecurityAction> {

	/**
	 * @param aSessionUser session user
	 * @return planning data viewing permission level
	 */
	BCnPermissionLevel resolvePlanningDataViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser session user
	 * @return planning year creation permission level
	 */
	BCnPermissionLevel resolvePlanningYearCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser session user
	 * @param aMonthlyPlanningInstrumentId monthly planning instrument id
	 * @return planning instrument input adding permission level
	 */
	BCnPermissionLevel resolveMonthlyPlanningInstrumentInputCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMonthlyPlanningInstrumentId);

	/**
	 * @param aSessionUser session user
	 * @param aPlanningInstrumentInputId planning instrument input id
	 * @return planning instrument input modification permission level
	 */
	BCnPermissionLevel resolveMonthlyPlanningInstrumentInputModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPlanningInstrumentInputId);

	/**
	 * @param aSessionUser session user
	 * @param aForecastPlanningInstrumentId forecast planning instrument id
	 * @return planning instrument input adding permission level
	 */
	BCnPermissionLevel resolveForecastPlanningInstrumentInputCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aForecastPlanningInstrumentId);

	/**
	 * @param aSessionUser session user
	 * @param aPlanningInstrumentInputId planning instrument input id
	 * @return planning instrument input modification permission level
	 */
	BCnPermissionLevel resolveForecastPlanningInstrumentInputModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPlanningInstrumentInputId);

	/**
	 * @param aSessionUser session user
	 * @param aPlanningSheetId planning sheet id
	 * @return planning sheet favourite flag toggling permission level
	 */
	BCnPermissionLevel resolvePlanningSheetFavouriteFlagTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPlanningSheetId);

	/**
	 * @param aSessionUser session user
	 * @param aPlanningSheetId planning sheet id
	 * @return planning sheet visiting permission level
	 */
	BCnPermissionLevel resolvePlanningSheetVisitingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPlanningSheetId);

	/**
	 * Resolves planning security condition
	 *
	 * @param aSessionUser session user
	 * @return planning security condition
	 */
	BCiPlanningSecurityCondition resolvePlanningSecurityCondition(BCiSessionUser aSessionUser);
}
