package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Pair;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCapReferenceItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelSetItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelVersionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelAttributeCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelAttributeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelAttributeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelYearAttributeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCapReferenceBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelAttributeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelHistoryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetMemberItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelVersionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelVersionListDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelYearAttributeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCapReferenceBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCapReferenceDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelAttributeCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelAttributeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelAttributeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelHistoryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelSetBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelSetDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelSetMemberItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelSetValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelVersionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelVersionListDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelYearAttributeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCommonCarModelAttributeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCnCarModelAttributeAssignmentType;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCnCarModelDefinitionTypeFilter;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiAffectedCarModelVersionCodesReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiAffectedCarModelVersionCodesReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCigdAffectedCarModelVersionCodesReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCigdAffectedCarModelVersionCodesReportItemOTO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCapReferenceEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCiExternalCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcCarModelTOHelper}
 * </p>
 * <p>
 * Description: Car Model TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @version $Rev$
 * @date 31. 5. 2018 11:43
 */

@Service
public class BCcCarModelTOHelper extends BCcCommonTOHelper {

	/* Car model set */

	/**
	 * Fills {@link BCiCarModelSetBrowseViewOTO}
	 *
	 * @param aCarModelSetBrowseViewOTO TO to fill
	 * @param aDataList data of the user list
	 * @param aTotalCount total count
	 * @param aCarModelSetListExportPermissionLevel permission level
	 * @param aCarModelSetCreationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdCarModelSetBrowseViewOTO fillCarModelSetBrowseViewOTO(
			BCigdCarModelSetBrowseViewOTO aCarModelSetBrowseViewOTO,
			List<BCiCarModelSetItemOTO> aDataList,
			Long aTotalCount,
			BCnPermissionLevel aCarModelSetListExportPermissionLevel,
			BCnPermissionLevel aCarModelSetCreationPermissionLevel) {

		fillBaseDataList(aCarModelSetBrowseViewOTO, aDataList, aTotalCount);

		aCarModelSetBrowseViewOTO.setCarModelSetCreationPermissionLevel(aCarModelSetCreationPermissionLevel);
		aCarModelSetBrowseViewOTO.setCarModelSetListExportPermissionLevel(aCarModelSetListExportPermissionLevel);

		return aCarModelSetBrowseViewOTO;
	}

	/**
	 * Fills {@link BCigdCarModelSetDetailOTO}
	 *
	 * @param aCarModelSetDetailOTO TO to fill
	 * @param aCarModelSetEO car model set entity object
	 * @param aIsCarModelSetUsed is car model set used
	 * @param aCarModelSetMemberItemList car model set member item list
	 * @param aMarketFieldPermissionLevel permission level
	 * @param aMandantFieldPermissionLevel permission level
	 * @param aCarModelSetNameFieldPermissionLevel car model set name field permission level
	 * @param aDescriptionFieldPermissionLevel description field permission level
	 * @param aYearFieldPermissionLevel year field permission level
	 * @param aActiveFieldPermissionLevel active field permission level
	 * @param aCarModelAddingPermissionLevel car model adding permission level
	 * @param aCarModelSetCopyingPermissionLevel car model set copying permission level
	 * @param aCarModelSetModificationPermissionLevel modification permission level
	 * @param aCarModelSetDeletionPermissionLevel deletion permission level
	 * @param aCarModelSetPublishingPermissionLevel car model set published permission
	 * @return Filled TO
	 */
	public BCigdCarModelSetDetailOTO fillCarModelSetDetailOTO(
			BCigdCarModelSetDetailOTO aCarModelSetDetailOTO,
			BCcCarModelSetEO aCarModelSetEO,
			boolean aIsCarModelSetUsed,
			List<BCiCarModelSetMemberItemOTO> aCarModelSetMemberItemList,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aCarModelSetNameFieldPermissionLevel,
			BCnPermissionLevel aDescriptionFieldPermissionLevel,
			BCnPermissionLevel aYearFieldPermissionLevel,
			BCnPermissionLevel aActiveFieldPermissionLevel,
			BCnPermissionLevel aCarModelAddingPermissionLevel,
			BCnPermissionLevel aCarModelSetCopyingPermissionLevel,
			BCnPermissionLevel aCarModelSetModificationPermissionLevel,
			BCnPermissionLevel aCarModelSetDeletionPermissionLevel,
			BCnPermissionLevel aCarModelSetPublishingPermissionLevel) {

		BCnCarModelDefinitionType carModelDefinitionType = BCnCarModelDefinitionType.resolveCarModelDefinitionType(aCarModelSetEO.getMandant().getMandant());

		fillMarketMandantContextAwareOTO(aCarModelSetDetailOTO, aCarModelSetEO, aMarketFieldPermissionLevel, aMandantFieldPermissionLevel);
		fillDataOriginTypeAwareOTO(aCarModelSetDetailOTO, aCarModelSetEO);

		aCarModelSetDetailOTO.setCarModelSetId(aCarModelSetEO.getCarModelSetId());
		aCarModelSetDetailOTO.setYear(aCarModelSetEO.getYear());
		aCarModelSetDetailOTO.setCarModelSetCode(aCarModelSetEO.getCarModelSetCode());
		aCarModelSetDetailOTO.setCarModelSetName(aCarModelSetEO.getCarModelSetName());
		aCarModelSetDetailOTO.setCarModelSetType(aCarModelSetEO.getCarModelSetType());
		aCarModelSetDetailOTO.setDescription(aCarModelSetEO.getCarModelSetDescription());
		aCarModelSetDetailOTO.setActive(aCarModelSetEO.isActive());
		aCarModelSetDetailOTO.setCreatedAt(aCarModelSetEO.getCreatedAt());
		aCarModelSetDetailOTO.setChangedAt(aCarModelSetEO.getChangedAt());
		aCarModelSetDetailOTO.setUsed(aIsCarModelSetUsed);
		aCarModelSetDetailOTO.setAvailableForDealers(aCarModelSetEO.isAvailableForDealers());
		aCarModelSetDetailOTO.setChangeTimestamp(aCarModelSetEO.getChangeTimestamp());
		aCarModelSetDetailOTO.setCreatedByUserName(resolveDisplayName(aCarModelSetEO.getCreatedBy()));
		aCarModelSetDetailOTO.setChangedByUserName(resolveDisplayName(aCarModelSetEO.getChangedBy()));

		aCarModelSetDetailOTO.setCarModelList(aCarModelSetMemberItemList);

		aCarModelSetDetailOTO.setCarModelSetNameFieldPermissionLevel(aCarModelSetNameFieldPermissionLevel);
		aCarModelSetDetailOTO.setDescriptionFieldPermissionLevel(aDescriptionFieldPermissionLevel);
		aCarModelSetDetailOTO.setYearFieldPermissionLevel(aYearFieldPermissionLevel);
		aCarModelSetDetailOTO.setActiveFieldPermissionLevel(aActiveFieldPermissionLevel);
		aCarModelSetDetailOTO.setCarModelAddingPermissionLevel(aCarModelAddingPermissionLevel);

		aCarModelSetDetailOTO.setCarBodyPermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.BODY));
		aCarModelSetDetailOTO.setCarDesignPermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.DESIGN));
		aCarModelSetDetailOTO.setCarEnginePermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.ENGINE));
		aCarModelSetDetailOTO.setCarGearBoxPermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.GEAR_BOX));
		aCarModelSetDetailOTO.setCountryPermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.COUNTRY));
		aCarModelSetDetailOTO.setCustomerSegmentPermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.CUSTOMER_SEGMENT));
		aCarModelSetDetailOTO.setCarModelYearPermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.MODEL_YEAR));
		aCarModelSetDetailOTO.setCarFuelTypePermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.FUEL));
		aCarModelSetDetailOTO.setCarUtilizationPermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.UTILIZATION));
		aCarModelSetDetailOTO.setCommercialCarModelPermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL));
		aCarModelSetDetailOTO.setCommercialCarModelVersionPermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL_VERSION));
		aCarModelSetDetailOTO.setLogisticCarModelVersionPermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.LOGISTIC_CAR_MODEL_VERSION));
		aCarModelSetDetailOTO.setCarSeriePermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.SERIE));
		aCarModelSetDetailOTO.setCarSpecialSeriePermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.SPECIAL_SERIE));

		aCarModelSetDetailOTO.setCarModelSetCopyingPermissionLevel(aCarModelSetCopyingPermissionLevel);
		aCarModelSetDetailOTO.setCarModelSetModificationPermissionLevel(aCarModelSetModificationPermissionLevel);
		aCarModelSetDetailOTO.setCarModelSetDeletionPermissionLevel(aCarModelSetDeletionPermissionLevel);
		aCarModelSetDetailOTO.setCarModelSetPublishingPermissionLevel(aCarModelSetPublishingPermissionLevel);

		return aCarModelSetDetailOTO;
	}

	/**
	 * Fills {@link BCigdCarModelSetDetailOTO}
	 *
	 * @param aCarModelSetDetailOTO TO to fill
	 * @param aCarModelSetEO the car model set
	 * @param aMarketEO market
	 * @param aMandantEO mandant
	 * @param aYear default year value
	 * @param aCarModelSetMemberItemList car model set member item list
	 * @param aMarketFieldPermissionLevel permission level
	 * @param aMandantFieldPermissionLevel permission level
	 * @param aCarModelSetNameFieldPermissionLevel car model set name field permission level
	 * @param aDescriptionFieldPermissionLevel description field permission level
	 * @param aYearFieldPermissionLevel year field permission level
	 * @param aActiveFieldPermissionLevel active field permission level
	 * @param aCarModelAddingPermissionLevel car model adding permission level
	 * @param aCarModelSetCopyingPermissionLevel car model set copying permission level
	 * @param aCarModelSetModificationPermissionLevel car model set modification permission level
	 * @param aCarModelSetDeletionPermissionLevel car model set deletion permission level
	 * @param aCarModelSetPublishingPermissionLevel car model set published permission
	 * @return Filled TO
	 */
	public BCigdCarModelSetDetailOTO fillCarModelSetDetailOTOForNew(
			BCigdCarModelSetDetailOTO aCarModelSetDetailOTO,
			BCcCarModelSetEO aCarModelSetEO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			Integer aYear,
			List<BCiCarModelSetMemberItemOTO> aCarModelSetMemberItemList,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aCarModelSetNameFieldPermissionLevel,
			BCnPermissionLevel aDescriptionFieldPermissionLevel,
			BCnPermissionLevel aYearFieldPermissionLevel,
			BCnPermissionLevel aActiveFieldPermissionLevel,
			BCnPermissionLevel aCarModelAddingPermissionLevel,
			BCnPermissionLevel aCarModelSetCopyingPermissionLevel,
			BCnPermissionLevel aCarModelSetModificationPermissionLevel,
			BCnPermissionLevel aCarModelSetDeletionPermissionLevel,
			BCnPermissionLevel aCarModelSetPublishingPermissionLevel) {

		BCnCarModelDefinitionType carModelDefinitionType =
				aMandantEO != null ? BCnCarModelDefinitionType.resolveCarModelDefinitionType(aMandantEO.getMandant()) : null;

		fillMarketMandantContextAwareOTO(aCarModelSetDetailOTO, aMarketEO, aMandantEO, aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);
		fillDataOriginTypeAwareOTO(aCarModelSetDetailOTO, BCnDataOriginType.APPLICATION);

		aCarModelSetDetailOTO.setCarModelSetId(null);
		aCarModelSetDetailOTO.setCarModelSetCode(null);
		aCarModelSetDetailOTO.setCarModelSetName(null);
		aCarModelSetDetailOTO.setCarModelSetType(BCnCarModelType.MANUAL);

		aCarModelSetDetailOTO.setActive(true);
		aCarModelSetDetailOTO.setUsed(false);
		aCarModelSetDetailOTO.setAvailableForDealers(false);
		aCarModelSetDetailOTO.setChangeTimestamp(null);
		aCarModelSetDetailOTO.setCreatedByUserName(null);
		aCarModelSetDetailOTO.setCreatedAt(null);
		aCarModelSetDetailOTO.setChangedByUserName(null);
		aCarModelSetDetailOTO.setChangedAt(null);

		if (aCarModelSetEO != null) {
			aCarModelSetDetailOTO.setDescription(aCarModelSetEO.getCarModelSetDescription());
			aCarModelSetDetailOTO.setYear(aCarModelSetEO.getYear());
		}
		else {
			aCarModelSetDetailOTO.setDescription(null);
			aCarModelSetDetailOTO.setYear(null);
		}

		aCarModelSetDetailOTO.setCarModelList(aCarModelSetMemberItemList);

		aCarModelSetDetailOTO.setCarModelSetNameFieldPermissionLevel(aCarModelSetNameFieldPermissionLevel);
		aCarModelSetDetailOTO.setDescriptionFieldPermissionLevel(aDescriptionFieldPermissionLevel);
		aCarModelSetDetailOTO.setYearFieldPermissionLevel(aYearFieldPermissionLevel);
		aCarModelSetDetailOTO.setActiveFieldPermissionLevel(aActiveFieldPermissionLevel);
		aCarModelSetDetailOTO.setCarModelAddingPermissionLevel(aCarModelAddingPermissionLevel);

		aCarModelSetDetailOTO.setCarBodyPermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.BODY));
		aCarModelSetDetailOTO.setCarDesignPermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.DESIGN));
		aCarModelSetDetailOTO.setCarEnginePermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.ENGINE));
		aCarModelSetDetailOTO.setCarGearBoxPermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.GEAR_BOX));
		aCarModelSetDetailOTO.setCountryPermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.COUNTRY));
		aCarModelSetDetailOTO.setCustomerSegmentPermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.CUSTOMER_SEGMENT));
		aCarModelSetDetailOTO.setCarModelYearPermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.MODEL_YEAR));
		aCarModelSetDetailOTO.setCarFuelTypePermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.FUEL));
		aCarModelSetDetailOTO.setCarUtilizationPermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.UTILIZATION));
		aCarModelSetDetailOTO.setCommercialCarModelPermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL));
		aCarModelSetDetailOTO.setCommercialCarModelVersionPermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL_VERSION));
		aCarModelSetDetailOTO.setLogisticCarModelVersionPermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.LOGISTIC_CAR_MODEL_VERSION));
		aCarModelSetDetailOTO.setCarSeriePermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.SERIE));
		aCarModelSetDetailOTO.setCarSpecialSeriePermissionLevel(resolveCarModelSetAttributePermission(
				carModelDefinitionType,
				BCnCarModelAttributeType.SPECIAL_SERIE));

		aCarModelSetDetailOTO.setCarModelSetCopyingPermissionLevel(aCarModelSetCopyingPermissionLevel);
		aCarModelSetDetailOTO.setCarModelSetModificationPermissionLevel(aCarModelSetModificationPermissionLevel);
		aCarModelSetDetailOTO.setCarModelSetDeletionPermissionLevel(aCarModelSetDeletionPermissionLevel);
		aCarModelSetDetailOTO.setCarModelSetPublishingPermissionLevel(aCarModelSetPublishingPermissionLevel);

		return aCarModelSetDetailOTO;
	}

	private BCnPermissionLevel resolveCarModelSetAttributePermission(
			BCnCarModelDefinitionType aCarModelDefinitionType,
			BCnCarModelAttributeType aCarModelAttributeType) {

		if (aCarModelDefinitionType == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		return aCarModelAttributeType.resolveIsSupportedCarModelAttribute(aCarModelDefinitionType)
				? BCnPermissionLevel.ENABLED
				: BCnPermissionLevel.HIDDEN;
	}

	/**
	 * Fills {@link BCigdCarModelSetDetailOTO}
	 *
	 * @param aCarModelSetMemberItemOTO TO to fill
	 * @param aCarModelEO car model EO
	 * @param aSortOrder sort order
	 * @param aCarModelRemovingPermissionLevel car model removing permission level
	 * @return Filled TO
	 */

	public BCigdCarModelSetMemberItemOTO fillCarModelSetMemberItemOTO(
			BCigdCarModelSetMemberItemOTO aCarModelSetMemberItemOTO,
			BCcCarModelEO aCarModelEO,
			Integer aSortOrder,
			BCnPermissionLevel aCarModelRemovingPermissionLevel) {

		aCarModelSetMemberItemOTO.setCarModelId(aCarModelEO.getCarModelId());
		aCarModelSetMemberItemOTO.setSortOrder(aSortOrder);
		aCarModelSetMemberItemOTO.setCarModelCode(aCarModelEO.getCarModelCode());
		aCarModelSetMemberItemOTO.setCarModelName(aCarModelEO.getCarModelName());

		Map<BCnCarModelAttributeType, List<BCcCarModelAttributeEO>> carModelAttributeMap = aCarModelEO.getCarModelAttributeCollection()
				.stream().collect(Collectors.groupingBy(BCcCarModelAttributeEO::getAttributeType));

		List<BCcCarModelAttributeEO> carModelAttributeList = carModelAttributeMap.get(BCnCarModelAttributeType.CAR_LINE);
		if (carModelAttributeList == null) {
			aCarModelSetMemberItemOTO.setCarLineCode(null);
			aCarModelSetMemberItemOTO.setCarLineName(null);
		}
		else {
			if (carModelAttributeList.size() > 1) {
				throw new BCxInvalidDataException("CarModel " + aCarModelEO.getCarModelId() + "has more than one CAR_LINE attribute!");
			}
			aCarModelSetMemberItemOTO.setCarLineCode(carModelAttributeList.get(0).getValue());
			aCarModelSetMemberItemOTO.setCarLineName(carModelAttributeList.get(0).getValue());
		}

		carModelAttributeList = carModelAttributeMap.get(BCnCarModelAttributeType.BODY);
		aCarModelSetMemberItemOTO.setCarBodyCondition(carModelAttributeList == null ? null
				: fillCarModelAttributeCellValueOTO(new BCcgdCarModelAttributeCellValueOTO(), carModelAttributeList));

		carModelAttributeList = carModelAttributeMap.get(BCnCarModelAttributeType.DESIGN);
		aCarModelSetMemberItemOTO.setCarDesignCondition(carModelAttributeList == null ? null
				: fillCarModelAttributeCellValueOTO(new BCcgdCarModelAttributeCellValueOTO(), carModelAttributeList));

		carModelAttributeList = carModelAttributeMap.get(BCnCarModelAttributeType.ENGINE);
		aCarModelSetMemberItemOTO.setCarEngineCondition(carModelAttributeList == null ? null
				: fillCarModelAttributeCellValueOTO(new BCcgdCarModelAttributeCellValueOTO(), carModelAttributeList));

		carModelAttributeList = carModelAttributeMap.get(BCnCarModelAttributeType.GEAR_BOX);
		aCarModelSetMemberItemOTO.setCarGearBoxCondition(carModelAttributeList == null ? null
				: fillCarModelAttributeCellValueOTO(new BCcgdCarModelAttributeCellValueOTO(), carModelAttributeList));

		carModelAttributeList = carModelAttributeMap.get(BCnCarModelAttributeType.COUNTRY);
		aCarModelSetMemberItemOTO.setCountryCondition(carModelAttributeList == null ? null
				: fillCarModelAttributeCellValueOTO(new BCcgdCarModelAttributeCellValueOTO(), carModelAttributeList));

		carModelAttributeList = carModelAttributeMap.get(BCnCarModelAttributeType.CUSTOMER_SEGMENT);
		aCarModelSetMemberItemOTO.setCustomerSegmentCondition(carModelAttributeList == null ? null
				: fillCarModelAttributeCellValueOTO(new BCcgdCarModelAttributeCellValueOTO(), carModelAttributeList));

		carModelAttributeList = carModelAttributeMap.get(BCnCarModelAttributeType.MODEL_YEAR);
		aCarModelSetMemberItemOTO.setCarModelYearCondition(carModelAttributeList == null ? null
				: fillCarModelAttributeCellValueOTO(new BCcgdCarModelAttributeCellValueOTO(), carModelAttributeList));

		carModelAttributeList = carModelAttributeMap.get(BCnCarModelAttributeType.FUEL);
		aCarModelSetMemberItemOTO.setCarFuelTypeCondition(carModelAttributeList == null ? null
				: fillCarModelAttributeCellValueOTO(new BCcgdCarModelAttributeCellValueOTO(), carModelAttributeList));

		carModelAttributeList = carModelAttributeMap.get(BCnCarModelAttributeType.UTILIZATION);
		aCarModelSetMemberItemOTO.setCarUtilizationCondition(carModelAttributeList == null ? null
				: fillCarModelAttributeCellValueOTO(new BCcgdCarModelAttributeCellValueOTO(), carModelAttributeList));

		carModelAttributeList = carModelAttributeMap.get(BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL);
		aCarModelSetMemberItemOTO.setCommercialCarModelCondition(carModelAttributeList == null ? null
				: fillCarModelAttributeCellValueOTO(new BCcgdCarModelAttributeCellValueOTO(), carModelAttributeList));

		carModelAttributeList = carModelAttributeMap.get(BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL_VERSION);
		aCarModelSetMemberItemOTO.setCommercialCarModelVersionCondition(carModelAttributeList == null ? null
				: fillCarModelAttributeCellValueOTO(new BCcgdCarModelAttributeCellValueOTO(), carModelAttributeList));

		carModelAttributeList = carModelAttributeMap.get(BCnCarModelAttributeType.LOGISTIC_CAR_MODEL_VERSION);
		aCarModelSetMemberItemOTO.setLogisticCarModelVersionCondition(carModelAttributeList == null ? null
				: fillCarModelAttributeCellValueOTO(new BCcgdCarModelAttributeCellValueOTO(), carModelAttributeList));

		carModelAttributeList = carModelAttributeMap.get(BCnCarModelAttributeType.SERIE);
		aCarModelSetMemberItemOTO.setCarSerieCondition(carModelAttributeList == null ? null
				: fillCarModelAttributeCellValueOTO(new BCcgdCarModelAttributeCellValueOTO(), carModelAttributeList));

		carModelAttributeList = carModelAttributeMap.get(BCnCarModelAttributeType.SPECIAL_SERIE);
		aCarModelSetMemberItemOTO.setCarSpecialSerieCondition(carModelAttributeList == null ? null
				: fillCarModelAttributeCellValueOTO(new BCcgdCarModelAttributeCellValueOTO(), carModelAttributeList));

		aCarModelSetMemberItemOTO.setCarModelRemovingPermissionLevel(aCarModelRemovingPermissionLevel);

		return aCarModelSetMemberItemOTO;

	}

	/**
	 * Fills {@link BCigdCarModelAttributeCellValueOTO}
	 *
	 * @param aCarModelAttributeCellValueOTO TO to fill
	 * @param aCarModelAttributeList car model attribute cell value entity object
	 * @return Filled TO
	 */
	public BCigdCarModelAttributeCellValueOTO fillCarModelAttributeCellValueOTO(
			BCigdCarModelAttributeCellValueOTO aCarModelAttributeCellValueOTO,
			List<BCcCarModelAttributeEO> aCarModelAttributeList) {
		if (aCarModelAttributeList == null || aCarModelAttributeList.isEmpty()) {
			throw new BCxInvalidDataException("Cannot fill CarModelAttributeCellValue with empty list!");
		}
		boolean included = aCarModelAttributeList.get(0).isIncluded();

		if (aCarModelAttributeList.stream().anyMatch(aItem -> included != aItem.isIncluded())) {
			throw new BCxInvalidDataException("IsIncluded value in CarModelAttributeList are not the same!");
		}
		aCarModelAttributeCellValueOTO.setIncluded(included);
		aCarModelAttributeCellValueOTO.setValue(aCarModelAttributeList.stream()
				.map(BCcCarModelAttributeEO::getValue).collect(Collectors.joining(",")));

		return aCarModelAttributeCellValueOTO;
	}

	/**
	 * Fills {@link BCigdCarModelAttributeCellValueOTO}
	 *
	 * @param aCarModelAttributeCellValueOTO TO to fill
	 * @param aCarModelAttributeValue car model attribute cell value
	 * @param aCarModelAttributeIncluded indication if car model attribute is included
	 * @return Filled TO
	 */
	public BCigdCarModelAttributeCellValueOTO fillCarModelAttributeCellValueOTO(
			BCigdCarModelAttributeCellValueOTO aCarModelAttributeCellValueOTO,
			String aCarModelAttributeValue,
			boolean aCarModelAttributeIncluded) {

		aCarModelAttributeCellValueOTO.setIncluded(aCarModelAttributeIncluded);
		aCarModelAttributeCellValueOTO.setValue(aCarModelAttributeValue);

		return aCarModelAttributeCellValueOTO;
	}

	/**
	 * Fills {@link BCiCarModelSetValidationResultOTO}
	 *
	 * @param aCarModelSetValidationResultOTO TO to fill
	 * @param aMessageOTO message
	 * @param aInvalidCarModelIdList invalid car model id list
	 * @param aValid indicates if input is valid
	 * @return filled TO
	 */
	public BCigdCarModelSetValidationResultOTO fillCarModelSetValidationResultOTO(
			BCigdCarModelSetValidationResultOTO aCarModelSetValidationResultOTO,
			BCiMessageOTO aMessageOTO,
			List<BCcDataId> aInvalidCarModelIdList,
			boolean aValid) {

		aCarModelSetValidationResultOTO.setMessage(aMessageOTO);
		aCarModelSetValidationResultOTO.setInvalidCarModelIdList(aInvalidCarModelIdList);
		aCarModelSetValidationResultOTO.setValid(aValid);

		return aCarModelSetValidationResultOTO;
	}

	/**
	 * Fills {@link com.bcpraha.common.common.BCiKeyValueOTO}
	 *
	 * @param aKeyValueOTO key value OTO
	 * @param aCarModelSetEO car model set
	 * @return filled TO
	 */
	public BCigdKeyValueOTO<BCcDataId, String> fillCarModelSetKeyValueOTO(
			BCigdKeyValueOTO<BCcDataId, String> aKeyValueOTO,
			BCcCarModelSetEO aCarModelSetEO) {
		fillKeyValueOTO(
				aKeyValueOTO,
				aCarModelSetEO.getCarModelSetId(),
				aCarModelSetEO.getCarModelSetName() + " (" + aCarModelSetEO.getYear() + ")");
		return aKeyValueOTO;
	}

	/* Car Model */

	/**
	 * Fills {@link BCiCarModelBrowseViewOTO}
	 *
	 * @param aCarModelBrowseViewOTO TO to fill
	 * @param aDataList data of the user list
	 * @param aTotalCount total count
	 * @param aCarModelDefinitionTypeFilter car model definition type filter
	 * @param aAvailableCarModelDefinitionTypeFilterList available car model definition type filter list
	 * @param aCarModelListExportPermissionLevel permission level
	 * @param aCarModelCreationPermissionLevel permission level
	 * @param aAffectedCarModelVersionCodesReportGenerationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdCarModelBrowseViewOTO fillCarModelBrowseViewOTO(
			BCigdCarModelBrowseViewOTO aCarModelBrowseViewOTO,
			List<BCiCarModelItemOTO> aDataList,
			Long aTotalCount,
			BCnCarModelDefinitionTypeFilter aCarModelDefinitionTypeFilter,
			List<BCnCarModelDefinitionTypeFilter> aAvailableCarModelDefinitionTypeFilterList,
			BCnPermissionLevel aCarModelListExportPermissionLevel,
			BCnPermissionLevel aCarModelCreationPermissionLevel,
			BCnPermissionLevel aAffectedCarModelVersionCodesReportGenerationPermissionLevel) {

		fillBaseDataList(aCarModelBrowseViewOTO, aDataList, aTotalCount);

		aCarModelBrowseViewOTO.setCarModelDefinitionTypeFilter(aCarModelDefinitionTypeFilter);
		aCarModelBrowseViewOTO.setAvailableCarModelDefinitionTypeFilterList(aAvailableCarModelDefinitionTypeFilterList);

		aCarModelBrowseViewOTO.setCarModelCreationPermissionLevel(aCarModelCreationPermissionLevel);
		aCarModelBrowseViewOTO.setCarModelListExportPermissionLevel(aCarModelListExportPermissionLevel);
		aCarModelBrowseViewOTO.setAffectedCarModelVersionCodesReportGenerationPermissionLevel(
				aAffectedCarModelVersionCodesReportGenerationPermissionLevel);

		return aCarModelBrowseViewOTO;
	}

	/**
	 * Fills {@link BCigdCarModelItemOTO}
	 *
	 * @param aCarModelItemOTO TO to fill
	 * @param aCarModelFlatItemOTO car model flat item OTO
	 * @return Filled TO
	 */
	public BCigdCarModelItemOTO fillCarModelItemOTO(
			BCigdCarModelItemOTO aCarModelItemOTO,
			BCiCarModelFlatItemOTO aCarModelFlatItemOTO) {

		aCarModelItemOTO.setCarModelId(aCarModelFlatItemOTO.getCarModelId());
		aCarModelItemOTO.setMarketName(aCarModelFlatItemOTO.getMarketName());
		aCarModelItemOTO.setMandant(aCarModelFlatItemOTO.getMandant());
		aCarModelItemOTO.setOriginType(aCarModelFlatItemOTO.getOriginType());
		aCarModelItemOTO.setYear(aCarModelFlatItemOTO.getYear());
		aCarModelItemOTO.setCarModelCode(aCarModelFlatItemOTO.getCarModelCode());
		aCarModelItemOTO.setCarModelName(aCarModelFlatItemOTO.getCarModelName());
		aCarModelItemOTO.setCarModelDescription(aCarModelFlatItemOTO.getCarModelDescription());
		aCarModelItemOTO.setIsActive(aCarModelFlatItemOTO.getIsActive());
		aCarModelItemOTO.setIsUsed(aCarModelFlatItemOTO.getIsUsed());
		aCarModelItemOTO.setSignificant(aCarModelFlatItemOTO.getSignificant());
		aCarModelItemOTO.setState(aCarModelFlatItemOTO.getState());
		aCarModelItemOTO.setCarLineCode(aCarModelFlatItemOTO.getCarLineCode());
		aCarModelItemOTO.setCarLineName(aCarModelFlatItemOTO.getCarLineName());

		aCarModelItemOTO.setCarBodyCondition(fillCarModelAttributeCellValueOTO(
				new BCcgdCarModelAttributeCellValueOTO(),
				aCarModelFlatItemOTO.getCarBodyCondition(),
				aCarModelFlatItemOTO.isCarBodyConditionIncluded()));

		aCarModelItemOTO.setCarDesignCondition(fillCarModelAttributeCellValueOTO(
				new BCcgdCarModelAttributeCellValueOTO(),
				aCarModelFlatItemOTO.getCarDesignCondition(),
				aCarModelFlatItemOTO.isCarDesignConditionIncluded()));

		aCarModelItemOTO.setCarEngineCondition(fillCarModelAttributeCellValueOTO(
				new BCcgdCarModelAttributeCellValueOTO(),
				aCarModelFlatItemOTO.getCarEngineCondition(),
				aCarModelFlatItemOTO.isCarEngineConditionIncluded()));

		aCarModelItemOTO.setCarGearBoxCondition(fillCarModelAttributeCellValueOTO(
				new BCcgdCarModelAttributeCellValueOTO(),
				aCarModelFlatItemOTO.getCarGearBoxCondition(),
				aCarModelFlatItemOTO.isCarGearBoxConditionIncluded()));

		aCarModelItemOTO.setCountryCondition(fillCarModelAttributeCellValueOTO(
				new BCcgdCarModelAttributeCellValueOTO(),
				aCarModelFlatItemOTO.getCountryCondition(),
				aCarModelFlatItemOTO.isCountryConditionIncluded()));

		aCarModelItemOTO.setCustomerSegmentCondition(fillCarModelAttributeCellValueOTO(
				new BCcgdCarModelAttributeCellValueOTO(),
				aCarModelFlatItemOTO.getCustomerSegmentCondition(),
				aCarModelFlatItemOTO.isCustomerSegmentConditionIncluded()));

		aCarModelItemOTO.setCarModelYearCondition(fillCarModelAttributeCellValueOTO(
				new BCcgdCarModelAttributeCellValueOTO(),
				aCarModelFlatItemOTO.getCarModelYearCondition(),
				aCarModelFlatItemOTO.isCarModelYearConditionIncluded()));

		aCarModelItemOTO.setCarFuelTypeCondition(fillCarModelAttributeCellValueOTO(
				new BCcgdCarModelAttributeCellValueOTO(),
				aCarModelFlatItemOTO.getCarFuelTypeCondition(),
				aCarModelFlatItemOTO.isCarFuelTypeConditionIncluded()));

		aCarModelItemOTO.setCarUtilizationCondition(fillCarModelAttributeCellValueOTO(
				new BCcgdCarModelAttributeCellValueOTO(),
				aCarModelFlatItemOTO.getCarUtilizationCondition(),
				aCarModelFlatItemOTO.isCarUtilizationTypeConditionIncluded()));

		aCarModelItemOTO.setCommercialCarModelCondition(fillCarModelAttributeCellValueOTO(
				new BCcgdCarModelAttributeCellValueOTO(),
				aCarModelFlatItemOTO.getCommercialCarModelCondition(),
				aCarModelFlatItemOTO.isCommercialCarModelConditionIncluded()));

		aCarModelItemOTO.setCommercialCarModelVersionCondition(fillCarModelAttributeCellValueOTO(
				new BCcgdCarModelAttributeCellValueOTO(),
				aCarModelFlatItemOTO.getCommercialCarModelVersionCondition(),
				aCarModelFlatItemOTO.isCommercialCarModelVersionConditionIncluded()));

		aCarModelItemOTO.setLogisticCarModelVersionCondition(fillCarModelAttributeCellValueOTO(
				new BCcgdCarModelAttributeCellValueOTO(),
				aCarModelFlatItemOTO.getLogisticCarModelVersionCondition(),
				aCarModelFlatItemOTO.isLogisticCarModelVersionConditionIncluded()));

		aCarModelItemOTO.setCarSerieCondition(fillCarModelAttributeCellValueOTO(
				new BCcgdCarModelAttributeCellValueOTO(),
				aCarModelFlatItemOTO.getCarSerieCondition(),
				aCarModelFlatItemOTO.isCarSerieConditionIncluded()));

		aCarModelItemOTO.setCarSpecialSerieCondition(fillCarModelAttributeCellValueOTO(
				new BCcgdCarModelAttributeCellValueOTO(),
				aCarModelFlatItemOTO.getCarSpecialSerieCondition(),
				aCarModelFlatItemOTO.isCarSpecialSerieConditionIncluded()));

		aCarModelItemOTO.setCarModelVersionCode(aCarModelFlatItemOTO.getCarModelVersionCode());
		// the lcdv code is visible only for specific car models
		aCarModelItemOTO.setCarModelVersionCodeVisible(aCarModelFlatItemOTO.isSpecificCarModel());

		aCarModelItemOTO.setCreatedByUserName(aCarModelFlatItemOTO.getCreatedByUserName());
		aCarModelItemOTO.setCreatedAt(aCarModelFlatItemOTO.getCreatedAt());
		aCarModelItemOTO.setCarModelType(aCarModelFlatItemOTO.getCarModelType());
		aCarModelItemOTO.setChangedByUserName(aCarModelFlatItemOTO.getChangedByUserName());
		aCarModelItemOTO.setChangedAt(aCarModelFlatItemOTO.getChangedAt());

		return aCarModelItemOTO;
	}

	/* Car model history */

	/**
	 * Fills {@link BCiCarModelHistoryBrowseViewOTO}
	 *
	 * @param aCarModelHistoryBrowseViewOTO OTO to fill
	 * @param aDataList data list
	 * @param aTotalCount total count
	 * @param aCarModelHistoryListExportPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCigdCarModelHistoryBrowseViewOTO fillCarModelHistoryBrowseViewOTO(
			BCigdCarModelHistoryBrowseViewOTO aCarModelHistoryBrowseViewOTO,
			List<BCiCarModelHistoryItemOTO> aDataList,
			Long aTotalCount,
			BCnPermissionLevel aCarModelHistoryListExportPermissionLevel) {

		fillBaseDataList(aCarModelHistoryBrowseViewOTO, aDataList, aTotalCount);
		aCarModelHistoryBrowseViewOTO.setCarModelHistoryListExportPermissionLevel(aCarModelHistoryListExportPermissionLevel);

		return aCarModelHistoryBrowseViewOTO;
	}

	/* Car Model Detail (+ support methods) */

	/**
	 * Fills {@link BCigdCarModelDetailOTO}
	 *
	 * @param aCarModelDetailOTO TO to fill
	 * @param aCarModelEO car model entity object
	 * @param aExternalCarLineEO the external car line
	 * @param aIsCarModelUsed is car model used
	 * @param aCarModelAttributeDataMap car model attribute data map
	 * @param aMarketFieldPermissionLevel permission level
	 * @param aMandantFieldPermissionLevel permission level
	 * @param aCarLineFieldPermissionLevel permission level
	 * @param aCarUtilizationFieldPermissionLevel permission level
	 * @param aYearFieldPermissionLevel permission level
	 * @param aCarModelNameFieldPermissionLevel permission level
	 * @param aActiveFieldPermissionLevel permission level
	 * @param aCarModelAttributeModificationPermissionLevel car model attribute modification permission level
	 * @param aCarModelCopyingPermissionLevel car model copying permission level
	 * @param aCarModelModificationPermissionLevel modification permission level
	 * @param aCarModelDeletionPermissionLevel deletion permission level
	 * @param aCarModelVersionListViewingPermissionLevel permission level
	 * @param aDefaultCarModelVersionModificationPermissionLevel permission level
	 * @param aAffectedCarModelVersionCodesReportGenerationPermissionLevel permission level
	 * @param aCarModelHistoryListViewingPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdCarModelDetailOTO fillCarModelDetailOTO(
			BCigdCarModelDetailOTO aCarModelDetailOTO,
			BCiCarModelEO aCarModelEO,
			BCcExternalCarLineEO aExternalCarLineEO,
			boolean aIsCarModelUsed,
			Map<BCnCarModelAttributeType, List<BCiCarModelAttributeData>> aCarModelAttributeDataMap,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aCarLineFieldPermissionLevel,
			BCnPermissionLevel aCarUtilizationFieldPermissionLevel,
			BCnPermissionLevel aYearFieldPermissionLevel,
			BCnPermissionLevel aCarModelNameFieldPermissionLevel,
			BCnPermissionLevel aActiveFieldPermissionLevel,
			BCnPermissionLevel aCarModelAttributeModificationPermissionLevel,
			BCnPermissionLevel aCarModelCopyingPermissionLevel,
			BCnPermissionLevel aCarModelModificationPermissionLevel,
			BCnPermissionLevel aCarModelDeletionPermissionLevel,
			BCnPermissionLevel aCarModelVersionListViewingPermissionLevel,
			BCnPermissionLevel aDefaultCarModelVersionModificationPermissionLevel,
			BCnPermissionLevel aAffectedCarModelVersionCodesReportGenerationPermissionLevel,
			BCnPermissionLevel aCarModelHistoryListViewingPermissionLevel) {

		fillMarketMandantContextAwareOTO(aCarModelDetailOTO, aCarModelEO, aMarketFieldPermissionLevel, aMandantFieldPermissionLevel);
		fillDataOriginTypeAwareOTO(aCarModelDetailOTO, aCarModelEO);

		aCarModelDetailOTO.setCarModelId(aCarModelEO.getCarModelId());
		aCarModelDetailOTO.setOriginType(aCarModelEO.getOriginType());
		aCarModelDetailOTO.setYear(aCarModelEO.getYear());
		aCarModelDetailOTO.setCarModelCode(aCarModelEO.getCarModelCode());
		aCarModelDetailOTO.setCarModelName(aCarModelEO.getCarModelName());
		aCarModelDetailOTO.setDescription(aCarModelEO.getCarModelDescription());
		aCarModelDetailOTO.setDefaultCarModelVersionCode(getValueOrNull(
				aCarModelEO.getDefaultCarModelVersion(),
				aCarModelVersionEO -> aCarModelVersionEO.getExternalCarModelVersion().getCarModelVersionCode()));
		aCarModelDetailOTO.setActive(aCarModelEO.isActive());
		aCarModelDetailOTO.setCreatedAt(aCarModelEO.getCreatedAt());
		aCarModelDetailOTO.setChangedAt(aCarModelEO.getChangedAt());
		aCarModelDetailOTO.setUsed(aIsCarModelUsed);
		aCarModelDetailOTO.setSignificant(aCarModelEO.getSignificant());
		aCarModelDetailOTO.setState(aCarModelEO.getState());
		aCarModelDetailOTO.setCarModelType(aCarModelEO.getCarModelType());
		aCarModelDetailOTO.setChangeTimestamp(aCarModelEO.getChangeTimestamp());
		aCarModelDetailOTO.setCreatedByUserName(resolveDisplayName(aCarModelEO.getCreatedBy()));
		aCarModelDetailOTO.setChangedByUserName(resolveDisplayName(aCarModelEO.getChangedBy()));

		BCiKeyValueOTO<BCcDataId, String> carLineKeyValueOTO;
		if (aExternalCarLineEO != null) {
			carLineKeyValueOTO = fillCarLineAttributeKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aExternalCarLineEO);
		}
		else {
			String carLineCode = aCarModelEO.getCarModelAttributeCollection().stream()
					.filter((aCarModelAttribute) -> BCnCarModelAttributeType.CAR_LINE.equals(aCarModelAttribute.getAttributeType()))
					.map(BCcCarModelAttributeEO::getValue)
					.findFirst()
					.orElse(null);

			carLineKeyValueOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					null,
					BCsCommonUtils.resolveCarModelAttributeCodeAndName(carLineCode, BCsLocalizator.getText(
							BCrgPSAFSBundle.ADMIN_CAR_CARMODEL_UNKNOWN_CAR_FAMILY)));
		}

		BCnCarModelDefinitionType carModelDefinitionType = aCarModelEO.getCarModelDefinitionType();
		BCiKeyValueOTO<String, String> carUtilizationKeyValueOTO = resolveCarUtilizationKeyValueOTO(aCarModelEO, aCarModelAttributeDataMap);

		aCarModelDetailOTO.setCarModelDefinitionType(carModelDefinitionType);
		aCarModelDetailOTO.setCarLine(carLineKeyValueOTO);
		aCarModelDetailOTO.setCarUtilization(carUtilizationKeyValueOTO);

		aCarModelDetailOTO.setCarBody(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.BODY,
				aCarModelAttributeDataMap, aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarDesign(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.DESIGN,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarEngine(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.ENGINE,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarGearBox(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.GEAR_BOX,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarCountry(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.COUNTRY,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarCustomerSegment(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.CUSTOMER_SEGMENT,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarModelYear(createCarModelYearAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.MODEL_YEAR,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarFuel(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.FUEL,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCommercialCarModel(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCommercialCarModelVersion(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL_VERSION,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setLogisticCarModelVersion(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.LOGISTIC_CAR_MODEL_VERSION,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarSerie(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.SERIE,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarSpecialSerie(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.SPECIAL_SERIE,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));

		if (aCarModelEO.isSpecificCarModel()) {
			aCarModelDetailOTO.setSignificantFieldPermissionLevel(BCnPermissionLevel.ENABLED);
			aCarModelDetailOTO.setStateFieldPermissionLevel(BCnPermissionLevel.ENABLED);
		}
		else {
			aCarModelDetailOTO.setSignificantFieldPermissionLevel(BCnPermissionLevel.HIDDEN);
			aCarModelDetailOTO.setStateFieldPermissionLevel(BCnPermissionLevel.HIDDEN);
		}

		aCarModelDetailOTO.setCarLineFieldPermissionLevel(aCarLineFieldPermissionLevel);
		aCarModelDetailOTO.setCarUtilizationFieldPermissionLevel(aCarUtilizationFieldPermissionLevel);
		aCarModelDetailOTO.setYearFieldPermissionLevel(aYearFieldPermissionLevel);
		aCarModelDetailOTO.setCarModelNameFieldPermissionLevel(aCarModelNameFieldPermissionLevel);
		aCarModelDetailOTO.setActiveFieldPermissionLevel(aActiveFieldPermissionLevel);
		aCarModelDetailOTO.setCarModelCopyingPermissionLevel(aCarModelCopyingPermissionLevel);
		aCarModelDetailOTO.setCarModelModificationPermissionLevel(aCarModelModificationPermissionLevel);
		aCarModelDetailOTO.setCarModelDeletionPermissionLevel(aCarModelDeletionPermissionLevel);
		aCarModelDetailOTO.setCarModelVersionListViewingPermissionLevel(aCarModelVersionListViewingPermissionLevel);
		aCarModelDetailOTO.setDefaultCarModelVersionModificationPermissionLevel(aDefaultCarModelVersionModificationPermissionLevel);
		aCarModelDetailOTO.setAffectedCarModelVersionCodesReportGenerationPermissionLevel(
				aAffectedCarModelVersionCodesReportGenerationPermissionLevel);
		aCarModelDetailOTO.setCarModelHistoryListViewingPermissionLevel(aCarModelHistoryListViewingPermissionLevel);

		return aCarModelDetailOTO;
	}

	/**
	 * Fills {@link BCigdCarModelDetailOTO}
	 *
	 * @param aCarModelDetailOTO TO to fill
	 * @param aMarketEO market
	 * @param aMandantEO mandant
	 * @param aOriginType data origin type
	 * @param aCarModelType car model type
	 * @param aCarModelEO the car model
	 * @param aExternalCarLineEO the car line
	 * @param aCarModelAttributeDataMap the car model attribute map
	 * @param aYear Default year value
	 * @param aMarketFieldPermissionLevel permission level
	 * @param aMandantFieldPermissionLevel permission level
	 * @param aCarModelAttributeModificationPermissionLevel permission level
	 * @param aCarLineFieldPermissionLevel permission level
	 * @param aCarUtilizationFieldPermissionLevel permission level
	 * @param aYearFieldPermissionLevel permission level
	 * @param aCarModelNameFieldPermissionLevel permission level
	 * @param aActiveFieldPermissionLevel permission level
	 * @param aCarModelCopyingPermissionLevel car model copying permission level
	 * @param aCarModelModificationPermissionLevel car model modification permission level
	 * @param aCarModelDeletionPermissionLevel car model deletion permission level
	 * @param aCarModelVersionListViewingPermissionLevel car model version list detail viewing permission level
	 * @param aDefaultCarModelVersionModificationPermissionLevel permission level
	 * @param aAffectedCarModelVersionCodesReportGenerationPermissionLevel permission level
	 * @param aCarModelHistoryListViewingPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdCarModelDetailOTO fillCarModelDetailOTOForNew(
			BCigdCarModelDetailOTO aCarModelDetailOTO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCnDataOriginType aOriginType,
			BCnCarModelType aCarModelType,
			BCcCarModelEO aCarModelEO,
			BCcExternalCarLineEO aExternalCarLineEO,
			Map<BCnCarModelAttributeType, List<BCiCarModelAttributeData>> aCarModelAttributeDataMap,
			Integer aYear,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aCarModelAttributeModificationPermissionLevel,
			BCnPermissionLevel aCarLineFieldPermissionLevel,
			BCnPermissionLevel aCarUtilizationFieldPermissionLevel,
			BCnPermissionLevel aYearFieldPermissionLevel,
			BCnPermissionLevel aCarModelNameFieldPermissionLevel,
			BCnPermissionLevel aActiveFieldPermissionLevel,
			BCnPermissionLevel aCarModelCopyingPermissionLevel,
			BCnPermissionLevel aCarModelModificationPermissionLevel,
			BCnPermissionLevel aCarModelDeletionPermissionLevel,
			BCnPermissionLevel aCarModelVersionListViewingPermissionLevel,
			BCnPermissionLevel aDefaultCarModelVersionModificationPermissionLevel,
			BCnPermissionLevel aAffectedCarModelVersionCodesReportGenerationPermissionLevel,
			BCnPermissionLevel aCarModelHistoryListViewingPermissionLevel) {

		fillMarketMandantContextAwareOTO(aCarModelDetailOTO, aMarketEO, aMandantEO, aMarketFieldPermissionLevel, aMandantFieldPermissionLevel);
		fillDataOriginTypeAwareOTO(aCarModelDetailOTO, BCnDataOriginType.APPLICATION);

		aCarModelDetailOTO.setCarModelId(null);
		aCarModelDetailOTO.setOriginType(aOriginType);
		aCarModelDetailOTO.setCarModelCode(null);
		aCarModelDetailOTO.setCarModelName(null);
		aCarModelDetailOTO.setActive(true);
		aCarModelDetailOTO.setCreatedByUserName(null);
		aCarModelDetailOTO.setCreatedAt(null);
		aCarModelDetailOTO.setChangedByUserName(null);
		aCarModelDetailOTO.setChangedAt(null);
		aCarModelDetailOTO.setUsed(false);
		aCarModelDetailOTO.setSignificant(null);
		aCarModelDetailOTO.setState(null);
		aCarModelDetailOTO.setCarModelType(aCarModelType);
		aCarModelDetailOTO.setChangeTimestamp(null);

		if (aCarModelEO != null) {
			aCarModelDetailOTO.setYear(aCarModelEO.getYear());
			aCarModelDetailOTO.setDescription(aCarModelEO.getCarModelDescription());
		}
		else {
			aCarModelDetailOTO.setYear(aYear);
			aCarModelDetailOTO.setDescription(null);
		}
		aCarModelDetailOTO.setDefaultCarModelVersionCode(null);
		BCiKeyValueOTO<BCcDataId, String> carLineKeyValueOTO = null;
		if (aExternalCarLineEO != null) {
			carLineKeyValueOTO = fillCarLineAttributeKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aExternalCarLineEO);
		}
		BCiKeyValueOTO<String, String> carUtilizationKeyValueOTO = resolveCarUtilizationKeyValueOTO(aCarModelEO, aCarModelAttributeDataMap);

		aCarModelDetailOTO.setCarLine(carLineKeyValueOTO);
		aCarModelDetailOTO.setCarUtilization(carUtilizationKeyValueOTO);

		BCnCarModelDefinitionType carModelDefinitionType =
				/* HPTASK simon.kohout 12.01.2023 15:33 temp default PSA definition, this can be removed when PL is reimplemented */
				aMandantEO != null
						? BCnCarModelDefinitionType.resolveCarModelDefinitionType(aMandantEO.getMandant())
						: null;
		//: BCnCarModelDefinitionType.PSA;
		aCarModelDetailOTO.setCarModelDefinitionType(carModelDefinitionType);

		aCarModelDetailOTO.setCarBody(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.BODY,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarDesign(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.DESIGN,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarEngine(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.ENGINE,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarGearBox(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.GEAR_BOX,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarCountry(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.COUNTRY,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarCustomerSegment(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.CUSTOMER_SEGMENT,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarModelYear(createCarModelYearAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.MODEL_YEAR,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarFuel(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.FUEL,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCommercialCarModel(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCommercialCarModelVersion(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL_VERSION,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setLogisticCarModelVersion(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.LOGISTIC_CAR_MODEL_VERSION,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarSerie(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.SERIE,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarSpecialSerie(createCarModelAttributeOTO(
				carModelDefinitionType,
				BCnCarModelAttributeType.SPECIAL_SERIE,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));

		aCarModelDetailOTO.setYearFieldPermissionLevel(aYearFieldPermissionLevel);
		aCarModelDetailOTO.setCarModelNameFieldPermissionLevel(aCarModelNameFieldPermissionLevel);
		aCarModelDetailOTO.setActiveFieldPermissionLevel(aActiveFieldPermissionLevel);
		aCarModelDetailOTO.setCarLineFieldPermissionLevel(aCarLineFieldPermissionLevel);
		aCarModelDetailOTO.setCarUtilizationFieldPermissionLevel(aCarUtilizationFieldPermissionLevel);
		aCarModelDetailOTO.setSignificantFieldPermissionLevel(BCnPermissionLevel.HIDDEN);
		aCarModelDetailOTO.setStateFieldPermissionLevel(BCnPermissionLevel.HIDDEN);
		aCarModelDetailOTO.setCarModelCopyingPermissionLevel(aCarModelCopyingPermissionLevel);
		aCarModelDetailOTO.setCarModelModificationPermissionLevel(aCarModelModificationPermissionLevel);
		aCarModelDetailOTO.setCarModelDeletionPermissionLevel(aCarModelDeletionPermissionLevel);
		aCarModelDetailOTO.setCarModelVersionListViewingPermissionLevel(aCarModelVersionListViewingPermissionLevel);
		aCarModelDetailOTO.setDefaultCarModelVersionModificationPermissionLevel(aDefaultCarModelVersionModificationPermissionLevel);
		aCarModelDetailOTO.setAffectedCarModelVersionCodesReportGenerationPermissionLevel(
				aAffectedCarModelVersionCodesReportGenerationPermissionLevel);
		aCarModelDetailOTO.setCarModelHistoryListViewingPermissionLevel(aCarModelHistoryListViewingPermissionLevel);

		return aCarModelDetailOTO;
	}

	private BCiKeyValueOTO<String, String> resolveCarUtilizationKeyValueOTO(
			BCiCarModelEO aCarModelEO,
			Map<BCnCarModelAttributeType, List<BCiCarModelAttributeData>> aCarModelAttributeDataMap) {

		BCiKeyValueOTO<String, String> carUtilizationKeyValueOTO = null;

		List<BCiCarModelAttributeData> carUtilizationDataList = aCarModelAttributeDataMap.get(BCnCarModelAttributeType.UTILIZATION);
		if (carUtilizationDataList != null && !carUtilizationDataList.isEmpty()) {
			if (carUtilizationDataList.size() > 1) {
				throw new BCxInvalidDataException("The have to be exactly one utilization attribute for [" + aCarModelEO.getCarModelId() + "]");
			}

			BCiCarModelAttributeData carModelAttributeData = carUtilizationDataList.get(0);

			BCcCarModelAttributeEO carModelAttributeEO = carModelAttributeData.getAttribute();
			if (!carModelAttributeEO.isIncluded()) {
				throw new BCxInvalidDataException("Car utilization attribute must be included [" + aCarModelEO.getCarModelId() + "]");
			}

			BCiExternalCarModelAttributeEO externalCarModelAttributeEO = carModelAttributeData.getExternalAttribute();
			carUtilizationKeyValueOTO = fillCarModelAttributeKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					carModelAttributeEO,
					externalCarModelAttributeEO);
		}

		return carUtilizationKeyValueOTO;
	}

	/**
	 * Fills {@link BCiCarModelAttributeOTO}
	 *
	 * @param aCarModelDefinitionType car model defition type
	 * @param aCarModelAttributeType car model attribute type
	 * @param aCarModelAttributeDataMap car model attribute data map
	 * @param aCarModelAttributeModificationPermissionLevel permission
	 * @return Filled TO
	 */
	private BCigdCarModelAttributeOTO createCarModelAttributeOTO(
			BCnCarModelDefinitionType aCarModelDefinitionType,
			BCnCarModelAttributeType aCarModelAttributeType,
			Map<BCnCarModelAttributeType, List<BCiCarModelAttributeData>> aCarModelAttributeDataMap,
			BCnPermissionLevel aCarModelAttributeModificationPermissionLevel) {

		boolean isAttributeSupported =
				aCarModelDefinitionType != null && aCarModelAttributeType.resolveIsSupportedCarModelAttribute(aCarModelDefinitionType);
		if (!isAttributeSupported) {
			return null;
		}

		return fillCarModelAttributeOTO(
				new BCcgdCarModelAttributeOTO(),
				aCarModelAttributeType,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel);
	}

	/**
	 * Fills {@link BCiCarModelAttributeOTO}
	 *
	 * @param aCarModelAttributeOTO TO to fill
	 * @param aCarModelAttributeType car model attribute type
	 * @param aCarModelAttributeDataMap car model attribute data map
	 * @param aCarModelAttributeModificationPermissionLevel permission
	 * @return Filled TO
	 */
	public BCigdCarModelAttributeOTO fillCarModelAttributeOTO(
			BCigdCarModelAttributeOTO aCarModelAttributeOTO,
			BCnCarModelAttributeType aCarModelAttributeType,
			Map<BCnCarModelAttributeType, List<BCiCarModelAttributeData>> aCarModelAttributeDataMap,
			BCnPermissionLevel aCarModelAttributeModificationPermissionLevel) {

		fillCommonCarModelAttributeOTO(aCarModelAttributeOTO, aCarModelAttributeType, aCarModelAttributeDataMap, e -> {

			BCcCarModelAttributeEO carModelAttributeEO = e.getAttribute();
			BCiExternalCarModelAttributeEO externalCarModelAttributeEO = e.getExternalAttribute();

			BCiKeyValueOTO<String, String> keyValueOTO = fillCarModelAttributeKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					carModelAttributeEO,
					externalCarModelAttributeEO);

			return keyValueOTO;
		}, aCarModelAttributeModificationPermissionLevel);

		return aCarModelAttributeOTO;
	}

	/**
	 * Fills {@link BCiCarModelYearAttributeOTO}
	 *
	 * @param aCarModelDefinitionType car model definition type
	 * @param aCarModelAttributeType attribute type
	 * @param aCarModelAttributeDataMap car model attribute data map
	 * @param aCarModelAttributeModificationPermissionLevel modification permission
	 * @return Filled TO
	 */
	public BCigdCarModelYearAttributeOTO createCarModelYearAttributeOTO(
			BCnCarModelDefinitionType aCarModelDefinitionType,
			BCnCarModelAttributeType aCarModelAttributeType,
			Map<BCnCarModelAttributeType, List<BCiCarModelAttributeData>> aCarModelAttributeDataMap,
			BCnPermissionLevel aCarModelAttributeModificationPermissionLevel) {

		boolean isAttributeSupported =
				aCarModelDefinitionType != null && aCarModelAttributeType.resolveIsSupportedCarModelAttribute(aCarModelDefinitionType);
		if (!isAttributeSupported) {
			return null;
		}

		return fillCarModelYearAttributeOTO(
				new BCcgdCarModelYearAttributeOTO(),
				aCarModelAttributeType,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel);

	}

	/**
	 * Fills {@link BCiCarModelYearAttributeOTO}
	 *
	 * @param aCarModelYearAttributeOTO TO to fill
	 * @param aCarModelAttributeType attribute type
	 * @param aCarModelAttributeDataMap car model attribute data map
	 * @param aCarModelAttributeModificationPermissionLevel modification permission
	 * @return Filled TO
	 */
	public BCigdCarModelYearAttributeOTO fillCarModelYearAttributeOTO(
			BCigdCarModelYearAttributeOTO aCarModelYearAttributeOTO,
			BCnCarModelAttributeType aCarModelAttributeType,
			Map<BCnCarModelAttributeType, List<BCiCarModelAttributeData>> aCarModelAttributeDataMap,
			BCnPermissionLevel aCarModelAttributeModificationPermissionLevel) {

		fillCommonCarModelAttributeOTO(
				aCarModelYearAttributeOTO,
				aCarModelAttributeType,
				aCarModelAttributeDataMap,
				e -> e.getAttribute().getValue(),
				aCarModelAttributeModificationPermissionLevel);

		return aCarModelYearAttributeOTO;

	}

	private <T> BCigdCommonCarModelAttributeOTO<T> fillCommonCarModelAttributeOTO(
			BCigdCommonCarModelAttributeOTO<T> aCommonCarModelAttributeOTO,
			BCnCarModelAttributeType aCarModelAttributeType,
			Map<BCnCarModelAttributeType, List<BCiCarModelAttributeData>> aCarModelAttributeDataMap,
			Function<BCiCarModelAttributeData, T> aValueConverterFunction,
			BCnPermissionLevel aCarModelAttributeModificationPermissionLevel) {

		Pair<BCnCarModelAttributeAssignmentType, List<T>> pair = resolveAttributeData(
				aCarModelAttributeType,
				aCarModelAttributeDataMap,
				aValueConverterFunction);

		aCommonCarModelAttributeOTO.setCarModelAttributeAssignmentType(
				pair.getLeft());
		aCommonCarModelAttributeOTO.setCarModelAttributeType(aCarModelAttributeType);
		aCommonCarModelAttributeOTO.setValueList(pair.getRight());
		aCommonCarModelAttributeOTO.setCarModelAttributeModificationPermissionLevel(aCarModelAttributeModificationPermissionLevel);

		return aCommonCarModelAttributeOTO;
	}

	private <T> Pair<BCnCarModelAttributeAssignmentType, List<T>> resolveAttributeData(
			BCnCarModelAttributeType aCarModelAttributeType,
			Map<BCnCarModelAttributeType, List<BCiCarModelAttributeData>> aCarModelAttributeDataMap,
			Function<BCiCarModelAttributeData, T> aValueConverterFunction) {

		List<BCiCarModelAttributeData> carModelAttributeDataList = aCarModelAttributeDataMap.getOrDefault(
				aCarModelAttributeType,
				Collections.emptyList());

		List<T> valueList = new ArrayList<>();
		BCnCarModelAttributeAssignmentType assignmentType = BCnCarModelAttributeAssignmentType.IGNORE;
		for (BCiCarModelAttributeData carModelAttributeData : carModelAttributeDataList) {
			BCcCarModelAttributeEO carModelAttributeEO = carModelAttributeData.getAttribute();

			if (carModelAttributeEO == null) {
				throw new IllegalArgumentException("Car model attribute cant be null!");
			}

			if (BCnCarModelAttributeAssignmentType.IGNORE.equals(assignmentType)) {
				assignmentType = resolveAssignmentType(carModelAttributeEO);
			}
			else if (!BCsObjectUtils.objectsEqual(assignmentType, resolveAssignmentType(carModelAttributeEO))) {
				throw new IllegalStateException(
						"Inconsistent car model attribute assignment type! [" + carModelAttributeEO.getCarModelAttributeId() + "]");
			}

			T value = aValueConverterFunction.apply(carModelAttributeData);
			valueList.add(value);
		}
		return Pair.of(assignmentType, valueList);
	}

	private BCnCarModelAttributeAssignmentType resolveAssignmentType(BCcCarModelAttributeEO aCarModelAttributeEO) {
		BCnCarModelAttributeAssignmentType carModelAttributeAssignType = aCarModelAttributeEO.isIncluded()
				? BCnCarModelAttributeAssignmentType.INCLUDE
				: BCnCarModelAttributeAssignmentType.EXCLUDE;

		return carModelAttributeAssignType;
	}

	/**
	 * Fills {@link BCiKeyValueOTO}
	 *
	 * @param aKeyValueOTO TO to fill
	 * @param aExternalCarLineEO external car line EO
	 * @return filled TO
	 */
	public BCigdKeyValueOTO<BCcDataId, String> fillCarLineAttributeKeyValueOTO(
			BCigdKeyValueOTO<BCcDataId, String> aKeyValueOTO,
			BCcExternalCarLineEO aExternalCarLineEO) {

		fillKeyValueOTO(
				aKeyValueOTO,
				aExternalCarLineEO.getExternalCarLineId(),
				BCsCommonUtils.resolveCarModelAttributeCodeAndName(
						aExternalCarLineEO.getAttributeCode(),
						aExternalCarLineEO.getAttributeName()));

		return aKeyValueOTO;
	}

	/**
	 * Fills {@link BCiKeyValueOTO}
	 *
	 * @param aKeyValueOTO TO to fill
	 * @param aExternalCarModelAttributeEO external car model attribute
	 * @return filled TO
	 */
	public BCigdKeyValueOTO<String, String> fillCarModelAttributeKeyValueOTO(
			BCigdKeyValueOTO<String, String> aKeyValueOTO,
			BCiExternalCarModelAttributeEO aExternalCarModelAttributeEO) {

		fillKeyValueOTO(
				aKeyValueOTO,
				aExternalCarModelAttributeEO.getAttributeCode(),
				BCsCommonUtils.resolveCarModelAttributeCodeAndName(
						aExternalCarModelAttributeEO.getAttributeCode(),
						aExternalCarModelAttributeEO.getAttributeName()));

		return aKeyValueOTO;
	}

	/**
	 * Fills {@link BCiKeyValueOTO}
	 *
	 * @param aKeyValueOTO TO to fill
	 * @param aCarModelAttributeEO the car model attribute EO
	 * @param aExternalCarModelAttributeEO external car model attribute EO
	 * @return filled TO
	 */
	public BCigdKeyValueOTO<String, String> fillCarModelAttributeKeyValueOTO(
			BCigdKeyValueOTO<String, String> aKeyValueOTO,
			BCcCarModelAttributeEO aCarModelAttributeEO,
			BCiExternalCarModelAttributeEO aExternalCarModelAttributeEO) {

		fillKeyValueOTO(
				aKeyValueOTO,
				aCarModelAttributeEO.getValue(),
				aExternalCarModelAttributeEO != null
						? BCsCommonUtils.resolveCarModelAttributeCodeAndName(
						aExternalCarModelAttributeEO.getAttributeCode(),
						aExternalCarModelAttributeEO.getAttributeName())
						: aCarModelAttributeEO.getValue()
		);

		return aKeyValueOTO;
	}

	/**
	 * Fills {@link BCiCarModelModificationResultOTO}
	 *
	 * @param aCarModelModificationResultOTO TO to fill
	 * @param aSuccess success
	 * @param aCarModelUsedInProtocolBaseConditions car model used in contracts flag
	 * @param aIsCarModelDefinitionReduced is car model definition reduced
	 * @param aProtocolBaseConditionCount customer contract count
	 * @param aProtocolCount car bonus application count
	 * @return Filled TO
	 */
	public BCigdCarModelModificationResultOTO fillCarModelModificationResultOTO(
			BCigdCarModelModificationResultOTO aCarModelModificationResultOTO,
			boolean aSuccess,
			boolean aCarModelUsedInProtocolBaseConditions,
			boolean aIsCarModelDefinitionReduced,
			Integer aProtocolBaseConditionCount,
			Integer aProtocolCount) {

		aCarModelModificationResultOTO.setSuccess(aSuccess);
		aCarModelModificationResultOTO.setCarModelUsedInProtocolBaseConditions(aCarModelUsedInProtocolBaseConditions);
		aCarModelModificationResultOTO.setCarModelDefinitionReduced(aIsCarModelDefinitionReduced);
		aCarModelModificationResultOTO.setProtocolBaseConditionCount(aProtocolBaseConditionCount);
		aCarModelModificationResultOTO.setProtocolCount(aProtocolCount);

		return aCarModelModificationResultOTO;
	}

	/**
	 * Fills {@link BCiCarModelVersionListDetailOTO}
	 *
	 * @param aCarModelVersionListDetailOTO TO to fill
	 * @param aCarModelEO car model EO
	 * @param aExternalCarLineEO external car line EO
	 * @param aDefaultCarModelVersionEO default car model version EO
	 * @param aDefaultCarModelVersionModificationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdCarModelVersionListDetailOTO fillCarModelVersionListDetailOTO(
			BCigdCarModelVersionListDetailOTO aCarModelVersionListDetailOTO,
			BCiCarModelEO aCarModelEO,
			BCcExternalCarLineEO aExternalCarLineEO,
			BCcCarModelVersionEO aDefaultCarModelVersionEO,
			BCnPermissionLevel aDefaultCarModelVersionModificationPermissionLevel) {

		aCarModelVersionListDetailOTO.setCarModelId(aCarModelEO.getCarModelId());
		aCarModelVersionListDetailOTO.setCarModelCode(aCarModelEO.getCarModelCode());
		aCarModelVersionListDetailOTO.setCarModelName(aCarModelEO.getCarModelName());
		aCarModelVersionListDetailOTO.setCarModelDefinitionType(aCarModelEO.getCarModelDefinitionType());
		aCarModelVersionListDetailOTO.setCarLineName(aExternalCarLineEO == null ? null : aExternalCarLineEO.getCarLineName());
		aCarModelVersionListDetailOTO.setCurrentDefaultCarModelVersionCode(getValueOrNull(
				aDefaultCarModelVersionEO,
				aCarModelVersionEO -> aCarModelVersionEO.getExternalCarModelVersion().getCarModelVersionCode()));
		aCarModelVersionListDetailOTO.setCurrentCarModelVersionName(getValueOrNull(
				aDefaultCarModelVersionEO,
				aCarModelVersionEO -> aCarModelVersionEO.getExternalCarModelVersion().getCarModelVersionName()));

		BCnPermissionLevel defaultCarModelVersionDeselectionPermissionLevel;
		if (BCnPermissionLevel.ENABLED.equals(aDefaultCarModelVersionModificationPermissionLevel)) {
			defaultCarModelVersionDeselectionPermissionLevel =
					aDefaultCarModelVersionEO != null ? aDefaultCarModelVersionModificationPermissionLevel : BCnPermissionLevel.DISABLED;
		}
		else {
			defaultCarModelVersionDeselectionPermissionLevel = aDefaultCarModelVersionModificationPermissionLevel;
		}

		aCarModelVersionListDetailOTO.setDefaultCarModelVersionSelectionPermissionLevel(aDefaultCarModelVersionModificationPermissionLevel);
		aCarModelVersionListDetailOTO.setDefaultCarModelVersionDeselectionPermissionLevel(defaultCarModelVersionDeselectionPermissionLevel);
		aCarModelVersionListDetailOTO.setDefaultCarModelVersionModificationPermissionLevel(
				aDefaultCarModelVersionModificationPermissionLevel);

		return aCarModelVersionListDetailOTO;
	}

	/**
	 * Fills {@link BCiCarModelVersionBrowseViewOTO}
	 *
	 * @param aCarModelVersionBrowseViewOTO TO to fill
	 * @param aDataList data list
	 * @param aTotalCount count
	 * @param aCarModelVersionListExportPermissionLevel export permission
	 * @return filled TO
	 */
	public BCigdCarModelVersionBrowseViewOTO fillCarModelVersionBrowseViewOTO(
			BCigdCarModelVersionBrowseViewOTO aCarModelVersionBrowseViewOTO,
			List<BCiCarModelVersionItemOTO> aDataList,
			Long aTotalCount,
			BCnPermissionLevel aCarModelVersionListExportPermissionLevel) {

		fillBaseDataList(aCarModelVersionBrowseViewOTO, aDataList, aTotalCount);

		aCarModelVersionBrowseViewOTO.setCarModelVersionListExportPermissionLevel(aCarModelVersionListExportPermissionLevel);

		return aCarModelVersionBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiAffectedCarModelVersionCodesReportDataOTO}
	 *
	 * @param aAffectedCarModelVersionCodesReportDataOTO TO to fill
	 * @param aCarModelEO car model EO
	 * @param aReportItemList report item list
	 * @return Filled TO
	 */
	public BCigdAffectedCarModelVersionCodesReportDataOTO fillAffectedCarModelVersionCodesReportDataOTO(
			BCigdAffectedCarModelVersionCodesReportDataOTO aAffectedCarModelVersionCodesReportDataOTO,
			BCcCarModelEO aCarModelEO,
			List<BCiAffectedCarModelVersionCodesReportItemOTO> aReportItemList) {

		aAffectedCarModelVersionCodesReportDataOTO.setCarModelCode(aCarModelEO.getCarModelCode());
		aAffectedCarModelVersionCodesReportDataOTO.setCarModelName(aCarModelEO.getCarModelName());
		aAffectedCarModelVersionCodesReportDataOTO.setReportItemList(aReportItemList);

		return aAffectedCarModelVersionCodesReportDataOTO;
	}

	/**
	 * Fills {@link BCiAffectedCarModelVersionCodesReportItemOTO}
	 *
	 * @param aAffectedCarModelVersionCodesReportItemOTO TO to fill
	 * @param aExternalCarModelVersionEO car model version EO
	 * @return filled TO
	 */
	public BCigdAffectedCarModelVersionCodesReportItemOTO fillAffectedCarModelVersionCodesReportItemOTO(
			BCigdAffectedCarModelVersionCodesReportItemOTO aAffectedCarModelVersionCodesReportItemOTO,
			BCcExternalCarModelVersionEO aExternalCarModelVersionEO) {

		aAffectedCarModelVersionCodesReportItemOTO.setCarModelVersionCode(aExternalCarModelVersionEO.getCarModelVersionCode());
		aAffectedCarModelVersionCodesReportItemOTO.setCarLineCode(aExternalCarModelVersionEO.getCarLineCode());
		aAffectedCarModelVersionCodesReportItemOTO.setCarBodyCode(aExternalCarModelVersionEO.getCarBodyCode());
		aAffectedCarModelVersionCodesReportItemOTO.setCarDesignCode(aExternalCarModelVersionEO.getCarDesignCode());
		aAffectedCarModelVersionCodesReportItemOTO.setCarEngineCode(aExternalCarModelVersionEO.getCarEngineCode());
		aAffectedCarModelVersionCodesReportItemOTO.setCarGearBoxCode(aExternalCarModelVersionEO.getCarGearBoxCode());
		aAffectedCarModelVersionCodesReportItemOTO.setCarCountryCode(aExternalCarModelVersionEO.getCarCountryCode());
		aAffectedCarModelVersionCodesReportItemOTO.setCarCustomerSegmentCode(aExternalCarModelVersionEO.getCarCustomerSegmentCode());
		aAffectedCarModelVersionCodesReportItemOTO.setCarModelYearCode(aExternalCarModelVersionEO.getCarModelYearCode());
		aAffectedCarModelVersionCodesReportItemOTO.setCarModelYearVersionCode(aExternalCarModelVersionEO.getCarModelYearVersionCode());
		aAffectedCarModelVersionCodesReportItemOTO.setCarUtilizationCode(aExternalCarModelVersionEO.getCarUtilizationCode());
		aAffectedCarModelVersionCodesReportItemOTO.setCarFuelCode(aExternalCarModelVersionEO.getCarFuelCode());
		aAffectedCarModelVersionCodesReportItemOTO.setCarTaxCode(aExternalCarModelVersionEO.getCarTaxCode());
		aAffectedCarModelVersionCodesReportItemOTO.setCarModelVersionName(aExternalCarModelVersionEO.getCarModelVersionName());
		aAffectedCarModelVersionCodesReportItemOTO.setState(aExternalCarModelVersionEO.getState());

		return aAffectedCarModelVersionCodesReportItemOTO;
	}

	/**
	 * Fills car model ITO
	 *
	 * @param aCarModelITO car model ITO
	 * @param aExternalCarLineEO external car line
	 * @param aCarModelTransactionEO car model transaction
	 * @param aCarModelAttributeDataMap car model attribute data map
	 * @return car model ITO
	 */
	public BCigdCarModelITO fillCarModelITO(
			BCigdCarModelITO aCarModelITO,
			BCcExternalCarLineEO aExternalCarLineEO,
			BCcCarModelTransactionEO aCarModelTransactionEO,
			Map<BCnCarModelAttributeType, List<BCiCarModelAttributeData>> aCarModelAttributeDataMap) {

		BCiKeyValueOTO<String, String> carUtilizationKeyValueOTO = resolveCarUtilizationKeyValueOTO(
				aCarModelTransactionEO,
				aCarModelAttributeDataMap);

		aCarModelITO.setCarLineId(aExternalCarLineEO != null ? aExternalCarLineEO.getExternalCarLineId() : null);
		aCarModelITO.setCarUtilization(carUtilizationKeyValueOTO != null ? carUtilizationKeyValueOTO.getId() : null);
		aCarModelITO.setYear(aCarModelTransactionEO.getYear());
		aCarModelITO.setCarModelName(aCarModelTransactionEO.getCarModelName());
		aCarModelITO.setActive(aCarModelTransactionEO.isActive());
		aCarModelITO.setDescription(aCarModelTransactionEO.getCarModelDescription());

		aCarModelITO.setCarBody(fillCarModelAttributeITO(
				new BCcgdCarModelAttributeITO(),
				BCnCarModelAttributeType.BODY,
				aCarModelAttributeDataMap));
		aCarModelITO.setCarDesign(fillCarModelAttributeITO(
				new BCcgdCarModelAttributeITO(),
				BCnCarModelAttributeType.DESIGN,
				aCarModelAttributeDataMap));
		aCarModelITO.setCarEngine(fillCarModelAttributeITO(
				new BCcgdCarModelAttributeITO(),
				BCnCarModelAttributeType.ENGINE,
				aCarModelAttributeDataMap));
		aCarModelITO.setCarGearBox(fillCarModelAttributeITO(
				new BCcgdCarModelAttributeITO(),
				BCnCarModelAttributeType.GEAR_BOX,
				aCarModelAttributeDataMap));
		aCarModelITO.setCarCountry(fillCarModelAttributeITO(
				new BCcgdCarModelAttributeITO(),
				BCnCarModelAttributeType.COUNTRY,
				aCarModelAttributeDataMap));
		aCarModelITO.setCarCustomerSegment(fillCarModelAttributeITO(
				new BCcgdCarModelAttributeITO(),
				BCnCarModelAttributeType.CUSTOMER_SEGMENT,
				aCarModelAttributeDataMap));
		aCarModelITO.setCarModelYear(fillCarModelAttributeITO(
				new BCcgdCarModelAttributeITO(),
				BCnCarModelAttributeType.MODEL_YEAR,
				aCarModelAttributeDataMap));
		aCarModelITO.setCarFuel(fillCarModelAttributeITO(
				new BCcgdCarModelAttributeITO(),
				BCnCarModelAttributeType.FUEL,
				aCarModelAttributeDataMap));
		aCarModelITO.setCommercialCarModel(fillCarModelAttributeITO(
				new BCcgdCarModelAttributeITO(),
				BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL,
				aCarModelAttributeDataMap));
		aCarModelITO.setCommercialCarModelVersion(fillCarModelAttributeITO(
				new BCcgdCarModelAttributeITO(),
				BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL_VERSION,
				aCarModelAttributeDataMap));
		aCarModelITO.setLogisticCarModelVersion(fillCarModelAttributeITO(
				new BCcgdCarModelAttributeITO(),
				BCnCarModelAttributeType.LOGISTIC_CAR_MODEL_VERSION,
				aCarModelAttributeDataMap));
		aCarModelITO.setCarSerie(fillCarModelAttributeITO(
				new BCcgdCarModelAttributeITO(),
				BCnCarModelAttributeType.SERIE,
				aCarModelAttributeDataMap));
		aCarModelITO.setCarSpecialSerie(fillCarModelAttributeITO(
				new BCcgdCarModelAttributeITO(),
				BCnCarModelAttributeType.SPECIAL_SERIE,
				aCarModelAttributeDataMap));

		return aCarModelITO;
	}

	private BCigdCarModelAttributeITO fillCarModelAttributeITO(
			BCigdCarModelAttributeITO aCarModelAttributeITO,
			BCnCarModelAttributeType aCarModelAttributeType,
			Map<BCnCarModelAttributeType, List<BCiCarModelAttributeData>> aCarModelAttributeDataMap) {

		Pair<BCnCarModelAttributeAssignmentType, List<String>> pair = resolveAttributeData(
				aCarModelAttributeType,
				aCarModelAttributeDataMap,
				aCarModelAttributeData -> aCarModelAttributeData.getAttribute().getValue());

		aCarModelAttributeITO.setCarModelAttributeAssignmentType(pair.getLeft());
		aCarModelAttributeITO.setValueList(pair.getRight());

		return aCarModelAttributeITO;
	}

	/* CAP reference */

	/**
	 * Fills {@link BCiCapReferenceBrowseViewOTO}
	 *
	 * @param aCapReferenceBrowseViewOTO TO to fill
	 * @param aDataList data of the user list
	 * @param aTotalCount total count
	 * @param aCapReferenceListExportPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdCapReferenceBrowseViewOTO fillCapReferenceBrowseViewOTO(
			BCigdCapReferenceBrowseViewOTO aCapReferenceBrowseViewOTO,
			List<BCiCapReferenceItemOTO> aDataList,
			Long aTotalCount,
			BCnPermissionLevel aCapReferenceListExportPermissionLevel) {

		fillBaseDataList(aCapReferenceBrowseViewOTO, aDataList, aTotalCount);

		aCapReferenceBrowseViewOTO.setCapReferenceListExportPermissionLevel(aCapReferenceListExportPermissionLevel);

		return aCapReferenceBrowseViewOTO;
	}

	/**
	 * Fills {@link BCigdCapReferenceDetailOTO}
	 *
	 * @param aCapReferenceDetailOTO TO to fill
	 * @param aExternalCarModelVersionEO external car model version entity object
	 * @param aMarketFieldPermissionLevel permission level
	 * @param aMandantFieldPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdCapReferenceDetailOTO fillCapReferenceDetailOTO(
			BCigdCapReferenceDetailOTO aCapReferenceDetailOTO,
			BCcExternalCarModelVersionEO aExternalCarModelVersionEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aCapReferenceDetailOTO, aExternalCarModelVersionEO, aMarketFieldPermissionLevel, aMandantFieldPermissionLevel);

		BCcExternalCapReferenceEO externalCapReferenceEO = aExternalCarModelVersionEO.getExternalCapReference();

		aCapReferenceDetailOTO.setExternalCarModelVersionId(aExternalCarModelVersionEO.getExternalCarModelVersionId());
		aCapReferenceDetailOTO.setCarModelVersionCode(aExternalCarModelVersionEO.getCarModelVersionCode());
		aCapReferenceDetailOTO.setState(aExternalCarModelVersionEO.getState());
		aCapReferenceDetailOTO.setCapIdent(getValueOrNull(externalCapReferenceEO, BCcExternalCapReferenceEO::getCapIdent));
		aCapReferenceDetailOTO.setCapCode(getValueOrNull(externalCapReferenceEO, BCcExternalCapReferenceEO::getCapCode));
		aCapReferenceDetailOTO.setCapReferenceEffectiveDate(aExternalCarModelVersionEO.getExternalCapReferenceEffectiveDate());
		aCapReferenceDetailOTO.setCapModelDescription(getValueOrNull(
				externalCapReferenceEO,
				BCcExternalCapReferenceEO::getCapModelDescription));
		aCapReferenceDetailOTO.setDerivativeDescription(getValueOrNull(
				externalCapReferenceEO,
				BCcExternalCapReferenceEO::getDerivativeDescription));
		aCapReferenceDetailOTO.setLatestCarModelYear(getValueOrNull(externalCapReferenceEO, BCcExternalCapReferenceEO::getLatestCarModelYear));

		return aCapReferenceDetailOTO;
	}

}