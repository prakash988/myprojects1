package com.bcpraha.prj.sdsc.bl.facade.sales;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationFilterType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationType;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCiSaleRegistrationItemOTO;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiAvailableSaleItemTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationActionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationCreationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationCreationResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationForceValidationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationForceValidationItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationListContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationSearchResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationStatisticsItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationStatisticsOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSalesRatingOverviewItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSalesRatingOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCigdAvailableSaleItemTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCigdSaleRegistrationActionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCigdSaleRegistrationBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCigdSaleRegistrationCreationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCigdSaleRegistrationCreationResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCigdSaleRegistrationForceValidationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCigdSaleRegistrationForceValidationItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCigdSaleRegistrationInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCigdSaleRegistrationListContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCigdSaleRegistrationSearchResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCigdSaleRegistrationStatisticsItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCigdSaleRegistrationStatisticsOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCigdSalesRatingOverviewItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCigdSalesRatingOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSaleRatingCarBrandFilter;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSaleRegistrationEvaluationState;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingFilterType;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingType;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSystemNotificationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCigdSystemNotificationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCnSystemNotificationType;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleForceValidationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanGroupDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcExternalGsCarEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationForGridEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDistrictEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcRegionEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcSalesTOHelper}
 * </p>
 * <p>
 * Description: Sale registration TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.01.2019 14:19
 */
@Service
public class BCcSalesTOHelper extends BCcCommonSalesTOHelper {

	/**
	 * Fills {@link BCiSalesRatingOverviewItemOTO}
	 *
	 * @param aSalesRatingOverviewItemOTO TO to fill
	 * @param aEvaluationPeriod evaluation period
	 * @param aCurrentSaleCount current sale count
	 * @param aComparedSaleCount compared sale count
	 * @return filled TO
	 */
	public BCigdSalesRatingOverviewItemOTO fillSalesRatingOverviewItemOTO(
			BCigdSalesRatingOverviewItemOTO aSalesRatingOverviewItemOTO,
			String aEvaluationPeriod,
			Integer aCurrentSaleCount,
			Integer aComparedSaleCount) {

		aSalesRatingOverviewItemOTO.setEvaluationPeriod(aEvaluationPeriod);
		aSalesRatingOverviewItemOTO.setCurrentSaleCount(aCurrentSaleCount);
		aSalesRatingOverviewItemOTO.setComparedSaleCount(aComparedSaleCount);

		return aSalesRatingOverviewItemOTO;
	}

	/**
	 * Fills {@link BCiSalesRatingOverviewOTO}
	 *
	 * @param aSalesRatingOverviewOTO TO to fill
	 * @param aSalesmanGroupDefinitionEO salesman group definition EO
	 * @param aDistrictEO district EO
	 * @param aRegionEO region EO
	 * @param aSalesRatingType sales rating type
	 * @param aSalesRatingFilterType sales rating filter type
	 * @param aSaleRatingCarBrandFilter filter
	 * @param aCurrentEvaluationPeriod current evaluation period
	 * @param aComparedEvaluationPeriod compared evaluation period
	 * @param aOverviewItemList overview item list
	 * @param aViewSalesRatingFilterTypeFilterPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSalesRatingOverviewOTO fillSalesRatingOverviewOTO(
			BCigdSalesRatingOverviewOTO aSalesRatingOverviewOTO,
			BCcSalesmanGroupDefinitionEO aSalesmanGroupDefinitionEO,
			BCcDistrictEO aDistrictEO,
			BCcRegionEO aRegionEO,
			BCnSalesRatingType aSalesRatingType,
			BCnSalesRatingFilterType aSalesRatingFilterType,
			BCnSaleRatingCarBrandFilter aSaleRatingCarBrandFilter,
			String aCurrentEvaluationPeriod,
			String aComparedEvaluationPeriod,
			List<BCiSalesRatingOverviewItemOTO> aOverviewItemList,
			BCnPermissionLevel aViewSalesRatingFilterTypeFilterPermissionLevel) {

		BCiKeyValueOTO<BCcDataId, String> districtKeyValueOTO = null;
		if (aDistrictEO != null) {
			districtKeyValueOTO = fillDistrictKeyValueOTO(new BCcgdKeyValueOTO<>(), aDistrictEO);
		}
		BCiKeyValueOTO<BCcDataId, String> regionKeyValueOTO = null;
		if (aRegionEO != null) {
			regionKeyValueOTO = fillRegionKeyValueOTO(new BCcgdKeyValueOTO<>(), aRegionEO);
		}
		BCiKeyValueOTO<BCcDataId, String> salesmanGroupDefinitionKeyValueOTO = null;
		if (aSalesmanGroupDefinitionEO != null) {
			salesmanGroupDefinitionKeyValueOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aSalesmanGroupDefinitionEO.getSalesmanGroupDefinitionId(),
					aSalesmanGroupDefinitionEO.getSalesmanGroupName());
		}

		aSalesRatingOverviewOTO.setSelectedSalesmanGroupDefinition(salesmanGroupDefinitionKeyValueOTO);
		aSalesRatingOverviewOTO.setSelectedDistrict(districtKeyValueOTO);
		aSalesRatingOverviewOTO.setSelectedRegion(regionKeyValueOTO);
		aSalesRatingOverviewOTO.setSalesRatingType(aSalesRatingType);
		aSalesRatingOverviewOTO.setSalesRatingFilterType(aSalesRatingFilterType);
		aSalesRatingOverviewOTO.setSaleRatingCarBrandFilter(aSaleRatingCarBrandFilter);
		aSalesRatingOverviewOTO.setCurrentEvaluationPeriod(aCurrentEvaluationPeriod);
		aSalesRatingOverviewOTO.setComparedEvaluationPeriod(aComparedEvaluationPeriod);
		aSalesRatingOverviewOTO.setOverviewItemList(aOverviewItemList);
		aSalesRatingOverviewOTO.setViewSalesRatingFilterTypeFilterPermissionLevel(aViewSalesRatingFilterTypeFilterPermissionLevel);

		return aSalesRatingOverviewOTO;
	}

	/**
	 * Fills {@link BCiSaleRegistrationListContextDataOTO}
	 *
	 * @param aSaleRegistrationListContextDataOTO TO to fill
	 * @param aSaleRegistrationForGridEO sale registration EO
	 * @param aSaleRegistrationFilterType sale registration filter type
	 * @return Filled TO
	 */
	public BCigdSaleRegistrationListContextDataOTO fillSaleRegistrationListContextDataOTO(
			BCigdSaleRegistrationListContextDataOTO aSaleRegistrationListContextDataOTO,
			BCcSaleRegistrationForGridEO aSaleRegistrationForGridEO,
			BCnSaleRegistrationFilterType aSaleRegistrationFilterType) {

		if (aSaleRegistrationForGridEO != null) {
			aSaleRegistrationListContextDataOTO.setSaleRegistrationId(aSaleRegistrationForGridEO.getSaleRegistrationId());
			aSaleRegistrationListContextDataOTO.setYear(aSaleRegistrationForGridEO.getYear());
		}
		else {
			aSaleRegistrationListContextDataOTO.setSaleRegistrationId(null);
			aSaleRegistrationListContextDataOTO.setYear(null);
		}
		aSaleRegistrationListContextDataOTO.setSaleRegistrationFilterType(
				aSaleRegistrationFilterType != null ? aSaleRegistrationFilterType : BCnSaleRegistrationFilterType.ALL_SALES);

		return aSaleRegistrationListContextDataOTO;
	}

	/**
	 * Fills {@link BCiSaleRegistrationBrowseViewOTO}
	 *
	 * @param aSaleRegistrationBrowseViewOTO TO to fill
	 * @param aItemList item list
	 * @param aCount count
	 * @param aRecordPositionInResultSetOTO record position
	 * @param aSaleRegistrationListExportPermissionLevel permission level
	 * @param aSaleRegistrationCreationPermissionLevel permission level
	 * @param aSaleRegistrationActionDataViewingPermissionLevel permission level
	 * @param aSaleRegistrationSearchingPermissionLevel permission level
	 * @param aUserAccountGroupExistenceNotificationViewingPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSaleRegistrationBrowseViewOTO fillSaleRegistrationBrowseViewOTO(
			BCigdSaleRegistrationBrowseViewOTO aSaleRegistrationBrowseViewOTO,
			List<BCiSaleRegistrationItemOTO> aItemList,
			Long aCount,
			BCiRecordPositionInResultSetOTO aRecordPositionInResultSetOTO,
			BCnPermissionLevel aSaleRegistrationListExportPermissionLevel,
			BCnPermissionLevel aSaleRegistrationCreationPermissionLevel,
			BCnPermissionLevel aSaleRegistrationActionDataViewingPermissionLevel,
			BCnPermissionLevel aSaleRegistrationSearchingPermissionLevel,
			BCnPermissionLevel aUserAccountGroupExistenceNotificationViewingPermissionLevel) {

		fillBaseDataList(aSaleRegistrationBrowseViewOTO, aItemList, aCount);

		aSaleRegistrationBrowseViewOTO.setRecordPosition(aRecordPositionInResultSetOTO);

		aSaleRegistrationBrowseViewOTO.setSaleRegistrationListExportPermissionLevel(aSaleRegistrationListExportPermissionLevel);
		aSaleRegistrationBrowseViewOTO.setSaleRegistrationCreationPermissionLevel(aSaleRegistrationCreationPermissionLevel);
		aSaleRegistrationBrowseViewOTO.setSaleRegistrationActionDataViewingPermissionLevel(
				aSaleRegistrationActionDataViewingPermissionLevel);
		aSaleRegistrationBrowseViewOTO.setSaleRegistrationSearchingPermissionLevel(aSaleRegistrationSearchingPermissionLevel);
		aSaleRegistrationBrowseViewOTO.setUerAccountGroupExistenceNotificationViewingPermissionLevel(
				aUserAccountGroupExistenceNotificationViewingPermissionLevel);

		return aSaleRegistrationBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiSaleRegistrationActionDataOTO}
	 *
	 * @param aSaleRegistrationActionDataOTO TO to fill
	 * @param aSaleRegistrationStatisticsViewingPermissionLevel permission level
	 * @param aSaleRegistrationUpdatingPermissionLevel permission level
	 * @param aSaleRegistrationDeletionPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSaleRegistrationActionDataOTO fillSaleRegistrationActionDataOTO(
			BCigdSaleRegistrationActionDataOTO aSaleRegistrationActionDataOTO,
			BCnPermissionLevel aSaleRegistrationStatisticsViewingPermissionLevel,
			BCnPermissionLevel aSaleRegistrationUpdatingPermissionLevel,
			BCnPermissionLevel aSaleRegistrationDeletionPermissionLevel) {

		aSaleRegistrationActionDataOTO.setSaleRegistrationStatisticsViewingPermissionLevel(aSaleRegistrationStatisticsViewingPermissionLevel);
		aSaleRegistrationActionDataOTO.setSaleRegistrationUpdatingPermissionLevel(aSaleRegistrationUpdatingPermissionLevel);
		aSaleRegistrationActionDataOTO.setSaleRegistrationDeletionPermissionLevel(aSaleRegistrationDeletionPermissionLevel);

		return aSaleRegistrationActionDataOTO;
	}

	/**
	 * Fills {@link BCiSaleRegistrationStatisticsItemOTO}
	 *
	 * @param aSaleRegistrationStatisticsItemOTO TO to fill
	 * @param aSalesCompetitionEO the code of the competition
	 * @param aSaleRegistrationEvaluationState State of the sale evaluation registration
	 * @param aPoints Points
	 * @param aReasons reasons
	 * @return Filled TO
	 */
	public BCigdSaleRegistrationStatisticsItemOTO fillSaleRegistrationStatisticsItemOTO(
			BCigdSaleRegistrationStatisticsItemOTO aSaleRegistrationStatisticsItemOTO,
			BCcCompetitionEO aSalesCompetitionEO,
			BCnSaleRegistrationEvaluationState aSaleRegistrationEvaluationState,
			Integer aPoints,
			String[] aReasons) {

		aSaleRegistrationStatisticsItemOTO.setCompetitionId(aSalesCompetitionEO.getCompetitionId());
		aSaleRegistrationStatisticsItemOTO.setCompetitionName(aSalesCompetitionEO.getCompetitionName());
		aSaleRegistrationStatisticsItemOTO.setSaleRegistrationEvaluationState(aSaleRegistrationEvaluationState);
		aSaleRegistrationStatisticsItemOTO.setPoints(aPoints);
		aSaleRegistrationStatisticsItemOTO.setReasons(aReasons);

		return aSaleRegistrationStatisticsItemOTO;
	}

	/**
	 * Fills {@link BCiSaleRegistrationStatisticsOTO}
	 *
	 * @param aSaleRegistrationStatisticsTO TO to fill
	 * @param aItemList Array of statistics items
	 * @param aSaleRegistrationForceValidationViewingPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSaleRegistrationStatisticsOTO fillSaleRegistrationStatisticsTO(
			BCigdSaleRegistrationStatisticsOTO aSaleRegistrationStatisticsTO,
			List<BCiSaleRegistrationStatisticsItemOTO> aItemList,
			BCnPermissionLevel aSaleRegistrationForceValidationViewingPermissionLevel) {

		aSaleRegistrationStatisticsTO.setItemList(aItemList);
		aSaleRegistrationStatisticsTO.setSaleRegistrationForceValidationDataViewingPermissionLevel(
				aSaleRegistrationForceValidationViewingPermissionLevel);

		return aSaleRegistrationStatisticsTO;
	}

	/**
	 * Fills {@link BCiAvailableSaleItemTO}
	 *
	 * @param aSalesmanSaleItemTO filled TO
	 * @param aExternalGsCarEO external car EO
	 * @param aCarType car type
	 * @param aAvailableSaleDeletionPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdAvailableSaleItemTO fillSalesmanSaleItemTO(
			BCigdAvailableSaleItemTO aSalesmanSaleItemTO,
			BCcExternalGsCarEO aExternalGsCarEO,
			BCnCarType aCarType,
			BCnPermissionLevel aAvailableSaleDeletionPermissionLevel) {

		aSalesmanSaleItemTO.setCarType(aCarType);
		aSalesmanSaleItemTO.setCommissionNumber(aExternalGsCarEO.getCommissionNumber());
		aSalesmanSaleItemTO.setCommissionYear(aExternalGsCarEO.getCommissionYear());
		aSalesmanSaleItemTO.setCustomerName(aExternalGsCarEO.getCustomerName1());
		aSalesmanSaleItemTO.setCustomerCategory(aExternalGsCarEO.getCustomerCategoryCode());
		aSalesmanSaleItemTO.setVin(aExternalGsCarEO.getVin());
		aSalesmanSaleItemTO.setCarBrand(aExternalGsCarEO.getCarBrand());
		aSalesmanSaleItemTO.setCarModelCode(aExternalGsCarEO.getCarModelCode());
		aSalesmanSaleItemTO.setSellingDate(aExternalGsCarEO.getSellingDate());
		aSalesmanSaleItemTO.setUpe(aExternalGsCarEO.getCatalogUpe());
		aSalesmanSaleItemTO.setAvailableSaleDeletionPermissionLevel(aAvailableSaleDeletionPermissionLevel);

		return aSalesmanSaleItemTO;
	}

	/**
	 * Fills {@link BCiSaleRegistrationCreationDataOTO}
	 *
	 * @param aSaleRegistrationCreationDataOTO TO to fill
	 * @param aSalesmanEO salesman EO
	 * @param aSalesmanNumber salesman number
	 * @param aAvailableSalesmanSaleList available sale list
	 * @param aAvailableDealerSaleList available sale list
	 * @return Filled TO
	 */
	public BCigdSaleRegistrationCreationDataOTO fillSaleRegistrationCreationDataOTO(
			BCigdSaleRegistrationCreationDataOTO aSaleRegistrationCreationDataOTO,
			BCcSalesmanEO aSalesmanEO,
			String aSalesmanNumber,
			List<BCiAvailableSaleItemTO> aAvailableSalesmanSaleList,
			List<BCiAvailableSaleItemTO> aAvailableDealerSaleList) {

		BCnSaleRegistrationType saleRegistrationType;
		if (!aAvailableSalesmanSaleList.isEmpty()) {
			saleRegistrationType = BCnSaleRegistrationType.NADIN_SALESMAN_CAR;
		}
		else if (!aAvailableDealerSaleList.isEmpty()) {
			saleRegistrationType = BCnSaleRegistrationType.NADIN_DEALER_CAR;
		}
		else {
			saleRegistrationType = BCnSaleRegistrationType.MANUAL;
		}

		BCcDealerEO dealerEO = aSalesmanEO.getDealer();

		aSaleRegistrationCreationDataOTO.setSalesmanId(aSalesmanEO.getSalesmanId());
		aSaleRegistrationCreationDataOTO.setSalesmanNumber(aSalesmanNumber);
		aSaleRegistrationCreationDataOTO.setDealerNumber(dealerEO.getDealerNumber());

		aSaleRegistrationCreationDataOTO.setSaleRegistrationType(saleRegistrationType);
		aSaleRegistrationCreationDataOTO.setCommissionNumber(null);
		aSaleRegistrationCreationDataOTO.setCommissionYear(null);
		aSaleRegistrationCreationDataOTO.setVin(null);
		aSaleRegistrationCreationDataOTO.setAvailableSalesmanSaleList(aAvailableSalesmanSaleList);
		aSaleRegistrationCreationDataOTO.setAvailableDealerSaleList(aAvailableDealerSaleList);

		return aSaleRegistrationCreationDataOTO;
	}

	/**
	 * Fills {@link BCiSaleRegistrationInfoOTO}
	 *
	 * @param aSaleRegistrationInfoOTO TO to fill
	 * @param aSaleRegistrationEO sale registration EO
	 * @return Filled TO
	 */
	public BCigdSaleRegistrationInfoOTO fillSaleRegistrationInfoOTO(
			BCigdSaleRegistrationInfoOTO aSaleRegistrationInfoOTO,
			BCcSaleRegistrationEO aSaleRegistrationEO) {

		aSaleRegistrationInfoOTO.setSaleRegistrationId(aSaleRegistrationEO.getSaleRegistrationId());
		aSaleRegistrationInfoOTO.setCarType(aSaleRegistrationEO.getCarType());
		aSaleRegistrationInfoOTO.setCommissionNumber(aSaleRegistrationEO.getCommissionNumber());
		aSaleRegistrationInfoOTO.setCommissionYear(aSaleRegistrationEO.getCommissionYear());
		aSaleRegistrationInfoOTO.setCustomerName(aSaleRegistrationEO.getCustomerName1());
		aSaleRegistrationInfoOTO.setCustomerCategory(aSaleRegistrationEO.getCustomerCategoryCode());
		aSaleRegistrationInfoOTO.setVin(aSaleRegistrationEO.getVin());
		aSaleRegistrationInfoOTO.setCarModelCode(aSaleRegistrationEO.getCarModelCode());
		aSaleRegistrationInfoOTO.setSellingDate(aSaleRegistrationEO.getSellingDate());
		aSaleRegistrationInfoOTO.setSaleReportingDate(aSaleRegistrationEO.getSaleReportingDate());
		aSaleRegistrationInfoOTO.setUpe(aSaleRegistrationEO.getUpe());

		return aSaleRegistrationInfoOTO;

	}

	/**
	 * Fills {@link BCiSaleRegistrationCreationResultOTO}
	 *
	 * @param aSaleRegistrationCreationResultOTO TO to fill
	 * @param aIsSuccess is success
	 * @param aMessageList message list
	 * @param aSaleRegistrationInfoOTO sale registration info OTO
	 * @param aSaleRegistrationRecordPositionOTO record position OTO
	 * @param aIsPossibleToSkipSaleRegistrationValidation skip flag
	 * @return filled TO
	 */
	public BCigdSaleRegistrationCreationResultOTO fillSaleRegistrationCreationResultOTO(
			BCigdSaleRegistrationCreationResultOTO aSaleRegistrationCreationResultOTO,
			boolean aIsSuccess,
			List<String> aMessageList,
			BCiSaleRegistrationInfoOTO aSaleRegistrationInfoOTO,
			BCiRecordPositionInResultSetOTO aSaleRegistrationRecordPositionOTO,
			boolean aIsPossibleToSkipSaleRegistrationValidation) {

		aSaleRegistrationCreationResultOTO.setSuccess(aIsSuccess);
		aSaleRegistrationCreationResultOTO.setMessageList(aMessageList);
		aSaleRegistrationCreationResultOTO.setSaleRegistration(aSaleRegistrationInfoOTO);
		aSaleRegistrationCreationResultOTO.setSaleRegistrationRecordPosition(aSaleRegistrationRecordPositionOTO);
		aSaleRegistrationCreationResultOTO.setPossibleSkipSaleRegistrationValidation(aIsPossibleToSkipSaleRegistrationValidation);

		return aSaleRegistrationCreationResultOTO;
	}

	/**
	 * Fills {@link BCiSaleRegistrationSearchResultOTO}
	 *
	 * @param aSaleRegistrationSearchResultOTO TO to fill.
	 * @param aSaleRegistrationForGridEO sale registration for grid EO
	 * @param aRecordPositionInResultSetOTO record position in the result set.
	 * @param aIsSalesmanContextChangeNeeded is context change needed
	 * @param aSalesmanContextSelectionPermissionLevel salesman context selection permission level
	 * @return filled TO.
	 */
	public BCigdSaleRegistrationSearchResultOTO fillSaleRegistrationSearchResultOTO(
			BCigdSaleRegistrationSearchResultOTO aSaleRegistrationSearchResultOTO,
			BCcSaleRegistrationForGridEO aSaleRegistrationForGridEO,
			BCiRecordPositionInResultSetOTO aRecordPositionInResultSetOTO,
			boolean aIsSalesmanContextChangeNeeded,
			BCnPermissionLevel aSalesmanContextSelectionPermissionLevel) {

		if (aSaleRegistrationForGridEO == null) {
			aSaleRegistrationSearchResultOTO.setSaleRegistrationExist(false);
			aSaleRegistrationSearchResultOTO.setSalesmanId(null);
			aSaleRegistrationSearchResultOTO.setYear(null);
			aSaleRegistrationSearchResultOTO.setSaleRegistrationFilterType(null);
			aSaleRegistrationSearchResultOTO.setSaleRegistrationRecordPosition(null);
		}
		else {
			aSaleRegistrationSearchResultOTO.setSaleRegistrationExist(true);
			aSaleRegistrationSearchResultOTO.setSalesmanId(aSaleRegistrationForGridEO.getSalesmanId());
			aSaleRegistrationSearchResultOTO.setYear(aSaleRegistrationForGridEO.getYear());
			aSaleRegistrationSearchResultOTO.setSaleRegistrationFilterType(BCnSaleRegistrationFilterType.ALL_SALES);
			aSaleRegistrationSearchResultOTO.setSaleRegistrationRecordPosition(aRecordPositionInResultSetOTO);
		}

		aSaleRegistrationSearchResultOTO.setSalesmanContextChangeNeeded(aIsSalesmanContextChangeNeeded);
		aSaleRegistrationSearchResultOTO.setSalesmanContextSelectionPermissionLevel(aSalesmanContextSelectionPermissionLevel);

		return aSaleRegistrationSearchResultOTO;
	}

	/**
	 * Fills {@link BCiSystemNotificationOTO}
	 *
	 * @param aSystemNotificationOTO TO to fill
	 * @param aSalesmanEO salesman EO
	 * @param aUrlParams the URL parameters
	 * @param aSaleRegistrationList list of invalid sale registration EO
	 * @return Filled TO
	 */
	public BCigdSystemNotificationOTO fillSystemNotificationOTO(
			BCigdSystemNotificationOTO aSystemNotificationOTO,
			BCcSalesmanEO aSalesmanEO,
			Map<String, String> aUrlParams,
			List<BCcSaleRegistrationEO> aSaleRegistrationList) {

		String invalidSaleRegistrationList = aSaleRegistrationList.stream()
				.map(e -> e.getCommissionNumber() + "/" + e.getCommissionYear())
				.collect(Collectors.joining(","));

		BCcUserEO userEO = aSalesmanEO.getUser();
		String message = BCsLocalizator.getText(
				BCrgSDSCBundle.FACADE_SALES_INVALIDREGISTRATIONNOTIFICATION_MSG,
				userEO.getFirstName(),
				userEO.getLastName(),
				invalidSaleRegistrationList);
		String linkText = BCsLocalizator.getText(BCrgSDSCBundle.FACADE_SALES_INVALIDREGISTRATIONNOTIFICATION_LINKTEXT);

		fillSystemNotificationOTO(
				aSystemNotificationOTO,
				BCnSystemNotificationType.WARNING,
				message,
				linkText,
				BCnViewType.SALE_REGISTRATION_LIST,
				aUrlParams);
		return aSystemNotificationOTO;
	}

	/**
	 * Fills {@link BCiSaleRegistrationForceValidationDataOTO}
	 *
	 * @param aSaleRegistrationForceValidationDataOTO OTO to fill
	 * @param aSaleRegistrationId identifier of the sale registration
	 * @param aSaleRegistrationForceValidationItemList sale registration force validation item list
	 * @param aSaleRegistrationForceValidationDataModificationPermissionLevel permission level
	 * @return Filled OTO
	 */
	public BCigdSaleRegistrationForceValidationDataOTO fillSaleRegistrationForceValidationData(
			BCigdSaleRegistrationForceValidationDataOTO aSaleRegistrationForceValidationDataOTO,
			BCcDataId aSaleRegistrationId,
			List<BCiSaleRegistrationForceValidationItemOTO> aSaleRegistrationForceValidationItemList,
			BCnPermissionLevel aSaleRegistrationForceValidationDataModificationPermissionLevel) {

		aSaleRegistrationForceValidationDataOTO.setSaleRegistrationId(aSaleRegistrationId);
		aSaleRegistrationForceValidationDataOTO.setSaleForceValidationList(aSaleRegistrationForceValidationItemList);
		aSaleRegistrationForceValidationDataOTO.setSaleRegistrationForceValidationDataModificationPermissionLevel(
				aSaleRegistrationForceValidationDataModificationPermissionLevel);

		return aSaleRegistrationForceValidationDataOTO;
	}

	/**
	 * Fills {@link BCiSaleRegistrationForceValidationItemOTO}
	 *
	 * @param aSaleRegistrationForceValidationItemOTO OTO to fill
	 * @param aCompetitionId identifier of the competition
	 * @param aCompetitionName name of the competition
	 * @param aSaleForceValidationForCompetitionEO sale force validation for competition
	 * @param aSaleRegistrationForceValidationItemModificationPermissionLevel permission level
	 * @return Filled OTO
	 */
	public BCigdSaleRegistrationForceValidationItemOTO fillSaleRegistrationForceValidationItem(
			BCigdSaleRegistrationForceValidationItemOTO aSaleRegistrationForceValidationItemOTO,
			BCcDataId aCompetitionId,
			String aCompetitionName,
			BCcSaleForceValidationEO aSaleForceValidationForCompetitionEO,
			BCnPermissionLevel aSaleRegistrationForceValidationItemModificationPermissionLevel) {

		aSaleRegistrationForceValidationItemOTO.setCompetitionId(aCompetitionId);
		aSaleRegistrationForceValidationItemOTO.setCompetitionName(aCompetitionName);
		aSaleRegistrationForceValidationItemOTO.setForceValidation(aSaleForceValidationForCompetitionEO != null);
		aSaleRegistrationForceValidationItemOTO.setDescription(
				aSaleForceValidationForCompetitionEO == null ? null : aSaleForceValidationForCompetitionEO.getDescription());
		aSaleRegistrationForceValidationItemOTO.setSaleRegistrationForceValidationItemModificationPermissionLevel(
				aSaleRegistrationForceValidationItemModificationPermissionLevel);

		return aSaleRegistrationForceValidationItemOTO;
	}
}
