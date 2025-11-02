package com.bcpraha.prj.sdbp.bl.core.extsys.dwh;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import javax.validation.ConstraintViolation;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator.BCnCommandType;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.sdbp.bl.core.extsys.common.BCcExternalCommonCarImportProvider;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiPlanningCoreService;
import com.bcpraha.prj.sdbp.bl.core.planning.parameter.BCiPlanningParameterResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.dal.common.car.BCcCarIdentification;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarEquipmentEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarNadinActionEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalDwhCarEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalDwhCarEquipmentEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalVkfCarNadinActionEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcDealerEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransshipPointEO;

/**
 * <p>
 * Title: {@link BCcExternalDwhImportProvider}
 * </p>
 * <p>
 * Description: External DWH import provider implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/25/2021 10:30 AM
 */
@Service
public class BCcExternalDwhImportProvider extends BCcExternalCommonCarImportProvider implements BCiExternalDwhImportProvider {

	private static final int BUFFER_THRESHOLD = 50;
	private static final int LOAD_THRESHOLD = 2000;

	@Autowired
	private BCiCarCoreService carCoreService;

	@Autowired
	private BCiPlanningCoreService planningCoreService;

	@Override
	public void importExternalData(
			BCiSessionUser aSessionUser,
			BCiPlanningParameterResolver aPlanningParameterResolver,
			BCcDataId aExternalSystemLogId,
			StringBuilder aViolationCollector,
			BCiProgressHolder aProgressHolder,
			List<BCcExternalDwhCarEO> aExternalDwhCarList) {

		Map<BCnCarBrand, Set<String>> carLineCodeMap = new HashMap<>();

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcExternalSystemLogEO externalSystemLogEO = getDaoManager().getExternalSystemDAO().getExternalSystemLog(
				aExternalSystemLogId,
				LockMode.NONE);

		Set<BCcCarIdentification> carIdentificationSet = aExternalDwhCarList.stream()
				.map(e -> BCcCarIdentification.of(e.getCommissionNumber(), e.getCommissionYear()))
				.collect(Collectors.toSet());

		Map<BCcCarIdentification, List<BCcExternalDwhCarEquipmentEO>> externalDwhCarEquipmentMap = carDAO.getExternalDwhCarEquipmentMap(
				carIdentificationSet);
		Map<BCcCarIdentification, List<BCcExternalVkfCarNadinActionEO>> externalVkfCarNadinActionMap = carDAO.getExternalVkfCarNadinActionMap(
				carIdentificationSet);

		List<BCcDataId> newCarModelIdList = new ArrayList<>();
		for (BCcExternalDwhCarEO externalDwhCarEO : aExternalDwhCarList) {

			aProgressHolder.update();
			if (!externalDwhCarEO.isDataConsistent()) {
				continue;
			}

			List<String> dataIdentification = forgeDataIdentification(externalDwhCarEO);

			/*
			 * insert or update car
			 */
			BCcCarEO carEO = carDAO.findCar(externalDwhCarEO.getCommissionNumber(), externalDwhCarEO.getCommissionYear(), null);
			if (carEO == null) {
				carEO = fillCarEO(new BCcCarEO(), externalDwhCarEO);
				carEO.setReservedBySeat(false);

				if (validateInsert(carEO, dataIdentification, aViolationCollector)) {
					carEO = carDAO.insertCar(carEO);
				}
				else {
					continue;
				}
			}
			else {
				fillCarEO(carEO, externalDwhCarEO);
				if (!validateUpdate(carEO, carDAO, dataIdentification, aViolationCollector)) {
					continue;
				}
			}

			updateCarEquipments(carEO, externalDwhCarEquipmentMap);
			updateCarNadinActions(carEO, externalVkfCarNadinActionMap);
			updateCarData(carEO);

			/*
			 * insert car model, if not already present
			 */
			String carLineCode = carEO.getCarLineCode();
			BCnCarBrand carBrand = carEO.getCarBrand();

			Set<String> carLineCodeSet = carLineCodeMap.computeIfAbsent(carBrand, k -> new HashSet<>());

			if (StringUtils.isNotEmpty(carLineCode) && !carLineCodeSet.contains(carLineCode)) {

				BCcCarModelEO carModelEO = carDAO.findCarModel(carBrand, carLineCode);
				if (carModelEO == null) {
					carModelEO = new BCcCarModelEO();
					carModelEO.setCarBrand(carBrand);
					carModelEO.setCarModelCode(carLineCode);
					carModelEO.setCarModelName(carEO.getCarLineName());
					carModelEO.setActive(true);
					carModelEO = carDAO.insertCarModel(carModelEO);

					newCarModelIdList.add(carModelEO.getCarModelId());
				}
				carLineCodeSet.add(carLineCode);
			}

			handleExternalCarAndLog(carEO, externalSystemLogEO, externalDwhCarEO.getChangedAt());

			BCcDataId carId = carEO.getCarId();
			BCsCommonUtils.logDuration(() -> {
						carCoreService.updateCarData(aSessionUser, carId, aPlanningParameterResolver);
						return null;
					},
					80,
					"carCoreService.updateCarData()",
					getLogger());
		}

		planningCoreService.generateValueLevelsForCarModels(newCarModelIdList);

	}

	@Override
	public BCiExternalDwhDataIdentifier importExternalData(
			final BCiSessionUser aSessionUser,
			final BCiPlanningParameterResolver aPlanningParameterResolver,
			final BCcDataId aExternalSystemLogId,
			final StringBuilder aViolationCollector,
			final BCiProgressHolder aProgressHolder,
			BCiExternalDwhDataIdentifier aLastImportedDataIdentifier) {

		String lastCommissionNumber = aLastImportedDataIdentifier == null ? null : aLastImportedDataIdentifier.getCommissionNumber();
		Integer lastCommissionYear = aLastImportedDataIdentifier == null ? null : aLastImportedDataIdentifier.getCommissionYear();

		List<BCcExternalDwhCarEO> externalDwhCarList = BCsCommonUtils.logDuration(
				() -> getTransactionConcurrencyMediator().execute(() -> getDaoManager().getCarDAO().getExternalDwhCarList(
						true,
						lastCommissionNumber,
						lastCommissionYear,
						LOAD_THRESHOLD),
						BCnCommandType.NO_TRANSACTIONAL_COMMAND, "DWH import - data loading"),
				500,
				"getDaoManager().getCarDAO().getExternalDwhCarList()",
				getLogger());

		if (externalDwhCarList.isEmpty()) {
			return null;
		}

		BCsConcurrencyUtils.executeInBatch(externalDwhCarList, dataBuffer -> importExternalData(
				aSessionUser,
				aPlanningParameterResolver,
				aExternalSystemLogId,
				aViolationCollector,
				aProgressHolder,
				dataBuffer),
				BUFFER_THRESHOLD,
				getTransactionConcurrencyMediator(),
				BCnCommandType.NO_TRANSACTIONAL_COMMAND);

		BCcExternalDwhCarEO lastExternalDwhCarEO = externalDwhCarList.get(externalDwhCarList.size() - 1);
		return new BCcExternalDwhDataIdentifier(lastExternalDwhCarEO);
	}

	private void updateCarEquipments(
			BCcCarEO aCarEO,
			Map<BCcCarIdentification, List<BCcExternalDwhCarEquipmentEO>> aExternalDwhCarEquipmentMap) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarIdentification carIdentification = BCcCarIdentification.of(
				aCarEO.getCommissionNumber(),
				aCarEO.getCommissionYear());

		List<BCcExternalDwhCarEquipmentEO> externalDwhCarEquipmentList = aExternalDwhCarEquipmentMap.get(carIdentification);
		Map<String, BCcExternalDwhCarEquipmentEO> externalCarEquipmentMap = new HashMap<>();
		if (externalDwhCarEquipmentList != null) {
			for (BCcExternalDwhCarEquipmentEO externalDwhCarEquipmentEO : externalDwhCarEquipmentList) {
				externalCarEquipmentMap.put(externalDwhCarEquipmentEO.getCarEquipmentCode(), externalDwhCarEquipmentEO);
			}
		}

		// copy the data so we can modify the underlying collection on the fly
		List<BCcCarEquipmentEO> carEquipmentList = new ArrayList<>(aCarEO.getCarEquipmentCollection());
		for (BCcCarEquipmentEO carEquipmentEO : carEquipmentList) {
			BCcExternalDwhCarEquipmentEO externalDwhCarEquipmentEO = externalCarEquipmentMap.remove(carEquipmentEO.getCarPrCode());
			if (externalDwhCarEquipmentEO != null) {
				fillCarEquipmentEO(carEquipmentEO, externalDwhCarEquipmentEO);
			}
			else {
				carDAO.deleteCarEquipment(carEquipmentEO);
			}
		}

		for (BCcExternalDwhCarEquipmentEO externalCarEquipmentEO : externalCarEquipmentMap.values()) {
			BCcCarEquipmentEO carEquipmentEO = fillCarEquipmentEO(new BCcCarEquipmentEO(), externalCarEquipmentEO);
			carEquipmentEO.setCar(aCarEO);
			carDAO.insertCarEquipment(carEquipmentEO);
		}
	}

	private void updateCarNadinActions(
			BCcCarEO aCarEO,
			Map<BCcCarIdentification, List<BCcExternalVkfCarNadinActionEO>> aExternalVkfCarNadinActionMap) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarIdentification carIdentification = BCcCarIdentification.of(
				aCarEO.getCommissionNumber(),
				aCarEO.getCommissionYear());

		List<BCcExternalVkfCarNadinActionEO> externalVkfCarNadinActionList = aExternalVkfCarNadinActionMap.get(carIdentification);
		Map<String, BCcExternalVkfCarNadinActionEO> externalCarNadinActionMap = new HashMap<>();
		if (externalVkfCarNadinActionList != null) {
			for (BCcExternalVkfCarNadinActionEO externalVkfCarNadinActionEO : externalVkfCarNadinActionList) {
				externalCarNadinActionMap.put(externalVkfCarNadinActionEO.getNadinActionCode(), externalVkfCarNadinActionEO);
			}
		}

		// copy the data so we can modify the underlying collection on the fly
		List<BCcCarNadinActionEO> carNadinActionList = new ArrayList<>(aCarEO.getCarNadinActionCollection());
		for (BCcCarNadinActionEO carNadinActionEO : carNadinActionList) {
			BCcExternalVkfCarNadinActionEO externalVkfCarNadinActionEO = externalCarNadinActionMap.remove(carNadinActionEO.getNadinActionCode());
			if (externalVkfCarNadinActionEO != null) {
				fillCarNadinActionEO(carNadinActionEO, externalVkfCarNadinActionEO);
			}
			else {
				carDAO.deleteCarNadinAction(carNadinActionEO);
			}
		}

		for (BCcExternalVkfCarNadinActionEO externalCarNadinActionEO : externalCarNadinActionMap.values()) {
			BCcCarNadinActionEO carNadinActionEO = fillCarNadinActionEO(new BCcCarNadinActionEO(), externalCarNadinActionEO);
			carNadinActionEO.setCar(aCarEO);
			carDAO.insertCarNadinAction(carNadinActionEO);
		}
	}

	private void updateCarData(BCcCarEO aCarEO) {

		boolean isReservedBySeat = aCarEO.getCarNadinActionCollection().stream()
				.anyMatch(e -> e.getNadinActionCode().startsWith(BCsCommonDaoConsts.RESERVED_BY_SEAT_CODE));

		aCarEO.setReservedBySeat(isReservedBySeat);
	}

	private BCcCarEO fillCarEO(BCcCarEO aCarEO, BCcExternalDwhCarEO aExternalDwhCarEO) {

		BCcDealerEO nadinOrderDealerEO = resolveDealer(aExternalDwhCarEO.getNadinOrderDealerNumber());
		BCcDealerEO orderDealerEO = resolveDealer(aExternalDwhCarEO.getOrderDealerNumber());
		BCcDealerEO supplierDealerEO = resolveDealer(aExternalDwhCarEO.getSupplierDealerNumber());
		BCcDealerEO customerDeliveryDealerEO = resolveDealer(aExternalDwhCarEO.getCustomerDeliveryDealerNumber());
		BCcDealerEO currentDealerEO = resolveDealer(aExternalDwhCarEO.getCurrentDealerNumber());

		BCcTransshipPointEO transshipPointEO = resolveTransshipPoint(aExternalDwhCarEO.getTransshipPointCode());

		aCarEO.setCommissionNumber(aExternalDwhCarEO.getCommissionNumber());
		aCarEO.setCommissionYear(aExternalDwhCarEO.getCommissionYear());
		aCarEO.setVin(aExternalDwhCarEO.getVin());
		aCarEO.setCarBrand(aExternalDwhCarEO.getCarBrand());
		aCarEO.setCarLineCode(aExternalDwhCarEO.getCarLineCode());
		aCarEO.setCarLineName(aExternalDwhCarEO.getCarLineName());
		aCarEO.setCarLineGroupName(aExternalDwhCarEO.getCarLineGroupName());
		aCarEO.setCarModelCode(aExternalDwhCarEO.getCarModelCode());
		aCarEO.setCarModelName(aExternalDwhCarEO.getCarModelName());
		aCarEO.setCarModelExtensionCode(aExternalDwhCarEO.getCarModelExtensionCode());
		aCarEO.setSpecialCarModelName(aExternalDwhCarEO.getSpecialCarModelName());
		aCarEO.setCarModelYear(aExternalDwhCarEO.getCarModelYear());
		aCarEO.setCarEquipmentLineCode(aExternalDwhCarEO.getCarEquipmentLineCode());
		aCarEO.setCarEquipmentLineName(aExternalDwhCarEO.getCarEquipmentLineName());
		aCarEO.setCarColorCode(aExternalDwhCarEO.getCarColorCode());
		aCarEO.setCarColorName(aExternalDwhCarEO.getCarColorName());
		aCarEO.setCarMotorCode(aExternalDwhCarEO.getCarMotorCode());
		aCarEO.setCarMotorName(aExternalDwhCarEO.getCarMotorName());
		aCarEO.setCarFuelType(aExternalDwhCarEO.getCarFuelType());
		aCarEO.setCarStatusCode(aExternalDwhCarEO.getCarStatusCode());
		aCarEO.setCarStatusName(aExternalDwhCarEO.getCarStatusName());
		aCarEO.setSellingContractDate(aExternalDwhCarEO.getSellingContractDate());
		aCarEO.setSellingContractReportDate(aExternalDwhCarEO.getSellingContractReportDate());
		aCarEO.setCustomerNumber(aExternalDwhCarEO.getCustomerNumber());
		aCarEO.setCustomerName(aExternalDwhCarEO.getCustomerName());
		aCarEO.setCustomerAssignmentDate(aExternalDwhCarEO.getCustomerAssignmentDate());
		aCarEO.setCustomerCategoryCode(aExternalDwhCarEO.getCustomerCategoryCode());
		aCarEO.setProcessingTypeCode(aExternalDwhCarEO.getProcessingTypeCode());
		aCarEO.setNadinOrderDealer(nadinOrderDealerEO);
		aCarEO.setNadinOrderDate(aExternalDwhCarEO.getNadinOrderDate());
		aCarEO.setOrderDealer(orderDealerEO);
		aCarEO.setOrderDate(aExternalDwhCarEO.getOrderDate());
		aCarEO.setOrderCancellationDate(aExternalDwhCarEO.getOrderCancellationDate());
		aCarEO.setSupplierDealer(supplierDealerEO);
		aCarEO.setImporterInvoiceDate(aExternalDwhCarEO.getImporterInvoiceDate());
		aCarEO.setProductionWeek(aExternalDwhCarEO.getProductionWeek());
		aCarEO.setProductionDate(aExternalDwhCarEO.getProductionDate());
		aCarEO.setArrivedToImporterDate(aExternalDwhCarEO.getArrivedToImporterDate());
		aCarEO.setShippedFromImporterDate(aExternalDwhCarEO.getShippedFromImporterDate());
		aCarEO.setPlannedInvoiceDate(aExternalDwhCarEO.getPlannedInvoiceDate());
		aCarEO.setInvoiceDate(aExternalDwhCarEO.getInvoiceDate());
		aCarEO.setDesiredWeekDate(aExternalDwhCarEO.getDesiredWeekDate());
		aCarEO.setScheduledWeekDate(aExternalDwhCarEO.getScheduledWeekDate());
		aCarEO.setFirstRegistrationDate(aExternalDwhCarEO.getNadinFirstRegistrationDate());
		aCarEO.setLicensePlate(aExternalDwhCarEO.getLicensePlate());
		aCarEO.setSellingDealer(currentDealerEO);
		aCarEO.setDeliveryDealer(customerDeliveryDealerEO);
		aCarEO.setTransshipPoint(transshipPointEO);
		aCarEO.setActualTransshipPointArrivalDate(aExternalDwhCarEO.getTransshipPointArrivalDate());
		aCarEO.setActualTransshipPointDepartureDate(aExternalDwhCarEO.getTransshipPointDepartureDate());
		aCarEO.setActualStockArrivalDate(aExternalDwhCarEO.getDealerStockArrivalDate());
		aCarEO.setExpectedCustomerDeliveryDate(aExternalDwhCarEO.getNadinExpectedCustomerDeliveryDate());
		aCarEO.setReportedCustomerDeliveryDate(aExternalDwhCarEO.getNadinReportedCustomerDeliveryDate());
		aCarEO.setActualCustomerDeliveryDate(aExternalDwhCarEO.getNadinCustomerDeliveryDate());
		aCarEO.setCurrentDealer(currentDealerEO);

		return aCarEO;
	}

	private BCcCarEquipmentEO fillCarEquipmentEO(BCcCarEquipmentEO aCarEquipmentEO, BCcExternalDwhCarEquipmentEO aExternalDwhCarEquipmentEO) {

		aCarEquipmentEO.setCarPrCode(aExternalDwhCarEquipmentEO.getCarEquipmentCode());
		aCarEquipmentEO.setCarEquipmentName(aExternalDwhCarEquipmentEO.getCarEquipmentName());
		aCarEquipmentEO.setFromInvoice(aExternalDwhCarEquipmentEO.isFromInvoice());
		aCarEquipmentEO.setFromOrder(aExternalDwhCarEquipmentEO.isFromOrder());
		aCarEquipmentEO.setPrice(aExternalDwhCarEquipmentEO.getPrice());

		return aCarEquipmentEO;
	}

	private BCcCarNadinActionEO fillCarNadinActionEO(
			BCcCarNadinActionEO aCarNadinActionEO,
			BCcExternalVkfCarNadinActionEO aExternalVkfCarNadinActionEO) {

		aCarNadinActionEO.setNadinActionCode(aExternalVkfCarNadinActionEO.getNadinActionCode());

		return aCarNadinActionEO;
	}

	/**
	 * Finds or creates the transship point record
	 *
	 * @param aTransshipPointCode the transship point code
	 * @return the transship point EO
	 */
	protected BCcTransshipPointEO resolveTransshipPoint(String aTransshipPointCode) {

		if (StringUtils.isEmpty(aTransshipPointCode)) {
			return null;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcTransshipPointEO transshipPointEO = systemDAO.findTransshipPoint(aTransshipPointCode);
		if (transshipPointEO == null) {
			transshipPointEO = new BCcTransshipPointEO();
			transshipPointEO.setTransshipPointName(aTransshipPointCode);
			transshipPointEO.setTransshipPointCode(aTransshipPointCode);
			transshipPointEO = systemDAO.insertTransshipPoint(transshipPointEO);
			systemDAO.flush();
		}

		return transshipPointEO;
	}

	private List<String> forgeDataIdentification(BCcExternalDwhCarEO aExternalDwhCarEO) {
		return Arrays.asList(
				StringUtils.defaultIfEmpty(aExternalDwhCarEO.getCommissionNumber(), "UNDEFINED"),
				String.valueOf(aExternalDwhCarEO.getCommissionYear()));
	}

	@Override
	protected void appendDataIdentification(StringBuilder aViolationCollector, List<String> aDataIdentification) {
		//@formatter:off
		aViolationCollector
				.append("commissionNumber: [")
				.append(aDataIdentification.get(0))
				.append("], commissionYear: [")
				.append(aDataIdentification.get(1))
				.append("]");
		//@formatter:on
	}

	@Override
	protected void handleViolations(
			Set<ConstraintViolation<BCcCommonPersistentEO>> aConstraintViolations,
			List<String> aDataIdentification,
			StringBuilder aViolationCollector) {

		String[] messages = resolveConstraintViolationMessages(aConstraintViolations);
		appendMessage(aViolationCollector, BCnLogType.VIOLATION, aDataIdentification, messages);
	}

	private static final class BCcExternalDwhDataIdentifier implements BCiExternalDwhDataIdentifier {

		private final String commissionNumber;
		private final Integer commissionYear;

		/**
		 * Constructs {@link BCcExternalDwhDataIdentifier}
		 *
		 * @param aExternalDwhCarEO the source data
		 */
		private BCcExternalDwhDataIdentifier(BCcExternalDwhCarEO aExternalDwhCarEO) {
			super();
			commissionNumber = aExternalDwhCarEO.getCommissionNumber();
			commissionYear = aExternalDwhCarEO.getCommissionYear();
		}

		@Override
		public String getCommissionNumber() {
			return commissionNumber;
		}

		@Override
		public Integer getCommissionYear() {
			return commissionYear;
		}

	}

}
