package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelSetItemOTO;
import com.bcpraha.prj.psafs.bl.facade.car.BCiCarModelAttributeData;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelAttributeCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelAttributeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelSetMemberItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelYearAttributeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelAttributeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetMemberItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelYearAttributeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelAttributeCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelAttributeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelSetBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelSetDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelSetMemberItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelSetValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelYearAttributeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCommonCarModelAttributeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCnCarModelAttributeAssignmentType;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiAffectedLcdvCodesReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiAffectedLcdvCodesReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCigdAffectedLcdvCodesReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCigdAffectedLcdvCodesReportItemOTO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCiExternalCarModelAttributeEO;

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
	 * @param aCarModelSetConditionTemplateGenerationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdCarModelSetBrowseViewOTO fillCarModelSetBrowseViewOTO(
			BCigdCarModelSetBrowseViewOTO aCarModelSetBrowseViewOTO,
			List<BCiCarModelSetItemOTO> aDataList,
			Long aTotalCount,
			BCnPermissionLevel aCarModelSetListExportPermissionLevel,
			BCnPermissionLevel aCarModelSetCreationPermissionLevel,
			BCnPermissionLevel aCarModelSetConditionTemplateGenerationPermissionLevel) {

		fillBaseDataList(aCarModelSetBrowseViewOTO, aDataList, aTotalCount);

		aCarModelSetBrowseViewOTO.setCarModelSetCreationPermissionLevel(aCarModelSetCreationPermissionLevel);
		aCarModelSetBrowseViewOTO.setCarModelSetListExportPermissionLevel(aCarModelSetListExportPermissionLevel);
		aCarModelSetBrowseViewOTO.setCarModelSetConditionTemplateGenerationPermissionLevel(
				aCarModelSetConditionTemplateGenerationPermissionLevel);

		return aCarModelSetBrowseViewOTO;
	}

	/**
	 * Fills {@link BCigdCarModelSetDetailOTO}
	 *
	 * @param aCarModelSetDetailOTO TO to fill
	 * @param aCarModelSetEO car model set entity object
	 * @param aIsCarModelSetUsed is car model set used
	 * @param aCarModelSetCopyingPermissionLevel car model set copying permission level
	 * @param aCarModelSetModificationPermissionLevel modification permission level
	 * @param aCarModelSetDeletionPermissionLevel deletion permission level
	 * @param aCarModelSetConditionTemplateGenerationPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdCarModelSetDetailOTO fillCarModelSetDetailOTO(
			BCigdCarModelSetDetailOTO aCarModelSetDetailOTO,
			BCcCarModelSetEO aCarModelSetEO,
			boolean aIsCarModelSetUsed,
			BCnPermissionLevel aCarModelSetCopyingPermissionLevel,
			BCnPermissionLevel aCarModelSetModificationPermissionLevel,
			BCnPermissionLevel aCarModelSetDeletionPermissionLevel,
			BCnPermissionLevel aCarModelSetConditionTemplateGenerationPermissionLevel) {

		AtomicInteger orderInt = new AtomicInteger(1);
		List<BCiCarModelSetMemberItemOTO> carModelSetMemberItemList = aCarModelSetEO.getCarModelSetItemCollection().stream()
				.map((aCarModelSetItemEO) -> fillCarModelSetMemberItemOTO(
						new BCcgdCarModelSetMemberItemOTO(),
						aCarModelSetItemEO.getCarModel(),
						orderInt.getAndSet(orderInt.get() + 1)))
				.collect(Collectors.toList());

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
		aCarModelSetDetailOTO.setChangeTimestamp(aCarModelSetEO.getChangeTimestamp());
		aCarModelSetDetailOTO.setCreatedByUserName(resolveDisplayName(aCarModelSetEO.getCreatedBy()));
		aCarModelSetDetailOTO.setChangedByUserName(resolveDisplayName(aCarModelSetEO.getChangedBy()));

		aCarModelSetDetailOTO.setCarModelList(carModelSetMemberItemList);

		aCarModelSetDetailOTO.setCarModelSetCopyingPermissionLevel(aCarModelSetCopyingPermissionLevel);
		aCarModelSetDetailOTO.setCarModelSetModificationPermissionLevel(aCarModelSetModificationPermissionLevel);
		aCarModelSetDetailOTO.setCarModelSetDeletionPermissionLevel(aCarModelSetDeletionPermissionLevel);
		aCarModelSetDetailOTO.setCarModelSetConditionTemplateGenerationPermissionLevel(aCarModelSetConditionTemplateGenerationPermissionLevel);

		return aCarModelSetDetailOTO;
	}

	/**
	 * Fills {@link BCigdCarModelSetDetailOTO}
	 *
	 * @param aCarModelSetDetailOTO TO to fill
	 * @param aCarModelSetEO the car model set
	 * @param aYear default year value
	 * @param aCarModelSetCopyingPermissionLevel car model set copying permission level
	 * @param aCarModelSetModificationPermissionLevel car model set modification permission level
	 * @param aCarModelSetDeletionPermissionLevel car model set deletion permission level
	 * @param aCarModelSetConditionTemplateGenerationPermissionLevel permission
	 * @return Filled TO
	 */
	public BCigdCarModelSetDetailOTO fillCarModelSetDetailOTOForNew(
			BCigdCarModelSetDetailOTO aCarModelSetDetailOTO,
			BCcCarModelSetEO aCarModelSetEO,
			Integer aYear,
			BCnPermissionLevel aCarModelSetCopyingPermissionLevel,
			BCnPermissionLevel aCarModelSetModificationPermissionLevel,
			BCnPermissionLevel aCarModelSetDeletionPermissionLevel,
			BCnPermissionLevel aCarModelSetConditionTemplateGenerationPermissionLevel) {

		aCarModelSetDetailOTO.setCarModelSetId(null);
		aCarModelSetDetailOTO.setCarModelSetCode(null);
		aCarModelSetDetailOTO.setCarModelSetName(null);
		aCarModelSetDetailOTO.setCarModelSetType(BCnCarModelType.MANUAL);

		aCarModelSetDetailOTO.setActive(true);
		aCarModelSetDetailOTO.setUsed(false);
		aCarModelSetDetailOTO.setChangeTimestamp(null);
		aCarModelSetDetailOTO.setCreatedByUserName(null);
		aCarModelSetDetailOTO.setCreatedAt(null);
		aCarModelSetDetailOTO.setChangedByUserName(null);
		aCarModelSetDetailOTO.setChangedAt(null);

		if (aCarModelSetEO != null) {
			AtomicInteger orderInt = new AtomicInteger(1);
			List<BCiCarModelSetMemberItemOTO> carModelSetMemberItemList = aCarModelSetEO.getCarModelSetItemCollection().stream()
					.map((aCarModelSetItemEO) -> fillCarModelSetMemberItemOTO(
							new BCcgdCarModelSetMemberItemOTO(),
							aCarModelSetItemEO.getCarModel(),
							orderInt.getAndSet(orderInt.get() + 1)))
					.collect(Collectors.toList());

			aCarModelSetDetailOTO.setDescription(aCarModelSetEO.getCarModelSetDescription());
			aCarModelSetDetailOTO.setYear(aCarModelSetEO.getYear());
			aCarModelSetDetailOTO.setCarModelList(carModelSetMemberItemList);
		}
		else {
			aCarModelSetDetailOTO.setDescription(null);
			aCarModelSetDetailOTO.setYear(null);
			aCarModelSetDetailOTO.setCarModelList(Collections.emptyList());
		}

		aCarModelSetDetailOTO.setCarModelSetCopyingPermissionLevel(aCarModelSetCopyingPermissionLevel);
		aCarModelSetDetailOTO.setCarModelSetModificationPermissionLevel(aCarModelSetModificationPermissionLevel);
		aCarModelSetDetailOTO.setCarModelSetDeletionPermissionLevel(aCarModelSetDeletionPermissionLevel);
		aCarModelSetDetailOTO.setCarModelSetConditionTemplateGenerationPermissionLevel(aCarModelSetConditionTemplateGenerationPermissionLevel);

		return aCarModelSetDetailOTO;
	}

	/**
	 * Fills {@link BCigdCarModelSetDetailOTO}
	 *
	 * @param aCarModelSetMemberItemOTO TO to fill
	 * @param aCarModelEO car model EO
	 * @param aSortOrder sort order
	 * @return Filled TO
	 */

	public BCigdCarModelSetMemberItemOTO fillCarModelSetMemberItemOTO(
			BCigdCarModelSetMemberItemOTO aCarModelSetMemberItemOTO,
			BCcCarModelEO aCarModelEO,
			Integer aSortOrder) {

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

	/* Car Model */

	/**
	 * Fills {@link BCiCarModelBrowseViewOTO}
	 *
	 * @param aCarModelBrowseViewOTO TO to fill
	 * @param aDataList data of the user list
	 * @param aTotalCount total count
	 * @param aCarModelListExportPermissionLevel permission level
	 * @param aCarModelCreationPermissionLevel permission level
	 * @param aAffectedLcdvCodesReportGenerationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdCarModelBrowseViewOTO fillCarModelBrowseViewOTO(
			BCigdCarModelBrowseViewOTO aCarModelBrowseViewOTO,
			List<BCiCarModelItemOTO> aDataList,
			Long aTotalCount,
			BCnPermissionLevel aCarModelListExportPermissionLevel,
			BCnPermissionLevel aCarModelCreationPermissionLevel,
			BCnPermissionLevel aAffectedLcdvCodesReportGenerationPermissionLevel) {

		fillBaseDataList(aCarModelBrowseViewOTO, aDataList, aTotalCount);

		aCarModelBrowseViewOTO.setCarModelCreationPermissionLevel(aCarModelCreationPermissionLevel);
		aCarModelBrowseViewOTO.setCarModelListExportPermissionLevel(aCarModelListExportPermissionLevel);
		aCarModelBrowseViewOTO.setAffectedLcdvCodesReportGenerationPermissionLevel(aAffectedLcdvCodesReportGenerationPermissionLevel);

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

		aCarModelItemOTO.setLcdvCode(aCarModelFlatItemOTO.getLcdvCode());
		// the lcdv code is visible only for specific car models
		aCarModelItemOTO.setLcdvCodeVisible(aCarModelFlatItemOTO.isSpecificCarModel());

		aCarModelItemOTO.setCreatedByUserName(aCarModelFlatItemOTO.getCreatedByUserName());
		aCarModelItemOTO.setCreatedAt(aCarModelFlatItemOTO.getCreatedAt());
		aCarModelItemOTO.setCarModelType(aCarModelFlatItemOTO.getCarModelType());
		aCarModelItemOTO.setChangedByUserName(aCarModelFlatItemOTO.getChangedByUserName());
		aCarModelItemOTO.setChangedAt(aCarModelFlatItemOTO.getChangedAt());

		return aCarModelItemOTO;
	}

	/**
	 * Fills {@link BCigdCarModelDetailOTO}
	 *
	 * @param aCarModelDetailOTO TO to fill
	 * @param aCarModelEO car model entity object
	 * @param aExternalCarLineEO the external car line
	 * @param aIsCarModelUsed is car model used
	 * @param aCarModelAttributeDataMap car model attribute data map
	 * @param aCarModelCopyingPermissionLevel car model copying permission level
	 * @param aCarModelModificationPermissionLevel modification permission level
	 * @param aCarModelDeletionPermissionLevel deletion permission level
	 * @param aAffectedLcdvCodesReportGenerationPermissionLevel permission level
	 * @param aCarModelAttributeModificationPermissionLevel car model attribute modification permission level
	 * @return Filled TO
	 */
	public BCigdCarModelDetailOTO fillCarModelDetailOTO(
			BCigdCarModelDetailOTO aCarModelDetailOTO,
			BCcCarModelEO aCarModelEO,
			BCcExternalCarLineEO aExternalCarLineEO,
			boolean aIsCarModelUsed,
			Map<BCnCarModelAttributeType, List<BCiCarModelAttributeData>> aCarModelAttributeDataMap,
			BCnPermissionLevel aCarModelCopyingPermissionLevel,
			BCnPermissionLevel aCarModelModificationPermissionLevel,
			BCnPermissionLevel aCarModelDeletionPermissionLevel,
			BCnPermissionLevel aAffectedLcdvCodesReportGenerationPermissionLevel,
			BCnPermissionLevel aCarModelAttributeModificationPermissionLevel) {

		aCarModelDetailOTO.setCarModelId(aCarModelEO.getCarModelId());
		aCarModelDetailOTO.setYear(aCarModelEO.getYear());
		aCarModelDetailOTO.setCarModelCode(aCarModelEO.getCarModelCode());
		aCarModelDetailOTO.setCarModelName(aCarModelEO.getCarModelName());
		aCarModelDetailOTO.setDescription(aCarModelEO.getCarModelDescription());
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

		BCiKeyValueOTO<BCcDataId, String> carLineKeyValueOTO = null;
		if (aExternalCarLineEO != null) {
			carLineKeyValueOTO = fillCarLineAttributeKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aExternalCarLineEO);
		}

		BCiKeyValueOTO<String, String> carUtilizationKeyValueOTO = resolveCarUtilizationKeyValueOTO(aCarModelEO, aCarModelAttributeDataMap);

		aCarModelDetailOTO.setCarLine(carLineKeyValueOTO);
		aCarModelDetailOTO.setCarUtilization(carUtilizationKeyValueOTO);
		aCarModelDetailOTO.setCarBody(fillCarModelAttributeOTO(
				new BCcgdCarModelAttributeOTO(),
				BCnCarModelAttributeType.BODY,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarDesign(fillCarModelAttributeOTO(
				new BCcgdCarModelAttributeOTO(),
				BCnCarModelAttributeType.DESIGN,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarEngine(fillCarModelAttributeOTO(
				new BCcgdCarModelAttributeOTO(),
				BCnCarModelAttributeType.ENGINE,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarGearBox(fillCarModelAttributeOTO(
				new BCcgdCarModelAttributeOTO(),
				BCnCarModelAttributeType.GEAR_BOX,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarCountry(fillCarModelAttributeOTO(
				new BCcgdCarModelAttributeOTO(),
				BCnCarModelAttributeType.COUNTRY,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarCustomerSegment(fillCarModelAttributeOTO(
				new BCcgdCarModelAttributeOTO(),
				BCnCarModelAttributeType.CUSTOMER_SEGMENT,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarModelYear(fillCarModelYearAttributeOTO(
				new BCcgdCarModelYearAttributeOTO(),
				BCnCarModelAttributeType.MODEL_YEAR,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarFuel(fillCarModelAttributeOTO(
				new BCcgdCarModelAttributeOTO(),
				BCnCarModelAttributeType.FUEL,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));

		if (aCarModelEO.isSpecificCarModel()) {
			aCarModelDetailOTO.setSignificantFieldViewingPermissionLevel(BCnPermissionLevel.ENABLED);
			aCarModelDetailOTO.setStateFieldViewingPermissionLevel(BCnPermissionLevel.ENABLED);
		}
		else {
			aCarModelDetailOTO.setSignificantFieldViewingPermissionLevel(BCnPermissionLevel.HIDDEN);
			aCarModelDetailOTO.setStateFieldViewingPermissionLevel(BCnPermissionLevel.HIDDEN);
		}

		aCarModelDetailOTO.setCarModelCopyingPermissionLevel(aCarModelCopyingPermissionLevel);
		aCarModelDetailOTO.setCarModelModificationPermissionLevel(aCarModelModificationPermissionLevel);
		aCarModelDetailOTO.setCarModelDeletionPermissionLevel(aCarModelDeletionPermissionLevel);
		aCarModelDetailOTO.setAffectedLcdvCodesReportGenerationPermissionLevel(aAffectedLcdvCodesReportGenerationPermissionLevel);

		return aCarModelDetailOTO;
	}

	/**
	 * Fills {@link BCigdCarModelDetailOTO}
	 *
	 * @param aCarModelDetailOTO TO to fill
	 * @param aCarModelType car model type
	 * @param aCarModelEO the car model
	 * @param aExternalCarLineEO the car line
	 * @param aCarModelAttributeDataMap the car model attribute map
	 * @param aYear Default year value
	 * @param aCarModelCopyingPermissionLevel car model copying permission level
	 * @param aCarModelModificationPermissionLevel car model modification permission level
	 * @param aCarModelDeletionPermissionLevel car model deletion permission level
	 * @param aAffectedLcdvCodesReportGenerationPermissionLevel permission level
	 * @param aCarModelAttributeModificationPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdCarModelDetailOTO fillCarModelDetailOTOForNew(
			BCigdCarModelDetailOTO aCarModelDetailOTO,
			BCnCarModelType aCarModelType,
			BCcCarModelEO aCarModelEO,
			BCcExternalCarLineEO aExternalCarLineEO,
			Map<BCnCarModelAttributeType, List<BCiCarModelAttributeData>> aCarModelAttributeDataMap,
			Integer aYear,
			BCnPermissionLevel aCarModelCopyingPermissionLevel,
			BCnPermissionLevel aCarModelModificationPermissionLevel,
			BCnPermissionLevel aCarModelDeletionPermissionLevel,
			BCnPermissionLevel aAffectedLcdvCodesReportGenerationPermissionLevel,
			BCnPermissionLevel aCarModelAttributeModificationPermissionLevel) {

		aCarModelDetailOTO.setCarModelId(null);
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

		BCiKeyValueOTO<BCcDataId, String> carLineKeyValueOTO = null;
		if (aExternalCarLineEO != null) {
			carLineKeyValueOTO = fillCarLineAttributeKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aExternalCarLineEO);
		}
		BCiKeyValueOTO<String, String> carUtilizationKeyValueOTO = resolveCarUtilizationKeyValueOTO(aCarModelEO, aCarModelAttributeDataMap);

		aCarModelDetailOTO.setCarLine(carLineKeyValueOTO);
		aCarModelDetailOTO.setCarUtilization(carUtilizationKeyValueOTO);

		aCarModelDetailOTO.setCarBody(fillCarModelAttributeOTO(
				new BCcgdCarModelAttributeOTO(),
				BCnCarModelAttributeType.BODY,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarDesign(fillCarModelAttributeOTO(
				new BCcgdCarModelAttributeOTO(),
				BCnCarModelAttributeType.DESIGN,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarEngine(fillCarModelAttributeOTO(
				new BCcgdCarModelAttributeOTO(),
				BCnCarModelAttributeType.ENGINE,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarGearBox(fillCarModelAttributeOTO(
				new BCcgdCarModelAttributeOTO(),
				BCnCarModelAttributeType.GEAR_BOX,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarCountry(fillCarModelAttributeOTO(
				new BCcgdCarModelAttributeOTO(),
				BCnCarModelAttributeType.COUNTRY,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarCustomerSegment(fillCarModelAttributeOTO(
				new BCcgdCarModelAttributeOTO(),
				BCnCarModelAttributeType.CUSTOMER_SEGMENT,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarModelYear(fillCarModelYearAttributeOTO(
				new BCcgdCarModelYearAttributeOTO(),
				BCnCarModelAttributeType.MODEL_YEAR,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));
		aCarModelDetailOTO.setCarFuel(fillCarModelAttributeOTO(
				new BCcgdCarModelAttributeOTO(),
				BCnCarModelAttributeType.FUEL,
				aCarModelAttributeDataMap,
				aCarModelAttributeModificationPermissionLevel));

		aCarModelDetailOTO.setSignificantFieldViewingPermissionLevel(BCnPermissionLevel.HIDDEN);
		aCarModelDetailOTO.setStateFieldViewingPermissionLevel(BCnPermissionLevel.HIDDEN);
		aCarModelDetailOTO.setCarModelCopyingPermissionLevel(aCarModelCopyingPermissionLevel);
		aCarModelDetailOTO.setCarModelModificationPermissionLevel(aCarModelModificationPermissionLevel);
		aCarModelDetailOTO.setCarModelDeletionPermissionLevel(aCarModelDeletionPermissionLevel);
		aCarModelDetailOTO.setAffectedLcdvCodesReportGenerationPermissionLevel(aAffectedLcdvCodesReportGenerationPermissionLevel);

		return aCarModelDetailOTO;
	}

	private BCiKeyValueOTO<String, String> resolveCarUtilizationKeyValueOTO(
			BCcCarModelEO aCarModelEO,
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

		aCommonCarModelAttributeOTO.setCarModelAttributeAssignmentType(
				assignmentType);
		aCommonCarModelAttributeOTO.setCarModelAttributeType(aCarModelAttributeType);
		aCommonCarModelAttributeOTO.setValueList(valueList);
		aCommonCarModelAttributeOTO.setCarModelAttributeModificationPermissionLevel(aCarModelAttributeModificationPermissionLevel);

		return aCommonCarModelAttributeOTO;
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
	 * @param aCarModelUsedInContracts car model used in contracts flag
	 * @param aCustomerContractCount customer contract count
	 * @param aCarBonusApplicationCount car bonus application count
	 * @return Filled TO
	 */
	public BCigdCarModelModificationResultOTO fillCarModelModificationResultOTO(
			BCigdCarModelModificationResultOTO aCarModelModificationResultOTO,
			boolean aSuccess,
			boolean aCarModelUsedInContracts,
			Integer aCustomerContractCount,
			Integer aCarBonusApplicationCount) {

		aCarModelModificationResultOTO.setSuccess(aSuccess);
		aCarModelModificationResultOTO.setCarModelUsedInContracts(aCarModelUsedInContracts);
		aCarModelModificationResultOTO.setCustomerContractCount(aCustomerContractCount);
		aCarModelModificationResultOTO.setCarBonusApplicationCount(aCarBonusApplicationCount);

		return aCarModelModificationResultOTO;
	}

	/**
	 * Fills {@link BCiAffectedLcdvCodesReportItemOTO}
	 *
	 * @param aAffectedLcdvCodesReportItemOTO TO to fill
	 * @param aExternalCarModelVersionEO car model version EO
	 * @return filled TO
	 */
	public BCigdAffectedLcdvCodesReportItemOTO fillAffectedLcdvCodesReportItemOTO(
			BCigdAffectedLcdvCodesReportItemOTO aAffectedLcdvCodesReportItemOTO,
			BCcExternalCarModelVersionEO aExternalCarModelVersionEO) {

		aAffectedLcdvCodesReportItemOTO.setLcdvCode(aExternalCarModelVersionEO.getLcdvCode());
		aAffectedLcdvCodesReportItemOTO.setCarLineCode(aExternalCarModelVersionEO.getCarLineCode());
		aAffectedLcdvCodesReportItemOTO.setCarBodyCode(aExternalCarModelVersionEO.getCarBodyCode());
		aAffectedLcdvCodesReportItemOTO.setCarDesignCode(aExternalCarModelVersionEO.getCarDesignCode());
		aAffectedLcdvCodesReportItemOTO.setCarEngineCode(aExternalCarModelVersionEO.getCarEngineCode());
		aAffectedLcdvCodesReportItemOTO.setCarGearBoxCode(aExternalCarModelVersionEO.getCarGearBoxCode());
		aAffectedLcdvCodesReportItemOTO.setCarCountryCode(aExternalCarModelVersionEO.getCarCountryCode());
		aAffectedLcdvCodesReportItemOTO.setCarCustomerSegmentCode(aExternalCarModelVersionEO.getCarCustomerSegmentCode());
		aAffectedLcdvCodesReportItemOTO.setCarModelYearCode(aExternalCarModelVersionEO.getCarModelYearCode());
		aAffectedLcdvCodesReportItemOTO.setCarModelYearVersionCode(aExternalCarModelVersionEO.getCarModelYearVersionCode());
		aAffectedLcdvCodesReportItemOTO.setCarUtilizationCode(aExternalCarModelVersionEO.getCarUtilizationCode());
		aAffectedLcdvCodesReportItemOTO.setCarFuelCode(aExternalCarModelVersionEO.getCarFuelCode());
		aAffectedLcdvCodesReportItemOTO.setCarTaxCode(aExternalCarModelVersionEO.getCarTaxCode());
		aAffectedLcdvCodesReportItemOTO.setCarModelVersionName(aExternalCarModelVersionEO.getCarModelVersionName());
		aAffectedLcdvCodesReportItemOTO.setState(aExternalCarModelVersionEO.getState());

		return aAffectedLcdvCodesReportItemOTO;
	}

	/**
	 * Fills {@link BCiAffectedLcdvCodesReportDataOTO}
	 *
	 * @param aAffectedLcdvCodesReportDataOTO TO to fill
	 * @param aCarModelEO car model EO
	 * @param aReportItemList report item list
	 * @return Filled TO
	 */
	public BCigdAffectedLcdvCodesReportDataOTO fillAffectedLcdvCodesReportDataOTO(
			BCigdAffectedLcdvCodesReportDataOTO aAffectedLcdvCodesReportDataOTO,
			BCcCarModelEO aCarModelEO,
			List<BCiAffectedLcdvCodesReportItemOTO> aReportItemList) {

		aAffectedLcdvCodesReportDataOTO.setCarModelCode(aCarModelEO.getCarModelCode());
		aAffectedLcdvCodesReportDataOTO.setCarModelName(aCarModelEO.getCarModelName());
		aAffectedLcdvCodesReportDataOTO.setReportItemList(aReportItemList);

		return aAffectedLcdvCodesReportDataOTO;
	}

}
