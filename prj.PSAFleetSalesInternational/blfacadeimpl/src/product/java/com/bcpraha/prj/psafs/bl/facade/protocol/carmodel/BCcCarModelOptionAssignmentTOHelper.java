package com.bcpraha.prj.psafs.bl.facade.protocol.carmodel;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBigDecimalCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBooleanCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel.BCiCarModelOptionAssignmentFlatItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentSummaryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCigdCarModelOptionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCigdCarModelOptionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCigdCarModelOptionAssignmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCigdCarModelOptionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCigdCarModelOptionAssignmentSummaryDataOTO;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;

/**
 * <p>
 * Title: {@link BCcCarModelOptionAssignmentTOHelper}
 * </p>
 * <p>
 * Description: Car model option assignment TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.11.2021 12:31
 */
@Service
public class BCcCarModelOptionAssignmentTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiCarModelOptionAssignmentDetailOTO}
	 *
	 * @param aCarModelOptionAssignmentDetailOTO OTO to fill
	 * @param aCarModelOptionAssignmentTransactionId car model option assignment transaction id
	 * @param aCarModelEO car model
	 * @param aExternalCarLineEO car line
	 * @param aDiscountType discount type
	 * @param aDiscount discount
	 * @param aDiscountAmount discount amount
	 * @param aCurrencySymbol currency symbol
	 * @param aCarModelOptionCount option count
	 * @param aSummaryData summary data
	 * @param aViewCarModelOptionAssignmentListPermissionLevel view car model option assignment list permission level
	 * @param aCarModelOptionAssignmentModificationPermissionLevel car model option assignment modification permission level
	 * @return filled OTO
	 */
	public BCigdCarModelOptionAssignmentDetailOTO fillCarModelOptionAssignmentDetailOTO(
			BCigdCarModelOptionAssignmentDetailOTO aCarModelOptionAssignmentDetailOTO,
			BCcDataId aCarModelOptionAssignmentTransactionId,
			BCiCarModelEO aCarModelEO,
			BCcExternalCarLineEO aExternalCarLineEO,
			BCnDiscountType aDiscountType,
			BigDecimal aDiscount,
			BigDecimal aDiscountAmount,
			String aCurrencySymbol,
			Integer aCarModelOptionCount,
			BCiCarModelOptionAssignmentSummaryDataOTO aSummaryData,
			BCnPermissionLevel aViewCarModelOptionAssignmentListPermissionLevel,
			BCnPermissionLevel aCarModelOptionAssignmentModificationPermissionLevel) {

		aCarModelOptionAssignmentDetailOTO.setCarModelOptionAssignmentTransactionId(aCarModelOptionAssignmentTransactionId);
		aCarModelOptionAssignmentDetailOTO.setCarModelCode(aCarModelEO.getCarModelCode());
		aCarModelOptionAssignmentDetailOTO.setCarModelName(aCarModelEO.getCarModelName());
		aCarModelOptionAssignmentDetailOTO.setCarModelOptionCount(aCarModelOptionCount);
		aCarModelOptionAssignmentDetailOTO.setCarLineCode(aExternalCarLineEO != null ? aExternalCarLineEO.getCarLineCode() : null);
		aCarModelOptionAssignmentDetailOTO.setDiscountType(aDiscountType);
		aCarModelOptionAssignmentDetailOTO.setDiscount(aDiscount);
		aCarModelOptionAssignmentDetailOTO.setDiscountAmount(aDiscountAmount);
		aCarModelOptionAssignmentDetailOTO.setCurrencySymbol(aCurrencySymbol);
		aCarModelOptionAssignmentDetailOTO.setSummaryData(aSummaryData);
		aCarModelOptionAssignmentDetailOTO.setViewCarModelOptionAssignmentListPermissionLevel(aViewCarModelOptionAssignmentListPermissionLevel);
		aCarModelOptionAssignmentDetailOTO.setCarModelOptionAssignmentModificationPermissionLevel(
				aCarModelOptionAssignmentModificationPermissionLevel);

		return aCarModelOptionAssignmentDetailOTO;
	}

	/**
	 * Fills {@link BCiCarModelOptionAssignmentSummaryDataOTO}
	 *
	 * @param aCarModelOptionAssignmentSummaryDataOTO OTO to fill
	 * @param aCarModelOptionWithDiscountCount car model option
	 * @return filled OTO
	 */
	public BCigdCarModelOptionAssignmentSummaryDataOTO fillCarModelOptionAssignmentSummaryDataOTO(
			BCigdCarModelOptionAssignmentSummaryDataOTO aCarModelOptionAssignmentSummaryDataOTO,
			Integer aCarModelOptionWithDiscountCount) {

		aCarModelOptionAssignmentSummaryDataOTO.setCarModelOptionWithDiscountCount(aCarModelOptionWithDiscountCount);

		return aCarModelOptionAssignmentSummaryDataOTO;
	}

	/**
	 * Fills {@link BCiCarModelOptionAssignmentBrowseViewOTO}
	 *
	 * @param aCarModelOptionAssignmentBrowseViewOTO OTO to fill
	 * @param aCarModelOptionAssignmentItemList car model option assignment item list
	 * @param aTotalCount total count OTO
	 * @param aCarModelOptionListExportPermissionLevel permission
	 * @return filled OTO
	 */
	public BCigdCarModelOptionAssignmentBrowseViewOTO fillCarModelOptionAssignmentBrowseViewOTO(
			BCigdCarModelOptionAssignmentBrowseViewOTO aCarModelOptionAssignmentBrowseViewOTO,
			List<BCiCarModelOptionAssignmentItemOTO> aCarModelOptionAssignmentItemList,
			Long aTotalCount, BCnPermissionLevel aCarModelOptionListExportPermissionLevel) {

		fillBaseDataList(aCarModelOptionAssignmentBrowseViewOTO, aCarModelOptionAssignmentItemList, aTotalCount);
		aCarModelOptionAssignmentBrowseViewOTO.setCarModelOptionListExportPermissionLevel(aCarModelOptionListExportPermissionLevel);
		return aCarModelOptionAssignmentBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCarModelOptionAssignmentItemOTO}
	 *
	 * @param aCarModelOptionAssignmentItemOTO OTO to fill
	 * @param aIsSelected selected
	 * @param aCarModelOptionAssignmentFlatItemOTO car model option assignment flat item OTO
	 * @param aDiscountOTO discount OTO
	 * @param aDiscountAmountOTO discount amount OTO
	 * @return filled OTO
	 */
	public BCigdCarModelOptionAssignmentItemOTO fillCarModelOptionAssignmentItemOTO(
			BCigdCarModelOptionAssignmentItemOTO aCarModelOptionAssignmentItemOTO,
			BCiCarModelOptionAssignmentFlatItemOTO aCarModelOptionAssignmentFlatItemOTO,
			BCiBooleanCellValueOTO aIsSelected,
			BCiBigDecimalCellValueOTO aDiscountOTO,
			BCiBigDecimalCellValueOTO aDiscountAmountOTO) {

		aCarModelOptionAssignmentItemOTO.setCarModelOptionId(aCarModelOptionAssignmentFlatItemOTO.getCarModelOptionId());
		aCarModelOptionAssignmentItemOTO.setCarModelOptionCode(aCarModelOptionAssignmentFlatItemOTO.getCarModelOptionCode());
		aCarModelOptionAssignmentItemOTO.setCarModelOptionName(aCarModelOptionAssignmentFlatItemOTO.getCarModelOptionName());
		aCarModelOptionAssignmentItemOTO.setCarModelOptionCategoryName(aCarModelOptionAssignmentFlatItemOTO.getCarModelOptionCategoryName());
		aCarModelOptionAssignmentItemOTO.setCarModelOptionType(aCarModelOptionAssignmentFlatItemOTO.getCarModelOptionType());
		aCarModelOptionAssignmentItemOTO.setMinimalPrice(aCarModelOptionAssignmentFlatItemOTO.getMinimalPrice());
		aCarModelOptionAssignmentItemOTO.setMaximalPrice(aCarModelOptionAssignmentFlatItemOTO.getMaximalPrice());
		aCarModelOptionAssignmentItemOTO.setIsSelected(aIsSelected);
		aCarModelOptionAssignmentItemOTO.setDiscount(aDiscountOTO);
		aCarModelOptionAssignmentItemOTO.setDiscountAmount(aDiscountAmountOTO);
		aCarModelOptionAssignmentItemOTO.setChangeTimestamp(
				aCarModelOptionAssignmentFlatItemOTO.getChangeDate() != null
						? aCarModelOptionAssignmentFlatItemOTO.getChangeDate().getTime()
						: null);

		return aCarModelOptionAssignmentItemOTO;
	}

	/**
	 * Fills {@link BCiCarModelOptionAssignmentModificationResultOTO}
	 *
	 * @param aCarModelOptionAssignmentModificationResultOTO TO to fill
	 * @param aIsSuccess is success
	 * @param aMessageOTO message
	 * @param aCurrentCarModelOptionAssignmentItemOTO current car model option assignment item oto
	 * @param aSummaryDataOTO summary data OTO
	 * @return Filled OTO
	 */
	public BCigdCarModelOptionAssignmentModificationResultOTO fillCarModelOptionAssignmentModificationResultOTO(
			BCigdCarModelOptionAssignmentModificationResultOTO aCarModelOptionAssignmentModificationResultOTO,
			boolean aIsSuccess,
			BCiMessageOTO aMessageOTO,
			BCiCarModelOptionAssignmentItemOTO aCurrentCarModelOptionAssignmentItemOTO,
			BCiCarModelOptionAssignmentSummaryDataOTO aSummaryDataOTO) {

		aCarModelOptionAssignmentModificationResultOTO.setSuccess(aIsSuccess);
		aCarModelOptionAssignmentModificationResultOTO.setMessage(aMessageOTO);

		aCarModelOptionAssignmentModificationResultOTO.setCurrentCarModelOptionAssignmentItem(aCurrentCarModelOptionAssignmentItemOTO);
		aCarModelOptionAssignmentModificationResultOTO.setSummaryData(aSummaryDataOTO);

		return aCarModelOptionAssignmentModificationResultOTO;
	}

}
