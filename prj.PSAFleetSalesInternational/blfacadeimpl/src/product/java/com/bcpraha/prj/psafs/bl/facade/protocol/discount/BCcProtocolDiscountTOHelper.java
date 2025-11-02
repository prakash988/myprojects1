package com.bcpraha.prj.psafs.bl.facade.protocol.discount;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBigDecimalCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiIntegerCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiStringCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.BCiDiscountTypeCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.BCigdDiscountTypeCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.discount.BCiProtocolCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.discount.BCiProtocolCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.discount.BCigdProtocolCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.protocol.common.BCcProtocolCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelModificationInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelStartTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelVersionAssignmentCommitResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolDiscountDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCigdProtocolCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCigdProtocolCarModelModificationInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCigdProtocolCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCigdProtocolCarModelStartTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCigdProtocolCarModelTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCigdProtocolCarModelVersionAssignmentCommitResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCigdProtocolDiscountDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCnProtocolCarModelSelectionType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyDataOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;

/**
 * <p>
 * Title: {@link BCcProtocolDiscountTOHelper}
 * </p>
 * <p>
 * Description: protocol discount TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/19/2020 3:05 AM
 */
@Service
public class BCcProtocolDiscountTOHelper extends BCcProtocolCommonTOHelper {

	/**
	 * Fills {@link BCiProtocolDiscountDataOTO}
	 *
	 * @param aProtocolDiscountDataOTO OTO to fill
	 * @param aProtocolEO Source data
	 * @param aDefaultReferenceDate the default reference date
	 * @param aMinimalReferenceDate the minimal reference date
	 * @param aMaximalReferenceDate the maximal reference date
	 * @param aAvailableProtocolPeriodList the list of available protocol periods
	 * @param aProfitabilityStudyDataOTO profitability study data OTO
	 * @param aProtocolDiscountDataModificationPermissionLevel the permission level
	 * @param aProtocolRequestCreationPermissionLevel the permission level
	 * @param aProtocolCarModelValidityFieldPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdProtocolDiscountDataOTO fillProtocolDiscountDataOTO(
			BCigdProtocolDiscountDataOTO aProtocolDiscountDataOTO,
			BCcProtocolEO aProtocolEO,
			Date aDefaultReferenceDate,
			Date aMinimalReferenceDate,
			Date aMaximalReferenceDate,
			List<BCiKeyValueOTO<Date, String>> aAvailableProtocolPeriodList,
			BCiProfitabilityStudyDataOTO aProfitabilityStudyDataOTO,
			BCnPermissionLevel aProtocolDiscountDataModificationPermissionLevel,
			BCnPermissionLevel aProtocolRequestCreationPermissionLevel,
			BCnPermissionLevel aProtocolCarModelValidityFieldPermissionLevel) {

		aProtocolDiscountDataOTO.setProtocolId(aProtocolEO.getProtocolId());
		aProtocolDiscountDataOTO.setChangeTimestamp(aProtocolEO.getChangeTimestamp());

		aProtocolDiscountDataOTO.setDefaultReferenceDate(aDefaultReferenceDate);
		aProtocolDiscountDataOTO.setMinimalReferenceDate(aMinimalReferenceDate);
		aProtocolDiscountDataOTO.setMaximalReferenceDate(aMaximalReferenceDate);

		aProtocolDiscountDataOTO.setAvailableProtocolPeriodList(aAvailableProtocolPeriodList);
		aProtocolDiscountDataOTO.setProfitabilityStudyData(aProfitabilityStudyDataOTO);

		aProtocolDiscountDataOTO.setProtocolDiscountDataModificationPermissionLevel(aProtocolDiscountDataModificationPermissionLevel);
		aProtocolDiscountDataOTO.setProtocolRequestCreationPermissionLevel(aProtocolRequestCreationPermissionLevel);
		aProtocolDiscountDataOTO.setProtocolCarModelValidityFieldPermissionLevel(aProtocolCarModelValidityFieldPermissionLevel);

		return aProtocolDiscountDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolCarModelBrowseViewOTO}
	 *
	 * @param aProtocolCarModelBrowseViewOTO protocol browse view OTO
	 * @param aProtocolCarModelItemList protocol browse data
	 * @param aTotalCount total count
	 * @param aProtocolCarModelModificationInfoOTO the protocol car model modification info OTO
	 * @param aCarModelSelectionType the car model selection type
	 * @param aCarModelDefinitionType the car model definition type
	 * @param aProtocolCarModelListExportPermissionLevel permission level
	 * @param aCarModelAddingPermissionLevel permission level
	 * @param aCarModelListAddingPermissionLevel permission level
	 * @param aCarModelCreationPermissionLevel permission level
	 * @return filled protocol OTO
	 */
	public BCigdProtocolCarModelBrowseViewOTO fillProtocolCarModelBrowseViewOTO(
			BCigdProtocolCarModelBrowseViewOTO aProtocolCarModelBrowseViewOTO,
			List<BCiProtocolCarModelItemOTO> aProtocolCarModelItemList,
			Long aTotalCount,
			BCiProtocolCarModelModificationInfoOTO aProtocolCarModelModificationInfoOTO,
			BCnProtocolCarModelSelectionType aCarModelSelectionType,
			BCnCarModelDefinitionType aCarModelDefinitionType,
			BCnPermissionLevel aProtocolCarModelListExportPermissionLevel,
			BCnPermissionLevel aCarModelAddingPermissionLevel,
			BCnPermissionLevel aCarModelListAddingPermissionLevel,
			BCnPermissionLevel aCarModelCreationPermissionLevel) {

		fillBaseDataList(aProtocolCarModelBrowseViewOTO, aProtocolCarModelItemList, aTotalCount);

		aProtocolCarModelBrowseViewOTO.setProtocolCarModelModificationInfo(aProtocolCarModelModificationInfoOTO);
		aProtocolCarModelBrowseViewOTO.setCarModelSelectionType(aCarModelSelectionType);
		aProtocolCarModelBrowseViewOTO.setCarModelDefinitionType(aCarModelDefinitionType);

		aProtocolCarModelBrowseViewOTO.setProtocolCarModelListExportPermissionLevel(aProtocolCarModelListExportPermissionLevel);
		aProtocolCarModelBrowseViewOTO.setCarModelAddingPermissionLevel(aCarModelAddingPermissionLevel);
		aProtocolCarModelBrowseViewOTO.setCarModelListAddingPermissionLevel(aCarModelListAddingPermissionLevel);
		aProtocolCarModelBrowseViewOTO.setCarModelCreationPermissionLevel(aCarModelCreationPermissionLevel);

		return aProtocolCarModelBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiProtocolCarModelItemOTO}
	 *
	 * @param aProtocolCarModelItemOTO OTO to fill
	 * @param aProtocolCarModelId protocol car model id
	 * @param aProtocolCarModelFlatItemOTO Source data ("flat" item)
	 * @param aCarCountOTO the car count cell OTO
	 * @param aDiscountOTO the discount cell OTO
	 * @param aDiscountTypeOTO the discount type cell
	 * @param aDealerRestMarginOTO dealer rest margin cell OTO
	 * @param aDealerRestMarginAmountOTO dealer rest margin amount cell OTO
	 * @param aCarModelCommentOTO the car model comment
	 * @param aPremiumCommentOTO the premium comment
	 * @param aCurrencySymbol the currency symbol
	 * @param aCarModelViewingPermissionLevel car model viewing
	 * @param aCarModelModificationPermissionLevel the permission level
	 * @param aCarModelRemovingPermissionLevel the permission level
	 * @param aCarModelVersionAssignmentViewingPermissionLevel the permission level
	 * @param aCarModelVersionAssignmentModificationPermissionLevel the permission level
	 * @param aCarModelOptionAssignmentViewingPermissionLevel the permission level
	 * @param aCarModelOptionAssignmentModificationPermissionLevel the permission level
	 * @param aProtocolCarModelProfitabilityStudyDataViewingPermission the permission level
	 * @return filled OTO
	 */
	public BCigdProtocolCarModelItemOTO fillProtocolCarModelItemOTO(
			BCigdProtocolCarModelItemOTO aProtocolCarModelItemOTO,
			BCcDataId aProtocolCarModelId,
			BCiProtocolCarModelFlatItemOTO aProtocolCarModelFlatItemOTO,
			BCiIntegerCellValueOTO aCarCountOTO,
			BCiBigDecimalCellValueOTO aDiscountOTO,
			BCiDiscountTypeCellValueOTO aDiscountTypeOTO,
			BCiBigDecimalCellValueOTO aDealerRestMarginOTO,
			BCiBigDecimalCellValueOTO aDealerRestMarginAmountOTO,
			BCiStringCellValueOTO aCarModelCommentOTO,
			BCiStringCellValueOTO aPremiumCommentOTO,
			String aCurrencySymbol,
			BCnPermissionLevel aCarModelViewingPermissionLevel,
			BCnPermissionLevel aCarModelModificationPermissionLevel,
			BCnPermissionLevel aCarModelRemovingPermissionLevel,
			BCnPermissionLevel aCarModelVersionAssignmentViewingPermissionLevel,
			BCnPermissionLevel aCarModelVersionAssignmentModificationPermissionLevel,
			BCnPermissionLevel aCarModelOptionAssignmentViewingPermissionLevel,
			BCnPermissionLevel aCarModelOptionAssignmentModificationPermissionLevel,
			BCnPermissionLevel aProtocolCarModelProfitabilityStudyDataViewingPermission) {

		Date changeDate = aProtocolCarModelFlatItemOTO.getChangeDate();

		aProtocolCarModelItemOTO.setProtocolCarModelId(aProtocolCarModelId);
		aProtocolCarModelItemOTO.setProtocolId(aProtocolCarModelFlatItemOTO.getProtocolId());
		aProtocolCarModelItemOTO.setProtocolBaseConditionCarModelId(aProtocolCarModelFlatItemOTO.getProtocolBaseConditionCarModelId());
		aProtocolCarModelItemOTO.setProtocolCarModelCode(aProtocolCarModelFlatItemOTO.getProtocolCarModelCode());
		aProtocolCarModelItemOTO.setValidSince(aProtocolCarModelFlatItemOTO.getValidSince());
		aProtocolCarModelItemOTO.setValidUntil(aProtocolCarModelFlatItemOTO.getValidUntil());
		aProtocolCarModelItemOTO.setState(aProtocolCarModelFlatItemOTO.getState());
		aProtocolCarModelItemOTO.setCarModelCode(aProtocolCarModelFlatItemOTO.getCarModelCode());
		aProtocolCarModelItemOTO.setCarModelName(aProtocolCarModelFlatItemOTO.getCarModelName());
		aProtocolCarModelItemOTO.setChangeTimestamp(changeDate == null ? null : changeDate.getTime());
		aProtocolCarModelItemOTO.setCarModelVersionCode(aProtocolCarModelFlatItemOTO.getCarModelVersionCode());
		aProtocolCarModelItemOTO.setCarCount(aCarCountOTO);
		aProtocolCarModelItemOTO.setDiscount(aDiscountOTO);
		aProtocolCarModelItemOTO.setDiscountType(aDiscountTypeOTO);
		aProtocolCarModelItemOTO.setDiscountAmount(aProtocolCarModelFlatItemOTO.getDiscountAmount());
		aProtocolCarModelItemOTO.setDealerRestMargin(aDealerRestMarginOTO);
		aProtocolCarModelItemOTO.setDealerRestMarginAmount(aDealerRestMarginAmountOTO);
		aProtocolCarModelItemOTO.setCarModelComment(aCarModelCommentOTO);
		aProtocolCarModelItemOTO.setPremiumComment(aPremiumCommentOTO);
		aProtocolCarModelItemOTO.setIsFleetSalesInconsistency(aProtocolCarModelFlatItemOTO.getIsFleetSalesInconsistency());
		aProtocolCarModelItemOTO.setIsProfleetsInconsistency(aProtocolCarModelFlatItemOTO.getIsProfleetsInconsistency());
		/* HPTASK simon.kohout 12.01.2022 10:21 should be filled from aProtocolRequestCarModelFlatItemOTO */
		aProtocolCarModelItemOTO.setProfitabilityStudyCarModelExists(BCnPermissionLevel.ENABLED.equals(
				aProtocolCarModelProfitabilityStudyDataViewingPermission));
		aProtocolCarModelItemOTO.setEstimatedRbcvPercentage(aProtocolCarModelFlatItemOTO.getEstimatedRbcvPercentage());
		aProtocolCarModelItemOTO.setEstimatedRbcvPerCar(aProtocolCarModelFlatItemOTO.getEstimatedRbcvPerCar());
		aProtocolCarModelItemOTO.setCurrencySymbol(aCurrencySymbol);
		aProtocolCarModelItemOTO.setProfitabilityStudyCurrencySymbol(aProtocolCarModelFlatItemOTO.getProfitabilityStudyCurrencySymbol());
		aProtocolCarModelItemOTO.setCarModelVersionCount(aProtocolCarModelFlatItemOTO.getCarModelVersionCount());
		aProtocolCarModelItemOTO.setProtocolCarModelVersionCount(aProtocolCarModelFlatItemOTO.getProtocolCarModelVersionCount());
		aProtocolCarModelItemOTO.setCarModelOptionCount(aProtocolCarModelFlatItemOTO.getCarModelOptionCount());
		aProtocolCarModelItemOTO.setProtocolCarModelOptionCount(aProtocolCarModelFlatItemOTO.getProtocolCarModelOptionCount());

		aProtocolCarModelItemOTO.setRequestCount(aProtocolCarModelFlatItemOTO.getRequestCount());
		aProtocolCarModelItemOTO.setCarModelViewingPermissionLevel(aCarModelViewingPermissionLevel);
		aProtocolCarModelItemOTO.setCarModelModificationPermissionLevel(aCarModelModificationPermissionLevel);
		aProtocolCarModelItemOTO.setCarModelRemovingPermissionLevel(aCarModelRemovingPermissionLevel);
		aProtocolCarModelItemOTO.setCarModelVersionAssignmentViewingPermissionLevel(aCarModelVersionAssignmentViewingPermissionLevel);
		aProtocolCarModelItemOTO.setCarModelVersionAssignmentModificationPermissionLevel(aCarModelVersionAssignmentModificationPermissionLevel);
		aProtocolCarModelItemOTO.setCarModelOptionAssignmentViewingPermissionLevel(aCarModelOptionAssignmentViewingPermissionLevel);
		aProtocolCarModelItemOTO.setCarModelOptionAssignmentModificationPermissionLevel(aCarModelOptionAssignmentModificationPermissionLevel);
		aProtocolCarModelItemOTO.setProtocolCarModelProfitabilityStudyDataViewingPermissionLevel(
				aProtocolCarModelProfitabilityStudyDataViewingPermission);

		return aProtocolCarModelItemOTO;
	}

	/**
	 * Fills {@link BCiDiscountTypeCellValueOTO}
	 *
	 * @param aCellValueOTO TO to fill
	 * @param aValue the value
	 * @param aTooltip the tool tip
	 * @param aDirty the dirty flag
	 * @param aChangeDate the change timestamp
	 * @param aModificationPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdDiscountTypeCellValueOTO fillDiscountTypeCellValueOTO(
			BCigdDiscountTypeCellValueOTO aCellValueOTO,
			BCnDiscountType aValue,
			String aTooltip,
			boolean aDirty,
			Date aChangeDate,
			BCnPermissionLevel aModificationPermissionLevel) {

		fillCellValueOTO(aCellValueOTO, aValue, aTooltip, aDirty, aChangeDate, aModificationPermissionLevel);

		return aCellValueOTO;
	}

	/**
	 * Fills {@link BCiProtocolCarModelModificationInfoOTO}
	 *
	 * @param aProtocolCarModelModificationInfoOTO OTO to fill
	 * @param aProtocolTransactionEO the protocol transaction
	 * @return filled OTO
	 */
	public BCigdProtocolCarModelModificationInfoOTO fillProtocolCarModelModificationInfoOTO(
			BCigdProtocolCarModelModificationInfoOTO aProtocolCarModelModificationInfoOTO,
			BCcProtocolTransactionEO aProtocolTransactionEO) {

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolTransactionEO.getProtocolBaseCondition();

		Long dateDifference = BCsDateTimeUtils.dateDifference(protocolBaseConditionEO.getValidUntil(), aProtocolTransactionEO.getValidSince());
		boolean highlighted = dateDifference.compareTo(BCsDateTimeUtils.MILLISECONDS_PER_DAY * 30) < 0;

		aProtocolCarModelModificationInfoOTO.setNewValidSince(aProtocolTransactionEO.getValidSince());
		aProtocolCarModelModificationInfoOTO.setProtocolBaseConditionName(protocolBaseConditionEO.getProtocolBaseConditionName());
		aProtocolCarModelModificationInfoOTO.setProtocolBaseConditionValidSince(protocolBaseConditionEO.getValidSince());
		aProtocolCarModelModificationInfoOTO.setProtocolBaseConditionValidUntil(protocolBaseConditionEO.getValidUntil());
		aProtocolCarModelModificationInfoOTO.setProtocolBaseConditionHighlighted(highlighted);

		aProtocolCarModelModificationInfoOTO.setNewValidSincePermissionLevel(BCnPermissionLevel.DISABLED);

		return aProtocolCarModelModificationInfoOTO;
	}

	/**
	 * Fills {@link BCiProtocolCarModelStartTransactionResultOTO}
	 *
	 * @param aProtocolCarModelStartTransactionResultOTO OTO to fill
	 * @param aTransactionEO transaction EO
	 * @param aIsReloadRequired is reload required
	 * @param aProtocolCarModelModificationInfoOTO the modification info
	 * @return filled OTO
	 */
	public BCigdProtocolCarModelStartTransactionResultOTO fillProtocolCarModelStartTransactionResultOTO(
			BCigdProtocolCarModelStartTransactionResultOTO aProtocolCarModelStartTransactionResultOTO,
			BCcTransactionEO aTransactionEO,
			boolean aIsReloadRequired,
			BCiProtocolCarModelModificationInfoOTO aProtocolCarModelModificationInfoOTO) {

		fillStartTransactionResultOTO(aProtocolCarModelStartTransactionResultOTO, aTransactionEO, aIsReloadRequired);

		aProtocolCarModelStartTransactionResultOTO.setProtocolCarModelModificationInfo(aProtocolCarModelModificationInfoOTO);

		return aProtocolCarModelStartTransactionResultOTO;
	}

	/**
	 * Fills {@link BCiProtocolCarModelModificationResultOTO}
	 *
	 * @param aProtocolCarModelModificationResultOTO OTO to fill
	 * @param aProfitabilityStudyDataOTO study OTO
	 * @param aCurrentProtocolCarModelItemOTO current protocol car model item OTO
	 * @param aMessageOTO message OTO
	 * @return filled OTO
	 */
	public BCigdProtocolCarModelModificationResultOTO fillProtocolCarModelModificationResultOTO(
			BCigdProtocolCarModelModificationResultOTO aProtocolCarModelModificationResultOTO,
			BCiProfitabilityStudyDataOTO aProfitabilityStudyDataOTO,
			BCiProtocolCarModelItemOTO aCurrentProtocolCarModelItemOTO, BCiMessageOTO aMessageOTO) {

		aProtocolCarModelModificationResultOTO.setProfitabilityStudyData(aProfitabilityStudyDataOTO);
		aProtocolCarModelModificationResultOTO.setCurrentProtocolCarModelItem(aCurrentProtocolCarModelItemOTO);
		aProtocolCarModelModificationResultOTO.setMessage(aMessageOTO);

		return aProtocolCarModelModificationResultOTO;
	}

	/**
	 * Fills {@link BCiProtocolCarModelTransactionResultOTO}
	 *
	 * @param aProtocolCarModelTransactionResultOTO TO to fill
	 * @param aMessageOTO message OTO
	 * @return Filled OTO
	 */
	public BCigdProtocolCarModelTransactionResultOTO fillProtocolCarModelTransactionResultOTO(
			BCigdProtocolCarModelTransactionResultOTO aProtocolCarModelTransactionResultOTO,
			BCiMessageOTO aMessageOTO) {

		aProtocolCarModelTransactionResultOTO.setMessage(aMessageOTO);

		return aProtocolCarModelTransactionResultOTO;
	}

	/**
	 * Fills {@link BCiProtocolCarModelVersionAssignmentCommitResultOTO}
	 *
	 * @param aProtocolCarModelVersionAssignmentResultOTO TO to fill
	 * @param aIsSuccess is success
	 * @param aIsForceUpdatePossible is force update possible
	 * @param aMessageOTO message OTO
	 * @param aProtocolCarModelModificationResultOTO protocol car model modification result
	 * @return filled TO
	 */
	public BCigdProtocolCarModelVersionAssignmentCommitResultOTO fillProtocolCarModelVersionAssignmentResultOTO(
			BCigdProtocolCarModelVersionAssignmentCommitResultOTO aProtocolCarModelVersionAssignmentResultOTO,
			boolean aIsSuccess,
			boolean aIsForceUpdatePossible,
			BCiMessageOTO aMessageOTO,
			BCiProtocolCarModelModificationResultOTO aProtocolCarModelModificationResultOTO) {

		fillModificationResultOTO(aProtocolCarModelVersionAssignmentResultOTO, aIsSuccess, aMessageOTO);
		aProtocolCarModelVersionAssignmentResultOTO.setForceUpdatePossible(aIsForceUpdatePossible);
		aProtocolCarModelVersionAssignmentResultOTO.setModificationResult(aProtocolCarModelModificationResultOTO);

		return aProtocolCarModelVersionAssignmentResultOTO;
	}

}
