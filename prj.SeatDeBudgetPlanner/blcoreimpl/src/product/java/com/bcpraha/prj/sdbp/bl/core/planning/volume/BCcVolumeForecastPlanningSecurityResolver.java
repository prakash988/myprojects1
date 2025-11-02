package com.bcpraha.prj.sdbp.bl.core.planning.volume;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetState;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetType;
import com.bcpraha.prj.sdbp.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;

/**
 * <p>
 * Title: {@link BCcVolumeForecastPlanningSecurityResolver}
 * </p>
 * <p>
 * Description: Volume forecast planning security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.05.2022 10:04
 */
@Service
public class BCcVolumeForecastPlanningSecurityResolver extends BCcCommonSecurityResolver<BCnVolumeForecastPlanningSecurityAction>
		implements BCiVolumeForecastPlanningSecurityResolver {

	@Override
	public Class<BCnVolumeForecastPlanningSecurityAction> getSecurityActionClass() {
		return BCnVolumeForecastPlanningSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDataId,
			BCnVolumeForecastPlanningSecurityAction aSecurityAction) {

		if (BCnVolumeForecastPlanningSecurityAction.CREATE_VOLUME_FORECAST_PLAN.equals(aSecurityAction)) {
			return resolveVolumeForecastPlanCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnVolumeForecastPlanningSecurityAction.VIEW_VOLUME_FORECAST_PLAN.equals(aSecurityAction)) {
			return resolveVolumeForecastPlanViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnVolumeForecastPlanningSecurityAction.EXPORT_VOLUME_FORECAST_PLAN_DATA.equals(aSecurityAction)) {
			return resolveVolumeForecastPlanDataExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnVolumeForecastPlanningSecurityAction.PUBLISH_VOLUME_FORECAST_PLAN.equals(aSecurityAction)) {
			return resolveVolumeForecastPlanPublishingPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}

	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnVolumeForecastPlanningSecurityAction aSecurityAction) {
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolveVolumeForecastPlanCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPlanningInstrumentInputId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnVolumeForecastPlanningSecurityAction.CREATE_VOLUME_FORECAST_PLAN);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		List<BCcPlanningSheetEO> planningSheetList = planningDAO.getPlanningSheetList(aPlanningInstrumentInputId);

		List<BCnDataSourceType> dataSourceTypeList = new ArrayList<>(BCsCommonConsts.SUPPORTED_VOLUME_FORECAST_PLANNING__DATA_SOURCE_TYPES);
		planningSheetList.stream().filter(e -> BCnPlanningSheetType.VOLUME.equals(e.getPlanningSheetType()))
				.map(BCcPlanningSheetEO::getDataSourceType)
				.forEach(dataSourceTypeList::remove);

		if (dataSourceTypeList.isEmpty()) {
			return BCnPermissionLevel.DISABLED;
		}
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveVolumeForecastPlanViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aVolumeForecastPlanningSheetId) {
		return resolveBasicPermissionLevel(aSessionUser, BCnVolumeForecastPlanningSecurityAction.VIEW_VOLUME_FORECAST_PLAN);
	}

	@Override
	public BCnPermissionLevel resolveVolumeForecastPlanDataExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aVolumeForecastPlanningSheetId) {
		return resolveBasicPermissionLevel(aSessionUser, BCnVolumeForecastPlanningSecurityAction.EXPORT_VOLUME_FORECAST_PLAN_DATA);
	}

	@Override
	public BCnPermissionLevel resolveVolumeForecastPlanPublishingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aVolumeForecastPlanningSheetId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnVolumeForecastPlanningSecurityAction.PUBLISH_VOLUME_FORECAST_PLAN);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();
		BCcVolumePlanningSheetEO volumePlanningSheetEO = planningDAO.getVolumePlanningSheet(aVolumeForecastPlanningSheetId, LockMode.NONE);

		if (volumePlanningSheetEO.getLastVolumePlanningSheetDwhTransmission() != null
				|| BCnPlanningSheetState.PUBLISHED.equals(volumePlanningSheetEO.getState())) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

}
