package com.bcpraha.prj.psafs.bl.core.sales;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.psafs.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.sales.BCiSalesDAO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleEO;

/**
 * <p>
 * Title: {@link BCcSalesSecurityResolver}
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
 * @date 2/23/2021 12:32 PM
 */
@Service
public class BCcSalesSecurityResolver extends BCcCommonSecurityResolver<BCnSalesSecurityAction>
		implements BCiSalesSecurityResolver {

	@Override
	public Class<BCnSalesSecurityAction> getSecurityActionClass() {
		return BCnSalesSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDataId,
			BCnSalesSecurityAction aSecurityAction) {

		if (BCnSalesSecurityAction.VIEW_SALES.equals(aSecurityAction)) {
			return resolveSalesViewingPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnSalesSecurityAction aSecurityAction) {
		if (BCnSalesSecurityAction.UPDATE_SALES.equals(aSecurityAction)) {
			return resolveSalesUpdatingPermissionLevel(aSessionUser);
		}
		else if (BCnSalesSecurityAction.VIEW_SALES_ANALYSIS_LIST.equals(aSecurityAction)) {
			return resolveSalesAnalysisListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnSalesSecurityAction.EXPORT_SALES_ANALYSIS_LIST.equals(aSecurityAction)) {
			return resolveSalesAnalysisListExportPermissionLevel(aSessionUser);
		}
		else if (BCnSalesSecurityAction.UPDATE_SELECTED_SALES_DATA.equals(aSecurityAction)) {
			return resolveSelectedSalesDataUpdatingPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveSalesUpdatingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSalesSecurityAction.UPDATE_SALES);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSalesAnalysisListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSalesSecurityAction.VIEW_SALES_ANALYSIS_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSalesAnalysisListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSalesSecurityAction.EXPORT_SALES_ANALYSIS_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSalesViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSalesId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSalesSecurityAction.VIEW_SALES);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcSaleEO saleEO = resolveSale(aSalesId);
		permissionLevel = validateSaleAccess(aSessionUser, saleEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSelectedSalesDataUpdatingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSalesSecurityAction.UPDATE_SELECTED_SALES_DATA);
		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveSalesSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {
		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				true,
				null,
				null,
				true,
				aWriteableAccess);
		return generalMarketMandantSecurityCondition;
	}

	/**
	 * Validates whether the sale is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aSaleEO Tested sale
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateSaleAccess(
			BCiSessionUser aSessionUser,
			BCcSaleEO aSaleEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketMandantDependentDataAccess(
				aSessionUser,
				aSaleEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves sale according to the sale identifier
	 *
	 * @param aSaleId Sale identifier
	 * @return the sale EO
	 */
	private BCcSaleEO resolveSale(BCcDataId aSaleId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiSalesDAO salesDAO = daoManager.getSalesDAO();

		BCcSaleEO saleEO = salesDAO.getSale(aSaleId, LockMode.NONE);

		return saleEO;
	}
	
}
