package com.bcpraha.prj.sdbp.bl.facade.carmodel;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.to.admin.car.BCiCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.car.BCiCarModelSetItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiAvailableCarModelSetMemberItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiCarModelSetMemberItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCigdAvailableCarModelSetMemberItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCigdCarModelBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCigdCarModelDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCigdCarModelSetBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCigdCarModelSetDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCigdCarModelSetMemberItemOTO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelSetEO;

/**
 * <p>
 * Title: {@link BCcCarModelTOHelper}
 * </p>
 * <p>
 * Description: Car model TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/12/2023 2:43 PM
 */
@Service
public class BCcCarModelTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills car model detail OTO
	 *
	 * @param aCarModelDetailOTO car model detail OTO
	 * @param aCarModelEO car model EO
	 * @param aCarModelCodeFieldPermissionLevel carModelCode field permission level
	 * @param aCarBrandFieldPermissionLevel carBrand field permission level
	 * @param aActiveFieldPermissionLevel active field permission level
	 * @param aCarModelModificationPermissionLevel car model modification permission level
	 * @param aCarModelDeletionPermissionLevel car model deletion permission level
	 * @return filled car model detail OTO
	 */
	public BCigdCarModelDetailOTO fillCarModelDetailOTO(
			BCigdCarModelDetailOTO aCarModelDetailOTO,
			BCcCarModelEO aCarModelEO,
			BCnPermissionLevel aCarModelCodeFieldPermissionLevel,
			BCnPermissionLevel aCarBrandFieldPermissionLevel,
			BCnPermissionLevel aActiveFieldPermissionLevel,
			BCnPermissionLevel aCarModelModificationPermissionLevel,
			BCnPermissionLevel aCarModelDeletionPermissionLevel) {

		aCarModelDetailOTO.setActive(aCarModelEO.isActive());
		aCarModelDetailOTO.setCarModelId(aCarModelEO.getCarModelId());
		aCarModelDetailOTO.setCarModelCode(aCarModelEO.getCarModelCode());
		aCarModelDetailOTO.setCarModelName(aCarModelEO.getCarModelName());
		aCarModelDetailOTO.setCarBrand(aCarModelEO.getCarBrand());

		aCarModelDetailOTO.setCreatedAt(aCarModelEO.getCreatedAt());
		aCarModelDetailOTO.setCreatedByUserName(resolveDisplayName(aCarModelEO.getCreatedBy()));
		aCarModelDetailOTO.setChangedAt(aCarModelEO.getChangedAt());
		aCarModelDetailOTO.setChangedByUserName(resolveDisplayName(aCarModelEO.getChangedBy()));
		aCarModelDetailOTO.setChangeTimestamp(aCarModelEO.getChangeTimestamp());

		aCarModelDetailOTO.setCarModelCodeFieldPermissionLevel(aCarModelCodeFieldPermissionLevel);
		aCarModelDetailOTO.setActiveFieldPermissionLevel(aActiveFieldPermissionLevel);
		aCarModelDetailOTO.setCarBrandFieldPermissionLevel(aCarBrandFieldPermissionLevel);

		aCarModelDetailOTO.setCarModelModificationPermissionLevel(aCarModelModificationPermissionLevel);
		aCarModelDetailOTO.setCarModelDeletionPermissionLevel(aCarModelDeletionPermissionLevel);

		return aCarModelDetailOTO;
	}

	/**
	 * Fills car model detail OTO for new
	 *
	 * @param aCarModelDetailOTO car model detail OTO
	 * @param aCarModelCodeFieldPermissionLevel carModelCode field permission level
	 * @param aCarBrandFieldPermissionLevel carBrand field permission level
	 * @param aActiveFieldPermissionLevel active field permission level
	 * @param aCarModelModificationPermissionLevel car model modification permission level
	 * @param aCarModelDeletionPermissionLevel car model deletion permission level
	 * @return filled car model detail OTO fr new
	 */
	public BCigdCarModelDetailOTO fillCarModelDetailOTOForNew(
			BCigdCarModelDetailOTO aCarModelDetailOTO,
			BCnPermissionLevel aCarModelCodeFieldPermissionLevel,
			BCnPermissionLevel aCarBrandFieldPermissionLevel,
			BCnPermissionLevel aActiveFieldPermissionLevel,
			BCnPermissionLevel aCarModelModificationPermissionLevel,
			BCnPermissionLevel aCarModelDeletionPermissionLevel) {

		aCarModelDetailOTO.setActive(true);
		aCarModelDetailOTO.setCarModelId(null);
		aCarModelDetailOTO.setCarModelCode(null);
		aCarModelDetailOTO.setCreatedAt(null);
		aCarModelDetailOTO.setCarModelName(null);
		aCarModelDetailOTO.setChangedAt(null);
		aCarModelDetailOTO.setCarBrand(null);
		aCarModelDetailOTO.setCreatedByUserName(null);
		aCarModelDetailOTO.setChangedByUserName(null);
		aCarModelDetailOTO.setChangeTimestamp(null);

		aCarModelDetailOTO.setCarModelCodeFieldPermissionLevel(aCarModelCodeFieldPermissionLevel);
		aCarModelDetailOTO.setActiveFieldPermissionLevel(aActiveFieldPermissionLevel);
		aCarModelDetailOTO.setCarBrandFieldPermissionLevel(aCarBrandFieldPermissionLevel);

		aCarModelDetailOTO.setCarModelModificationPermissionLevel(aCarModelModificationPermissionLevel);
		aCarModelDetailOTO.setCarModelDeletionPermissionLevel(aCarModelDeletionPermissionLevel);

		return aCarModelDetailOTO;
	}

	/**
	 * Fills car model browse view OTO
	 *
	 * @param aCarModelBrowseViewOTO car model browse view OTO
	 * @param aCarModelItemList car model item list
	 * @param aCarModelItemCount car model item count
	 * @param aCarModelCreationPermissionLevel car model creation permission level
	 * @param aCarModelListExportPermissionLevel car model list export permission level
	 * @return filled car model browse view OTO
	 */
	public BCigdCarModelBrowseViewOTO fillCarModelBrowseViewOTO(
			BCigdCarModelBrowseViewOTO aCarModelBrowseViewOTO,
			List<BCiCarModelItemOTO> aCarModelItemList,
			Long aCarModelItemCount,
			BCnPermissionLevel aCarModelCreationPermissionLevel,
			BCnPermissionLevel aCarModelListExportPermissionLevel) {

		fillBaseDataList(aCarModelBrowseViewOTO, aCarModelItemList, aCarModelItemCount);

		aCarModelBrowseViewOTO.setCarModelCreationPermissionLevel(aCarModelCreationPermissionLevel);
		aCarModelBrowseViewOTO.setCarModelListExportPermissionLevel(aCarModelListExportPermissionLevel);

		return aCarModelBrowseViewOTO;
	}

	// Car Model Set

	/**
	 * Fills car model detail OTO
	 *
	 * @param aCarModelSetDetailOTO car model detail OTO
	 * @param aCarModelSetEO car model EO
	 * @param aCarModelList car model list
	 * @param aPlanningInstrumentTypeFieldPermissionLevel planning instrument type field permission level
	 * @param aActiveFieldPermissionLevel active field permission level
	 * @param aYearFieldPermissionLevel year field permission level
	 * @param aCarModelSetModificationPermissionLevel car model modification permission level
	 * @param aCarModelSetDeletionPermissionLevel car model deletion permission level
	 * @return filled car model detail OTO
	 */
	public BCigdCarModelSetDetailOTO fillCarModelSetDetailOTO(
			BCigdCarModelSetDetailOTO aCarModelSetDetailOTO,
			BCcCarModelSetEO aCarModelSetEO,
			List<BCiCarModelSetMemberItemOTO> aCarModelList,
			BCnPermissionLevel aPlanningInstrumentTypeFieldPermissionLevel,
			BCnPermissionLevel aActiveFieldPermissionLevel,
			BCnPermissionLevel aYearFieldPermissionLevel, BCnPermissionLevel aCarModelSetModificationPermissionLevel,
			BCnPermissionLevel aCarModelSetDeletionPermissionLevel) {

		aCarModelSetDetailOTO.setActive(aCarModelSetEO.getActive());
		aCarModelSetDetailOTO.setYear(aCarModelSetEO.getYear());
		aCarModelSetDetailOTO.setCarModelSetId(aCarModelSetEO.getCarModelSetId());
		aCarModelSetDetailOTO.setCarModelList(aCarModelList);
		aCarModelSetDetailOTO.setPlanningInstrumentType(aCarModelSetEO.getPlanningInstrumentType());

		aCarModelSetDetailOTO.setCreatedAt(aCarModelSetEO.getCreatedAt());
		aCarModelSetDetailOTO.setChangedAt(aCarModelSetEO.getChangedAt());
		aCarModelSetDetailOTO.setChangedByUserName(resolveDisplayName(aCarModelSetEO.getChangedBy()));
		aCarModelSetDetailOTO.setCreatedByUserName(resolveDisplayName(aCarModelSetEO.getCreatedBy()));
		aCarModelSetDetailOTO.setChangeTimestamp(aCarModelSetEO.getChangeTimestamp());

		aCarModelSetDetailOTO.setPlanningInstrumentTypeFieldPermissionLevel(aPlanningInstrumentTypeFieldPermissionLevel);
		aCarModelSetDetailOTO.setActiveFieldPermissionLevel(aActiveFieldPermissionLevel);
		aCarModelSetDetailOTO.setYearFieldPermissionLevel(aYearFieldPermissionLevel);

		aCarModelSetDetailOTO.setCarModelSetModificationPermissionLevel(aCarModelSetModificationPermissionLevel);
		aCarModelSetDetailOTO.setCarModelSetDeletionPermissionLevel(aCarModelSetDeletionPermissionLevel);

		return aCarModelSetDetailOTO;
	}

	/**
	 * Fills car model detail OTO for new
	 *
	 * @param aCarModelSetDetailOTO car model detail OTO
	 * @param aYear default year value
	 * @param aPlanningInstrumentTypeFieldPermissionLevel planning instrument type field permission level
	 * @param aActiveFieldPermissionLevel active field permission level
	 * @param aYearFieldPermissionLevel year field permission level
	 * @param aCarModelSetModificationPermissionLevel car model modification permission level
	 * @param aCarModelSetDeletionPermissionLevel car model deletion permission level
	 * @return filled car model detail OTO for new
	 */
	public BCigdCarModelSetDetailOTO fillCarModelSetDetailOTOForNew(
			BCigdCarModelSetDetailOTO aCarModelSetDetailOTO,
			Integer aYear,
			BCnPermissionLevel aPlanningInstrumentTypeFieldPermissionLevel,
			BCnPermissionLevel aActiveFieldPermissionLevel,
			BCnPermissionLevel aYearFieldPermissionLevel, BCnPermissionLevel aCarModelSetModificationPermissionLevel,
			BCnPermissionLevel aCarModelSetDeletionPermissionLevel) {

		aCarModelSetDetailOTO.setActive(false);
		aCarModelSetDetailOTO.setYear(aYear);
		aCarModelSetDetailOTO.setCarModelSetId(null);
		aCarModelSetDetailOTO.setCarModelList(null);
		aCarModelSetDetailOTO.setCreatedAt(null);
		aCarModelSetDetailOTO.setChangedAt(null);
		aCarModelSetDetailOTO.setChangedByUserName(null);
		aCarModelSetDetailOTO.setCreatedByUserName(null);
		aCarModelSetDetailOTO.setPlanningInstrumentType(null);
		aCarModelSetDetailOTO.setChangeTimestamp(null);

		aCarModelSetDetailOTO.setPlanningInstrumentTypeFieldPermissionLevel(aPlanningInstrumentTypeFieldPermissionLevel);
		aCarModelSetDetailOTO.setActiveFieldPermissionLevel(aActiveFieldPermissionLevel);
		aCarModelSetDetailOTO.setYearFieldPermissionLevel(aYearFieldPermissionLevel);

		aCarModelSetDetailOTO.setCarModelSetModificationPermissionLevel(aCarModelSetModificationPermissionLevel);
		aCarModelSetDetailOTO.setCarModelSetDeletionPermissionLevel(aCarModelSetDeletionPermissionLevel);

		return aCarModelSetDetailOTO;
	}

	/**
	 * Fills car model set browse view OTO
	 *
	 * @param aCarModelSetBrowseViewOTO car model set browse view oto
	 * @param aCarModelSetItemList car model set item list
	 * @param aCarModelSetItemCount car model set item count
	 * @param aCarModelSetCreationPermissionLevel car model set creation permission level
	 * @param aCarModelSetListExportPermissionLevel car model set list export permission level
	 * @return filled car model set browse view OTO
	 */
	public BCigdCarModelSetBrowseViewOTO fillCarModelSetBrowseViewOTO(
			BCigdCarModelSetBrowseViewOTO aCarModelSetBrowseViewOTO,
			List<BCiCarModelSetItemOTO> aCarModelSetItemList,
			Long aCarModelSetItemCount,
			BCnPermissionLevel aCarModelSetCreationPermissionLevel,
			BCnPermissionLevel aCarModelSetListExportPermissionLevel
	) {

		fillBaseDataList(aCarModelSetBrowseViewOTO, aCarModelSetItemList, aCarModelSetItemCount);

		aCarModelSetBrowseViewOTO.setCarModelSetCreationPermissionLevel(aCarModelSetCreationPermissionLevel);
		aCarModelSetBrowseViewOTO.setCarModelSetListExportPermissionLevel(aCarModelSetListExportPermissionLevel);

		return aCarModelSetBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCarModelSetMemberItemOTO}
	 *
	 * @param aAvailableCarModelSetMemberItemOTO TO to fill
	 * @param aCarModelEO car model EO
	 * @return filled TO
	 */
	public BCigdCarModelSetMemberItemOTO fillCarModelSetMemberItemOTO(
			BCigdCarModelSetMemberItemOTO aAvailableCarModelSetMemberItemOTO,
			BCcCarModelEO aCarModelEO) {

		aAvailableCarModelSetMemberItemOTO.setCarModelId(getValueOrNull(aCarModelEO, BCcCarModelEO::getCarModelId));
		aAvailableCarModelSetMemberItemOTO.setCarModelCode(getValueOrNull(
				aCarModelEO,
				aCarModelEO1 -> BCsCommonUtils.resolveCarModelCode(aCarModelEO1.getCarBrand(), aCarModelEO1.getCarModelCode())));
		aAvailableCarModelSetMemberItemOTO.setCarModelName(getValueOrNull(aCarModelEO, BCcCarModelEO::getCarModelName));
		aAvailableCarModelSetMemberItemOTO.setCarBrand(getValueOrNull(aCarModelEO, BCcCarModelEO::getCarBrand));

		return aAvailableCarModelSetMemberItemOTO;
	}

	/**
	 * Fills {@link BCiAvailableCarModelSetMemberItemOTO}
	 *
	 * @param aAvailableCarModelSetMemberItemOTO TO to fill
	 * @param aCarModelEO car model EO
	 * @param aModificationPermissionLevel modification permission level
	 * @return filled TO
	 */
	public BCigdAvailableCarModelSetMemberItemOTO fillAvailableCarModelSetMemberItemOTO(
			BCigdAvailableCarModelSetMemberItemOTO aAvailableCarModelSetMemberItemOTO,
			BCcCarModelEO aCarModelEO,
			BCnPermissionLevel aModificationPermissionLevel) {

		fillCarModelSetMemberItemOTO(aAvailableCarModelSetMemberItemOTO, aCarModelEO);

		aAvailableCarModelSetMemberItemOTO.setItemIdentifier(aCarModelEO.getCarModelId());
		aAvailableCarModelSetMemberItemOTO.setItemName(aCarModelEO.getCarModelName());
		aAvailableCarModelSetMemberItemOTO.setLeaf(true);
		aAvailableCarModelSetMemberItemOTO.setChildrenList(Collections.emptyList());
		aAvailableCarModelSetMemberItemOTO.setModificationPermissionLevel(aModificationPermissionLevel);

		return aAvailableCarModelSetMemberItemOTO;
	}

	/**
	 * Fills {@link BCiAvailableCarModelSetMemberItemOTO}
	 *
	 * @param aAvailableCarModelSetMemberItemOTO TO to fill
	 * @param aCarBrand car brand
	 * @param aModificationPermissionLevel modification permission level
	 * @param aChildrenList children list
	 * @return filled TO
	 */
	public BCigdAvailableCarModelSetMemberItemOTO fillAvailableCarModelSetMemberItemOTO(
			BCigdAvailableCarModelSetMemberItemOTO aAvailableCarModelSetMemberItemOTO,
			BCnCarBrand aCarBrand,
			BCnPermissionLevel aModificationPermissionLevel,
			List<BCiAvailableCarModelSetMemberItemOTO> aChildrenList) {

		fillCarModelSetMemberItemOTO(aAvailableCarModelSetMemberItemOTO, null);

		aAvailableCarModelSetMemberItemOTO.setItemIdentifier(new BCcDataId(aCarBrand.getItemCode()));
		aAvailableCarModelSetMemberItemOTO.setItemName(BCsLocalizator.getText(aCarBrand.getLocalizationKey()));
		aAvailableCarModelSetMemberItemOTO.setLeaf(aChildrenList.isEmpty());
		aAvailableCarModelSetMemberItemOTO.setChildrenList(aChildrenList);
		aAvailableCarModelSetMemberItemOTO.setModificationPermissionLevel(aModificationPermissionLevel);

		return aAvailableCarModelSetMemberItemOTO;
	}

}
