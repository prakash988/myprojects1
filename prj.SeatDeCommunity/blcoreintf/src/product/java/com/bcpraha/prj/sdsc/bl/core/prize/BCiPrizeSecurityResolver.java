package com.bcpraha.prj.sdsc.bl.core.prize;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiPrizeSecurityResolver}
 * </p>
 * <p>
 * Description: Prize security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 5/3/2019 10:29 AM
 */
public interface BCiPrizeSecurityResolver extends BCiCommonSecurityResolver<BCnPrizeSecurityAction> {

	/**
	 * @param aSessionUser Session user
	 * @return permission level for salesman prize overview viewing
	 */
	BCnPermissionLevel resolveSalesmanPrizeViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser Session user
	 * @return permission level for viewing new prize list
	 */
	BCnPermissionLevel resolveNewPrizeListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the prize acceptance deciding
	 *
	 * @param aSessionUser session user
	 * @param aPrizeId the prize identifier
	 * @return for the prize acceptance deciding
	 */
	BCnPermissionLevel resolvePrizeAcceptanceDecidingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPrizeId);

	/**
	 * @param aSessionUser Session user
	 * @return permission level for accepted prize list viewing
	 */
	BCnPermissionLevel resolveAcceptedPrizeListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the profit taxation report generation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the profit taxation report generation
	 */
	BCnPermissionLevel resolveProfitTaxationReportGenerationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser Session user
	 * @return permission level for refused prize list viewing
	 */
	BCnPermissionLevel resolveRefusedPrizeListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser Session user
	 * @return permission level for prize list viewing
	 */
	BCnPermissionLevel resolvePrizeListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for prize modification
	 *
	 * @param aSessionUser session user
	 * @param aPrizeId the identifier of the prize
	 * @return permission level for permission modification
	 */
	BCnPermissionLevel resolvePrizeModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPrizeId);

	/**
	 * Resolves permission level for prize salesman modification
	 *
	 * @param aSessionUser session user
	 * @param aPrizeId the identifier of the prize
	 * @return permission level for prize salesman modification
	 */
	BCnPermissionLevel resolvePrizeSalesmanModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPrizeId);

	/**
	 * Resolve modification permission for "isRefused" field
	 *
	 * @param aSessionUser session user
	 * @param aPrizeId the identifier of the prize
	 * @return permission level for prize "isRefused"
	 */
	BCnPermissionLevel resolveIsPrizeRefusedModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPrizeId);

	/**
	 * @param aSessionUser session user
	 * @param aPrizeId the identifier of the prize
	 * @return permission level for prize count modification
	 */
	BCnPermissionLevel resolvePrizeCountModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPrizeId);

	/**
	 * @param aSessionUser session user
	 * @return permission level for prize refusal deadline notification
	 */
	BCnPermissionLevel resolvePrizeRefusalDeadlineNotificationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser session user
	 * @return permission level for competition prizes generation
	 */
	BCnPermissionLevel resolveCompetitionPrizesGenerationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser session user
	 * @return permission level for prize importation
	 */
	BCnPermissionLevel resolvePrizeImportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser session user
	 * @return permission level for prize acceptance
	 */
	BCnPermissionLevel resolvePrizeAcceptancePermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for prize taxation update
	 *
	 * @param aSessionUser session user
	 * @return permission level for prize taxation update
	 */
	BCnPermissionLevel resolvePrizeTaxationUpdatePermissionLevel(BCiSessionUser aSessionUser);
}
