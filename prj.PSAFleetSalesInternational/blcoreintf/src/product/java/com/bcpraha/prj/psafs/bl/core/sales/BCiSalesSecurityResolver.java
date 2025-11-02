package com.bcpraha.prj.psafs.bl.core.sales;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiSalesSecurityResolver}
 * </p>
 * <p>
 * Description: sales security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/23/2021 12:29 PM
 */
public interface BCiSalesSecurityResolver extends BCiCommonSecurityResolver<BCnSalesSecurityAction> {

	/**
	 * Resolves permission level for sales viewing
	 *
	 * @param aSessionUser session user
	 * @param aSalesId sales id
	 * @return permission level for sales viewing
	 */
	BCnPermissionLevel resolveSalesViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSalesId);

	/**
	 * Resolves permission level for sales updating
	 *
	 * @param aSessionUser session user
	 * @return permission level for sales updating
	 */
	BCnPermissionLevel resolveSalesUpdatingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for sales analysis viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for sales analysis viewing
	 */
	BCnPermissionLevel resolveSalesAnalysisListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for sales analysis exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for sales analysis export
	 */
	BCnPermissionLevel resolveSalesAnalysisListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for sales data updating
	 *
	 * @param aSessionUser Session user
	 * @return permission level for sales data updating
	 */
	BCnPermissionLevel resolveSelectedSalesDataUpdatingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves the security condition for the sales entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the sales entity
	 */
	BCiGeneralMarketMandantSecurityCondition resolveSalesSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

}
