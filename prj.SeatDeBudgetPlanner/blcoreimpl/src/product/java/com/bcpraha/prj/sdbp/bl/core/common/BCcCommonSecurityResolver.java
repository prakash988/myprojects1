package com.bcpraha.prj.sdbp.bl.core.common;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.car.BCiCarBrandCondition;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;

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
	 * @param aSessionUser the com.bcpraha.prj.sdbp.bl.facade.session user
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
	 * Resolves the general car brand security condition
	 *
	 * @param aSessionUser the session user
	 * @param aWriteableAccess is writable access
	 * @return security condition
	 */
	protected BCiGeneralCarBrandSecurityCondition resolveGeneralCarBrandSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {

		BCiCarBrandCondition carBrandCondition = BCsCommonSecurityUtils.resolveCarBrandCondition(aSessionUser);
		return new BCcGeneralCarBrandSecurityCondition(carBrandCondition);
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
