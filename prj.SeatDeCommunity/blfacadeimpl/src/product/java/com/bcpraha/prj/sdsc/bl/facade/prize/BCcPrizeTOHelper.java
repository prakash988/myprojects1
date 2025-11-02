package com.bcpraha.prj.sdsc.bl.facade.prize;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeState;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiAcceptedPrizeItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiNewPrizeItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiPrizeItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiRefusedPrizeItemOTO;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCcgdAcceptedPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCcgdNewPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCcgdPrizeAcceptanceDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCcgdPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCcgdRefusedPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiAcceptedPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiNewPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeAcceptanceDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeModificationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiRefusedPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCigdAcceptedPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCigdNewPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCigdPrizeModificationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCigdPrizeModificationResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCigdRefusedPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCnPrizeAcceptanceDecisionType;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.report.BCiProfitTaxationReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.report.BCiProfitTaxationReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.report.BCigdProfitTaxationReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.report.BCigdProfitTaxationReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSystemNotificationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCigdSystemNotificationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCnSystemNotificationType;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcPrizeTOHelper}
 * </p>
 * <p>
 * Description: Prize TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 5/7/2019 12:58 PM
 */
@Service
public class BCcPrizeTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiAcceptedPrizeBrowseViewOTO}
	 *
	 * @param aAcceptedPrizeBrowseViewOTO accepted prize browse view TO to be filled
	 * @param aAcceptedPrizeItemList accepted prize item list
	 * @param aCount item count
	 * @param aYear the year
	 * @param aTotalTaxPaidBySeat total tax paid by seat
	 * @param aMaxTaxPaidBySeat max tax paid by seat
	 * @param aAcceptedPrizeListExportPermissionLevel permission level
	 * @param aProfitTaxationReportGenerationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdAcceptedPrizeBrowseViewOTO fillAcceptedPrizeBrowseViewOTO(
			BCcgdAcceptedPrizeBrowseViewOTO aAcceptedPrizeBrowseViewOTO,
			List<BCiAcceptedPrizeItemOTO> aAcceptedPrizeItemList,
			Long aCount,
			Integer aYear,
			BigDecimal aTotalTaxPaidBySeat,
			BigDecimal aMaxTaxPaidBySeat, BCnPermissionLevel aAcceptedPrizeListExportPermissionLevel,
			BCnPermissionLevel aProfitTaxationReportGenerationPermissionLevel) {

		fillBaseDataList(aAcceptedPrizeBrowseViewOTO, aAcceptedPrizeItemList, aCount);

		aAcceptedPrizeBrowseViewOTO.setSelectedYear(aYear);
		aAcceptedPrizeBrowseViewOTO.setTotalTaxPaidBySeat(aTotalTaxPaidBySeat);
		aAcceptedPrizeBrowseViewOTO.setMaxTaxPaidBySeat(aMaxTaxPaidBySeat);
		aAcceptedPrizeBrowseViewOTO.setAcceptedPrizeListExportPermissionLevel(aAcceptedPrizeListExportPermissionLevel);
		aAcceptedPrizeBrowseViewOTO.setProfitTaxationReportGenerationPermissionLevel(aProfitTaxationReportGenerationPermissionLevel);

		return aAcceptedPrizeBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiNewPrizeBrowseViewOTO}
	 *
	 * @param aNewPrizeBrowseViewOTO new prize browse view TO to be filled
	 * @param aNewPrizeItemList new prize item list
	 * @param aCount item count
	 * @param aYear year
	 * @param aNewPrizeListExportPermissionLevel permission level
	 * @param aPrizeAcceptanceDecidingPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdNewPrizeBrowseViewOTO fillNewPrizeBrowseViewOTO(
			BCcgdNewPrizeBrowseViewOTO aNewPrizeBrowseViewOTO,
			List<BCiNewPrizeItemOTO> aNewPrizeItemList,
			Long aCount,
			Integer aYear,
			BCnPermissionLevel aNewPrizeListExportPermissionLevel,
			BCnPermissionLevel aPrizeAcceptanceDecidingPermissionLevel) {

		fillBaseDataList(aNewPrizeBrowseViewOTO, aNewPrizeItemList, aCount);

		aNewPrizeBrowseViewOTO.setSelectedYear(aYear);
		aNewPrizeBrowseViewOTO.setNewPrizeListExportPermissionLevel(aNewPrizeListExportPermissionLevel);
		aNewPrizeBrowseViewOTO.setPrizeAcceptanceDecidingPermissionLevel(aPrizeAcceptanceDecidingPermissionLevel);

		return aNewPrizeBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiRefusedPrizeBrowseViewOTO}
	 *
	 * @param aRefusedBrowseViewOTO refused prize browse view TO to be filled
	 * @param aRefusedPrizeItemList refused prize item list
	 * @param aCount item count
	 * @param aYear year
	 * @param aRefusedPrizeListExportPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdRefusedPrizeBrowseViewOTO fillRefusedPrizeBrowseViewOTO(
			BCcgdRefusedPrizeBrowseViewOTO aRefusedBrowseViewOTO,
			List<BCiRefusedPrizeItemOTO> aRefusedPrizeItemList,
			Long aCount,
			Integer aYear,
			BCnPermissionLevel aRefusedPrizeListExportPermissionLevel) {

		fillBaseDataList(aRefusedBrowseViewOTO, aRefusedPrizeItemList, aCount);

		aRefusedBrowseViewOTO.setSelectedYear(aYear);
		aRefusedBrowseViewOTO.setRefusedPrizeListExportPermissionLevel(aRefusedPrizeListExportPermissionLevel);

		return aRefusedBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiPrizeBrowseViewOTO}
	 *
	 * @param aPrizeBrowseViewOTO prize browse view TO to be filled
	 * @param aPrizeItemList prize item list
	 * @param aCount item count
	 * @param aYear year
	 * @param aPrizeListExportPermissionLevel permission level
	 * @param aPrizeModificationPermissionLevel permission level
	 * @param aPrizeImportPermissionLevel permission level for prize import
	 * @return filled TO
	 */
	public BCiPrizeBrowseViewOTO fillPrizeBrowseViewOTO(
			BCcgdPrizeBrowseViewOTO aPrizeBrowseViewOTO,
			List<BCiPrizeItemOTO> aPrizeItemList,
			Long aCount,
			Integer aYear,
			BCnPermissionLevel aPrizeListExportPermissionLevel,
			BCnPermissionLevel aPrizeModificationPermissionLevel,
			BCnPermissionLevel aPrizeImportPermissionLevel) {

		fillBaseDataList(aPrizeBrowseViewOTO, aPrizeItemList, aCount);

		aPrizeBrowseViewOTO.setPrizeListExportPermissionLevel(aPrizeListExportPermissionLevel);
		aPrizeBrowseViewOTO.setPrizeModificationPermissionLevel(aPrizeModificationPermissionLevel);
		aPrizeBrowseViewOTO.setPrizeImportPermissionLevel(aPrizeImportPermissionLevel);

		return aPrizeBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiPrizeAcceptanceDataOTO}
	 *
	 * @param aPrizeAcceptanceDataOTO prize acceptance data TO to be filled
	 * @param aPrizeEO prize EO
	 * @param aAvailablePrizeAcceptanceDecisionTypeList available prize acceptance decision type list
	 * @return filled TO
	 */
	public BCiPrizeAcceptanceDataOTO fillPrizeAcceptanceDataOTO(
			BCcgdPrizeAcceptanceDataOTO aPrizeAcceptanceDataOTO,
			BCcPrizeEO aPrizeEO,
			List<BCnPrizeAcceptanceDecisionType> aAvailablePrizeAcceptanceDecisionTypeList) {

		BCcPrizeDefinitionEO prizeDefinitionEO = aPrizeEO.getPrizeDefinition();
		BigDecimal totalPrice = BCsCommonUtils.multiplyBigDecimals(
				prizeDefinitionEO.getPrice(),
				BigDecimal.valueOf(aPrizeEO.getPrizeCount()),
				2,
				false);

		BCnPrizeAcceptanceDecisionType prizeAcceptanceDecisionType = (aAvailablePrizeAcceptanceDecisionTypeList != null
				&& !aAvailablePrizeAcceptanceDecisionTypeList.isEmpty())
				? aAvailablePrizeAcceptanceDecisionTypeList.get(0)
				: BCnPrizeAcceptanceDecisionType.ACCEPT;

		aPrizeAcceptanceDataOTO.setPrizeId(aPrizeEO.getPrizeId());
		aPrizeAcceptanceDataOTO.setPrizeName(prizeDefinitionEO.getPrizeName());
		aPrizeAcceptanceDataOTO.setRefusalDeadline(prizeDefinitionEO.getRefusalDeadline());
		aPrizeAcceptanceDataOTO.setPrice(prizeDefinitionEO.getPrice());
		aPrizeAcceptanceDataOTO.setCount(aPrizeEO.getPrizeCount());
		aPrizeAcceptanceDataOTO.setTotalPrice(totalPrice);
		aPrizeAcceptanceDataOTO.setWonAt(aPrizeEO.getWonAt());
		aPrizeAcceptanceDataOTO.setPrizeAcceptanceDecisionType(prizeAcceptanceDecisionType);
		aPrizeAcceptanceDataOTO.setAvailablePrizeAcceptanceDecisionTypeList(aAvailablePrizeAcceptanceDecisionTypeList);

		return aPrizeAcceptanceDataOTO;
	}

	/**
	 * Fills {@link BCiProfitTaxationReportItemOTO}
	 *
	 * @param aProfitTaxationReportItemOTO TO to fill
	 * @param aPrizeDefinitionEO the prize definition EO
	 * @param aPrizeCount the prize count
	 * @param aTotalPrice the total price
	 * @param aPrizeAvailableAt the prize available at
	 * @return Filled OTO
	 */
	public BCigdProfitTaxationReportItemOTO fillProfitTaxationReportItemOTO(
			BCigdProfitTaxationReportItemOTO aProfitTaxationReportItemOTO,
			BCcPrizeDefinitionEO aPrizeDefinitionEO,
			Integer aPrizeCount,
			BigDecimal aTotalPrice,
			Date aPrizeAvailableAt) {

		aProfitTaxationReportItemOTO.setPrizeName(aPrizeDefinitionEO.getPrizeName());
		aProfitTaxationReportItemOTO.setPrice(aPrizeDefinitionEO.getPrice());
		aProfitTaxationReportItemOTO.setCount(aPrizeCount);
		aProfitTaxationReportItemOTO.setTotalPrize(aTotalPrice);
		aProfitTaxationReportItemOTO.setPrizeAvailableAt(aPrizeAvailableAt);

		return aProfitTaxationReportItemOTO;
	}

	/**
	 * Fills {@link BCiProfitTaxationReportDataOTO}
	 *
	 * @param aProfitTaxationReportDataOTO TO to fill
	 * @param aSalesmanEO the salesman
	 * @param aYear the year
	 * @param aReportItemList the list of report items
	 * @param aTotalPrice the total price
	 * @return the OTO
	 */
	public BCigdProfitTaxationReportDataOTO fillProfitTaxationReportDataOTO(
			BCigdProfitTaxationReportDataOTO aProfitTaxationReportDataOTO,
			BCcSalesmanEO aSalesmanEO,
			Integer aYear,
			List<BCiProfitTaxationReportItemOTO> aReportItemList,
			BigDecimal aTotalPrice) {

		BCcUserEO userEO = aSalesmanEO.getUser();
		BCcDealerEO dealerEO = aSalesmanEO.getDealer();

		aProfitTaxationReportDataOTO.setYear(aYear);
		aProfitTaxationReportDataOTO.setSalesmanName(resolveDisplayName(userEO, true));
		aProfitTaxationReportDataOTO.setDealerNumber(dealerEO.getDealerNumber());
		aProfitTaxationReportDataOTO.setDealerName(dealerEO.getDealerName());
		aProfitTaxationReportDataOTO.setReportItemList(aReportItemList);
		aProfitTaxationReportDataOTO.setTotalPrice(aTotalPrice);
		aProfitTaxationReportDataOTO.setReportGeneratedAt(BCsDateTimeUtils.createCurrentDate());

		return aProfitTaxationReportDataOTO;
	}

	/**
	 * Fills {@link BCiPrizeModificationDataOTO}
	 *
	 * @param aPrizeModificationDataOTO TO to fill
	 * @param aPrizeEO the prize
	 * @param aPrizeSalesmanModificationPermissionLevel the prize assignation modification permission level
	 * @param aIsPrizeRefusedModificationPermissionLevel permission level
	 * @param aPrizeCountModificationPermissionLevel the prize count modification permission level
	 * @return the OTO
	 */
	public BCigdPrizeModificationDataOTO fillPrizeModificationDataOTO(
			BCigdPrizeModificationDataOTO aPrizeModificationDataOTO,
			BCcPrizeEO aPrizeEO,
			BCnPermissionLevel aPrizeSalesmanModificationPermissionLevel,
			BCnPermissionLevel aIsPrizeRefusedModificationPermissionLevel,
			BCnPermissionLevel aPrizeCountModificationPermissionLevel) {

		BCcPrizeDefinitionEO prizeDefinitionEO = aPrizeEO.getPrizeDefinition();
		BCcSalesmanEO salesmanEO = aPrizeEO.getSalesman();

		BCiKeyValueOTO<BCcDataId, String> salesmanOTO =
				salesmanEO == null ? null : fillSalesmanKeyValueOTO(new BCcgdKeyValueOTO<>(), salesmanEO);

		aPrizeModificationDataOTO.setPrizeId(aPrizeEO.getPrizeId());
		aPrizeModificationDataOTO.setPrizeName(prizeDefinitionEO.getPrizeName());
		aPrizeModificationDataOTO.setPrizeCount(aPrizeEO.getPrizeCount());
		aPrizeModificationDataOTO.setPrizeAvailableAt(aPrizeEO.getPrizeAvailableAt());
		aPrizeModificationDataOTO.setDescription(aPrizeEO.getDescription());
		aPrizeModificationDataOTO.setSalesman(salesmanOTO);
		aPrizeModificationDataOTO.setWonAt(aPrizeEO.getWonAt());
		aPrizeModificationDataOTO.setActive(aPrizeEO.isActive());
		aPrizeModificationDataOTO.setPrizeRefused(BCnPrizeState.REFUSED.equals(aPrizeEO.getPrizeState()));

		aPrizeModificationDataOTO.setChangeTimestamp(aPrizeEO.getChangeTimestamp());

		aPrizeModificationDataOTO.setPrizeSalesmanModificationPermissionLevel(aPrizeSalesmanModificationPermissionLevel);
		aPrizeModificationDataOTO.setIsPrizeRefusedModificationPermissionLevel(aIsPrizeRefusedModificationPermissionLevel);
		aPrizeModificationDataOTO.setPrizeCountModificationPermissionLevel(aPrizeCountModificationPermissionLevel);

		return aPrizeModificationDataOTO;
	}

	/**
	 * Fills {@link BCiPrizeModificationDataOTO}
	 *
	 * @param aPrizeModificationResultOTO TO to fill
	 * @param aPrizeRecordPosition prize record position
	 * @return Filled TO
	 */
	public BCigdPrizeModificationResultOTO fillPrizeModificationResultOTO(
			BCigdPrizeModificationResultOTO aPrizeModificationResultOTO,
			BCiRecordPositionInResultSetOTO aPrizeRecordPosition) {

		aPrizeModificationResultOTO.setPrizeRecordPosition(aPrizeRecordPosition);

		return aPrizeModificationResultOTO;
	}

	/**
	 * Fills {@link BCiSystemNotificationOTO}
	 *
	 * @param aSystemNotificationOTO TO to fill
	 * @param aSalesmanEO salesman EO
	 * @return Filled TO
	 */
	public BCigdSystemNotificationOTO fillSystemNotificationOTO(
			BCigdSystemNotificationOTO aSystemNotificationOTO,
			BCcSalesmanEO aSalesmanEO) {

		BCcUserEO userEO = aSalesmanEO.getUser();
		String message = BCsLocalizator.getText(
				BCrgSDSCBundle.FACADE_PRIZE_NOTIFICATION_MSG,
				userEO.getFirstName(),
				userEO.getLastName());
		String linkText = BCsLocalizator.getText(BCrgSDSCBundle.FACADE_PRIZE_NOTIFICATION_LINKTEXT);

		fillSystemNotificationOTO(
				aSystemNotificationOTO,
				BCnSystemNotificationType.INFO,
				message,
				linkText,
				BCnViewType.SALESMAN_PRIZE,
				null);

		return aSystemNotificationOTO;
	}
}
