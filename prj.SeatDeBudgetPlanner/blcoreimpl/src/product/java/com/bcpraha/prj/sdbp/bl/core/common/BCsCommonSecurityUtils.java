package com.bcpraha.prj.sdbp.bl.core.common;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.car.BCiCarBrandCondition;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdbp.bl.core.car.BCcCarBrandCondition;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.eo.car.BCiCarBrandDependentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;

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

	private static final Map<BCnMandant, Set<BCnCarBrand>> MANDANT_CAR_BRAND_MAP = Map.of(
			BCnMandant.SEAT, Set.of(BCnCarBrand.SEAT, BCnCarBrand.CUPRA),
			BCnMandant.AUDI, Set.of(BCnCarBrand.AUDI),
			BCnMandant.VW_PKW, Set.of(BCnCarBrand.VW_PKW),
			BCnMandant.VW_NFZ, Set.of(BCnCarBrand.VW_NFZ));

	/**
	 * Validates access to the given car brand dependent entity for the user
	 *
	 * @param aSessionUser Session user
	 * @param aCarBrandDependentEO Tested car brand dependent data
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateCarBrandDependentDataAccess(
			BCiSessionUser aSessionUser,
			BCiCarBrandDependentEO aCarBrandDependentEO) {
		BCnSecurityAccessType securityAccessType = validateCarBrandDependentDataAccess(aSessionUser, aCarBrandDependentEO, false);
		checkSecurityAccessType(securityAccessType);
		return securityAccessType;
	}

	/**
	 * Validates access to the given car brand dependent entity for the user
	 *
	 * @param aSessionUser Session user
	 * @param aCarBrandDependentEO Tested car brand dependent data
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType validateCarBrandDependentDataAccess(
			BCiSessionUser aSessionUser,
			BCiCarBrandDependentEO aCarBrandDependentEO,
			boolean aIsParent) {
		BCnSecurityAccessType accessType = resolveCarBrandDependentDataAccessType(aSessionUser, aCarBrandDependentEO, aIsParent);
		return accessType;
	}

	/**
	 * Resolves whether the market dependent object is accessible
	 *
	 * @param aSessionUser Session user
	 * @param aCarBrandDependentEO Tested market dependent data
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType resolveCarBrandDependentDataAccessType(
			BCiSessionUser aSessionUser,
			BCiCarBrandDependentEO aCarBrandDependentEO,
			boolean aIsParent) {

		BCnMandant mandant = aSessionUser.getCurrentMandant();
		Set<BCnCarBrand> carBrandSet = MANDANT_CAR_BRAND_MAP.getOrDefault(mandant, Collections.emptySet());

		if (carBrandSet.contains(aCarBrandDependentEO.getCarBrand())) {
			return BCnSecurityAccessType.WRITABLE;
		}
		else {
			return BCnSecurityAccessType.NONE;
		}
	}

	/**
	 * Resolves the car brand condition
	 *
	 * @param aSessionUser session user
	 * @return the car brand condition
	 */
	public static BCiCarBrandCondition resolveCarBrandCondition(BCiSessionUser aSessionUser) {

		BCnMandant mandant = aSessionUser.getCurrentMandant();
		Set<BCnCarBrand> carBrandSet = MANDANT_CAR_BRAND_MAP.getOrDefault(mandant, Collections.emptySet());

		return new BCcCarBrandCondition(carBrandSet);
	}

	/**
	 * Resolves promote action type identifiers for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDaoManager Dao manager
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the array of promote action type identifiers
	 */
	public static BCcDataId[] resolvePromoteActionTypeIds(
			BCiSessionUser aSessionUser,
			BCiDaoManager aDaoManager,
			boolean aWriteableAccess) {

		return null;
	}

	/**
	 * Validates access to the given promote action for the user
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionEO promote action EO
	 * @return security access type
	 */
	public static BCnSecurityAccessType validatePromoteActionAccess(BCiSessionUser aSessionUser, BCcPromoteActionEO aPromoteActionEO) {
		BCnSecurityAccessType promoteActionAccessType = resolvePromoteActionAccessType(aSessionUser, aPromoteActionEO);
		checkSecurityAccessType(promoteActionAccessType);

		return promoteActionAccessType;
	}

	/**
	 * Resolves whether the promote action is accessible
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionEO Promote action EO
	 * @return security access type
	 */
	private static BCnSecurityAccessType resolvePromoteActionAccessType(
			BCiSessionUser aSessionUser,
			BCcPromoteActionEO aPromoteActionEO) {

		return BCnSecurityAccessType.WRITABLE;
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
}
