package com.bcpraha.prj.psafs.bl.facade.car;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationBuyBackType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarBonusApplicationGridViewType;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiCarBonusApplicationAdvertisingSubsidyItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiCarBonusApplicationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiExternalCarItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCcgdCarBonusApplicationFinancingDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationFinancingDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationOpvDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationPaymentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiExternalCarInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiRetailCarOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiRetailCarPeriodStatisticOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdCarBonusApplicationAdvertisingSubsidyBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdCarBonusApplicationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdCarBonusApplicationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdCarBonusApplicationFinancingDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdCarBonusApplicationInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdCarBonusApplicationOpvDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdCarBonusApplicationOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdCarBonusApplicationOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdCarBonusApplicationPaymentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdCarBonusApplicationReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdCarBonusApplicationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdExternalCarBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdExternalCarInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdRetailCarOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdRetailCarPeriodStatisticOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCnCarOrderOrigin;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCnRetailCarOverviewType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractSpecialBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiExternalBankProductOTO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationFaultEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationPaymentEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationSpecialBonusEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCiExternalCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionSpecialBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractPeriodEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingProviderEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcRegionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;

/**
 * <p>
 * Title: {@link BCcCarTOHelper}
 * </p>
 * <p>
 * Description: Car TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 730 $
 * @date 4.2.2013 17:44:50
 */
@Service
public class BCcCarTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiRetailCarOverviewOTO}
	 *
	 * @param aRetailCarOverviewOTO TO to fill
	 * @param aRetailCarOverviewType Type of the retail car overview
	 * @param aDealerEO Dealer EO
	 * @param aRegionEO region EO
	 * @param aMandantId Identifier of the mandant
	 * @param aCurrentYear Current year
	 * @param aCurrentMonth Current month
	 * @param aCurrentYearStatisticOTO Current year statistics
	 * @param aCurrentMonthStatisticOTO Current month statistics
	 * @param aImportDataReferenceDate ...
	 * @return Filled TO
	 */
	public BCigdRetailCarOverviewOTO fillRetailCarOverviewOTO(
			BCigdRetailCarOverviewOTO aRetailCarOverviewOTO,
			BCnRetailCarOverviewType aRetailCarOverviewType,
			BCcDealerEO aDealerEO,
			BCcRegionEO aRegionEO,
			BCcDataId aMandantId,
			Integer aCurrentYear,
			Integer aCurrentMonth,
			BCiRetailCarPeriodStatisticOTO aCurrentYearStatisticOTO,
			BCiRetailCarPeriodStatisticOTO aCurrentMonthStatisticOTO,
			Date aImportDataReferenceDate) {

		BCiKeyValueOTO<BCcDataId, String> selectedDealerOTO;
		BCiKeyValueOTO<BCcDataId, String> selectedRegionOTO;
		if (BCnRetailCarOverviewType.DEALER.equals(aRetailCarOverviewType)) {
			selectedDealerOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aDealerEO.getDealerId(),
					BCsCommonUtils.resolveDealerNameAndNumber(aDealerEO.getDealerName(), aDealerEO.getDealerNumber()));
			selectedRegionOTO = null;
		}
		else if (BCnRetailCarOverviewType.REGION.equals(aRetailCarOverviewType)) {

			selectedDealerOTO = null;
			selectedRegionOTO = createLibraryItemOTO(aRegionEO);
		}
		else if (BCnRetailCarOverviewType.MANDANT.equals(aRetailCarOverviewType)) {
			selectedDealerOTO = null;
			selectedRegionOTO = null;
		}
		else {
			throw new IllegalArgumentException("Unknown retail car overview type [" + aRetailCarOverviewType + "]!");
		}

		aRetailCarOverviewOTO.setRetailCarOverviewType(aRetailCarOverviewType);
		aRetailCarOverviewOTO.setSelectedDealer(selectedDealerOTO);
		aRetailCarOverviewOTO.setSelectedRegion(selectedRegionOTO);
		aRetailCarOverviewOTO.setMandantId(aMandantId);
		aRetailCarOverviewOTO.setCurrentYear(aCurrentYear);
		aRetailCarOverviewOTO.setCurrentMonth(aCurrentMonth);
		aRetailCarOverviewOTO.setCurrentYearStatistic(aCurrentYearStatisticOTO);
		aRetailCarOverviewOTO.setCurrentMonthStatistic(aCurrentMonthStatisticOTO);
		aRetailCarOverviewOTO.setImportDataReferenceDate(aImportDataReferenceDate);

		return aRetailCarOverviewOTO;
	}

	/**
	 * Fills {@link BCiRetailCarPeriodStatisticOTO}
	 *
	 * @param aRetailCarPeriodStatisticOTO TO to fill
	 * @param aSalesTarget Sales target value
	 * @param aCurrent Current retail value
	 * @return Filled TO
	 */
	public BCigdRetailCarPeriodStatisticOTO fillRetailCarPeriodStatisticOTO(
			BCigdRetailCarPeriodStatisticOTO aRetailCarPeriodStatisticOTO,
			Integer aSalesTarget,
			Integer aCurrent) {

		aRetailCarPeriodStatisticOTO.setSalesTarget(aSalesTarget);
		aRetailCarPeriodStatisticOTO.setCurrent(aCurrent);

		return aRetailCarPeriodStatisticOTO;
	}

	/**
	 * Fills {@link com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationOverviewOTO}
	 *
	 * @param aCarBonusApplicationOverviewOTO OTO to fill
	 * @param aDealerEO selected dealer
	 * @param aIncompleteOverviewItemOTO incomplete
	 * @param aFaultyOverviewItemOTO faulty
	 * @param aSalesContractDateFaultOverviewItemOTO sales contract date fault
	 * @param aLcdvCodeFaultOverviewItemOTO lcdv code fault
	 * @param aCustomerContractUsageTypeFaultOverviewItemOTO customer contract usage type fault
	 * @param aBankProductFaultOverviewItemOTO bank product fault
	 * @param aViewDealerPermissionLevel view dealer permission level
	 * @return Filled OTO
	 */
	public BCigdCarBonusApplicationOverviewOTO fillCarBonusApplicationOverviewOTO(
			BCigdCarBonusApplicationOverviewOTO aCarBonusApplicationOverviewOTO,
			BCcDealerEO aDealerEO,
			BCiCarBonusApplicationOverviewItemOTO aIncompleteOverviewItemOTO,
			BCiCarBonusApplicationOverviewItemOTO aFaultyOverviewItemOTO,
			BCiCarBonusApplicationOverviewItemOTO aSalesContractDateFaultOverviewItemOTO,
			BCiCarBonusApplicationOverviewItemOTO aLcdvCodeFaultOverviewItemOTO,
			BCiCarBonusApplicationOverviewItemOTO aCustomerContractUsageTypeFaultOverviewItemOTO,
			BCiCarBonusApplicationOverviewItemOTO aBankProductFaultOverviewItemOTO,
			BCnPermissionLevel aViewDealerPermissionLevel) {

		BCiKeyValueOTO<BCcDataId, String> dealerKeyValueOTO = null;
		if (aDealerEO != null) {
			dealerKeyValueOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aDealerEO.getDealerId(),
					BCsCommonUtils.resolveDealerNameAndNumber(aDealerEO.getDealerName(), aDealerEO.getDealerNumber()));
		}

		aCarBonusApplicationOverviewOTO.setSelectedDealer(dealerKeyValueOTO);
		aCarBonusApplicationOverviewOTO.setIncomplete(aIncompleteOverviewItemOTO);
		aCarBonusApplicationOverviewOTO.setFaulty(aFaultyOverviewItemOTO);
		aCarBonusApplicationOverviewOTO.setSalesContractDateFault(aSalesContractDateFaultOverviewItemOTO);
		aCarBonusApplicationOverviewOTO.setLcdvCodeFault(aLcdvCodeFaultOverviewItemOTO);
		aCarBonusApplicationOverviewOTO.setCustomerContractUsageTypeFault(aCustomerContractUsageTypeFaultOverviewItemOTO);
		aCarBonusApplicationOverviewOTO.setBankProductFault(aBankProductFaultOverviewItemOTO);
		aCarBonusApplicationOverviewOTO.setViewDealerPermissionLevel(aViewDealerPermissionLevel);

		return aCarBonusApplicationOverviewOTO;
	}

	/**
	 * Fills {@link BCiCarBonusApplicationOverviewItemOTO}
	 *
	 * @param aCarBonusApplicationOverviewItemOTO OTO to fill
	 * @param aCount count
	 * @param aCarBonusApplicationGridViewType car bonus application grid view type
	 * @param aViewCarBonusApplicationListPermissionLevel ...
	 * @return Filled OTO
	 */
	public BCigdCarBonusApplicationOverviewItemOTO fillCarBonusApplicationOverviewItemOTO(
			BCigdCarBonusApplicationOverviewItemOTO aCarBonusApplicationOverviewItemOTO,
			Long aCount,
			BCnCarBonusApplicationGridViewType aCarBonusApplicationGridViewType,
			BCnPermissionLevel aViewCarBonusApplicationListPermissionLevel) {

		Long count = BCsCommonUtils.coalesce(aCount, 0L);
		aCarBonusApplicationOverviewItemOTO.setCount(count.intValue());
		aCarBonusApplicationOverviewItemOTO.setCarBonusApplicationGridViewType(aCarBonusApplicationGridViewType);
		aCarBonusApplicationOverviewItemOTO.setViewCarBonusApplicationListPermissionLevel(aViewCarBonusApplicationListPermissionLevel);

		return aCarBonusApplicationOverviewItemOTO;
	}

	/**
	 * Fills {@link BCiCarBonusApplicationBrowseViewOTO}
	 *
	 * @param aCarBonusApplicationBrowseViewOTO OTO to fill
	 * @param aCarBonusApplicationItemList item list
	 * @param aCarBonusApplicationItemCount item count
	 * @param aPage page
	 * @param aCarBonusApplicationListExportPermissionLevel ...
	 * @param aCarBonusApplicationReportGenerationPermissionLevel ...
	 * @return filled OTO
	 */
	public BCigdCarBonusApplicationBrowseViewOTO fillCarBonusApplicationBrowseViewOTO(
			BCigdCarBonusApplicationBrowseViewOTO aCarBonusApplicationBrowseViewOTO,
			List<BCiCarBonusApplicationItemOTO> aCarBonusApplicationItemList,
			Long aCarBonusApplicationItemCount,
			Integer aPage,
			BCnPermissionLevel aCarBonusApplicationListExportPermissionLevel,
			BCnPermissionLevel aCarBonusApplicationReportGenerationPermissionLevel) {

		fillBaseDataList(aCarBonusApplicationBrowseViewOTO, aCarBonusApplicationItemList, aCarBonusApplicationItemCount);

		aCarBonusApplicationBrowseViewOTO.setPage(aPage);
		aCarBonusApplicationBrowseViewOTO.setCarBonusApplicationListExportPermissionLevel(aCarBonusApplicationListExportPermissionLevel);
		aCarBonusApplicationBrowseViewOTO.setCarBonusApplicationReportGenerationPermissionLevel(
				aCarBonusApplicationReportGenerationPermissionLevel);

		return aCarBonusApplicationBrowseViewOTO;
	}

	/**
	 * Fills {@link BCigdExternalCarBrowseViewOTO}
	 *
	 * @param aExternalCarBrowseViewOTO OTO to fill
	 * @param aExternalCarItemList item list
	 * @param aExternalCarItemCount idem count
	 * @param aExternalCarListExportPermissionLevel ...
	 * @return filled OTO
	 */
	public BCigdExternalCarBrowseViewOTO fillExternalCarBrowseViewOTO(
			BCigdExternalCarBrowseViewOTO aExternalCarBrowseViewOTO,
			List<BCiExternalCarItemOTO> aExternalCarItemList,
			Long aExternalCarItemCount,
			BCnPermissionLevel aExternalCarListExportPermissionLevel) {

		fillBaseDataList(
				aExternalCarBrowseViewOTO,
				aExternalCarItemList,
				aExternalCarItemCount);

		aExternalCarBrowseViewOTO.setExternalCarListExportPermissionLevel(aExternalCarListExportPermissionLevel);

		return aExternalCarBrowseViewOTO;
	}

	/**
	 * Fills {@link com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationAdvertisingSubsidyBrowseViewOTO}
	 *
	 * @param aCarBonusApplicationAdvertisingSubsidyBrowseViewOTO OTO to fill
	 * @param aCarBonusApplicationAdvertisingSubsidyItemList item list
	 * @param aCarBonusApplicationAdvertisingSubsidyItemCount idem count
	 * @param aCarBonusApplicationAdvertisingSubsidyListExportPermissionLevel ...
	 * @return filled OTO
	 */
	public BCigdCarBonusApplicationAdvertisingSubsidyBrowseViewOTO fillCarBonusApplicationAdvertisingSubsidyBrowseViewOTO(
			BCigdCarBonusApplicationAdvertisingSubsidyBrowseViewOTO aCarBonusApplicationAdvertisingSubsidyBrowseViewOTO,
			List<BCiCarBonusApplicationAdvertisingSubsidyItemOTO> aCarBonusApplicationAdvertisingSubsidyItemList,
			Long aCarBonusApplicationAdvertisingSubsidyItemCount,
			BCnPermissionLevel aCarBonusApplicationAdvertisingSubsidyListExportPermissionLevel) {

		fillBaseDataList(
				aCarBonusApplicationAdvertisingSubsidyBrowseViewOTO,
				aCarBonusApplicationAdvertisingSubsidyItemList,
				aCarBonusApplicationAdvertisingSubsidyItemCount);

		aCarBonusApplicationAdvertisingSubsidyBrowseViewOTO.setCarBonusApplicationAdvertisingSubsidyListExportPermissionLevel(
				aCarBonusApplicationAdvertisingSubsidyListExportPermissionLevel);
		return aCarBonusApplicationAdvertisingSubsidyBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCarBonusApplicationInfoOTO}
	 *
	 * @param aCarBonusApplicationInfoOTO TO to fill
	 * @param aCarBonusApplicationEO Source data
	 * @param aCustomerContractCarModelOTO customer contract car model
	 * @return Filled TO
	 */
	public BCigdCarBonusApplicationInfoOTO fillCarBonusApplicationInfoOTO(
			BCigdCarBonusApplicationInfoOTO aCarBonusApplicationInfoOTO,
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			BCiCustomerContractCarModelOTO aCustomerContractCarModelOTO) {

		BCnCarOrderOrigin carOrderOrigin = StringUtils.isEmpty(aCarBonusApplicationEO.getLcdvCode())
				? BCnCarOrderOrigin.MANUAL_ENTRY
				: BCnCarOrderOrigin.OPV;

		aCarBonusApplicationInfoOTO.setCarBonusApplicationId(aCarBonusApplicationEO.getCarBonusApplicationId());
		aCarBonusApplicationInfoOTO.setCarOrderOrigin(carOrderOrigin);
		aCarBonusApplicationInfoOTO.setOrderNumber(aCarBonusApplicationEO.getOrderNumber());
		aCarBonusApplicationInfoOTO.setSalesContractDate(aCarBonusApplicationEO.getSalesContractDate());
		aCarBonusApplicationInfoOTO.setCustomerContractCarModel(aCustomerContractCarModelOTO);
		aCarBonusApplicationInfoOTO.setDiscount(aCarBonusApplicationEO.getDiscount());
		aCarBonusApplicationInfoOTO.setBonus(aCarBonusApplicationEO.getBonus());

		return aCarBonusApplicationInfoOTO;
	}

	/**
	 * Fills {@link BCiCarBonusApplicationInfoOTO}
	 *
	 * @param aCarBonusApplicationInfoOTO TO to fill
	 * @param aCarOrderOrigin the car order origin
	 * @param aOrderNumber Order number
	 * @param aSalesContractDate Sales contract date
	 * @return Filled TO
	 */
	public BCigdCarBonusApplicationInfoOTO fillCarBonusApplicationInfoOTOForNewCarBonusApplication(
			BCigdCarBonusApplicationInfoOTO aCarBonusApplicationInfoOTO,
			BCnCarOrderOrigin aCarOrderOrigin,
			String aOrderNumber,
			Date aSalesContractDate) {

		aCarBonusApplicationInfoOTO.setCarBonusApplicationId(null);
		aCarBonusApplicationInfoOTO.setCarOrderOrigin(aCarOrderOrigin);
		aCarBonusApplicationInfoOTO.setOrderNumber(aOrderNumber);
		aCarBonusApplicationInfoOTO.setSalesContractDate(aSalesContractDate);
		aCarBonusApplicationInfoOTO.setCustomerContractCarModel(null);
		aCarBonusApplicationInfoOTO.setDiscount(null);
		aCarBonusApplicationInfoOTO.setBonus(null);

		return aCarBonusApplicationInfoOTO;
	}

	/**
	 * Fills {@link BCiKeyValueOTO}
	 *
	 * @param aCarOrderOTO TO to fill
	 * @param aExternalCarEO the external car EO
	 * @return filled TO
	 */
	public BCigdKeyValueOTO<String, String> fillCarOrder(BCigdKeyValueOTO<String, String> aCarOrderOTO, BCcExternalCarEO aExternalCarEO) {

		String value = aExternalCarEO.getOrderNumber();
		if (!StringUtils.isEmpty(aExternalCarEO.getVin())) {
			value = value + " / " + aExternalCarEO.getVin();
		}
		value = value + " (" + aExternalCarEO.getCarModelVersion() + ")";

		fillKeyValueOTO(aCarOrderOTO, aExternalCarEO.getOrderNumber(), value);

		return aCarOrderOTO;
	}

	/**
	 * Fills {@link BCiKeyValueOTO}
	 *
	 * @param aCarOrderOTO TO to fill
	 * @param aOrderNumber the order number
	 * @return filled TO
	 */
	public BCigdKeyValueOTO<String, String> fillCarOrder(BCigdKeyValueOTO<String, String> aCarOrderOTO, String aOrderNumber) {

		fillKeyValueOTO(aCarOrderOTO, aOrderNumber, aOrderNumber);

		return aCarOrderOTO;
	}

	/**
	 * Fills {@link BCiCarBonusApplicationOpvDataOTO}
	 *
	 * @param aCarBonusApplicationOpvDataOTO TO to fill
	 * @param aOrderNumber the order number
	 * @param aSalesContractDate the sales contract date
	 * @param aLcdvCode the LCDV code
	 * @param aCustomerContractUsageType the customer contract usage type
	 * @return filled TO
	 */
	public BCigdCarBonusApplicationOpvDataOTO fillCarBonusApplicationOpvDataOTO(
			BCigdCarBonusApplicationOpvDataOTO aCarBonusApplicationOpvDataOTO,
			String aOrderNumber,
			Date aSalesContractDate,
			String aLcdvCode,
			String aCustomerContractUsageType) {

		aCarBonusApplicationOpvDataOTO.setOrderNumber(aOrderNumber);
		aCarBonusApplicationOpvDataOTO.setSalesContractDate(aSalesContractDate);
		aCarBonusApplicationOpvDataOTO.setLcdvCode(aLcdvCode);
		aCarBonusApplicationOpvDataOTO.setCustomerContractUsageType(aCustomerContractUsageType);

		return aCarBonusApplicationOpvDataOTO;
	}

	/**
	 * Fills {@link BCiExternalCarInfoOTO}
	 *
	 * @param aExternalCarInfoOTO TO to fill
	 * @param aExternalCarEO Source data
	 * @return Filled TO
	 */
	public BCigdExternalCarInfoOTO fillExternalCarInfoOTO(BCigdExternalCarInfoOTO aExternalCarInfoOTO, BCcExternalCarEO aExternalCarEO) {

		aExternalCarInfoOTO.setOrderNumber(aExternalCarEO.getOrderNumber());
		aExternalCarInfoOTO.setVin(aExternalCarEO.getVin());
		aExternalCarInfoOTO.setLcdvCode(aExternalCarEO.getLcdvCode());
		aExternalCarInfoOTO.setCarModelVersion(aExternalCarEO.getCarModelVersion());
		aExternalCarInfoOTO.setLicencePlate(aExternalCarEO.getCarLicencePlate());
		aExternalCarInfoOTO.setSalesContractDate(aExternalCarEO.getSalesContractDate());
		aExternalCarInfoOTO.setRegistrationDate(aExternalCarEO.getRegistrationDate());
		aExternalCarInfoOTO.setCustomerContractUsageType(aExternalCarEO.getCustomerContractUsageType());

		return aExternalCarInfoOTO;
	}

	/**
	 * Fills {@link BCiExternalCarInfoOTO}
	 *
	 * @param aExternalCarInfoOTO TO to fill
	 * @param aCarBonusApplicationEO the car bonus application
	 * @return Filled TO
	 */
	public BCigdExternalCarInfoOTO fillExternalCarInfoOTO(
			BCigdExternalCarInfoOTO aExternalCarInfoOTO,
			BCcCarBonusApplicationEO aCarBonusApplicationEO) {

		fillExternalCarInfoOTO(
				aExternalCarInfoOTO,
				aCarBonusApplicationEO.getOrderNumber(),
				aCarBonusApplicationEO.getSalesContractDate(),
				aCarBonusApplicationEO.getLcdvCode(),
				aCarBonusApplicationEO.getCustomerContractUsageType());

		return aExternalCarInfoOTO;
	}

	/**
	 * Fills {@link BCiExternalCarInfoOTO}
	 *
	 * @param aExternalCarInfoOTO TO to fill
	 * @param aOrderNumber the order number
	 * @param aSalesContractDate the sales contract date
	 * @param aLcdvCode the LCDV code
	 * @param aCustomerContractUsageType the customer contract usage type
	 * @return Filled TO
	 */
	public BCigdExternalCarInfoOTO fillExternalCarInfoOTO(
			BCigdExternalCarInfoOTO aExternalCarInfoOTO,
			String aOrderNumber,
			Date aSalesContractDate,
			String aLcdvCode,
			String aCustomerContractUsageType) {

		aExternalCarInfoOTO.setOrderNumber(aOrderNumber);
		aExternalCarInfoOTO.setVin(null);
		aExternalCarInfoOTO.setLcdvCode(aLcdvCode);
		aExternalCarInfoOTO.setCarModelVersion(null);
		aExternalCarInfoOTO.setLicencePlate(null);
		aExternalCarInfoOTO.setSalesContractDate(aSalesContractDate);
		aExternalCarInfoOTO.setRegistrationDate(null);
		aExternalCarInfoOTO.setCustomerContractUsageType(aCustomerContractUsageType);

		return aExternalCarInfoOTO;
	}

	/**
	 * Fills {@link BCiCarBonusApplicationFinancingDataOTO}
	 *
	 * @param aCarBonusApplicationFinancingDataOTO TO to fill
	 * @param aCarBonusApplicationEO car bonus application EO
	 * @return filled TO
	 */
	public BCigdCarBonusApplicationFinancingDataOTO fillCarBonusApplicationFinancingDataOTO(
			BCigdCarBonusApplicationFinancingDataOTO aCarBonusApplicationFinancingDataOTO,
			BCcCarBonusApplicationEO aCarBonusApplicationEO) {

		BCcFinancingProviderEO financingProviderEO = aCarBonusApplicationEO.getFinancingProvider();
		BCiKeyValueOTO<BCcDataId, String> financingProviderOTO = null;
		if (financingProviderEO != null) {
			financingProviderOTO = createLibraryItemOTO(financingProviderEO);
		}

		aCarBonusApplicationFinancingDataOTO.setFinancingType(aCarBonusApplicationEO.getCarBonusApplicationFinancingType());
		aCarBonusApplicationFinancingDataOTO.setBankProductNumber(aCarBonusApplicationEO.getBankProductNumber());
		aCarBonusApplicationFinancingDataOTO.setOriginalBankProductNumber(aCarBonusApplicationEO.getOriginalBankProductNumber());
		aCarBonusApplicationFinancingDataOTO.setFinancingProvider(financingProviderOTO);

		return aCarBonusApplicationFinancingDataOTO;
	}

	/**
	 * Fills {@link BCiCarBonusApplicationFinancingDataOTO}
	 *
	 * @param aCarBonusApplicationFinancingDataOTO TO to fill
	 * @return filled TO
	 */
	public BCigdCarBonusApplicationFinancingDataOTO fillCarBonusApplicationFinancingDataOTOForNewCarBonusApplication(
			BCigdCarBonusApplicationFinancingDataOTO aCarBonusApplicationFinancingDataOTO) {

		aCarBonusApplicationFinancingDataOTO.setFinancingType(null);
		aCarBonusApplicationFinancingDataOTO.setBankProductNumber(null);
		aCarBonusApplicationFinancingDataOTO.setOriginalBankProductNumber(null);
		aCarBonusApplicationFinancingDataOTO.setFinancingProvider(null);

		return aCarBonusApplicationFinancingDataOTO;
	}

	/**
	 * Fills {@link BCiCarBonusApplicationDetailOTO}
	 *
	 * @param aCarBonusApplicationDetailOTO TO to fill
	 * @param aCarBonusApplicationEO Source data
	 * @param aCarOrderOTO the car order data
	 * @param aCustomerContractCarModelOTO customer contract car model
	 * @param aExternalCarOTO External car data
	 * @param aOpvDataOTO the OPV data
	 * @param aCustomerContractSpecialBonusList the list of customer contract special bonuses
	 * @param aExternalBankProductList the list of external bank products
	 * @param aIsCustomerContractSpecialBonusSupported customer contract special bonus supported
	 * @param aCarBonusApplicationModificationPermissionLevel permission level
	 * @param aCarBonusApplicationDeletionPermissionLevel Permission level
	 * @param aDealerModificationPermissionLevel Permission level
	 * @param aCarOrderModificationPermissionLevel Permission level
	 * @param aViewExternalBankProductListPermissionLevel Permission level
	 * @param aCarBonusApplicationRecalculationPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCarBonusApplicationDetailOTO fillCarBonusApplicationDetailOTO(
			BCigdCarBonusApplicationDetailOTO aCarBonusApplicationDetailOTO,
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			BCiKeyValueOTO<String, String> aCarOrderOTO,
			BCiCustomerContractCarModelOTO aCustomerContractCarModelOTO,
			BCiExternalCarInfoOTO aExternalCarOTO,
			BCiCarBonusApplicationOpvDataOTO aOpvDataOTO,
			List<BCiCustomerContractSpecialBonusOTO> aCustomerContractSpecialBonusList,
			List<BCiExternalBankProductOTO> aExternalBankProductList,
			boolean aIsCustomerContractSpecialBonusSupported,
			BCnPermissionLevel aCarBonusApplicationModificationPermissionLevel,
			BCnPermissionLevel aCarBonusApplicationDeletionPermissionLevel,
			BCnPermissionLevel aDealerModificationPermissionLevel,
			BCnPermissionLevel aCarOrderModificationPermissionLevel,
			BCnPermissionLevel aViewExternalBankProductListPermissionLevel,
			BCnPermissionLevel aCarBonusApplicationRecalculationPermissionLevel) {

		BCcDealerEO dealerEO = aCarBonusApplicationEO.getDealer();
		BCiKeyValueOTO<BCcDataId, String> dealerKeyValueOTO = fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				dealerEO.getDealerId(),
				BCsCommonUtils.resolveDealerNameAndNumber(dealerEO.getDealerName(), dealerEO.getDealerNumber()));

		fillCarBonusApplicationInfoOTO(aCarBonusApplicationDetailOTO, aCarBonusApplicationEO, aCustomerContractCarModelOTO);

		BCiCarBonusApplicationFinancingDataOTO carBonusApplicationFinancingDataOTO = fillCarBonusApplicationFinancingDataOTO(
				new BCcgdCarBonusApplicationFinancingDataOTO(),
				aCarBonusApplicationEO);

		BCnCarBonusApplicationState carBonusApplicationState = aCarBonusApplicationEO.getCarBonusApplicationState();
		String carBonusApplicationFaults = null;
		if (BCnCarBonusApplicationState.FAULTY.equals(carBonusApplicationState)) {

			List<String> carBonusApplicationFaultList = aCarBonusApplicationEO.getCarBonusApplicationFaultCollection().stream()
					.sorted(Comparator.comparing(BCcCarBonusApplicationFaultEO::getApplicationFaultType))
					.map(aCarBonusApplicationFaultEO -> BCsLocalizator.getText(aCarBonusApplicationFaultEO.getApplicationFaultType().getLocalizationKey()))
					.collect(Collectors.toList());

			carBonusApplicationFaults = StringUtils.join(carBonusApplicationFaultList, ',');
		}

		aCarBonusApplicationDetailOTO.setDealer(dealerKeyValueOTO);
		aCarBonusApplicationDetailOTO.setCarOrder(aCarOrderOTO);
		aCarBonusApplicationDetailOTO.setExternalCar(aExternalCarOTO);
		aCarBonusApplicationDetailOTO.setOpvData(aOpvDataOTO);
		aCarBonusApplicationDetailOTO.setEmployeeCertificateNumber(aCarBonusApplicationEO.getEmployeeCertificateNumber());
		aCarBonusApplicationDetailOTO.setFinancingData(carBonusApplicationFinancingDataOTO);
		aCarBonusApplicationDetailOTO.setCustomerContractSpecialBonusList(aCustomerContractSpecialBonusList);
		aCarBonusApplicationDetailOTO.setExternalBankProductList(aExternalBankProductList);
		aCarBonusApplicationDetailOTO.setCustomerContractSpecialBonusSupported(aIsCustomerContractSpecialBonusSupported);
		aCarBonusApplicationDetailOTO.setApplicationState(carBonusApplicationState);
		aCarBonusApplicationDetailOTO.setApplicationFaults(carBonusApplicationFaults);
		aCarBonusApplicationDetailOTO.setDeletedByUserName(resolveDisplayName(aCarBonusApplicationEO.getDeletedBy()));
		aCarBonusApplicationDetailOTO.setDeletedAt(aCarBonusApplicationEO.getDeletedAt());

		aCarBonusApplicationDetailOTO.setChangeTimestamp(aCarBonusApplicationEO.getChangeTimestamp());

		aCarBonusApplicationDetailOTO.setCarBonusApplicationDeletionPermissionLevel(aCarBonusApplicationDeletionPermissionLevel);
		aCarBonusApplicationDetailOTO.setCarBonusApplicationModificationPermissionLevel(aCarBonusApplicationModificationPermissionLevel);
		aCarBonusApplicationDetailOTO.setDealerModificationPermissionLevel(aDealerModificationPermissionLevel);
		aCarBonusApplicationDetailOTO.setCarOrderModificationPermissionLevel(aCarOrderModificationPermissionLevel);
		aCarBonusApplicationDetailOTO.setViewExternalBankProductListPermissionLevel(aViewExternalBankProductListPermissionLevel);
		aCarBonusApplicationDetailOTO.setCarBonusApplicationRecalculationPermissionLevel(aCarBonusApplicationRecalculationPermissionLevel);

		return aCarBonusApplicationDetailOTO;
	}

	/**
	 * Fills {@link BCiCarBonusApplicationDetailOTO}
	 *
	 * @param aCarBonusApplicationDetailOTO TO to fill
	 * @param aDealerEO dealer EO
	 * @param aCarOrderOTO the car order data
	 * @param aCustomerContractCarModelOTO customer contract car model OTO
	 * @param aExternalCarOTO External car data
	 * @param aOpvDataOTO the OPV data
	 * @param aCustomerContractSpecialBonusList the list of available customer contract special
	 * 		bonuses
	 * @param aExternalBankProductList the list of external bank products
	 * @param aIsCustomerContractSpecialBonusSupported is customer contract special bonus supported
	 * @param aCarBonusApplicationModificationPermissionLevel permission level
	 * @param aCarBonusApplicationDeletionPermissionLevel Permission level
	 * @param aDealerModificationPermissionLevel Permission level
	 * @param aCarOrderModificationPermissionLevel Permission level
	 * @param aViewExternalBankProductListPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCarBonusApplicationDetailOTO fillCarBonusApplicationDetailOTOForNewCarBonusApplication(
			BCigdCarBonusApplicationDetailOTO aCarBonusApplicationDetailOTO,
			BCcDealerEO aDealerEO,
			BCiKeyValueOTO<String, String> aCarOrderOTO,
			BCiCustomerContractCarModelOTO aCustomerContractCarModelOTO,
			BCiExternalCarInfoOTO aExternalCarOTO,
			BCiCarBonusApplicationOpvDataOTO aOpvDataOTO,
			List<BCiCustomerContractSpecialBonusOTO> aCustomerContractSpecialBonusList,
			List<BCiExternalBankProductOTO> aExternalBankProductList,
			boolean aIsCustomerContractSpecialBonusSupported,
			BCnPermissionLevel aCarBonusApplicationModificationPermissionLevel,
			BCnPermissionLevel aCarBonusApplicationDeletionPermissionLevel,
			BCnPermissionLevel aDealerModificationPermissionLevel,
			BCnPermissionLevel aCarOrderModificationPermissionLevel,
			BCnPermissionLevel aViewExternalBankProductListPermissionLevel) {

		BCnCarOrderOrigin carOrderOrigin = aOpvDataOTO == null ? BCnCarOrderOrigin.MANUAL_ENTRY : BCnCarOrderOrigin.OPV;

		fillCarBonusApplicationInfoOTOForNewCarBonusApplication(
				aCarBonusApplicationDetailOTO,
				carOrderOrigin,
				aCarOrderOTO == null ? null : aCarOrderOTO.getId(),
				aExternalCarOTO == null ? null : aExternalCarOTO.getSalesContractDate());

		BCiKeyValueOTO<BCcDataId, String> dealerKeyValueOTO = null;
		if (aDealerEO != null) {
			dealerKeyValueOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aDealerEO.getDealerId(),
					BCsCommonUtils.resolveDealerNameAndNumber(aDealerEO.getDealerName(), aDealerEO.getDealerNumber()));
		}

		BCiCarBonusApplicationFinancingDataOTO carBonusApplicationFinancingDataOTO = fillCarBonusApplicationFinancingDataOTOForNewCarBonusApplication(
				new BCcgdCarBonusApplicationFinancingDataOTO());

		aCarBonusApplicationDetailOTO.setDealer(dealerKeyValueOTO);
		aCarBonusApplicationDetailOTO.setCarOrder(aCarOrderOTO);
		aCarBonusApplicationDetailOTO.setExternalCar(aExternalCarOTO);
		aCarBonusApplicationDetailOTO.setOpvData(aOpvDataOTO);
		aCarBonusApplicationDetailOTO.setEmployeeCertificateNumber(null);
		aCarBonusApplicationDetailOTO.setFinancingData(carBonusApplicationFinancingDataOTO);
		aCarBonusApplicationDetailOTO.setCustomerContractCarModel(aCustomerContractCarModelOTO);
		aCarBonusApplicationDetailOTO.setCustomerContractSpecialBonusList(aCustomerContractSpecialBonusList);
		aCarBonusApplicationDetailOTO.setExternalBankProductList(aExternalBankProductList);
		aCarBonusApplicationDetailOTO.setCustomerContractSpecialBonusSupported(aIsCustomerContractSpecialBonusSupported);
		aCarBonusApplicationDetailOTO.setApplicationState(BCnCarBonusApplicationState.APPLIED);
		aCarBonusApplicationDetailOTO.setApplicationFaults(null);
		aCarBonusApplicationDetailOTO.setDeletedByUserName(null);
		aCarBonusApplicationDetailOTO.setDeletedAt(null);

		aCarBonusApplicationDetailOTO.setChangeTimestamp(null);

		aCarBonusApplicationDetailOTO.setCarBonusApplicationDeletionPermissionLevel(aCarBonusApplicationDeletionPermissionLevel);
		aCarBonusApplicationDetailOTO.setCarBonusApplicationModificationPermissionLevel(aCarBonusApplicationModificationPermissionLevel);
		aCarBonusApplicationDetailOTO.setDealerModificationPermissionLevel(aDealerModificationPermissionLevel);
		aCarBonusApplicationDetailOTO.setCarOrderModificationPermissionLevel(aCarOrderModificationPermissionLevel);
		aCarBonusApplicationDetailOTO.setViewExternalBankProductListPermissionLevel(aViewExternalBankProductListPermissionLevel);
		aCarBonusApplicationDetailOTO.setCarBonusApplicationRecalculationPermissionLevel(BCnPermissionLevel.HIDDEN);

		return aCarBonusApplicationDetailOTO;
	}

	/**
	 * Fills {@link BCiCarBonusApplicationPaymentOTO}
	 *
	 * @param aCarBonusApplicationPaymentOTO TO to fill
	 * @param aCarBonusApplicationPaymentEO Source data
	 * @return Filled TO
	 */
	public BCigdCarBonusApplicationPaymentOTO fillCarBonusApplicationPaymentOTO(
			BCigdCarBonusApplicationPaymentOTO aCarBonusApplicationPaymentOTO,
			BCcCarBonusApplicationPaymentEO aCarBonusApplicationPaymentEO) {

		aCarBonusApplicationPaymentOTO.setCarBonusApplicationPaymentId(aCarBonusApplicationPaymentEO.getCarBonusApplicationPaymentId());
		aCarBonusApplicationPaymentOTO.setPaymentNumber(aCarBonusApplicationPaymentEO.getPaymentNumber());
		aCarBonusApplicationPaymentOTO.setPaymentDate(aCarBonusApplicationPaymentEO.getPaymentDate());
		aCarBonusApplicationPaymentOTO.setAmount(aCarBonusApplicationPaymentEO.getAmount());

		return aCarBonusApplicationPaymentOTO;
	}

	/**
	 * Fills {@link BCiCarBonusApplicationValidationResultOTO}
	 *
	 * @param aCarBonusApplicationValidationResultOTO To to fill
	 * @param aSuccess Indicates whether the validation has been successful
	 * @param aMessage User message
	 * @param aDealerEO the dealer EO
	 * @param aCarOrderOTO the car order OTO
	 * @param aExternalCarOTO external car OTO
	 * @param aCustomerContractCarModelOTO customer contract car model OTO
	 * @param aAvailableCustomerContractSpecialBonusList the list of available customer contract
	 * 		special bonuses
	 * @return Filled TO
	 */
	public BCigdCarBonusApplicationValidationResultOTO fillCarBonusApplicationValidationResultOTO(
			BCigdCarBonusApplicationValidationResultOTO aCarBonusApplicationValidationResultOTO,
			boolean aSuccess,
			BCiMessageOTO aMessage,
			BCcDealerEO aDealerEO,
			BCiKeyValueOTO<String, String> aCarOrderOTO,
			BCiExternalCarInfoOTO aExternalCarOTO,
			BCiCustomerContractCarModelOTO aCustomerContractCarModelOTO,
			List<BCiCustomerContractSpecialBonusOTO> aAvailableCustomerContractSpecialBonusList) {

		BCiKeyValueOTO<BCcDataId, String> dealerKeyValueOTO = null;
		if (aDealerEO != null) {
			dealerKeyValueOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aDealerEO.getDealerId(),
					BCsCommonUtils.resolveDealerNameAndNumber(aDealerEO.getDealerName(), aDealerEO.getDealerNumber()));
		}

		aCarBonusApplicationValidationResultOTO.setSuccess(aSuccess);
		aCarBonusApplicationValidationResultOTO.setMessage(aMessage);
		aCarBonusApplicationValidationResultOTO.setDealer(dealerKeyValueOTO);
		aCarBonusApplicationValidationResultOTO.setCarOrder(aCarOrderOTO);
		aCarBonusApplicationValidationResultOTO.setExternalCar(aExternalCarOTO);
		aCarBonusApplicationValidationResultOTO.setCustomerContractCarModel(aCustomerContractCarModelOTO);
		aCarBonusApplicationValidationResultOTO.setAvailableCustomerContractSpecialBonusList(aAvailableCustomerContractSpecialBonusList);

		return aCarBonusApplicationValidationResultOTO;
	}

	/**
	 * Fills {@link BCiCarBonusApplicationReportDataOTO}
	 *
	 * @param aCarBonusApplicationReportDataOTO TO to fill
	 * @param aCarBonusApplicationEO Source data
	 * @return Filled TO
	 */
	public BCigdCarBonusApplicationReportDataOTO fillCarBonusApplicationReportDataOTO(
			BCigdCarBonusApplicationReportDataOTO aCarBonusApplicationReportDataOTO,
			BCcCarBonusApplicationEO aCarBonusApplicationEO) {

		BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO = aCarBonusApplicationEO.getCustomerContractCarModelBonus();
		BCcExternalCarEO externalCarEO = aCarBonusApplicationEO.getExternalCar();
		BCcCustomerContractPeriodEO customerContractPeriodEO = customerContractCarModelBonusEO.getCustomerContractPeriod();
		BCcCustomerContractEO customerContractEO = customerContractPeriodEO.getCustomerContract();
		BCcCustomerContractHistoryEO customerContractHistoryEO = customerContractEO.getLastCustomerContractHistory();
		BCcCustomerEO customerEO = customerContractEO.getCustomer();
		BCcDealerEO dealerEO = aCarBonusApplicationEO.getDealer();
		BCcSalesAreaEO salesAreaEO = dealerEO.getFinalSalesArea();
		BCnCarBonusApplicationBuyBackType buyBackType = aCarBonusApplicationEO.getBuyBackType();
		String originalBankProductNumber = aCarBonusApplicationEO.getOriginalBankProductNumber();
		String bankProductNumber = aCarBonusApplicationEO.getBankProductNumber();

		aCarBonusApplicationReportDataOTO.setDealerNumber(dealerEO.getDealerNumber());
		aCarBonusApplicationReportDataOTO.setDealerName(dealerEO.getDealerName());
		aCarBonusApplicationReportDataOTO.setStreet(dealerEO.getStreet());
		aCarBonusApplicationReportDataOTO.setStreetNumber(dealerEO.getStreetNumber());
		aCarBonusApplicationReportDataOTO.setCity(dealerEO.getCity());
		aCarBonusApplicationReportDataOTO.setZip(dealerEO.getZip());
		aCarBonusApplicationReportDataOTO.setSalesAreaName(salesAreaEO == null ? null : salesAreaEO.getSalesAreaName());

		aCarBonusApplicationReportDataOTO.setBusinessCustomerNumber(customerEO.getBusinessCustomerNumber());
		aCarBonusApplicationReportDataOTO.setCustomerName(customerEO.getCustomerName());
		aCarBonusApplicationReportDataOTO.setCustomerContractTypeName(customerContractHistoryEO.getContractType().getCustomerContractTypeName());
		aCarBonusApplicationReportDataOTO.setValidSince(customerContractEO.getValidSince());
		aCarBonusApplicationReportDataOTO.setValidUntil(customerContractEO.getValidUntil());

		aCarBonusApplicationReportDataOTO.setCarBonusApplicationNumber(aCarBonusApplicationEO.getCarBonusApplicationNumber());
		aCarBonusApplicationReportDataOTO.setSalesContractDate(aCarBonusApplicationEO.getSalesContractDate());
		aCarBonusApplicationReportDataOTO.setCarModelName(customerContractCarModelBonusEO.getCustomerContractConditionCarModel().getCarModel().getCarModelName());
		aCarBonusApplicationReportDataOTO.setOrderNumber(aCarBonusApplicationEO.getOrderNumber());
		aCarBonusApplicationReportDataOTO.setVin(null);
		aCarBonusApplicationReportDataOTO.setExternalOrderNumber(externalCarEO == null ? null : externalCarEO.getOrderNumber());
		aCarBonusApplicationReportDataOTO.setExternalVin(externalCarEO == null ? null : externalCarEO.getVin());
		aCarBonusApplicationReportDataOTO.setDiscount(BCsCommonUtils.formatNumberForExport(aCarBonusApplicationEO.getDiscount()));
		aCarBonusApplicationReportDataOTO.setBonus(BCsCommonUtils.formatNumberForExport(aCarBonusApplicationEO.getBonus()));
		aCarBonusApplicationReportDataOTO.setBuyBackTypeName(buyBackType == null ? null
				: BCnCarBonusApplicationBuyBackType.OTHER.equals(buyBackType) ? aCarBonusApplicationEO.getOtherBuyBackParty()
						: BCsLocalizator.getText(buyBackType.getLocalizationKey()));

		List<String> customerContractSpecialBonusNameList = new ArrayList<>();
		Collection<BCcCarBonusApplicationSpecialBonusEO> carBonusApplicationSpecialBonusCollection = aCarBonusApplicationEO.getCarBonusApplicationSpecialBonusCollection();

		for (BCcCarBonusApplicationSpecialBonusEO carBonusApplicationSpecialBonusEO : carBonusApplicationSpecialBonusCollection) {
			BCcCustomerContractConditionSpecialBonusEO customerContractConditionSpecialBonusEO = carBonusApplicationSpecialBonusEO.getCustomerContractConditionSpecialBonus();
			customerContractSpecialBonusNameList.add(customerContractConditionSpecialBonusEO.getActionName());
		}

		aCarBonusApplicationReportDataOTO.setCustomerContractSpecialBonusNameList(customerContractSpecialBonusNameList);

		aCarBonusApplicationReportDataOTO.setOriginalBankProductNumber(
				originalBankProductNumber != null
						? originalBankProductNumber
						: bankProductNumber);
		aCarBonusApplicationReportDataOTO.setBankProductNumber(
				bankProductNumber != null
						? bankProductNumber
						: aCarBonusApplicationEO.getCarBonusApplicationBankProductCollection().stream()
								.map(p -> p.getExternalBankProduct().getBankProductNumber())
								.findFirst()
								.orElse(null));

		return aCarBonusApplicationReportDataOTO;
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
}
