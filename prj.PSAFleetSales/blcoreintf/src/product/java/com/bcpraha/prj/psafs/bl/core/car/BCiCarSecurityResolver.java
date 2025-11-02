package com.bcpraha.prj.psafs.bl.core.car;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiCarSecurityResolver}
 * </p>
 * <p>
 * Description: Car security resolver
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
 * @date 28. 2. 2014 8:02:39
 */
public interface BCiCarSecurityResolver extends BCiCommonSecurityResolver<BCnCarSecurityAction> {

	/**
	 * Resolves permission level for retail car overview viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for retail car viewing
	 */
	BCnPermissionLevel resolveRetailCarOverviewViewingPermissionLevel(BCiSessionUser aSessionUser);

	/* Car bonus application */

	/**
	 * Resolves permission level for the car bonus application overview viewing
	 *
	 * @param aSessionUser Session user
	 * @param aDealerId the identifier of the dealer
	 * @return permission level for the car bonus application overview viewing
	 */
	BCnPermissionLevel resolveCarBonusApplicationOverviewViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId);

	/**
	 * Resolves permission level for car bonus applications viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for car bonus applications viewing
	 */
	BCnPermissionLevel resolveCarBonusApplicationListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for car bonus applications exporting
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for car bonus applications export
	 */
	BCnPermissionLevel resolveCarBonusApplicationListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for car bonus application viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCarBonusApplicationId Identifier of the car bonus application
	 * @return permission level for car bonus application viewing
	 */
	BCnPermissionLevel resolveCarBonusApplicationViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarBonusApplicationId);

	/**
	 * Resolves permission level for car bonus application creation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for car bonus application creation
	 */
	BCnPermissionLevel resolveCarBonusApplicationCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for car bonus application deletion
	 *
	 * @param aSessionUser Session user
	 * @param aCarBonusApplicationId Identifier of the car bonus application
	 * @return permission level for car bonus application deletion
	 */
	BCnPermissionLevel resolveCarBonusApplicationDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarBonusApplicationId);

	/**
	 * Resolves permission level for car bonus application modification
	 *
	 * @param aSessionUser Session user
	 * @param aCarBonusApplicationId Identifier of the car bonus application
	 * @return permission level for car bonus application deletion
	 */
	BCnPermissionLevel resolveCarBonusApplicationModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarBonusApplicationId);

	/**
	 * Resolves permission level for generation of car bonus application report
	 *
	 * @param aSessionUser Session user
	 * @param aCarBonusApplicationId Identifier of the car bonus application
	 * @return permission level for car bonus application report generation
	 */
	BCnPermissionLevel resolveCarBonusApplicationReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarBonusApplicationId);

	/**
	 * Resolves permission level for is charged back column displaying
	 *
	 * @param aSessionUser Session user
	 * @return resolved permission level
	 */
	BCnPermissionLevel resolveIsChargedBackColumnDisplayPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for dealer number column displaying
	 *
	 * @param aSessionUser session user
	 * @return resolved permission level
	 */
	BCnPermissionLevel resolveDealerNumberColumnDisplayPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for dealer name column displaying
	 *
	 * @param aSessionUser session user
	 * @return resolved permission level
	 */
	BCnPermissionLevel resolveDealerNameColumnDisplayPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external customer name column displaying
	 *
	 * @param aSessionUser session user
	 * @return resolved permission level
	 */
	BCnPermissionLevel resolveExternalCustomerNameColumnDisplayPermissionLevel(BCiSessionUser aSessionUser);


	/* Car bonus application advertising subsidy */

	/**
	 * Resolves permission level for car bonus applications (advertising subsidy) viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for car bonus applications (advertising subsidy) viewing
	 */
	BCnPermissionLevel resolveCarBonusApplicationAdvertisingSubsidyListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for car bonus applications (advertising subsidy) exporting
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for car bonus applications (advertising subsidy) export
	 */
	BCnPermissionLevel resolveCarBonusApplicationAdvertisingSubsidyListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId);

	/* Car bonus application - common */

	/**
	 * Resolves the security condition for the car bonus application entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the car bonus application entity
	 */
	BCiCarBonusApplicationSecurityCondition resolveCarBonusApplicationSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess);

	/**
	 * Resolves the security condition for the car bonus application entity
	 *
	 * @param aSessionUser Session user
	 * @param aMandant Mandant
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the car bonus application entity
	 */
	BCiCarBonusApplicationSecurityCondition resolveCarBonusApplicationSecurityCondition(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			boolean aWriteableAccess);

	/* External car */

	/**
	 * Resolves permission level for external cars viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external cars viewing
	 */
	BCnPermissionLevel resolveExternalCarListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external cars exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external cars export
	 */
	BCnPermissionLevel resolveExternalCarListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for car bonus application updating
	 *
	 * @param aSessionUser Session user
	 * @return permission level for car bonus application updating
	 */
	BCnPermissionLevel resolveCarBonusApplicationsUpdatePermissionLevel(BCiSessionUser aSessionUser);
}
