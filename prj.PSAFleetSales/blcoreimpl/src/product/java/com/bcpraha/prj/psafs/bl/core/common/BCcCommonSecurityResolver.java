package com.bcpraha.prj.psafs.bl.core.common;

import java.util.Collection;
import java.util.Map;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUserContext;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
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
	 * Resolves whether the user can change the context to other mandants
	 *
	 * @param aSessionUser Session user
	 * @param aMandantCollection the collection of other mandants
	 * @return <code>true</code> if the change is possible; otherwise <code>false</code>
	 */
	protected boolean resolveUserCanChangeContext(BCiSessionUser aSessionUser, Collection<BCnMandant> aMandantCollection) {
		Collection<BCnMandant> mandantCollection;
		if (aMandantCollection == null) {
			mandantCollection = BCsCommonUtils.resolveOtherMandantList(aSessionUser.getCurrentMandant());
		}
		else {
			mandantCollection = aMandantCollection;
		}

		Map<BCnMandant, BCiSessionUserContext> userContextMap = aSessionUser.getUserContextMap();
		for (BCnMandant mandant : mandantCollection) {
			if (userContextMap.containsKey(mandant)) {
				continue;
			}

			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

			boolean userHasMandantRole = resolveUserHasMandantRole(userEO, mandant);
			if (!userHasMandantRole) {
				return false;
			}
		}

		return true;
	}

	/**
	 * Resolves whether the user has at least one assigned role in the
	 *
	 * @param aUserEO User EO
	 * @param aMandant Tested mandant
	 * @return <code>true</code> if the user has the role in the mandant context; otherwise
	 * 		<code>false</code>
	 */
	protected boolean resolveUserHasMandantRole(BCcUserEO aUserEO, BCnMandant aMandant) {

		Collection<BCcUserRoleEO> userRoleCollection = aUserEO.getUserRoleCollection();
		for (BCcUserRoleEO userRoleEO : userRoleCollection) {
			if (BCsObjectUtils.objectsEqual(userRoleEO.getMandant().getMandant(), aMandant)) {
				return true;
			}
		}

		return false;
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
