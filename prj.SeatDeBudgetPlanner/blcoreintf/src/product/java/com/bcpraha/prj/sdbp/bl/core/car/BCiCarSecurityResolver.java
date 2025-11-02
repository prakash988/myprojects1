package com.bcpraha.prj.sdbp.bl.core.car;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.common.BCiGeneralCarBrandSecurityCondition;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiCarSecurityResolver}
 * </p>
 * <p>
 * Description: Car Security Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 07.06.2021 10:26
 */
public interface BCiCarSecurityResolver extends BCiCommonSecurityResolver<BCnCarSecurityAction> {

	/**
	 * Resolves permission level for the car list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the car list viewing
	 */
	BCnPermissionLevel resolveCarListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the car list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the car list export
	 */
	BCnPermissionLevel resolveCarListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for car data bulk modification
	 *
	 * @param aSessionUser Session user
	 * @return permission level for car data bulk modification
	 */
	BCnPermissionLevel resolveCarDataBulkModificationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the car viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCarId Identifier of the car
	 * @return permission level for the car viewing
	 */
	BCnPermissionLevel resolveCarViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarId);

	/**
	 * Resolves permission level for the car basic data viewing
	 *
	 * @param aSessionUser the session user
	 * @param aCarId Identifier of the car
	 * @return permission level for the car basic data viewing
	 */
	BCnPermissionLevel resolveCarBasicDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarId);

	/**
	 * Resolves permission level for the car order data viewing
	 *
	 * @param aSessionUser the session user
	 * @param aCarId Identifier of the car
	 * @return permission level for the car order data viewing
	 */
	BCnPermissionLevel resolveCarOrderDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarId);

	/**
	 * Resolves permission level for the car planning data viewing
	 *
	 * @param aSessionUser the session user
	 * @param aCarId Identifier of the car
	 * @return permission level for the car planning data viewing
	 */
	BCnPermissionLevel resolveCarPlanningDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarId);

	/**
	 * Resolves permission level for the planned transship point arrival date modification
	 *
	 * @param aSessionUser the session user
	 * @param aCarId Identifier of the car
	 * @return permission level for the planned transship point arrival date modification
	 */
	BCnPermissionLevel resolvePlannedTransshipPointArrivalDateModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarId);

	/**
	 * Resolves permission level for the corrected actual transship point arrival date modification
	 *
	 * @param aSessionUser the session user
	 * @param aCarId Identifier of the car
	 * @return permission level for the corrected actual transship point arrival date modification
	 */
	BCnPermissionLevel resolveCorrectedActualTransshipPointArrivalDateModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarId);

	/**
	 * Resolves permission level for the planned transship point departure date modification
	 *
	 * @param aSessionUser the session user
	 * @param aCarId Identifier of the car
	 * @return permission level for the car planned transship point departure date modification
	 */
	BCnPermissionLevel resolvePlannedTransshipPointDepartureDateModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarId);

	/**
	 * Resolves permission level for the corrected actual transship point departure date modification
	 *
	 * @param aSessionUser the session user
	 * @param aCarId Identifier of the car
	 * @return permission level for the corrected actual transship point departure date modification
	 */
	BCnPermissionLevel resolveCorrectedActualTransshipPointDepartureDateModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarId);

	/**
	 * Resolves permission level for the planned stock arrival date modification
	 *
	 * @param aSessionUser the session user
	 * @param aCarId Identifier of the car
	 * @return permission level for the car planned stock arrival date modification
	 */
	BCnPermissionLevel resolvePlannedStockArrivalDateModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarId);

	/**
	 * Resolves permission level for the corrected actual stock arrival date modification
	 *
	 * @param aSessionUser the session user
	 * @param aCarId Identifier of the car
	 * @return permission level for the corrected actual stock arrival date modification
	 */
	BCnPermissionLevel resolveCorrectedActualStockArrivalDateModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarId);

	/**
	 * Resolves permission level for the planned customer delivery date modification
	 *
	 * @param aSessionUser the session user
	 * @param aCarId Identifier of the car
	 * @return permission level for the planned customer delivery date modification
	 */
	BCnPermissionLevel resolvePlannedCustomerDeliveryDateModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarId);

	/**
	 * Resolves permission level for the car planning data modification
	 *
	 * @param aSessionUser the session user
	 * @param aCarId Identifier of the car
	 * @return permission level for the car planning data modification
	 */
	BCnPermissionLevel resolveCarPlanningDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarId);

	/**
	 * Resolves the security condition for the car
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the car
	 */
	BCiGeneralCarBrandSecurityCondition resolveCarSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

}
