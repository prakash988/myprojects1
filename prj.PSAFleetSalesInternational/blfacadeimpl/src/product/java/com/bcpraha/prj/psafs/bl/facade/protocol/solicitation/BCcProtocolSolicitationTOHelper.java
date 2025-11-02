package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.tuple.Pair;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationCarPoolType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBigDecimalCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiIntegerCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiStringCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.BCiProtocolSolicitationCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.facade.protocol.common.BCcProtocolCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdCarPoolSegmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCcgdProtocolSolicitationCarPoolCarCountCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarModelDataModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarPoolCarCountCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarPoolDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarPoolDescriptionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarPoolModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarPoolSegmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCommentDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCommonModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationProtocolInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiScoringGroupKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationCarModelDataModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationCarPoolCarCountCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationCarPoolDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationCarPoolDescriptionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationCarPoolModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationCarPoolSegmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationCommentDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationCommonModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationProtocolInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdScoringGroupKeyValueOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationTOHelper}
 * </p>
 * <p>
 * Description: Protocol soliciation TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.03.2023 12:47
 */
@Component
public class BCcProtocolSolicitationTOHelper extends BCcProtocolCommonTOHelper {

	/**
	 * Fills {@link BCiProtocolSolicitationProtocolInfoOTO}
	 *
	 * @param aProtocolSolicitationProtocolInfoOTO TO to fill
	 * @param aProtocolEO protocol EO
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationProtocolInfoOTO fillProtocolSolicitationProtocolInfoOTO(
			BCigdProtocolSolicitationProtocolInfoOTO aProtocolSolicitationProtocolInfoOTO,
			BCcProtocolEO aProtocolEO) {

		aProtocolSolicitationProtocolInfoOTO.setProtocolId(getValueOrNull(aProtocolEO, BCcProtocolEO::getProtocolId));
		aProtocolSolicitationProtocolInfoOTO.setProtocolCode(getValueOrNull(aProtocolEO, BCcProtocolEO::getProtocolCode));
		aProtocolSolicitationProtocolInfoOTO.setPromoCodes(getValueOrNull(
				aProtocolEO,
				aProtocolEO1 -> aProtocolEO1.getProtocolPromoCodeCollection().stream().map(e -> e.getPromoCode().getPromoCode()).collect(
						Collectors.joining(","))));
		aProtocolSolicitationProtocolInfoOTO.setValidSince(getValueOrNull(aProtocolEO, BCcProtocolEO::getValidSince));
		aProtocolSolicitationProtocolInfoOTO.setValidUntil(getValueOrNull(aProtocolEO, BCcProtocolEO::getValidUntil));

		return aProtocolSolicitationProtocolInfoOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationCommentDataOTO}
	 *
	 * @param aProtocolSolicitationCommentDataOTO TO to fill
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationCommentDataOTO fillProtocolSolicitationCommentDataOTO(BCigdProtocolSolicitationCommentDataOTO aProtocolSolicitationCommentDataOTO) {
		aProtocolSolicitationCommentDataOTO.setComment(null);
		aProtocolSolicitationCommentDataOTO.setDocumentList(Collections.emptyList());

		return aProtocolSolicitationCommentDataOTO;
	}

	/**
	 * Fills {@link com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationDataOTO}
	 *
	 * @param aProtocolSolicitationDataOTO protocol solicitation data OTO
	 * @param aCustomerInfoOTO customer info OTO
	 * @param aProtocolSolicitationProtocolInfoOTO protocol solicitation protocol info OTO
	 * @param aProtocolSolicitationCarPoolDataOTO protocol solicitation car pool data OTO
	 * @param aProtocolSolicitationCommentDataOTO protocol solicitation comment data
	 * @param aProtocolSolicitationEO protocol solicitation
	 * @param aScoringGroupKeyValueOTO scoring group key value OTO
	 * @param aProtocolTypeFieldPermissionLevel field permission
	 * @param aScoringGroupFieldPermissionLevel field permission
	 * @param aProtocolSolicitationSelectionApplyingPermissionLevel permission
	 * @param aProtocolSolicitationCarPoolApplyingPermissionLevel permission
	 * @param aProtocolSolicitationCarModelApplyingPermissionLevel permission
	 * @param aProtocolSolicitationSubmittingPermissionLevel permission
	 * @return filled OTO
	 */
	public BCigdProtocolSolicitationDataOTO fillProtocolSolicitationDataOTO(
			BCigdProtocolSolicitationDataOTO aProtocolSolicitationDataOTO,
			BCiCustomerInfoOTO aCustomerInfoOTO,
			BCiProtocolSolicitationProtocolInfoOTO aProtocolSolicitationProtocolInfoOTO,
			BCiProtocolSolicitationCarPoolDataOTO aProtocolSolicitationCarPoolDataOTO,
			BCiProtocolSolicitationCommentDataOTO aProtocolSolicitationCommentDataOTO,
			BCcProtocolSolicitationEO aProtocolSolicitationEO,
			BCiScoringGroupKeyValueOTO aScoringGroupKeyValueOTO,
			BCnPermissionLevel aProtocolTypeFieldPermissionLevel,
			BCnPermissionLevel aScoringGroupFieldPermissionLevel,
			BCnPermissionLevel aProtocolSolicitationSelectionApplyingPermissionLevel,
			BCnPermissionLevel aProtocolSolicitationCarPoolApplyingPermissionLevel,
			BCnPermissionLevel aProtocolSolicitationCarModelApplyingPermissionLevel,
			BCnPermissionLevel aProtocolSolicitationSubmittingPermissionLevel) {

		BCcProtocolSolicitationTransactionEO protocolSolicitationTransactionEO = aProtocolSolicitationEO.getProtocolSolicitationTransaction();
		BCcTransactionEO transactionEO = protocolSolicitationTransactionEO.getTransaction();

		aProtocolSolicitationDataOTO.setProtocolSolicitationId(aProtocolSolicitationEO.getProtocolSolicitationId());
		aProtocolSolicitationDataOTO.setTransactionId(transactionEO.getTransactionId());

		aProtocolSolicitationDataOTO.setProtocolType(createLibraryItemOTO(protocolSolicitationTransactionEO.getProtocolType()));
		aProtocolSolicitationDataOTO.setScoringGroup(aScoringGroupKeyValueOTO);
		aProtocolSolicitationDataOTO.setPromoCode(createLibraryItemOTO(aProtocolSolicitationEO.getPromoCode()));

		aProtocolSolicitationDataOTO.setCustomerInfo(aCustomerInfoOTO);
		aProtocolSolicitationDataOTO.setProtocolInfo(aProtocolSolicitationProtocolInfoOTO);
		aProtocolSolicitationDataOTO.setCarPoolData(aProtocolSolicitationCarPoolDataOTO);
		aProtocolSolicitationDataOTO.setCommentData(aProtocolSolicitationCommentDataOTO);

		aProtocolSolicitationDataOTO.setProtocolTypeFieldPermissionLevel(aProtocolTypeFieldPermissionLevel);
		aProtocolSolicitationDataOTO.setScoringGroupFieldPermissionLevel(aScoringGroupFieldPermissionLevel);

		aProtocolSolicitationDataOTO.setProtocolSolicitationSelectionApplyingPermissionLevel(
				aProtocolSolicitationSelectionApplyingPermissionLevel);
		aProtocolSolicitationDataOTO.setProtocolSolicitationCarPoolApplyingPermissionLevel(aProtocolSolicitationCarPoolApplyingPermissionLevel);
		aProtocolSolicitationDataOTO.setProtocolSolicitationCarModelApplyingPermissionLevel(aProtocolSolicitationCarModelApplyingPermissionLevel);
		aProtocolSolicitationDataOTO.setProtocolSolicitationSubmittingPermissionLevel(aProtocolSolicitationSubmittingPermissionLevel);

		return aProtocolSolicitationDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationModificationResultOTO}
	 *
	 * @param aProtocolSolicitationModificationResultOTO TO to fill
	 * @param aIsSuccess is success
	 * @param aMessageOTO message OTO
	 * @param aIsCarPoolDataRefreshNeeded is refresh needed
	 * @param aIsCarModelDataRefreshNeeded is refresh needed
	 * @param aProtocolSolicitationProtocolInfoOTO info OTO
	 * @param aProtocolSolicitationSelectionApplyingPermissionLevel permission level
	 * @param aProtocolSolicitationCarPoolApplyingPermissionLevel permission level
	 * @param aProtocolSolicitationCarModelApplyingPermissionLevel permission level
	 * @param aProtocolSolicitationSubmittingPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationModificationResultOTO fillProtocolSolicitationModificationResultOTO(
			BCigdProtocolSolicitationModificationResultOTO aProtocolSolicitationModificationResultOTO,
			boolean aIsSuccess,
			BCiMessageOTO aMessageOTO,
			boolean aIsCarPoolDataRefreshNeeded,
			boolean aIsCarModelDataRefreshNeeded,
			BCiProtocolSolicitationProtocolInfoOTO aProtocolSolicitationProtocolInfoOTO,
			BCnPermissionLevel aProtocolSolicitationSelectionApplyingPermissionLevel,
			BCnPermissionLevel aProtocolSolicitationCarPoolApplyingPermissionLevel,
			BCnPermissionLevel aProtocolSolicitationCarModelApplyingPermissionLevel,
			BCnPermissionLevel aProtocolSolicitationSubmittingPermissionLevel) {

		fillProtocolSolicitationCommonModificationResultOTO(
				aProtocolSolicitationModificationResultOTO,
				aIsSuccess,
				aMessageOTO,
				aIsCarPoolDataRefreshNeeded,
				aIsCarModelDataRefreshNeeded,
				aProtocolSolicitationSelectionApplyingPermissionLevel,
				aProtocolSolicitationCarPoolApplyingPermissionLevel,
				aProtocolSolicitationCarModelApplyingPermissionLevel,
				aProtocolSolicitationSubmittingPermissionLevel);

		aProtocolSolicitationModificationResultOTO.setProtocolInfo(aProtocolSolicitationProtocolInfoOTO);

		return aProtocolSolicitationModificationResultOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationCommonModificationResultOTO}
	 *
	 * @param aProtocolSolicitationCommonModificationResultOTO TO to fill
	 * @param aIsSuccess is success
	 * @param aMessageOTO message OTO
	 * @param aIsCarPoolDataRefreshNeeded is refresh needed
	 * @param aIsCarModelDataRefreshNeeded is refresh needed
	 * @param aProtocolSolicitationSelectionApplyingPermissionLevel permission level
	 * @param aProtocolSolicitationCarPoolApplyingPermissionLevel permission level
	 * @param aProtocolSolicitationCarModelApplyingPermissionLevel permission level
	 * @param aProtocolSolicitationSubmittingPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationCommonModificationResultOTO fillProtocolSolicitationCommonModificationResultOTO(
			BCigdProtocolSolicitationCommonModificationResultOTO aProtocolSolicitationCommonModificationResultOTO,
			boolean aIsSuccess,
			BCiMessageOTO aMessageOTO,
			boolean aIsCarPoolDataRefreshNeeded,
			boolean aIsCarModelDataRefreshNeeded,
			BCnPermissionLevel aProtocolSolicitationSelectionApplyingPermissionLevel,
			BCnPermissionLevel aProtocolSolicitationCarPoolApplyingPermissionLevel,
			BCnPermissionLevel aProtocolSolicitationCarModelApplyingPermissionLevel,
			BCnPermissionLevel aProtocolSolicitationSubmittingPermissionLevel) {

		fillModificationResultOTO(aProtocolSolicitationCommonModificationResultOTO, aIsSuccess, aMessageOTO);

		aProtocolSolicitationCommonModificationResultOTO.setCarPoolDataRefreshNeeded(aIsCarPoolDataRefreshNeeded);
		aProtocolSolicitationCommonModificationResultOTO.setCarModelDataRefreshNeeded(aIsCarModelDataRefreshNeeded);

		aProtocolSolicitationCommonModificationResultOTO.setProtocolSolicitationSelectionApplyingPermissionLevel(
				aProtocolSolicitationSelectionApplyingPermissionLevel);
		aProtocolSolicitationCommonModificationResultOTO.setProtocolSolicitationCarPoolApplyingPermissionLevel(
				aProtocolSolicitationCarPoolApplyingPermissionLevel);
		aProtocolSolicitationCommonModificationResultOTO.setProtocolSolicitationCarModelApplyingPermissionLevel(
				aProtocolSolicitationCarModelApplyingPermissionLevel);
		aProtocolSolicitationCommonModificationResultOTO.setProtocolSolicitationSubmittingPermissionLevel(
				aProtocolSolicitationSubmittingPermissionLevel);

		return aProtocolSolicitationCommonModificationResultOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationCarModelItemOTO}
	 *
	 * @param aProtocolSolicitationCarModelItemOTO TO to fill
	 * @param aProtocolSolicitationCarModelFlatItemOTO flat item OTO
	 * @param aRequestedCarCountOTO requested car count
	 * @param aRequestedDiscountOTO requested discount OTO
	 * @param aCarModelCommentOTO car model comment
	 * @param aIsDefaultDiscount is default discount
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationCarModelItemOTO fillProtocolSolicitationCarModelItemOTO(
			BCigdProtocolSolicitationCarModelItemOTO aProtocolSolicitationCarModelItemOTO,
			BCiProtocolSolicitationCarModelFlatItemOTO aProtocolSolicitationCarModelFlatItemOTO,
			BCiIntegerCellValueOTO aRequestedCarCountOTO,
			BCiBigDecimalCellValueOTO aRequestedDiscountOTO,
			BCiStringCellValueOTO aCarModelCommentOTO,
			boolean aIsDefaultDiscount) {

		fillProtocolSolicitationCarModelItemOTO(
				aProtocolSolicitationCarModelItemOTO,
				aProtocolSolicitationCarModelFlatItemOTO.getCarModelId(),
				aProtocolSolicitationCarModelFlatItemOTO.getCarModelCode(),
				aProtocolSolicitationCarModelFlatItemOTO.getCarModelName(),
				aProtocolSolicitationCarModelFlatItemOTO.getCurrentCarCount(),
				aProtocolSolicitationCarModelFlatItemOTO.getCurrentDiscount(),
				aRequestedCarCountOTO,
				aRequestedDiscountOTO,
				aCarModelCommentOTO,
				aIsDefaultDiscount,
				aProtocolSolicitationCarModelFlatItemOTO.getSortOrder());

		return aProtocolSolicitationCarModelItemOTO;
	}

	/**
	 * @param aProtocolSolicitationCarModelItemOTO TO to fill
	 * @param aCarModelId car model id
	 * @param aCarModelCode car model code
	 * @param aCarModelName car model name
	 * @param aCurrentCarCount current car count
	 * @param aCurrentDiscount current discount
	 * @param aRequestedCarCountOTO requested car count
	 * @param aRequestedDiscountOTO requested discount OTO
	 * @param aCarModelCommentOTO car model comment
	 * @param aIsDefaultDiscount is default discount
	 * @param aSortOrder sort order
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationCarModelItemOTO fillProtocolSolicitationCarModelItemOTO(
			BCigdProtocolSolicitationCarModelItemOTO aProtocolSolicitationCarModelItemOTO,
			BCcDataId aCarModelId,
			String aCarModelCode,
			String aCarModelName,
			Integer aCurrentCarCount,
			BigDecimal aCurrentDiscount,
			BCiIntegerCellValueOTO aRequestedCarCountOTO,
			BCiBigDecimalCellValueOTO aRequestedDiscountOTO,
			BCiStringCellValueOTO aCarModelCommentOTO,
			boolean aIsDefaultDiscount,
			Integer aSortOrder) {

		aProtocolSolicitationCarModelItemOTO.setCarModelId(aCarModelId);
		aProtocolSolicitationCarModelItemOTO.setCarModelCode(aCarModelCode);
		aProtocolSolicitationCarModelItemOTO.setCarModelName(aCarModelName);
		aProtocolSolicitationCarModelItemOTO.setCurrentCarCount(aCurrentCarCount);
		aProtocolSolicitationCarModelItemOTO.setCurrentDiscount(aCurrentDiscount);
		aProtocolSolicitationCarModelItemOTO.setRequestedCarCount(aRequestedCarCountOTO);
		aProtocolSolicitationCarModelItemOTO.setRequestedDiscount(aRequestedDiscountOTO);
		aProtocolSolicitationCarModelItemOTO.setCarModelComment(aCarModelCommentOTO);
		aProtocolSolicitationCarModelItemOTO.setDefaultDiscount(aIsDefaultDiscount);
		aProtocolSolicitationCarModelItemOTO.setSortOrder(aSortOrder);


		return aProtocolSolicitationCarModelItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationCarModelBrowseViewOTO}
	 *
	 * @param aProtocolSolicitationCarModelBrowseViewOTO TO to fill
	 * @param aDataList data list
	 * @param aCount count
	 * @param aProtocolSolicitationOtherCarModelsItemOTO other car models item
	 * @param aProtocolSolicitationEO protocol solicitation EO
	 * @param aMessage message
	 * @param aProtocolSolicitationCarModelListExportPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationCarModelBrowseViewOTO fillProtocolSolicitationCarModelBrowseViewOTO(
			BCigdProtocolSolicitationCarModelBrowseViewOTO aProtocolSolicitationCarModelBrowseViewOTO,
			List<BCiProtocolSolicitationCarModelItemOTO> aDataList,
			Long aCount,
			BCiProtocolSolicitationCarModelItemOTO aProtocolSolicitationOtherCarModelsItemOTO,
			BCcProtocolSolicitationEO aProtocolSolicitationEO,
			String aMessage, BCnPermissionLevel aProtocolSolicitationCarModelListExportPermissionLevel) {

		fillBaseDataList(aProtocolSolicitationCarModelBrowseViewOTO, aDataList, aCount);
		aProtocolSolicitationCarModelBrowseViewOTO.setProtocolSolicitationOtherCarModelsItem(aProtocolSolicitationOtherCarModelsItemOTO);
		aProtocolSolicitationCarModelBrowseViewOTO.setMessage(aMessage);

		aProtocolSolicitationCarModelBrowseViewOTO.setProtocolSolicitationCarModelListExportPermissionLevel(
				aProtocolSolicitationCarModelListExportPermissionLevel);

		return aProtocolSolicitationCarModelBrowseViewOTO;
	}

	/**
	 * Fills {@link com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarModelModificationResultOTO}
	 *
	 * @param aProtocolSolicitationCarModelModificationResultOTO TO to fill
	 * @param aIsSuccess is success
	 * @param aMessageOTO message OTO
	 * @param aIsCarPoolDataRefreshNeeded is refresh needed
	 * @param aIsCarModelDataRefreshNeeded is refresh needed
	 * @param aProtocolSolicitationCarModelItemOTO current item
	 * @param aProtocolSolicitationSelectionApplyingPermissionLevel permission level
	 * @param aProtocolSolicitationCarPoolApplyingPermissionLevel permission level
	 * @param aProtocolSolicitationCarModelApplyingPermissionLevel permission level
	 * @param aProtocolSolicitationSubmittingPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationCarModelModificationResultOTO fillProtocolSolicitationCarModelModificationResultOTO(
			BCigdProtocolSolicitationCarModelModificationResultOTO aProtocolSolicitationCarModelModificationResultOTO,
			boolean aIsSuccess,
			BCiMessageOTO aMessageOTO,
			boolean aIsCarPoolDataRefreshNeeded,
			boolean aIsCarModelDataRefreshNeeded,
			BCiProtocolSolicitationCarModelItemOTO aProtocolSolicitationCarModelItemOTO,
			BCnPermissionLevel aProtocolSolicitationSelectionApplyingPermissionLevel,
			BCnPermissionLevel aProtocolSolicitationCarPoolApplyingPermissionLevel,
			BCnPermissionLevel aProtocolSolicitationCarModelApplyingPermissionLevel,
			BCnPermissionLevel aProtocolSolicitationSubmittingPermissionLevel) {

		fillProtocolSolicitationCommonModificationResultOTO(
				aProtocolSolicitationCarModelModificationResultOTO,
				aIsSuccess,
				aMessageOTO,
				aIsCarPoolDataRefreshNeeded,
				aIsCarModelDataRefreshNeeded,
				aProtocolSolicitationSelectionApplyingPermissionLevel,
				aProtocolSolicitationCarPoolApplyingPermissionLevel,
				aProtocolSolicitationCarModelApplyingPermissionLevel,
				aProtocolSolicitationSubmittingPermissionLevel);
		aProtocolSolicitationCarModelModificationResultOTO.setCurrentProtocolSolicitationCarModelItem(aProtocolSolicitationCarModelItemOTO);
		return aProtocolSolicitationCarModelModificationResultOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationCarPoolDescriptionOTO}
	 *
	 * @param aProtocolSolicitationCarPoolDescriptionOTO OTO to fill
	 * @param aIdent ident
	 * @param aLabel label
	 * @return Filled OTO
	 */
	public BCigdProtocolSolicitationCarPoolDescriptionOTO fillProtocolSolicitationCarPoolDescriptionOTO(
			BCigdProtocolSolicitationCarPoolDescriptionOTO aProtocolSolicitationCarPoolDescriptionOTO,
			String aIdent,
			String aLabel) {

		aProtocolSolicitationCarPoolDescriptionOTO.setBrandIdent(aIdent);
		aProtocolSolicitationCarPoolDescriptionOTO.setLabel(aLabel);

		return aProtocolSolicitationCarPoolDescriptionOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationCarPoolSegmentItemOTO}
	 *
	 * @param aProtocolSolicitationCarPoolSegmentItemOTO TO to fill
	 * @param aCarPoolSegmentFiller car pool segment filler
	 * @param aIsComparisonDataSupported comparison dat supported
	 * @param aSourceCarCountMap source car count map
	 * @param aComparisonCarCountMap source car count map
	 * @param aModificationPermissionLevel modification permission level
	 * @return Filled OTO
	 */
	public BCigdProtocolSolicitationCarPoolSegmentItemOTO fillProtocolSolicitationCarPoolSegmentItemOTO(
			BCigdProtocolSolicitationCarPoolSegmentItemOTO aProtocolSolicitationCarPoolSegmentItemOTO,
			Consumer<BCigdCarPoolSegmentItemOTO> aCarPoolSegmentFiller,
			boolean aIsComparisonDataSupported, Map<String, Integer> aSourceCarCountMap,
			Map<String, Integer> aComparisonCarCountMap,
			BCnPermissionLevel aModificationPermissionLevel) {

		Map<String, BCiProtocolSolicitationCarPoolCarCountCellValueOTO> carCountMap = Stream.concat(
				aSourceCarCountMap.keySet().stream(),
				aComparisonCarCountMap.keySet().stream()).distinct().map(e -> {
			Integer sourceCarCount = aSourceCarCountMap.get(e);
			Integer comparisonCarCount = aComparisonCarCountMap.get(e);

			BCigdProtocolSolicitationCarPoolCarCountCellValueOTO cellValueOTO = fillProtocolSolicitationCarPoolCarCountCellValueOTO(
					new BCcgdProtocolSolicitationCarPoolCarCountCellValueOTO(),
					sourceCarCount,
					comparisonCarCount,
					aIsComparisonDataSupported,
					aModificationPermissionLevel);

			return Pair.of(e, cellValueOTO);
		}).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

		aCarPoolSegmentFiller.accept(aProtocolSolicitationCarPoolSegmentItemOTO);
		aProtocolSolicitationCarPoolSegmentItemOTO.setCarCountMap(carCountMap);

		return aProtocolSolicitationCarPoolSegmentItemOTO;
	}

	private BCigdProtocolSolicitationCarPoolCarCountCellValueOTO fillProtocolSolicitationCarPoolCarCountCellValueOTO(
			BCigdProtocolSolicitationCarPoolCarCountCellValueOTO aProtocolSolicitationCarPoolCarCountCellValueOTO,
			Integer aCarCount,
			Integer aComparisonCarCount,
			boolean aIsComparisonDataSupported,
			BCnPermissionLevel aModificationPermissionLevel) {

		fillIntegerCellValueOTO(
				aProtocolSolicitationCarPoolCarCountCellValueOTO,
				aCarCount,
				null,
				false,
				0,
				null,
				null,
				aModificationPermissionLevel);
		aProtocolSolicitationCarPoolCarCountCellValueOTO.setHighlighted(
				aIsComparisonDataSupported && !BCsObjectUtils.objectsEqual(aCarCount, aComparisonCarCount));

		return aProtocolSolicitationCarPoolCarCountCellValueOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationCarPoolDataOTO}
	 *
	 * @param aProtocolSolicitationCarPoolDataOTO TO to fill
	 * @param aProtocolSolicitationEO protocol solicitation EO
	 * @param aAvailableCarPoolTypeList available car pool types
	 * @param aCarPoolSegmentItemList segment list
	 * @param aCarPoolDescriptionList description list
	 * @param aTotalCarCount total car count
	 * @param aProtocolSolicitationCarPoolModificationPermission permission level
	 * @return filled OTO
	 */
	public BCigdProtocolSolicitationCarPoolDataOTO fillProtocolSolicitationCarPoolDataOTO(
			BCigdProtocolSolicitationCarPoolDataOTO aProtocolSolicitationCarPoolDataOTO,
			BCcProtocolSolicitationEO aProtocolSolicitationEO,
			List<BCnProtocolSolicitationCarPoolType> aAvailableCarPoolTypeList,
			List<BCiProtocolSolicitationCarPoolSegmentItemOTO> aCarPoolSegmentItemList,
			List<BCiProtocolSolicitationCarPoolDescriptionOTO> aCarPoolDescriptionList,
			Integer aTotalCarCount, BCnPermissionLevel aProtocolSolicitationCarPoolModificationPermission) {

		aProtocolSolicitationCarPoolDataOTO.setCarPoolType(aProtocolSolicitationEO.getCarPoolType());
		aProtocolSolicitationCarPoolDataOTO.setAvailableCarPoolTypeList(aAvailableCarPoolTypeList);

		aProtocolSolicitationCarPoolDataOTO.setCarPoolSegmentList(aCarPoolSegmentItemList);
		aProtocolSolicitationCarPoolDataOTO.setCarPoolDescriptionList(aCarPoolDescriptionList);
		aProtocolSolicitationCarPoolDataOTO.setTotalCarCount(aTotalCarCount);

		aProtocolSolicitationCarPoolDataOTO.setProtocolSolicitationCarPoolModificationPermissionLevel(
				aProtocolSolicitationCarPoolModificationPermission);

		return aProtocolSolicitationCarPoolDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationCarPoolModificationResultOTO}
	 *
	 * @param aProtocolSolicitationCarPoolModificationResultOTO TO to fill
	 * @param aIsSuccess is success
	 * @param aMessageOTO message
	 * @param aIsCarPoolDataRefreshNeeded refresh needed
	 * @param aIsCarModelDataRefreshNeeded refresh needed
	 * @param aSkippableMessageList message list
	 * @param aProtocolSolicitationCarPoolDataOTO car pool data
	 * @param aProtocolSolicitationSelectionApplyingPermissionLevel permission level
	 * @param aProtocolSolicitationCarPoolApplyingPermissionLevel permission level
	 * @param aProtocolSolicitationCarModelApplyingPermissionLevel permission level
	 * @param aProtocolSolicitationSubmittingPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationCarPoolModificationResultOTO fillProtocolSolicitationCarPoolModificationResultOTO(
			BCigdProtocolSolicitationCarPoolModificationResultOTO aProtocolSolicitationCarPoolModificationResultOTO,
			boolean aIsSuccess,
			BCiMessageOTO aMessageOTO,
			boolean aIsCarPoolDataRefreshNeeded,
			boolean aIsCarModelDataRefreshNeeded,
			List<BCiSkippableMessageOTO> aSkippableMessageList,
			BCiProtocolSolicitationCarPoolDataOTO aProtocolSolicitationCarPoolDataOTO,
			BCnPermissionLevel aProtocolSolicitationSelectionApplyingPermissionLevel,
			BCnPermissionLevel aProtocolSolicitationCarPoolApplyingPermissionLevel,
			BCnPermissionLevel aProtocolSolicitationCarModelApplyingPermissionLevel,
			BCnPermissionLevel aProtocolSolicitationSubmittingPermissionLevel) {

		fillProtocolSolicitationCommonModificationResultOTO(
				aProtocolSolicitationCarPoolModificationResultOTO,
				aIsSuccess,
				aMessageOTO,
				aIsCarPoolDataRefreshNeeded,
				aIsCarModelDataRefreshNeeded,
				aProtocolSolicitationSelectionApplyingPermissionLevel,
				aProtocolSolicitationCarPoolApplyingPermissionLevel,
				aProtocolSolicitationCarModelApplyingPermissionLevel,
				aProtocolSolicitationSubmittingPermissionLevel);
		aProtocolSolicitationCarPoolModificationResultOTO.setSkippableMessageList(aSkippableMessageList);
		aProtocolSolicitationCarPoolModificationResultOTO.setCarPoolData(aProtocolSolicitationCarPoolDataOTO);
		return aProtocolSolicitationCarPoolModificationResultOTO;
	}

	/**
	 * Fills {@link BCiScoringGroupKeyValueOTO}
	 *
	 * @param aScoringGroupKeyValueOTO TO to fill
	 * @param aScoringGroupEO scoring group EO
	 * @param aPromoCodeFieldPermissionLevel field permission
	 * @return filled TO
	 */
	public BCigdScoringGroupKeyValueOTO fillScoringGroupKeyValueOTO(
			BCigdScoringGroupKeyValueOTO aScoringGroupKeyValueOTO,
			BCcScoringGroupEO aScoringGroupEO,
			BCnPermissionLevel aPromoCodeFieldPermissionLevel) {

		fillLibraryItemOTO(aScoringGroupKeyValueOTO, aScoringGroupEO);
		aScoringGroupKeyValueOTO.setPromoCodeFieldPermissionLevel(aPromoCodeFieldPermissionLevel);

		return aScoringGroupKeyValueOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationCarModelDataModificationResultOTO}
	 *
	 * @param aProtocolSolicitationCarModelDataModificationResultOTO TO to fill
	 * @param aSuccess success
	 * @param aMessageOTO message OTO
	 * @param aProtocolSolicitationDataOTO protocol solicitation data OTO
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationCarModelDataModificationResultOTO fillProtocolSolicitationCarModelDataModificationResultOTO(
			BCigdProtocolSolicitationCarModelDataModificationResultOTO aProtocolSolicitationCarModelDataModificationResultOTO,
			boolean aSuccess,
			BCiMessageOTO aMessageOTO,
			BCiProtocolSolicitationDataOTO aProtocolSolicitationDataOTO) {

		fillModificationResultOTO(aProtocolSolicitationCarModelDataModificationResultOTO, aSuccess, aMessageOTO);
		aProtocolSolicitationCarModelDataModificationResultOTO.setNewProtocolSolicitationData(aProtocolSolicitationDataOTO);

		return aProtocolSolicitationCarModelDataModificationResultOTO;
	}

}
