package com.bcpraha.prj.psafs.bl.facade.admin.carsegment;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCiCarSegmentConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCiCarSegmentConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCigdCarSegmentConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCigdCarSegmentConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCigdCarSegmentDetailOTO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentDescriptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcCarSegmentTOHelper}
 * </p>
 * <p>
 * Description: Car Segment TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 03/02/2021 09:38
 */
@Service
public class BCcCarSegmentTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiCarSegmentConfigurationBrowseViewOTO}
	 *
	 * @param aCarSegmentConfigurationBrowseViewOTO Car segment browse view OTO
	 * @param aCarSegmentConfigurationItemList Car segment browse data
	 * @param aTotalCount total count
	 * @param aYear year
	 * @param aCarSegmentConfigurationModificationPermissionLevel permission level
	 * @param aCarSegmentConfigurationCopyingPermissionLevel permission level
	 * @param aCarSegmentConfigurationCreationPermissionLevel permission level
	 * @param aCarSegmentCreationPermissionLevel permission level
	 * @return filled Car segment OTO
	 */
	public BCigdCarSegmentConfigurationBrowseViewOTO fillCarSegmentConfigurationBrowseViewOTO(
			BCigdCarSegmentConfigurationBrowseViewOTO aCarSegmentConfigurationBrowseViewOTO,
			List<BCiCarSegmentConfigurationItemOTO> aCarSegmentConfigurationItemList,
			Long aTotalCount,
			Integer aYear,
			BCnPermissionLevel aCarSegmentConfigurationModificationPermissionLevel,
			BCnPermissionLevel aCarSegmentConfigurationCopyingPermissionLevel,
			BCnPermissionLevel aCarSegmentConfigurationCreationPermissionLevel,
			BCnPermissionLevel aCarSegmentCreationPermissionLevel) {

		fillBaseDataList(aCarSegmentConfigurationBrowseViewOTO, aCarSegmentConfigurationItemList, aTotalCount);
		aCarSegmentConfigurationBrowseViewOTO.setYear(aYear);

		aCarSegmentConfigurationBrowseViewOTO.setCarSegmentConfigurationModificationPermissionLevel(
				aCarSegmentConfigurationModificationPermissionLevel);
		aCarSegmentConfigurationBrowseViewOTO.setCarSegmentConfigurationCopyingPermissionLevel(aCarSegmentConfigurationCopyingPermissionLevel);
		aCarSegmentConfigurationBrowseViewOTO.setCarSegmentConfigurationCreationPermissionLevel(
				aCarSegmentConfigurationCreationPermissionLevel);
		aCarSegmentConfigurationBrowseViewOTO.setCarSegmentCreationPermissionLevel(aCarSegmentCreationPermissionLevel);

		return aCarSegmentConfigurationBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCarSegmentConfigurationItemOTO}
	 *
	 * @param aCarSegmentConfigurationItemOTO TO to fill
	 * @param aCarSegmentConfigurationEO Car segment configuration EO
	 * @param aCarSegmentDescriptionEO car segment description
	 * @param aDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCarSegmentConfigurationItemOTO fillCarSegmentConfigurationItemOTO(
			BCigdCarSegmentConfigurationItemOTO aCarSegmentConfigurationItemOTO,
			BCcCarSegmentConfigurationEO aCarSegmentConfigurationEO,
			BCcCarSegmentDescriptionEO aCarSegmentDescriptionEO,
			BCnPermissionLevel aDeletionPermissionLevel) {
		BCcCarSegmentEO carSegmentEO = aCarSegmentConfigurationEO.getCarSegment();

		aCarSegmentConfigurationItemOTO.setCarSegmentConfigurationId(aCarSegmentConfigurationEO.getCarSegmentConfigurationId());
		aCarSegmentConfigurationItemOTO.setChangeTimestamp(aCarSegmentConfigurationEO.getChangeTimestamp());
		aCarSegmentConfigurationItemOTO.setYear(aCarSegmentConfigurationEO.getYear());
		aCarSegmentConfigurationItemOTO.setSortOrder(aCarSegmentConfigurationEO.getSortOrder());

		aCarSegmentConfigurationItemOTO.setMarketCarSegmentDescription(
				aCarSegmentDescriptionEO == null ? null : aCarSegmentDescriptionEO.getCarSegmentDescription());
		aCarSegmentConfigurationItemOTO.setMarketCarModels(aCarSegmentDescriptionEO == null ? null : aCarSegmentDescriptionEO.getCarModels());
		aCarSegmentConfigurationItemOTO.setCarSegmentCode(carSegmentEO.getCarSegmentCode());
		aCarSegmentConfigurationItemOTO.setCarSegmentName(carSegmentEO.getCarSegmentName());
		aCarSegmentConfigurationItemOTO.setCarUtilizationType(carSegmentEO.getCarUtilizationType());
		aCarSegmentConfigurationItemOTO.setCarSegmentId(carSegmentEO.getCarSegmentId());

		aCarSegmentConfigurationItemOTO.setCarSegmentConfigurationDeletionPermissionLevel(aDeletionPermissionLevel);

		return aCarSegmentConfigurationItemOTO;
	}

	/**
	 * Fills {@link BCigdCarSegmentDetailOTO}
	 *
	 * @param aCarSegmentDetailOTO TO to fill
	 * @param aCarSegmentEO Car Segment EO
	 * @param aMarketEO market id
	 * @param aCarSegmentDescriptionEO car segment description
	 * @param aCarSegmentModificationPermissionLevel Permission level
	 * @param aCarSegmentDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCarSegmentDetailOTO fillCarSegmentDetailOTO(
			BCigdCarSegmentDetailOTO aCarSegmentDetailOTO,
			BCcCarSegmentEO aCarSegmentEO,
			BCcMarketEO aMarketEO, BCcCarSegmentDescriptionEO aCarSegmentDescriptionEO,
			BCnPermissionLevel aCarSegmentModificationPermissionLevel,
			BCnPermissionLevel aCarSegmentDeletionPermissionLevel) {

		aCarSegmentDetailOTO.setCarSegmentId(aCarSegmentEO.getCarSegmentId());
		aCarSegmentDetailOTO.setMarketId(aMarketEO.getMarketId());
		aCarSegmentDetailOTO.setCarSegmentCode(aCarSegmentEO.getCarSegmentCode());
		aCarSegmentDetailOTO.setCarSegmentName(aCarSegmentEO.getCarSegmentName());
		aCarSegmentDetailOTO.setCarUtilizationType(aCarSegmentEO.getCarUtilizationType());
		aCarSegmentDetailOTO.setMarketCarSegmentDescription(
				aCarSegmentDescriptionEO == null ? null : aCarSegmentDescriptionEO.getCarSegmentDescription());
		aCarSegmentDetailOTO.setMarketCarModels(aCarSegmentDescriptionEO == null ? null : aCarSegmentDescriptionEO.getCarModels());
		aCarSegmentDetailOTO.setChangeTimestamp(aCarSegmentEO.getChangeTimestamp());

		aCarSegmentDetailOTO.setCarSegmentModificationPermissionLevel(aCarSegmentModificationPermissionLevel);
		aCarSegmentDetailOTO.setCarSegmentDeletionPermissionLevel(aCarSegmentDeletionPermissionLevel);

		return aCarSegmentDetailOTO;
	}

	/**
	 * Fills {@link BCigdCarSegmentDetailOTO}
	 *
	 * @param aCarSegmentDetailOTO TO to fill
	 * @param aMarketEO market EO
	 * @param aCarSegmentModificationPermissionLevel Permission level
	 * @param aCarSegmentDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCarSegmentDetailOTO fillCarSegmentDetailOTOForNew(
			BCigdCarSegmentDetailOTO aCarSegmentDetailOTO,
			BCcMarketEO aMarketEO,
			BCnPermissionLevel aCarSegmentModificationPermissionLevel,
			BCnPermissionLevel aCarSegmentDeletionPermissionLevel) {

		aCarSegmentDetailOTO.setCarSegmentId(null);
		aCarSegmentDetailOTO.setMarketId(aMarketEO.getMarketId());
		aCarSegmentDetailOTO.setCarSegmentCode(null);
		aCarSegmentDetailOTO.setCarSegmentName(null);
		aCarSegmentDetailOTO.setCarUtilizationType(null);
		aCarSegmentDetailOTO.setMarketCarSegmentDescription(null);
		aCarSegmentDetailOTO.setMarketCarModels(null);
		aCarSegmentDetailOTO.setChangeTimestamp(null);

		aCarSegmentDetailOTO.setCarSegmentModificationPermissionLevel(aCarSegmentModificationPermissionLevel);
		aCarSegmentDetailOTO.setCarSegmentDeletionPermissionLevel(aCarSegmentDeletionPermissionLevel);

		return aCarSegmentDetailOTO;
	}
}
