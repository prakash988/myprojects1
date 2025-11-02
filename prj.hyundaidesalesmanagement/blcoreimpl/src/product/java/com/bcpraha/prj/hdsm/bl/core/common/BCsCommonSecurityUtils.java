package com.bcpraha.prj.hdsm.bl.core.common;

import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;

/**
 * <p>
 * Title: {@link BCsCommonSecurityUtils}
 * </p>
 * <p>
 * Description: Common security utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 21. 11. 2013 11:17:41
 */
public final class BCsCommonSecurityUtils {

	/**
	 * Resolve the final security access type from all given types
	 *
	 * @param aSecurityAccessTypes Array of security access types
	 * @return the final security access type
	 */
	private static BCnSecurityAccessType resolveSecurityAccessType(BCnSecurityAccessType... aSecurityAccessTypes) {
		if ((aSecurityAccessTypes == null) || (aSecurityAccessTypes.length == 0)) {
			return BCnSecurityAccessType.NONE;
		}

		BCnSecurityAccessType result = BCnSecurityAccessType.IGNORE;
		for (BCnSecurityAccessType securityAccessType : aSecurityAccessTypes) {
			if (securityAccessType.compareTo(result) < 0) {
				result = securityAccessType;
			}
		}

		return result;
	}

	/**
	 * Checks the security access type
	 *
	 * @param aSecurityAccessType the security access type
	 */
	private static void checkSecurityAccessType(BCnSecurityAccessType aSecurityAccessType) {
		if (BCnSecurityAccessType.IGNORE.equals(aSecurityAccessType)) {
			throw new IllegalStateException("Invalid evaluation of the security access type!");
		}
	}

	/**
	 * Validates access to the given haendler for the benutzers
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @param aHaendlerEO Tested haendler
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateHaendlerAccess(BCiSessionBenutzer aSessionBenutzer, BCcHaendlerEO aHaendlerEO) {
		BCnSecurityAccessType dealerAccessType = resolveHaendlerAccessType(aSessionBenutzer, aHaendlerEO);
		checkSecurityAccessType(dealerAccessType);
		return dealerAccessType;
	}

	/**
	 * Resolves whether the haendler is accessible
	 *
	 * @param aSessionBenutzer Session user
	 * @param aHaendlerEO Tested haendler
	 * @return security access type
	 */
	private static BCnSecurityAccessType resolveHaendlerAccessType(BCiSessionBenutzer aSessionBenutzer, BCcHaendlerEO aHaendlerEO) {
		return BCnSecurityAccessType.NONE;
	}
}
