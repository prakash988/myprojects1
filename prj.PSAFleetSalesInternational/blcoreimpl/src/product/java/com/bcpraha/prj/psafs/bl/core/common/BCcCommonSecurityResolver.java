package com.bcpraha.prj.psafs.bl.core.common;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityAction;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;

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
	 * Resolves whether the user has at least one assigned role in the
	 *
	 * @param aUserEO User EO
	 * @param aMarketId the market id
	 * @param aMandant Tested mandant
	 * @return <code>true</code> if the user has the role in the mandant context; otherwise
	 * 		<code>false</code>
	 */
	protected boolean resolveUserHasMandantRole(BCcUserEO aUserEO, BCcDataId aMarketId, BCnMandant aMandant) {

		Collection<BCcUserRoleEO> userRoleCollection = aUserEO.getUserRoleCollection();
		for (BCcUserRoleEO userRoleEO : userRoleCollection) {
			BCnMandant mandant = userRoleEO.getMandant() != null ? userRoleEO.getMandant().getMandant() : null;
			if (BCsObjectUtils.objectsEqual(userRoleEO.getMarketId(), aMarketId, true) && BCsObjectUtils.objectsEqual(mandant, aMandant, true)) {
				return true;
			}
		}

		return false;
	}

	/**
	 * Resolves the general market  security condition
	 *
	 * @param aSessionUser the session user
	 * @param aIsProtocolManagementSupported is protocol management supported
	 * @param aIsFinancialApprovalSupported is financial approval supported
	 * @param aExcludeInternationalMarket exclude international market
	 * @param aWriteableAccess is writable access
	 * @return security condition
	 */
	protected BCiGeneralMarketSecurityCondition resolveGeneralMarketSecurityCondition(
			BCiSessionUser aSessionUser,
			Boolean aIsProtocolManagementSupported,
			Boolean aIsFinancialApprovalSupported,
			boolean aExcludeInternationalMarket,
			boolean aWriteableAccess) {

		BCiMarketCondition marketCondition = BCsCommonSecurityUtils.resolveMarketCondition(
				aSessionUser,
				getDaoManager(),
				aExcludeInternationalMarket,
				aIsProtocolManagementSupported,
				aIsFinancialApprovalSupported);
		return new BCcGeneralMarketSecurityCondition(marketCondition);
	}

	/**
	 * Resolves the general market mandant security condition
	 *
	 * @param aSessionUser the session user
	 * @param aIsProtocolManagementSupported is protocol management supported
	 * @param aIsFinancialApprovalSupported is financial approval supported
	 * @param aIsScoringToolSupported is scoring tool supported
	 * @param aExcludeInternationalMarket exclude international market
	 * @param aWriteableAccess is writable access
	 * @return security condition
	 */
	protected BCiGeneralMarketMandantSecurityCondition resolveGeneralMarketMandantSecurityCondition(
			BCiSessionUser aSessionUser,
			Boolean aIsProtocolManagementSupported,
			Boolean aIsFinancialApprovalSupported,
			Boolean aIsScoringToolSupported,
			boolean aExcludeInternationalMarket,
			boolean aWriteableAccess) {

		BCiMarketMandantCondition marketMandantCondition = BCsCommonSecurityUtils.resolveMarketMandantCondition(
				aSessionUser,
				getDaoManager(),
				null,
				aIsProtocolManagementSupported,
				aIsFinancialApprovalSupported,
				aIsScoringToolSupported,
				aExcludeInternationalMarket);
		return new BCcGeneralMarketMandantSecurityCondition(marketMandantCondition);
	}

	/**
	 * Resolves the market field permission level in general
	 *
	 * @param aSessionUser the session user
	 * @param aDataId the identification of the data
	 * @return the market field permission level
	 */
	protected BCnPermissionLevel resolveGeneralMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDataId) {
		if (!aSessionUser.isCurrentMarketInternational()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return aDataId == null ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED;
	}

	/**
	 * Resolves the mandant field permission level in general
	 *
	 * @param aSessionUser the session user
	 * @param aDataId the identification of the data
	 * @return the mandant field permission level
	 */
	protected BCnPermissionLevel resolveGeneralMandantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDataId) {
		if (aSessionUser.getCurrentMandantId() != null) {
			return BCnPermissionLevel.DISABLED;
		}
		return aDataId == null ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED;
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
