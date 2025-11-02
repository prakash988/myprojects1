package com.bcpraha.prj.sdsc.bl.core.sales;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiSalesSecurityResolver}
 * </p>
 * <p>
 * Description: Sales security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.01.2019 14:39
 */
public interface BCiSalesSecurityResolver extends BCiCommonSecurityResolver<BCnSalesSecurityAction> {

	/**
	 * Resolves permission level for the competition sales rating viewing
	 *
	 * @param aSessionUser the session user
	 * @return permission level for the sales rating viewing
	 */
	BCnPermissionLevel resolveSalesRatingViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the sale registration list viewing
	 *
	 * @param aSessionUser the session user
	 * @return permission level for the salesman sale registration list  viewing
	 */
	BCnPermissionLevel resolveSaleRegistrationListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the sale registration searching
	 *
	 * @param aSessionUser the session user
	 * @return permission level for the salesman sale registration searching
	 */
	BCnPermissionLevel resolveSaleRegistrationSearchingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the sale registration creation
	 *
	 * @param aSessionUser the session user
	 * @param aSkipExternalCarValidation skip external car validation
	 * @return permission level for the sale registration creation
	 */
	BCnPermissionLevel resolveSaleRegistrationCreationPermissionLevel(BCiSessionUser aSessionUser, boolean aSkipExternalCarValidation);

	/**
	 * Resolves permission level for the salesman sale deletion
	 *
	 * @param aSessionUser the session user
	 * @param aCommissionNumber commission number
	 * @param aCommissionYear commission year
	 * @return permission level for the salesman sale deletion
	 */
	BCnPermissionLevel resolveAvailableSaleDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			String aCommissionNumber,
			Integer aCommissionYear);

	/**
	 * Resolves permission level for the sale registration update
	 *
	 * @param aSessionUser the session user
	 * @param aSaleRegistrationId Identifier of sales registration
	 * @return permission level for the sale registration update
	 */
	BCnPermissionLevel resolveSaleRegistrationUpdatingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSaleRegistrationId);

	/**
	 * Resolves permission level for the sale registration update
	 *
	 * @param aSessionUser the session user
	 * @return permission level for the sale registration update
	 */
	BCnPermissionLevel resolveAllSaleRegistrationsUpdatingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the sale registration update
	 *
	 * @param aSessionUser the session user
	 * @param aSaleRegistrationId Identifier of sales registration
	 * @return permission level for the sale registration update
	 */
	BCnPermissionLevel resolveSaleRegistrationDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSaleRegistrationId);

	/**
	 * Resolves permission level for the sale registration statistics viewing
	 *
	 * @param aSessionUser the session user
	 * @param aSaleRegistrationId Identifier of sales registration
	 * @return permission level for the sale registration statistics viewing
	 */
	BCnPermissionLevel resolveSaleRegistrationStatisticsViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSaleRegistrationId);

	/**
	 * @param aSessionUser the session user
	 * @param aSaleRegistrationId Identifier of sales registration force validation
	 * @return permission level for the sale registration force validation data
	 */
	BCnPermissionLevel resolveSaleRegistrationForceValidationDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSaleRegistrationId);

	/**
	 * @param aSessionUser the session user
	 * @param aSaleRegistrationId Identifier of sales registration force validation
	 * @return permission level for the sale registration force validation data
	 */
	BCnPermissionLevel resolveSaleRegistrationForceValidationDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSaleRegistrationId);

	/**
	 * @param aSessionUser the session user
	 * @param aSaleRegistrationId Identifier of sales registration force validation
	 * @param aCompetitionId Identifier of competition
	 * @return permission level for the sale registration force validation item
	 */
	BCnPermissionLevel resolveSaleRegistrationForceValidationItemModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSaleRegistrationId,
			BCcDataId aCompetitionId
	);
}
