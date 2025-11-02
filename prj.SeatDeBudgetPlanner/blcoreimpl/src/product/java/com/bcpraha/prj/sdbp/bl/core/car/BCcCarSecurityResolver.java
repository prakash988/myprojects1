package com.bcpraha.prj.sdbp.bl.core.car;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.common.BCiGeneralCarBrandSecurityCondition;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarEO;

/**
 * <p>
 * Title: {@link BCcCarSecurityResolver}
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
 * @date 07.06.2021 10:30
 */
@Service
public class BCcCarSecurityResolver extends BCcCommonSecurityResolver<BCnCarSecurityAction> implements BCiCarSecurityResolver {

	@Override
	public Class<BCnCarSecurityAction> getSecurityActionClass() {
		return BCnCarSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDataId,
			BCnCarSecurityAction aSecurityAction) {

		if (aDataId == null) {
			return resolvePermissionLevel(aSessionUser, aSecurityAction);
		}

		if (BCnCarSecurityAction.VIEW_CAR.equals(aSecurityAction)) {
			return resolveCarViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCarSecurityAction.VIEW_CAR_BASIC_DATA.equals(aSecurityAction)) {
			return resolveCarBasicDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCarSecurityAction.VIEW_CAR_ORDER_DATA.equals(aSecurityAction)) {
			return resolveCarOrderDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCarSecurityAction.VIEW_CAR_PLANNING_DATA.equals(aSecurityAction)) {
			return resolveCarPlanningDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCarSecurityAction.MODIFY_CAR_PLANNING_DATA.equals(aSecurityAction)) {
			return resolveCarPlanningDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCnCarSecurityAction aSecurityAction) {

		if (BCnCarSecurityAction.VIEW_CAR_LIST.equals(aSecurityAction)) {
			return resolveCarListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnCarSecurityAction.EXPORT_CAR_LIST.equals(aSecurityAction)) {
			return resolveCarListExportPermissionLevel(aSessionUser);
		}
		else if (BCnCarSecurityAction.BULK_MODIFY_CAR_DATA.equals(aSecurityAction)) {
			return resolveCarDataBulkModificationPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveCarListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCarSecurityAction.VIEW_CAR_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCarSecurityAction.EXPORT_CAR_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarDataBulkModificationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCarSecurityAction.BULK_MODIFY_CAR_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCarSecurityAction.VIEW_CAR);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		resolveCar(aCarId);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarBasicDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCarSecurityAction.VIEW_CAR_BASIC_DATA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		resolveCar(aCarId);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarOrderDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCarSecurityAction.VIEW_CAR_ORDER_DATA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		resolveCar(aCarId);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarPlanningDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCarSecurityAction.VIEW_CAR_PLANNING_DATA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		resolveCar(aCarId);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePlannedTransshipPointArrivalDateModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCarId) {
		return resolveCarPlanningDataFieldModificationPermissionLevel(aSessionUser, aCarId);
	}

	@Override
	public BCnPermissionLevel resolveCorrectedActualTransshipPointArrivalDateModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCarId) {
		return resolveCarPlanningDataFieldModificationPermissionLevel(aSessionUser, aCarId);
	}

	@Override
	public BCnPermissionLevel resolvePlannedTransshipPointDepartureDateModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCarId) {
		return resolveCarPlanningDataFieldModificationPermissionLevel(aSessionUser, aCarId);
	}

	@Override
	public BCnPermissionLevel resolveCorrectedActualTransshipPointDepartureDateModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCarId) {
		return resolveCarPlanningDataFieldModificationPermissionLevel(aSessionUser, aCarId);
	}

	@Override
	public BCnPermissionLevel resolvePlannedStockArrivalDateModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCarId) {
		return resolveCarPlanningDataFieldModificationPermissionLevel(aSessionUser, aCarId);
	}

	@Override
	public BCnPermissionLevel resolveCorrectedActualStockArrivalDateModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCarId) {
		return resolveCarPlanningDataFieldModificationPermissionLevel(aSessionUser, aCarId);
	}

	@Override
	public BCnPermissionLevel resolvePlannedCustomerDeliveryDateModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCarId) {
		return resolveCarPlanningDataFieldModificationPermissionLevel(aSessionUser, aCarId);
	}

	@Override
	public BCnPermissionLevel resolveCarPlanningDataModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCarId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCarSecurityAction.MODIFY_CAR_PLANNING_DATA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCarId != null) {
			resolveCar(aCarId);
		}

		return permissionLevel;
	}

	/**
	 * Resolves general permission level for modification of any car planning data field
	 *
	 * @param aSessionUser Session user
	 * @param aCarId The identifier of the car
	 * @return the general permission level for modification of any car planning data field
	 */
	private BCnPermissionLevel resolveCarPlanningDataFieldModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarId) {

		BCnPermissionLevel carPlanningDataFieldModificationPermissionLevel = resolveCarPlanningDataModificationPermissionLevel(
				aSessionUser,
				aCarId);

		if (!BCnPermissionLevel.ENABLED.equals(carPlanningDataFieldModificationPermissionLevel)) {
			return carPlanningDataFieldModificationPermissionLevel;
		}

		return BCnPermissionLevel.ENABLED;

	}

	@Override
	public BCiGeneralCarBrandSecurityCondition resolveCarSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {
		return resolveGeneralCarBrandSecurityCondition(aSessionUser, aWriteableAccess);
	}

	/**
	 * Resolves car according to the identifier
	 *
	 * @param aCarId The car identifier
	 * @return the car
	 */
	private BCcCarEO resolveCar(BCcDataId aCarId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcCarEO carEO = carDAO.getCar(aCarId, LockMode.NONE);

		return carEO;
	}
}
