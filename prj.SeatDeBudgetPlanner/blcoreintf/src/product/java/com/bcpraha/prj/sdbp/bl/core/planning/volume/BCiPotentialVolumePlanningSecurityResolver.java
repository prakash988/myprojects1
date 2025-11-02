package com.bcpraha.prj.sdbp.bl.core.planning.volume;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanningSecurityResolver}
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
 * @date 29.09.2021 13:54
 */
public interface BCiPotentialVolumePlanningSecurityResolver extends BCiCommonSecurityResolver<BCnPotentialVolumePlanningSecurityAction> {

	/**
	 * Resolves permission level for potential volume plan overview viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for potential volume plan overview viewing
	 */
	BCnPermissionLevel resolvePotentialVolumePlanOverviewViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for potential volume plan creation
	 *
	 * @param aSessionUser Session user
	 * @param aPlanningInstrumentInputId Identifier of the instrument input type
	 * @return permission level for potential volume plan creation
	 */
	BCnPermissionLevel resolvePotentialVolumePlanCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPlanningInstrumentInputId);

	/**
	 * Resolves permission level for potential volume plan creation
	 *
	 * @param aSessionUser Session user
	 * @param aPotentialVolumePlanningSheetId Identifier of the plan (planning sheet)
	 * @return permission level for potential volume plan creation
	 */
	BCnPermissionLevel resolvePotentialVolumePlanViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSheetId);

	/**
	 * Resolves permission level for potential volume plan total data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aPotentialVolumePlanningSheetId Identifier of the plan (planning sheet)
	 * @return permission level for potential volume plan total data viewing
	 */
	BCnPermissionLevel resolvePotentialVolumePlanTotalDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSheetId);

	/**
	 * Resolves permission level for potential volume planning section viewing
	 *
	 * @param aSessionUser Session user
	 * @param aPotentialPlanningSectionId Identifier of the potential volume planning sheet
	 * @return permission level for potential volume planning section viewing
	 */
	BCnPermissionLevel resolvePotentialVolumePlanningSectionDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialPlanningSectionId);

	/**
	 * Resolves permission level for potential volume planning section creation
	 *
	 * @param aSessionUser Session user
	 * @param aPotentialVolumePlanningSheetId Identifier of the potential volume planning sheet
	 * @return permission level for potential volume planning section creation
	 */
	BCnPermissionLevel resolvePotentialVolumePlanningSectionCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSheetId);

	/**
	 * Resolves permission level for potential volume planning section modification
	 *
	 * @param aSessionUser Session user
	 * @param aPotentialVolumePlanningSectionId Identifier of the potential volume planning section
	 * @return permission level for potential volume planning section modification
	 */
	BCnPermissionLevel resolvePotentialVolumePlanningSectionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSectionId);

	/**
	 * Resolves permission level for potential volume planning section modification
	 *
	 * @param aSessionUser Session user
	 * @param aPotentialVolumePlanningSectionId Identifier of the potential volume planning section
	 * @return permission level for potential volume planning section modification
	 */
	BCnPermissionLevel resolvePotentialVolumePlanningSectionDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSectionId);

	/**
	 * Resolves permission level for potential volume plan freezing
	 *
	 * @param aSessionUser Session user
	 * @param aPotentialVolumePlanningSheetId Identifier of the potential volume planning sheet
	 * @return permission level for potential volume plan freezing
	 */
	BCnPermissionLevel resolvePotentialVolumePlanFreezingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSheetId);

	/**
	 * Resolves permission level for potential volume plan publishing
	 *
	 * @param aSessionUser Session user
	 * @param aPotentialVolumePlanningSheetId Identifier of the potential volume planning sheet
	 * @return permission level for potential volume plan publishing
	 */
	BCnPermissionLevel resolvePotentialVolumePlanPublishingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSheetId);

	/**
	 * Resolves permission level for potential volume plan validation
	 *
	 * @param aSessionUser Session user
	 * @param aPotentialVolumePlanningSheetId Identifier of the potential volume planning sheet
	 * @return permission level for potential volume plan validation
	 */
	BCnPermissionLevel resolvePotentialVolumePlanValidationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSheetId);

	/**
	 * Resolves permission level for potential volume plan data calculation
	 *
	 * @param aSessionUser Session user
	 * @param aPotentialVolumePlanningSheetId Identifier of the potential volume planning sheet
	 * @return permission level for potential volume plan data calculation
	 */
	BCnPermissionLevel resolvePotentialVolumePlanDataCalculationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSheetId);

	/**
	 * Resolves permission level for potential volume plan report generation
	 *
	 * @param aSessionUser Session user
	 * @param aPotentialVolumePlanningSheetId Identifier of the potential volume planning sheet
	 * @return permission level for potential volume plan report generation
	 */
	BCnPermissionLevel resolvePotentialVolumePlanReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSheetId);
}
