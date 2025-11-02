package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiAffectedLcdvCodesReportDataOTO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;

/**
 * <p>
 * Title: {@link BCiCarModelTOResolver}
 * </p>
 * <p>
 * Description: Car model TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/23/2019 2:49 PM
 */
public interface BCiCarModelTOResolver {

	/**
	 * Gets car model  detail
	 *
	 * @param aSessionUser session user
	 * @param aCarModelId the identifier of the car model
	 * @param aCarModelCopyingPermissionLevel car model copying permission level
	 * @param aCarModelModificationPermissionLevel car model modification permission level
	 * @param aCarModelDeletionPermissionLevel car model deletion permission level
	 * @param aAffectedLcdvCodesReportGenerationPermissionLevel affected lcdv codes report generation permission level
	 * @param aCarModelAttributeModificationPermissionLevel car model attribute modification permission level
	 * @return car model  detail
	 */
	BCiCarModelDetailOTO getCarModelDetail(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelId,
			BCnPermissionLevel aCarModelCopyingPermissionLevel,
			BCnPermissionLevel aCarModelModificationPermissionLevel,
			BCnPermissionLevel aCarModelDeletionPermissionLevel,
			BCnPermissionLevel aAffectedLcdvCodesReportGenerationPermissionLevel,
			BCnPermissionLevel aCarModelAttributeModificationPermissionLevel);

	/**
	 * Gets car model  detail
	 *
	 * @param aSessionUser session user
	 * @param aCarModelType car model type
	 * @param aCarModelId the identifier of the car model (source for copying)
	 * @return car model  detail
	 */
	BCiCarModelDetailOTO getCarModelDetailForNew(BCiSessionUser aSessionUser, BCnCarModelType aCarModelType, BCcDataId aCarModelId);

	/**
	 * Creates new car model
	 *
	 * @param aSessionUser session user
	 * @param aCarModelITO car model ITO
	 * @param aCarModelType car model type
	 * @return identifier of the new car model
	 */
	BCcDataId createCarModel(BCiSessionUser aSessionUser, BCiCarModelITO aCarModelITO, BCnCarModelType aCarModelType);

	/**
	 * Modifies car model
	 *
	 * @param aSessionUser session user
	 * @param aCarModelId car model id
	 * @param aCarModelITO car model ITO
	 * @param aChangeTimestamp change timestamp
	 * @param aCarModelType car model type
	 * @param aUpdateUsedCarModel update ued car model
	 * @param aCarModelAttributeModificationPermissionLevel car model attribute modification permission level
	 * @return operation result
	 */
	BCiCarModelModificationResultOTO modifyCarModel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelId,
			BCiCarModelITO aCarModelITO,
			Long aChangeTimestamp,
			BCnCarModelType aCarModelType,
			boolean aUpdateUsedCarModel,
			BCnPermissionLevel aCarModelAttributeModificationPermissionLevel);

	/**
	 * @param aCarModelEO car model EO
	 * @return external car model version list
	 */
	List<BCcExternalCarModelVersionEO> resolveExternalCarModelVersionList(BCcCarModelEO aCarModelEO);

	/**
	 * Resolves the report data for the "affected LCDV codes" report
	 *
	 * @param aCarModelId the identifier of the car model
	 * @return the report data
	 */
	BCiAffectedLcdvCodesReportDataOTO resolveAffectedLcdvCodesReportData(BCcDataId aCarModelId);

}
