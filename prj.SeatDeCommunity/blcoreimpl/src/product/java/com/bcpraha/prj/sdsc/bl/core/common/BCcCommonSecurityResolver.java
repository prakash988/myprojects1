package com.bcpraha.prj.sdsc.bl.core.common;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityAction;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.core.competition.BCsCompetitionSecurityUtils;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCcCommonSecurityResolver}
 * </p>
 * <p>
 * Description: Common security resolver
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev:$
 * @date 16.12.2010 14:29:28
 */
public abstract class BCcCommonSecurityResolver<T extends BCiSecurityAction> implements BCiCommonSecurityResolver<T> {

	@Autowired
	private BCiDaoManager daoManager;

	/**
	 * Constructs {@link BCcCommonSecurityResolver}
	 */
	public BCcCommonSecurityResolver() {
	}

	/**
	 * Resolves the basic permission level for the security action
	 *
	 * @param aSessionUser the session user
	 * @param aSecurityAction the security action
	 * @return the permission level
	 */
	protected BCnPermissionLevel resolveBasicPermissionLevel(BCiSessionUser aSessionUser, T aSecurityAction) {

		BCiSecurityManager securityManager = aSessionUser.getCurrentSecurityManager();
		boolean possibleTo = securityManager.isPossibleTo(aSecurityAction);

		if (!possibleTo) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnApplicationModule currentApplicationModule = aSessionUser.getCurrentApplicationModule();
		if (BCnApplicationModule.COMMUNITY.equals(currentApplicationModule) || BCnApplicationModule.SALESMAN.equals(currentApplicationModule)) {
			if (!aSessionUser.isCurrentLastAgreementAccepted()) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		return BCnPermissionLevel.ENABLED;
	}

	/**
	 * Resolves permission level from the security access type
	 *
	 * @param aSecurityAccessType Security access type
	 * @param aWritableAccess Indicates whether writing access is required
	 * @return the permission level from the security access type
	 */
	protected BCnPermissionLevel resolvePermissionLevel(BCnSecurityAccessType aSecurityAccessType, boolean aWritableAccess) {

		if (BCnSecurityAccessType.NONE.equals(aSecurityAccessType)) {
			return BCnPermissionLevel.HIDDEN;
		}
		else if (BCnSecurityAccessType.READ_ONLY.equals(aSecurityAccessType)) {
			if (aWritableAccess) {
				return BCnPermissionLevel.DISABLED;
			}
			else {
				return BCnPermissionLevel.ENABLED;
			}
		}
		else if (BCnSecurityAccessType.WRITABLE.equals(aSecurityAccessType)) {
			return BCnPermissionLevel.ENABLED;
		}
		else if (BCnSecurityAccessType.IGNORE.equals(aSecurityAccessType)) {
			throw new IllegalStateException("Invalid evaluation of the security access type!");
		}
		else {
			throw new IllegalArgumentException("Unknown security access type [" + aSecurityAccessType + "]!");
		}
	}

	/**
	 * Validates whether the salesman is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aSalesmanEO the salesman EO
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	protected BCnPermissionLevel validateSalesmanAccess(BCiSessionUser aSessionUser, BCcSalesmanEO aSalesmanEO, boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateSalesmanAccess(aSessionUser, aSalesmanEO);
		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Validates whether the sales registration is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aSalesRegistrationEO the sales registration EO
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	protected BCnPermissionLevel validateSaleRegistrationAccess(
			BCiSessionUser aSessionUser,
			BCcSaleRegistrationEO aSalesRegistrationEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCompetitionSecurityUtils.validateSaleRegistrationAccess(
				aSessionUser,
				aSalesRegistrationEO);
		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves current salesman
	 *
	 * @param aSessionUser session user
	 * @param aSalesmanExpected salesman expected
	 * @return salesman
	 */
	protected BCcSalesmanEO resolveCurrentSalesman(BCiSessionUser aSessionUser, boolean aSalesmanExpected) {

		BCcDataId salesmanId = aSessionUser.getCurrentEmulatedSalesmanId();
		salesmanId = salesmanId == null ? aSessionUser.getCurrentSalesmanId() : salesmanId;

		if (salesmanId == null && aSalesmanExpected) {
			throw new IllegalArgumentException("There is no current salesman");
		}

		BCcSalesmanEO salesmanEO = null;
		if (salesmanId != null) {
			BCiSalesmanDAO salesmanDAO = getDaoManager().getSalesmanDAO();
			salesmanEO = salesmanDAO.getSalesman(salesmanId, LockMode.NONE);
		}

		return salesmanEO;
	}

	/* Supportive services */

	/**
	 * Gets DAO manager
	 *
	 * @return DAO manager
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

}
