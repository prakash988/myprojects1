package com.bcpraha.prj.sdbp.bl.facade.car;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarValueType;
import com.bcpraha.prj.sdbp.bl.common.to.car.BCiCarItemOTO;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarCoreService.BCiCalculatedCarDateFormula;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarCoreService.BCiCalculatedCarDateFormulaStep;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCcgdBulkModifyCarDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCcgdCarEquipmentOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiBulkModifyCarDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCalculatedValueDescriptorOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCalculationFormulaStepOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarBasicDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarEquipmentOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarModelSelectableTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarOrderDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarPlanningDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCigdBulkModifyCarDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCigdCalculatedValueDescriptorOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCigdCalculationFormulaStepOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCigdCarBasicDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCigdCarBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCigdCarDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCigdCarEquipmentOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCigdCarModelSelectableTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCigdCarOrderDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCigdCarPlanningDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCigdCarSelectionResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiValueHistoryOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCigdValueHistoryOTO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarEquipmentEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarNadinActionEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarValueHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcDealerEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransshipPointEO;

/**
 * <p>
 * Title: {@link BCcCarTOHelper}
 * </p>
 * <p>
 * Description: Car TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 07.06.2021 9:50
 */
@Service
public class BCcCarTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiCarBrowseViewOTO}
	 *
	 * @param aCarBrowseViewOTO TO to fill
	 * @param aCarList car list
	 * @param aCarCount car count
	 * @param aCarListExportPermissionLevel car list export permission level
	 * @param aCarDataBulkModificationPermissionLevel Car Data Bulk Modification Permission Level
	 * @return filled TO
	 */
	public BCigdCarBrowseViewOTO fillCarBrowseViewOTO(
			BCigdCarBrowseViewOTO aCarBrowseViewOTO,
			List<BCiCarItemOTO> aCarList,
			Long aCarCount,
			BCnPermissionLevel aCarListExportPermissionLevel,
			BCnPermissionLevel aCarDataBulkModificationPermissionLevel) {

		fillBaseDataList(aCarBrowseViewOTO, aCarList, aCarCount);

		aCarBrowseViewOTO.setCorrectionPlanningParameterListExportPermissionLevel(aCarListExportPermissionLevel);
		aCarBrowseViewOTO.setCarDataBulkModificationPermissionLevel(aCarDataBulkModificationPermissionLevel);

		return aCarBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiBulkModifyCarDataOTO}
	 *
	 * @param aBulkModifyCarDataOTO OTO to fill
	 * @param aSelectedCarCount number of selected cars
	 * @param aCorrectedActualStockArrivalDateModificationPermissionLevel permission level
	 * @param aCorrectedActualTransshipPointArrivalDateModificationPermissionLevel permission level
	 * @param aCorrectedActualTransshipPointDepartureDateModificationPermissionLevel permission level
	 * @param aPlannedCustomerDeliveryDateModificationPermissionLevel permission level
	 * @param aPlannedStockArrivalDateModificationPermissionLevel permission level
	 * @param aPlannedTransshipPointArrivalDateModificationPermissionLevel permission level
	 * @param aPlannedTransshipPointDepartureDateModificationPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdBulkModifyCarDataOTO fillBulkModifyCarDataOTO(
			BCcgdBulkModifyCarDataOTO aBulkModifyCarDataOTO,
			Integer aSelectedCarCount,
			BCnPermissionLevel aCorrectedActualStockArrivalDateModificationPermissionLevel,
			BCnPermissionLevel aCorrectedActualTransshipPointArrivalDateModificationPermissionLevel,
			BCnPermissionLevel aCorrectedActualTransshipPointDepartureDateModificationPermissionLevel,
			BCnPermissionLevel aPlannedCustomerDeliveryDateModificationPermissionLevel,
			BCnPermissionLevel aPlannedStockArrivalDateModificationPermissionLevel,
			BCnPermissionLevel aPlannedTransshipPointArrivalDateModificationPermissionLevel,
			BCnPermissionLevel aPlannedTransshipPointDepartureDateModificationPermissionLevel) {

		aBulkModifyCarDataOTO.setSelectedCarCount(aSelectedCarCount);
		aBulkModifyCarDataOTO.setCorrectedActualStockArrivalDateModificationPermissionLevel(
				aCorrectedActualStockArrivalDateModificationPermissionLevel);
		aBulkModifyCarDataOTO.setCorrectedActualTransshipPointArrivalDateModificationPermissionLevel(
				aCorrectedActualTransshipPointArrivalDateModificationPermissionLevel);
		aBulkModifyCarDataOTO.setCorrectedActualTransshipPointDepartureDateModificationPermissionLevel(
				aCorrectedActualTransshipPointDepartureDateModificationPermissionLevel);
		aBulkModifyCarDataOTO.setPlannedCustomerDeliveryDateModificationPermissionLevel(
				aPlannedCustomerDeliveryDateModificationPermissionLevel);
		aBulkModifyCarDataOTO.setPlannedStockArrivalDateModificationPermissionLevel(
				aPlannedStockArrivalDateModificationPermissionLevel);
		aBulkModifyCarDataOTO.setPlannedTransshipPointArrivalDateModificationPermissionLevel(
				aPlannedTransshipPointArrivalDateModificationPermissionLevel);
		aBulkModifyCarDataOTO.setPlannedTransshipPointDepartureDateModificationPermissionLevel(
				aPlannedTransshipPointDepartureDateModificationPermissionLevel);

		return aBulkModifyCarDataOTO;
	}

	/**
	 * Fills {@link BCigdCarSelectionResultOTO}
	 *
	 * @param aCarSelectionResultOTO OTO to fill
	 * @param aNotFoundCarList list of car identifications not found in the database
	 * @param aSelectedCars number of cars successfully selected
	 * @return filled OTO
	 */
	public BCigdCarSelectionResultOTO fillCarSelectionResultOTO(
			BCigdCarSelectionResultOTO aCarSelectionResultOTO,
			List<String> aNotFoundCarList,
			Integer aSelectedCars) {

		aCarSelectionResultOTO.setNotFoundCarList(aNotFoundCarList);
		aCarSelectionResultOTO.setSelectedCars(aSelectedCars);

		return aCarSelectionResultOTO;
	}

	/**
	 * Fills {@link BCiCarDetailOTO}
	 *
	 * @param aCarDetailOTO TO to fill
	 * @param aCarEO Source data
	 * @param aViewCarBasicDataPermissionLevel the permission level
	 * @param aViewCarOrderDataPermissionLevel the permission level
	 * @param aViewCarPlanningDataPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCigdCarDetailOTO fillCarDetailOTO(
			BCigdCarDetailOTO aCarDetailOTO,
			BCcCarEO aCarEO,
			BCnPermissionLevel aViewCarBasicDataPermissionLevel,
			BCnPermissionLevel aViewCarOrderDataPermissionLevel,
			BCnPermissionLevel aViewCarPlanningDataPermissionLevel) {

		String commissionNumberAndYear = BCsCommonUtils.resolveCommissionNumberAndYear(
				aCarEO.getCommissionNumber(),
				aCarEO.getCommissionYear());

		BCcDealerEO sellingDealerEO = aCarEO.getSellingDealer();
		BCcDealerEO deliveryDealerEO = aCarEO.getDeliveryDealer();

		aCarDetailOTO.setCarId(aCarEO.getCarId());
		aCarDetailOTO.setVin(aCarEO.getVin());
		aCarDetailOTO.setCommissionNumberAndYear(commissionNumberAndYear);
		aCarDetailOTO.setCustomerCategoryCode(aCarEO.getCustomerCategoryCode());
		aCarDetailOTO.setCarBrand(aCarEO.getCarBrand());
		aCarDetailOTO.setCarLineCode(aCarEO.getCarLineCode());
		aCarDetailOTO.setCarModelCode(aCarEO.getCarModelCode());
		aCarDetailOTO.setCarModelName(aCarEO.getCarModelName());
		aCarDetailOTO.setCarLineName(aCarEO.getCarLineName());
		aCarDetailOTO.setSellingDealerNumber(getValueOrNull(sellingDealerEO, BCcDealerEO::getDealerNumber));
		aCarDetailOTO.setDeliveryDealerNumber(getValueOrNull(deliveryDealerEO, BCcDealerEO::getDealerNumber));
		aCarDetailOTO.setViewCarBasicDataPermissionLevel(aViewCarBasicDataPermissionLevel);
		aCarDetailOTO.setViewCarOrderDataPermissionLevel(aViewCarOrderDataPermissionLevel);
		aCarDetailOTO.setViewCarPlanningDataPermissionLevel(aViewCarPlanningDataPermissionLevel);

		return aCarDetailOTO;
	}

	/**
	 * Fills {@link BCiCarBasicDataOTO}
	 *
	 * @param aCarBasicDataOTO TO to fill
	 * @param aCarEO Source data
	 * @return filled OTO
	 */
	public BCigdCarBasicDataOTO fillCarBasicDataOTO(BCigdCarBasicDataOTO aCarBasicDataOTO, BCcCarEO aCarEO) {

		String prCodes = aCarEO.getCarEquipmentCollection().stream()
				.map(BCcCarEquipmentEO::getCarPrCode)
				.collect(Collectors.joining(","));
		String nadinActions = aCarEO.getCarNadinActionCollection().stream()
				.map(BCcCarNadinActionEO::getNadinActionCode)
				.collect(Collectors.joining(","));

		aCarBasicDataOTO.setCarId(aCarEO.getCarId());
		aCarBasicDataOTO.setVin(aCarEO.getVin());
		aCarBasicDataOTO.setCommissionNumber(aCarEO.getCommissionNumber());
		aCarBasicDataOTO.setCommissionYear(aCarEO.getCommissionYear());
		aCarBasicDataOTO.setCarLineCode(aCarEO.getCarLineCode());
		aCarBasicDataOTO.setCarLineName(aCarEO.getCarLineName());
		aCarBasicDataOTO.setCarLineGroupName(aCarEO.getCarLineGroupName());
		aCarBasicDataOTO.setCarModelCode(aCarEO.getCarModelCode());
		aCarBasicDataOTO.setCarModelName(aCarEO.getCarModelName());
		aCarBasicDataOTO.setSpecialCarModelName(aCarEO.getSpecialCarModelName());
		aCarBasicDataOTO.setCarModelYear(aCarEO.getCarModelYear());
		aCarBasicDataOTO.setCarEquipmentLineCode(aCarEO.getCarEquipmentLineCode());
		aCarBasicDataOTO.setCarEquipmentLineName(aCarEO.getCarEquipmentLineName());
		aCarBasicDataOTO.setCarColorCode(aCarEO.getCarColorCode());
		aCarBasicDataOTO.setCarColorName(aCarEO.getCarColorName());
		aCarBasicDataOTO.setCarMotorCode(aCarEO.getCarMotorCode());
		aCarBasicDataOTO.setCarMotorName(aCarEO.getCarMotorName());
		aCarBasicDataOTO.setCarFuelType(aCarEO.getCarFuelType());
		aCarBasicDataOTO.setTransshipPointName(getValueOrNull(aCarEO.getTransshipPoint(), BCcTransshipPointEO::getTransshipPointName));
		aCarBasicDataOTO.setNadinActions(nadinActions);
		aCarBasicDataOTO.setPrCodes(prCodes);

		return aCarBasicDataOTO;
	}

	/**
	 * Fills {@link BCiCarOrderDataOTO}
	 *
	 * @param aCarOrderDataOTO TO to fill
	 * @param aCarEO Source data
	 * @return filled OTO
	 */
	public BCigdCarOrderDataOTO fillCarOrderDataOTO(BCigdCarOrderDataOTO aCarOrderDataOTO, BCcCarEO aCarEO) {

		List<BCiCarEquipmentOTO> carEquipmentList = aCarEO.getCarEquipmentCollection().stream()
				.map(e -> fillCarEquipmentOTO(new BCcgdCarEquipmentOTO(), e))
				.collect(Collectors.toList());

		aCarOrderDataOTO.setCarId(aCarEO.getCarId());
		aCarOrderDataOTO.setCurrentDealerNumber(getValueOrNull(aCarEO.getCurrentDealer(), BCcDealerEO::getDealerNumber));
		aCarOrderDataOTO.setCurrentDealerName(getValueOrNull(aCarEO.getCurrentDealer(), BCcDealerEO::getDealerName));
		aCarOrderDataOTO.setNadinOrderDealerNumber(getValueOrNull(aCarEO.getNadinOrderDealer(), BCcDealerEO::getDealerNumber));
		aCarOrderDataOTO.setNadinOrderDealerName(getValueOrNull(aCarEO.getNadinOrderDealer(), BCcDealerEO::getDealerName));
		aCarOrderDataOTO.setNadinOrderDate(aCarEO.getNadinOrderDate());
		aCarOrderDataOTO.setOrderCancellationDate(aCarEO.getOrderCancellationDate());
		aCarOrderDataOTO.setImporterInvoiceDate(aCarEO.getImporterInvoiceDate());
		aCarOrderDataOTO.setProductionWeek(aCarEO.getProductionWeek());
		aCarOrderDataOTO.setCarStatusName(aCarEO.getCarStatusName());
		aCarOrderDataOTO.setArrivedToImporterDate(aCarEO.getArrivedToImporterDate());
		aCarOrderDataOTO.setShippedFromImporterDate(aCarEO.getShippedFromImporterDate());
		aCarOrderDataOTO.setPlannedInvoiceDate(aCarEO.getPlannedInvoiceDate());
		aCarOrderDataOTO.setDesiredWeekDate(aCarEO.getDesiredWeekDate());
		aCarOrderDataOTO.setScheduledWeekDate(aCarEO.getScheduledWeekDate());
		aCarOrderDataOTO.setOrderDealerNumber(getValueOrNull(aCarEO.getOrderDealer(), BCcDealerEO::getDealerNumber));
		aCarOrderDataOTO.setOrderDealerName(getValueOrNull(aCarEO.getOrderDealer(), BCcDealerEO::getDealerName));
		aCarOrderDataOTO.setOrderDate(aCarEO.getOrderDate());
		aCarOrderDataOTO.setSellingContractDate(aCarEO.getSellingContractDate());
		aCarOrderDataOTO.setSellingContractReportDate(aCarEO.getSellingContractReportDate());
		aCarOrderDataOTO.setCustomerNumber(aCarEO.getCustomerNumber());
		aCarOrderDataOTO.setCustomerName(aCarEO.getCustomerName());
		aCarOrderDataOTO.setCustomerCategoryCode(aCarEO.getCustomerCategoryCode());

		/* HPTASK simon.kohout 17.09.2021 15:34  */
		aCarOrderDataOTO.setFirstRegistrationDate(null);
		aCarOrderDataOTO.setSaleReportingDate(null);
		aCarOrderDataOTO.setLicensePlate(aCarEO.getLicensePlate());

		aCarOrderDataOTO.setCarEquipmentList(carEquipmentList);

		return aCarOrderDataOTO;
	}

	/**
	 * Fills {@link BCiCarEquipmentOTO}
	 *
	 * @param aCarEquipmentOTO TO to fill
	 * @param aCarEquipmentEO Source data
	 * @return filled OTO
	 */
	public BCigdCarEquipmentOTO fillCarEquipmentOTO(BCigdCarEquipmentOTO aCarEquipmentOTO, BCcCarEquipmentEO aCarEquipmentEO) {

		aCarEquipmentOTO.setPrCode(aCarEquipmentEO.getCarPrCode());
		aCarEquipmentOTO.setName(aCarEquipmentEO.getCarEquipmentName());

		return aCarEquipmentOTO;
	}

	/**
	 * Fills {@link BCiCarModelSelectableTreeItemOTO}
	 *
	 * @param aAvailableCarModelDataOTO TO to fill
	 * @param aCarModelId customer category id
	 * @param aCarModelName customer category name
	 * @param aIsSelectable is selectable
	 * @param aIsLeaf is leaf
	 * @param aAvailableCarModelList children list
	 * @return filled TO
	 */
	public BCigdCarModelSelectableTreeItemOTO fillCarModelSelectableTreeItemOTO(
			BCigdCarModelSelectableTreeItemOTO aAvailableCarModelDataOTO,
			BCcDataId aCarModelId,
			String aCarModelName,
			boolean aIsSelectable,
			boolean aIsLeaf,
			List<BCiCarModelSelectableTreeItemOTO> aAvailableCarModelList) {

		aAvailableCarModelDataOTO.setCarModelId(aCarModelId);
		aAvailableCarModelDataOTO.setCarModelName(aCarModelName);
		aAvailableCarModelDataOTO.setSelectable(aIsSelectable);
		aAvailableCarModelDataOTO.setLeaf(aIsLeaf);
		aAvailableCarModelDataOTO.setChildrenList(aAvailableCarModelList);

		return aAvailableCarModelDataOTO;
	}

	/**
	 * Fills {@link BCiCarPlanningDataOTO}
	 *
	 * @param aCarPlanningDataOTO TO to fill
	 * @param aCarEO source data
	 * @param aPlannedTransshipPointArrivalDateValueHistoryList the planned transship point arrival date value history list
	 * @param aCalculatedTransshipPointArrivalDateDescriptor the calculated transship point arrival date descriptor
	 * @param aCalculatedTransshipPointArrivalDateValueHistoryList the calculated transship point arrival date value history list
	 * @param aCorrectedActualTransshipPointArrivalDateValueHistoryList the corrected actual transship point arrival date value history list
	 * @param aPlannedTransshipPointDepartureDateValueHistoryList the planned transship point departure date value history list
	 * @param aCalculatedTransshipPointDepartureDateDescriptor the calculated transship point departure date descriptor
	 * @param aCalculatedTransshipPointDepartureDateValueHistoryList the calculated transship point departure date value history list
	 * @param aCorrectedActualTransshipPointDepartureDateValueHistoryList the corrected actual transship point departure date value history list
	 * @param aPlannedStockArrivalDateValueHistoryList the planned stock arrival date value history list
	 * @param aCalculatedStockArrivalDateDescriptor the calculated stock arrival date descriptor
	 * @param aCalculatedStockArrivalDateValueHistoryList the calculated stock arrival date value history list
	 * @param aCorrectedActualStockArrivalDateValueHistoryList the corrected actual stock arrival date value history list
	 * @param aPlannedCustomerDeliveryDateValueHistoryList the planned customer delivery date value history list
	 * @param aCalculatedCustomerDeliveryDateDescriptor the calculated customer delivery date descriptor
	 * @param aCalculatedCustomerDeliveryDateValueHistoryList the calculated customer delivery date value history list
	 * @param aPlannedTransshipPointArrivalDateModificationPermissionLevel the permission level
	 * @param aCorrectedActualTransshipPointArrivalDateModificationPermissionLevel the permission level
	 * @param aPlannedTransshipPointDepartureDateModificationPermissionLevel the permission level
	 * @param aCorrectedActualTransshipPointDepartureDateModificationPermissionLevel the permission level
	 * @param aPlannedStockArrivalDateModificationPermissionLevel the permission level
	 * @param aCorrectedActualStockArrivalDateModificationPermissionLevel the permission level
	 * @param aPlannedCustomerDeliveryDateModificationPermissionLevel the permission level
	 * @param aCarPlanningDataModificationPermissionLevel the permission level
	 * @return filled TO
	 */
	public BCigdCarPlanningDataOTO fillCarPlanningDataOTO(
			BCigdCarPlanningDataOTO aCarPlanningDataOTO,
			BCcCarEO aCarEO,
			List<BCiValueHistoryOTO<Date>> aPlannedTransshipPointArrivalDateValueHistoryList,
			BCiCalculatedValueDescriptorOTO aCalculatedTransshipPointArrivalDateDescriptor,
			List<BCiValueHistoryOTO<Date>> aCalculatedTransshipPointArrivalDateValueHistoryList,
			List<BCiValueHistoryOTO<Date>> aCorrectedActualTransshipPointArrivalDateValueHistoryList,
			List<BCiValueHistoryOTO<Date>> aPlannedTransshipPointDepartureDateValueHistoryList,
			BCiCalculatedValueDescriptorOTO aCalculatedTransshipPointDepartureDateDescriptor,
			List<BCiValueHistoryOTO<Date>> aCalculatedTransshipPointDepartureDateValueHistoryList,
			List<BCiValueHistoryOTO<Date>> aCorrectedActualTransshipPointDepartureDateValueHistoryList,
			List<BCiValueHistoryOTO<Date>> aPlannedStockArrivalDateValueHistoryList,
			BCiCalculatedValueDescriptorOTO aCalculatedStockArrivalDateDescriptor,
			List<BCiValueHistoryOTO<Date>> aCalculatedStockArrivalDateValueHistoryList,
			List<BCiValueHistoryOTO<Date>> aCorrectedActualStockArrivalDateValueHistoryList,
			List<BCiValueHistoryOTO<Date>> aPlannedCustomerDeliveryDateValueHistoryList,
			BCiCalculatedValueDescriptorOTO aCalculatedCustomerDeliveryDateDescriptor,
			List<BCiValueHistoryOTO<Date>> aCalculatedCustomerDeliveryDateValueHistoryList,
			BCnPermissionLevel aPlannedTransshipPointArrivalDateModificationPermissionLevel,
			BCnPermissionLevel aCorrectedActualTransshipPointArrivalDateModificationPermissionLevel,
			BCnPermissionLevel aPlannedTransshipPointDepartureDateModificationPermissionLevel,
			BCnPermissionLevel aCorrectedActualTransshipPointDepartureDateModificationPermissionLevel,
			BCnPermissionLevel aPlannedStockArrivalDateModificationPermissionLevel,
			BCnPermissionLevel aCorrectedActualStockArrivalDateModificationPermissionLevel,
			BCnPermissionLevel aPlannedCustomerDeliveryDateModificationPermissionLevel,
			BCnPermissionLevel aCarPlanningDataModificationPermissionLevel) {

		aCarPlanningDataOTO.setCarId(aCarEO.getCarId());
		aCarPlanningDataOTO.setChangeTimestamp(aCarEO.getChangeTimestamp());

		aCarPlanningDataOTO.setProductionDate(aCarEO.getProductionDate());
		aCarPlanningDataOTO.setPlannedTransshipPointArrivalDate(aCarEO.getPlannedTransshipPointArrivalDate());
		aCarPlanningDataOTO.setPlannedTransshipPointArrivalDateHistoryList(aPlannedTransshipPointArrivalDateValueHistoryList);
		aCarPlanningDataOTO.setCalculatedTransshipPointArrivalDate(aCarEO.getCalculatedTransshipPointArrivalDate());
		aCarPlanningDataOTO.setCalculatedTransshipPointArrivalDateHistoryList(aCalculatedTransshipPointArrivalDateValueHistoryList);
		aCarPlanningDataOTO.setCalculatedTransshipPointArrivalDateDescriptor(aCalculatedTransshipPointArrivalDateDescriptor);
		aCarPlanningDataOTO.setActualTransshipPointArrivalDate(aCarEO.getActualTransshipPointArrivalDate());
		aCarPlanningDataOTO.setCorrectedActualTransshipPointArrivalDate(aCarEO.getCorrectedActualTransshipPointArrivalDate());
		aCarPlanningDataOTO.setCorrectedActualTransshipPointArrivalDateHistoryList(aCorrectedActualTransshipPointArrivalDateValueHistoryList);
		aCarPlanningDataOTO.setCurrentTransshipPointArrivalDate(aCarEO.getCurrentTransshipPointArrivalDate());
		aCarPlanningDataOTO.setPlannedTransshipPointDepartureDate(aCarEO.getPlannedTransshipPointDepartureDate());
		aCarPlanningDataOTO.setPlannedTransshipPointDepartureDateHistoryList(aPlannedTransshipPointDepartureDateValueHistoryList);
		aCarPlanningDataOTO.setCalculatedTransshipPointDepartureDate(aCarEO.getCalculatedTransshipPointDepartureDate());
		aCarPlanningDataOTO.setCalculatedTransshipPointDepartureDateHistoryList(aCalculatedTransshipPointDepartureDateValueHistoryList);
		aCarPlanningDataOTO.setCalculatedTransshipPointDepartureDateDescriptor(aCalculatedTransshipPointDepartureDateDescriptor);
		aCarPlanningDataOTO.setActualTransshipPointDepartureDate(aCarEO.getActualTransshipPointDepartureDate());
		aCarPlanningDataOTO.setCorrectedActualTransshipPointDepartureDate(aCarEO.getCorrectedActualTransshipPointDepartureDate());
		aCarPlanningDataOTO.setCorrectedActualTransshipPointDepartureDateHistoryList(
				aCorrectedActualTransshipPointDepartureDateValueHistoryList);
		aCarPlanningDataOTO.setCurrentTransshipPointDepartureDate(aCarEO.getCurrentTransshipPointDepartureDate());
		aCarPlanningDataOTO.setPlannedStockArrivalDate(aCarEO.getPlannedStockArrivalDate());
		aCarPlanningDataOTO.setPlannedStockArrivalDateHistoryList(aPlannedStockArrivalDateValueHistoryList);
		aCarPlanningDataOTO.setCalculatedStockArrivalDate(aCarEO.getCalculatedStockArrivalDate());
		aCarPlanningDataOTO.setCalculatedStockArrivalDateHistoryList(aCalculatedStockArrivalDateValueHistoryList);
		aCarPlanningDataOTO.setCalculatedStockArrivalDateDescriptor(aCalculatedStockArrivalDateDescriptor);
		aCarPlanningDataOTO.setActualStockArrivalDate(aCarEO.getActualStockArrivalDate());
		aCarPlanningDataOTO.setCorrectedActualStockArrivalDate(aCarEO.getCorrectedActualStockArrivalDate());
		aCarPlanningDataOTO.setCorrectedActualStockArrivalDateHistoryList(aCorrectedActualStockArrivalDateValueHistoryList);
		aCarPlanningDataOTO.setCurrentStockArrivalDate(aCarEO.getCurrentStockArrivalDate());
		aCarPlanningDataOTO.setPlannedCustomerDeliveryDate(aCarEO.getPlannedCustomerDeliveryDate());
		aCarPlanningDataOTO.setPlannedCustomerDeliveryDateHistoryList(aPlannedCustomerDeliveryDateValueHistoryList);
		aCarPlanningDataOTO.setCalculatedCustomerDeliveryDate(aCarEO.getCalculatedCustomerDeliveryDate());
		aCarPlanningDataOTO.setCalculatedCustomerDeliveryDateHistoryList(aCalculatedCustomerDeliveryDateValueHistoryList);
		aCarPlanningDataOTO.setCalculatedCustomerDeliveryDateDescriptor(aCalculatedCustomerDeliveryDateDescriptor);
		aCarPlanningDataOTO.setExpectedCustomerDeliveryDate(aCarEO.getExpectedCustomerDeliveryDate());
		aCarPlanningDataOTO.setReportedCustomerDeliveryDate(aCarEO.getReportedCustomerDeliveryDate());
		aCarPlanningDataOTO.setActualCustomerDeliveryDate(aCarEO.getActualCustomerDeliveryDate());
		aCarPlanningDataOTO.setCurrentCustomerDeliveryDate(aCarEO.getCurrentCustomerDeliveryDate());
		aCarPlanningDataOTO.setInvoiceDate(aCarEO.getInvoiceDate());

		aCarPlanningDataOTO.setPlannedTransshipPointArrivalDateModificationPermissionLevel(
				aPlannedTransshipPointArrivalDateModificationPermissionLevel);
		aCarPlanningDataOTO.setCorrectedActualTransshipPointArrivalDateModificationPermissionLevel(
				aCorrectedActualTransshipPointArrivalDateModificationPermissionLevel);
		aCarPlanningDataOTO.setPlannedTransshipPointDepartureDateModificationPermissionLevel(
				aPlannedTransshipPointDepartureDateModificationPermissionLevel);
		aCarPlanningDataOTO.setCorrectedActualTransshipPointDepartureDateModificationPermissionLevel(
				aCorrectedActualTransshipPointDepartureDateModificationPermissionLevel);
		aCarPlanningDataOTO.setPlannedStockArrivalDateModificationPermissionLevel(aPlannedStockArrivalDateModificationPermissionLevel);
		aCarPlanningDataOTO.setCorrectedActualStockArrivalDateModificationPermissionLevel(
				aCorrectedActualStockArrivalDateModificationPermissionLevel);
		aCarPlanningDataOTO.setPlannedCustomerDeliveryDateModificationPermissionLevel(aPlannedCustomerDeliveryDateModificationPermissionLevel);
		aCarPlanningDataOTO.setCarPlanningDataModificationPermissionLevel(aCarPlanningDataModificationPermissionLevel);

		return aCarPlanningDataOTO;
	}

	/**
	 * Fills {@link BCiCalculatedValueDescriptorOTO}
	 *
	 * @param aCalculatedValueDescriptorOTO TO to fill
	 * @param aCalculatedCarDateFormula the calculated car date formula
	 * @param aCalculationFormulaStepList the list of calculation formula step
	 * @return filled TO
	 */
	public BCigdCalculatedValueDescriptorOTO fillCalculatedValueDescriptorOTO(
			BCigdCalculatedValueDescriptorOTO aCalculatedValueDescriptorOTO,
			BCiCalculatedCarDateFormula aCalculatedCarDateFormula,
			List<BCiCalculationFormulaStepOTO> aCalculationFormulaStepList) {

		aCalculatedValueDescriptorOTO.setInitialValue(aCalculatedCarDateFormula.getInitialValue());
		aCalculatedValueDescriptorOTO.setResultValue(aCalculatedCarDateFormula.getResultValue());
		aCalculatedValueDescriptorOTO.setCalculationFormulaStepList(aCalculationFormulaStepList);

		return aCalculatedValueDescriptorOTO;
	}

	/**
	 * Fills {@link BCiCalculationFormulaStepOTO}
	 *
	 * @param aCalculationFormulaStepOTO TO to fill
	 * @param aCalculatedCarDateFormulaStep the calculated car date formula step
	 * @param aPlanningParameterCode the planning parameter code
	 * @param aPlanningParameterViewingPermissionLevel the permission level
	 * @return filled TO
	 */
	public BCigdCalculationFormulaStepOTO fillCalculationFormulaStepOTO(
			BCigdCalculationFormulaStepOTO aCalculationFormulaStepOTO,
			BCiCalculatedCarDateFormulaStep aCalculatedCarDateFormulaStep,
			String aPlanningParameterCode,
			BCnPermissionLevel aPlanningParameterViewingPermissionLevel) {

		aCalculationFormulaStepOTO.setPlanningParameterId(aCalculatedCarDateFormulaStep.getPlanningParameterId());
		aCalculationFormulaStepOTO.setPlanningParameterCode(aPlanningParameterCode);
		aCalculationFormulaStepOTO.setPlanningParameterDefinitionType(aCalculatedCarDateFormulaStep.getPlanningParameterDefinitionType());
		aCalculationFormulaStepOTO.setFormulaStep(aCalculatedCarDateFormulaStep.getFormulaStep());
		aCalculationFormulaStepOTO.setPlanningParameterViewingPermissionLevel(aPlanningParameterViewingPermissionLevel);

		return aCalculationFormulaStepOTO;
	}

	/**
	 * Fills {@link BCiValueHistoryOTO}
	 *
	 * @param <T> Value type
	 * @param aValueHistoryOTO TO to fill
	 * @param aCarValueHistoryEO Source data
	 * @return Filled TO
	 */
	@SuppressWarnings("unchecked")
	public <T> BCigdValueHistoryOTO<T> fillValueHistoryOTO(
			BCigdValueHistoryOTO<T> aValueHistoryOTO,
			BCcCarValueHistoryEO aCarValueHistoryEO) {

		BCnCarValueType carValueType = aCarValueHistoryEO.getCarValueType();

		T value;
		if (BCnCarValueType.PLANNED_TRANSSHIP_POINT_ARRIVAL_DATE.equals(carValueType)
				|| BCnCarValueType.CORRECTED_ACTUAL_TRANSSHIP_POINT_ARRIVAL_DATE.equals(carValueType)
				|| BCnCarValueType.PLANNED_TRANSSHIP_POINT_DEPARTURE_DATE.equals(carValueType)
				|| BCnCarValueType.CORRECTED_ACTUAL_TRANSSHIP_POINT_DEPARTURE_DATE.equals(carValueType)
				|| BCnCarValueType.PLANNED_STOCK_ARRIVAL_DATE.equals(carValueType)
				|| BCnCarValueType.CORRECTED_ACTUAL_STOCK_ARRIVAL_DATE.equals(carValueType)
				|| BCnCarValueType.PLANNED_CUSTOMER_DELIVERY_DATE.equals(carValueType)) {
			value = (T) aCarValueHistoryEO.getDateValue();
		}
		else {
			throw new IllegalArgumentException("Unknown car value type [" + carValueType + "]!");
		}

		aValueHistoryOTO.setValueHistoryId(aCarValueHistoryEO.getCarValueHistoryId());
		aValueHistoryOTO.setValue(value);
		aValueHistoryOTO.setDescription(aCarValueHistoryEO.getDescription());
		aValueHistoryOTO.setValueChangeType(aCarValueHistoryEO.getValueChangeType());
		aValueHistoryOTO.setValueChangedByUserName(resolveDisplayName(aCarValueHistoryEO.getChangedBy()));
		aValueHistoryOTO.setValueChangedAt(aCarValueHistoryEO.getChangedAt());

		return aValueHistoryOTO;
	}
}
