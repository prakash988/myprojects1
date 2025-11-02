package com.bcpraha.prj.sdbp.bl.core.planning.volume;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiVolumeForecastPlanningSecurityResolver}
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
 * @date 25.05.2022 10:00
 */
public interface BCiVolumeForecastPlanningSecurityResolver extends BCiCommonSecurityResolver<BCnVolumeForecastPlanningSecurityAction> {

	/**
	 * Resolves permission level for  volume forecast plan creation
	 *
	 * @param aSessionUser Session user
	 * @param aPlanningInstrumentInputId Identifier of the instrument input type
	 * @return permission level for  volume forecast plan creation
	 */
	BCnPermissionLevel resolveVolumeForecastPlanCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPlanningInstrumentInputId);

	/**
	 * Resolves permission level for  volumeForecast plan creation
	 *
	 * @param aSessionUser Session user
	 * @param aVolumeForecastPlanningSheetId Identifier of the plan (planning sheet)
	 * @return permission level for  volume forecast plan creation
	 */
	BCnPermissionLevel resolveVolumeForecastPlanViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aVolumeForecastPlanningSheetId);

	/**
	 * Resolves permission level for the volume forecast plan data exporting
	 *
	 * @param aSessionUser Session user
	 * @param aVolumeForecastPlanningSheetId Identifier of the  volume forecast planning sheet
	 * @return permission level for the volume forecast plan  data export
	 */
	BCnPermissionLevel resolveVolumeForecastPlanDataExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aVolumeForecastPlanningSheetId);

	/**
	 * Resolves permission level for  volume forecast plan publishing
	 *
	 * @param aSessionUser Session user
	 * @param aVolumeForecastPlanningSheetId Identifier of the  volume forecast planning sheet
	 * @return permission level for volume forecast plan publishing
	 */
	BCnPermissionLevel resolveVolumeForecastPlanPublishingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aVolumeForecastPlanningSheetId);

}
