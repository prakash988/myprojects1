package com.bcpraha.prj.sdbp.bl.facade.car;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator.BCnCommandType;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCcProgressHolder;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.sdbp.bl.common.car.BCiCarBrandCondition;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarSelectionDocumentType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarValueType;
import com.bcpraha.prj.sdbp.bl.common.common.BCnValueChangeType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCiPotentialVolumePlanCondition;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.planning.parameter.BCiPlanningParameterResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.bl.facade.admin.planning.BCiPlanningParameterCondition;
import com.bcpraha.prj.sdbp.bl.facade.car.parser.BCiCarCommissionNumberAndYearParser;
import com.bcpraha.prj.sdbp.bl.facade.car.parser.BCiCarVinParser;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCcgdCarSelectionResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarSelectionResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiDateValueHistoryITO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCnDateValueModificationType;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdbp.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarSelectionTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarTOResolver}
 * </p>
 * <p>
 * Description: Car TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.09.2021 15:04
 */
@Service
public class BCcCarTOResolver extends BCcCommonTOResolver implements BCiCarTOResolver {

	private static final Integer SELECTION_BUFFER_SIZE = 100;

	@Autowired
	private BCiCarSecurityResolver carSecurityResolver;

	@Autowired
	private BCiCarCoreService carCoreService;

	@Autowired
	private BCiCarVinParser carVinParser;

	@Autowired
	private BCiCarCommissionNumberAndYearParser carCommissionNumberAndYearParser;

	@Autowired
	private BCcCarTOHelper carTOHelper;

	@Override
	public void selectCar(BCcCarEO aCarEO, BCcTransactionEO aTransactionEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcCarSelectionTransactionEO carSelectionTransactionEO = carDAO.findCarSelectionTransaction(
				aCarEO.getCarId(),
				aTransactionEO.getTransactionId());

		if (carSelectionTransactionEO == null) {
			carSelectionTransactionEO = new BCcCarSelectionTransactionEO();

			carSelectionTransactionEO.setCar(aCarEO);
			carSelectionTransactionEO.setTransaction(aTransactionEO);

			carDAO.insertCarSelectionTransaction(carSelectionTransactionEO);
			carDAO.flush();
		}

	}

	@Override
	public void selectCars(
			BCcDataId aTransactionId,
			BCcProcessTask<Void> aProcessTask,
			Supplier<List<BCcDataId>> aCarIdListSupplier) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		List<BCcDataId> carIdList = getTransactionalConcurrencyMediator().execute(
				aCarIdListSupplier,
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Getting car list for selection");

		BCiProgressHolder progressHolder = aProcessTask != null ? new BCcProgressHolder(aProcessTask, carIdList.size()) : null;

		BCsConcurrencyUtils.executeInBatch(
				carIdList,
				aBuffer -> {
					BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.NONE);
					List<BCcCarEO> carList = carDAO.getCarList(
							aBuffer,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null,
							null);
					carList.forEach(e -> {
						selectCar(e, transactionEO);
						if (progressHolder != null) {
							progressHolder.update();
						}
					});
				},
				SELECTION_BUFFER_SIZE,
				getTransactionalConcurrencyMediator(),
				BCnCommandType.NO_TRANSACTIONAL_COMMAND);
	}

	@Override
	public BCiCarSelectionResultOTO selectCars(
			BCcDataId aTransactionId,
			BCiPotentialVolumePlanCondition aPotentialVolumePlanCondition,
			BCiPlanningParameterCondition aPlanningParameterCondition,
			BCcDataId aDocumentId,
			BCnCarSelectionDocumentType aCarSelectionDocumentType,
			BCcProcessTask<?> aProcessTask) {

		BCiResourceDAO resourceDAO = getDaoManager().getResourceDAO();

		byte[] byteArray = getTransactionalConcurrencyMediator().execute(
				() -> {
					BCcDocumentEO documentEO = resourceDAO.getDocument(aDocumentId);
					byte[] resourceData = BCsCommonDaoUtils.decodeResourceBinaryData(documentEO.getResourceData());
					return resourceData;
				},
				BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Car selection - document loading");

		List<String> notFoundCarList = new ArrayList<>();
		AtomicReference<Integer> selectedCarsCount = new AtomicReference<>(0);

		try (ByteArrayInputStream inputStream = new ByteArrayInputStream(byteArray)) {
			selectCars(
					aTransactionId,
					aPotentialVolumePlanCondition,
					aPlanningParameterCondition,
					inputStream,
					aCarSelectionDocumentType,
					selectedCarsCount,
					notFoundCarList);
		}
		catch (IOException aE) {
			throw new IllegalStateException("Something happened during reading excel document");
		}

		BCiCarSelectionResultOTO result = carTOHelper.fillCarSelectionResultOTO(
				new BCcgdCarSelectionResultOTO(),
				notFoundCarList,
				selectedCarsCount.get());

		return result;

	}

	private void selectCars(
			BCcDataId aTransactionId,
			BCiPotentialVolumePlanCondition aPotentialVolumePlanCondition,
			BCiPlanningParameterCondition aPlanningParameterCondition,
			ByteArrayInputStream aInputStream,
			BCnCarSelectionDocumentType aCarSelectionDocumentType,
			AtomicReference<Integer> aSelectedCarsCount,
			List<String> aNotFoundCarList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		if (BCnCarSelectionDocumentType.VIN.equals(aCarSelectionDocumentType)) {
			carVinParser.parse(aInputStream, (aVinList) -> getTransactionalConcurrencyMediator().execute(
					() -> {
						BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.NONE);

						List<BCcCarEO> carList = getTransactionalConcurrencyMediator().execute(
								() -> carDAO.getCarList(
										null,
										null,
										null,
										aVinList,
										null,
										null,
										null,
										null,
										null,
										null,
										null,
										null,
										null,
										null,
										null,
										aPlanningParameterCondition.getTransportPlanningParameterId(),
										aPlanningParameterCondition.getStockPlanningParameterId(),
										aPlanningParameterCondition.getCorrectionPlanningParameterId(),
										aPotentialVolumePlanCondition),
								BCnCommandType.NO_TRANSACTIONAL_COMMAND,
								"Car selection - car loading");

						if (carList.size() < aVinList.size()) {
							List<String> vinListTemp = new ArrayList<>(aVinList);
							vinListTemp.removeAll(carList.stream().map(BCcCarEO::getVin).collect(Collectors.toList()));
							aNotFoundCarList.addAll(vinListTemp);
						}

						aSelectedCarsCount.updateAndGet(v -> v + carList.size());
						carList.forEach(aCarEO -> selectCar(aCarEO, transactionEO));

					},
					BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Car selection"), 100);
		}
		else if (BCnCarSelectionDocumentType.COMMISSION_NUMBER_AND_YEAR.equals(aCarSelectionDocumentType)) {
			carCommissionNumberAndYearParser.parse(aInputStream, commissionNumberAndYearPairList -> getTransactionalConcurrencyMediator().execute(
					() -> {
						BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.NONE);

						List<BCcCarEO> carList = new ArrayList<>();
						for (BCiCarCommissionNumberAndYearParser.BCiCommissionNumberAndYearPair commissionNumberAndYearPair : commissionNumberAndYearPairList) {
							BCcCarEO carEO = carDAO.findCar(
									commissionNumberAndYearPair.getCommissionNumber(),
									commissionNumberAndYearPair.getCommissionYear(),
									null);
							if (carEO == null) {
								aNotFoundCarList.add(
										commissionNumberAndYearPair.getCommissionNumber() + "/" + commissionNumberAndYearPair.getCommissionYear());
							}
							else {
								carList.add(carEO);
							}
						}

						aSelectedCarsCount.updateAndGet(v -> v + carList.size());
						carList.forEach(aCarEO -> selectCar(aCarEO, transactionEO));

					},
					BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Car selection"), 100);
		}
		else {
			throw new IllegalStateException("Unknown car selection document type: " + aCarSelectionDocumentType);
		}
	}

	@Override
	public void deselectCar(BCcCarEO aCarEO, BCcTransactionEO aTransactionEO) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarSelectionTransactionEO carSelectionTransactionEO = carDAO.findCarSelectionTransaction(
				aCarEO.getCarId(),
				aTransactionEO.getTransactionId());

		if (carSelectionTransactionEO != null) {
			carDAO.deleteCarSelectionTransaction(carSelectionTransactionEO);
			carDAO.flush();
		}
	}

	@Override
	public void deselectCars(BCcDataId aTransactionId, BCcProcessTask<Void> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		List<BCcDataId> selectedCarIdList = getTransactionalConcurrencyMediator().execute(
				() -> carDAO.getSelectedCarIdList(aTransactionId),
				BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Deselect cars");

		BCiProgressHolder progressHolder = new BCcProgressHolder(aProcessTask, selectedCarIdList.size());
		BCsConcurrencyUtils.executeInBatch(
				selectedCarIdList,
				aBuffer -> {
					List<BCcCarSelectionTransactionEO> carSelectionTransactionList = carDAO.getCarSelectionTransactionList(
							aTransactionId,
							aBuffer);
					carSelectionTransactionList.forEach((aCarSelectionTransactionEO) -> {
						carDAO.deleteCarSelectionTransaction(aCarSelectionTransactionEO);
						progressHolder.update();
					});
				},
				SELECTION_BUFFER_SIZE,
				getTransactionalConcurrencyMediator(),
				BCnCommandType.NO_TRANSACTIONAL_COMMAND);

	}

	@Override
	public void modifyCarData(
			BCiSessionUser aSessionUser,
			BCcDataId aCarId,
			BCiDateValueHistoryITO aPlannedTransshipPointArrivalDateValueITO,
			BCiDateValueHistoryITO aCorrectedActualTransshipPointArrivalDateValueITO,
			BCiDateValueHistoryITO aPlannedTransshipPointDepartureDateValueITO,
			BCiDateValueHistoryITO aCorrectedActualTransshipPointDepartureDateValueITO,
			BCiDateValueHistoryITO aPlannedStockArrivalDateValueITO,
			BCiDateValueHistoryITO aCorrectedActualStockArrivalDateValueITO,
			BCiDateValueHistoryITO aPlannedCustomerDeliveryDateValueITO,
			BCiPlanningParameterResolver aPlanningParameterResolver,
			boolean aIgnoreFieldPermissions) {

		/* Data loading */
		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcCarEO carEO = carDAO.getCar(aCarId, LockMode.PESSIMISTIC_WRITE);

		BCnPermissionLevel plannedTransshipPointArrivalDateModificationPermissionLevel =
				carSecurityResolver.resolvePlannedTransshipPointArrivalDateModificationPermissionLevel(aSessionUser, aCarId);
		BCnPermissionLevel correctedActualTransshipPointArrivalDateModificationPermissionLevel =
				carSecurityResolver.resolveCorrectedActualTransshipPointArrivalDateModificationPermissionLevel(aSessionUser, aCarId);
		BCnPermissionLevel plannedTransshipPointDepartureDateModificationPermissionLevel =
				carSecurityResolver.resolvePlannedTransshipPointDepartureDateModificationPermissionLevel(aSessionUser, aCarId);
		BCnPermissionLevel correctedActualTransshipPointDepartureDateModificationPermissionLevel =
				carSecurityResolver.resolveCorrectedActualTransshipPointDepartureDateModificationPermissionLevel(aSessionUser, aCarId);
		BCnPermissionLevel plannedStockArrivalDateModificationPermissionLevel =
				carSecurityResolver.resolvePlannedStockArrivalDateModificationPermissionLevel(aSessionUser, aCarId);
		BCnPermissionLevel correctedActualStockArrivalDateModificationPermissionLevel =
				carSecurityResolver.resolveCorrectedActualStockArrivalDateModificationPermissionLevel(aSessionUser, aCarId);
		BCnPermissionLevel plannedCustomerDeliveryDateModificationPermissionLevel =
				carSecurityResolver.resolvePlannedCustomerDeliveryDateModificationPermissionLevel(aSessionUser, aCarId);

		/* Data normalization */

		Date plannedTransshipPointArrivalDate = calculateDateValue(
				aSessionUser,
				aPlannedTransshipPointArrivalDateValueITO,
				carEO.getPlannedTransshipPointArrivalDate(),
				carEO.getCurrentTransshipPointArrivalDate());
		Date correctedActualTransshipPointArrivalDate = calculateDateValue(
				aSessionUser,
				aCorrectedActualTransshipPointArrivalDateValueITO,
				carEO.getCorrectedActualTransshipPointArrivalDate(),
				carEO.getCurrentTransshipPointArrivalDate());
		Date plannedTransshipPointDepartureDate = calculateDateValue(
				aSessionUser,
				aPlannedTransshipPointDepartureDateValueITO,
				carEO.getPlannedTransshipPointDepartureDate(),
				carEO.getCurrentTransshipPointDepartureDate());
		Date correctedActualTransshipPointDepartureDate = calculateDateValue(
				aSessionUser,
				aCorrectedActualTransshipPointDepartureDateValueITO,
				carEO.getCorrectedActualTransshipPointDepartureDate(),
				carEO.getCurrentTransshipPointDepartureDate());
		Date plannedStockArrivalDate = calculateDateValue(
				aSessionUser,
				aPlannedStockArrivalDateValueITO,
				carEO.getPlannedStockArrivalDate(),
				carEO.getCurrentStockArrivalDate());
		Date correctedActualStockArrivalDate = calculateDateValue(
				aSessionUser,
				aCorrectedActualStockArrivalDateValueITO,
				carEO.getCorrectedActualStockArrivalDate(),
				carEO.getCurrentStockArrivalDate());
		Date plannedCustomerDeliveryDate = calculateDateValue(
				aSessionUser,
				aPlannedCustomerDeliveryDateValueITO,
				carEO.getPlannedCustomerDeliveryDate(),
				carEO.getCurrentCustomerDeliveryDate());

		/* Data validation */

		BCxInvalidDataException ptpadException = BCsCommonUtils.validateValueNotThrowing(
				plannedTransshipPointArrivalDate,
				carEO.getPlannedTransshipPointArrivalDate(),
				!BCcgMetadata.DCA_CAR_ENTITY.PLANNED_TP_ARRIVAL_DATE_NULLABLE,
				plannedTransshipPointArrivalDateModificationPermissionLevel,
				"planned transship point arrival date");

		if (!aIgnoreFieldPermissions && ptpadException != null) {
			throw ptpadException;
		}

		BCxInvalidDataException catpadException = BCsCommonUtils.validateValueNotThrowing(
				correctedActualTransshipPointArrivalDate,
				carEO.getCorrectedActualTransshipPointArrivalDate(),
				!BCcgMetadata.DCA_CAR_ENTITY.CORR_ACTUAL_TP_ARRIVAL_DATE_NULLABLE,
				correctedActualTransshipPointArrivalDateModificationPermissionLevel,
				"corrected actual transship point arrival date");

		if (!aIgnoreFieldPermissions && catpadException != null) {
			throw catpadException;
		}

		BCxInvalidDataException ptpddException = BCsCommonUtils.validateValueNotThrowing(
				plannedTransshipPointDepartureDate,
				carEO.getPlannedTransshipPointDepartureDate(),
				!BCcgMetadata.DCA_CAR_ENTITY.PLANNED_TP_DEPARTURE_DATE_NULLABLE,
				plannedTransshipPointDepartureDateModificationPermissionLevel,
				"planned transship point departure date");

		if (!aIgnoreFieldPermissions && ptpddException != null) {
			throw ptpddException;
		}

		BCxInvalidDataException catpddException = BCsCommonUtils.validateValueNotThrowing(
				correctedActualTransshipPointDepartureDate,
				carEO.getCorrectedActualTransshipPointDepartureDate(),
				!BCcgMetadata.DCA_CAR_ENTITY.CORR_ACTUAL_TP_DEPARTURE_DATE_NULLABLE,
				correctedActualTransshipPointDepartureDateModificationPermissionLevel,
				"corrected actual transship point departure date");

		if (!aIgnoreFieldPermissions && catpddException != null) {
			throw catpddException;
		}

		BCxInvalidDataException psadException = BCsCommonUtils.validateValueNotThrowing(
				plannedStockArrivalDate,
				carEO.getPlannedStockArrivalDate(),
				!BCcgMetadata.DCA_CAR_ENTITY.PLANNED_STOCK_ARRIVAL_DATE_NULLABLE,
				plannedStockArrivalDateModificationPermissionLevel,
				"planned stock arrival date");

		if (!aIgnoreFieldPermissions && psadException != null) {
			throw psadException;
		}

		BCxInvalidDataException casadException = BCsCommonUtils.validateValueNotThrowing(
				correctedActualStockArrivalDate,
				carEO.getCorrectedActualStockArrivalDate(),
				!BCcgMetadata.DCA_CAR_ENTITY.CORR_ACTUAL_STOCK_ARRIVAL_DATE_NULLABLE,
				correctedActualStockArrivalDateModificationPermissionLevel,
				"corrected actual stock arrival date");

		if (!aIgnoreFieldPermissions && casadException != null) {
			throw casadException;
		}

		BCxInvalidDataException pcddException = BCsCommonUtils.validateValueNotThrowing(
				plannedCustomerDeliveryDate,
				carEO.getPlannedCustomerDeliveryDate(),
				!BCcgMetadata.DCA_CAR_ENTITY.PLANNED_CUST_DELIVERY_DATE_NULLABLE,
				plannedCustomerDeliveryDateModificationPermissionLevel,
				"planned customer delivery date");

		if (!aIgnoreFieldPermissions && pcddException != null) {
			throw pcddException;
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		if (ptpadException == null && !BCsObjectUtils.objectsEqual(
				plannedTransshipPointArrivalDate,
				carEO.getPlannedTransshipPointArrivalDate())) {
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

			carDAO.updateCarValue(
					carEO,
					BCnCarValueType.PLANNED_TRANSSHIP_POINT_ARRIVAL_DATE,
					BCnValueChangeType.MANUALLY,
					plannedTransshipPointArrivalDate,
					aPlannedTransshipPointArrivalDateValueITO == null ? null : aPlannedTransshipPointArrivalDateValueITO.getDescription(),
					userEO,
					currentDate);
		}

		if (catpadException == null && !BCsObjectUtils.objectsEqual(
				correctedActualTransshipPointArrivalDate,
				carEO.getCorrectedActualTransshipPointArrivalDate())) {
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

			carDAO.updateCarValue(
					carEO,
					BCnCarValueType.CORRECTED_ACTUAL_TRANSSHIP_POINT_ARRIVAL_DATE,
					BCnValueChangeType.MANUALLY,
					correctedActualTransshipPointArrivalDate,
					aCorrectedActualTransshipPointArrivalDateValueITO == null
							? null
							: aCorrectedActualTransshipPointArrivalDateValueITO.getDescription(),
					userEO,
					currentDate);
		}

		if (ptpddException == null && !BCsObjectUtils.objectsEqual(
				plannedTransshipPointDepartureDate,
				carEO.getPlannedTransshipPointDepartureDate())) {
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

			carDAO.updateCarValue(
					carEO,
					BCnCarValueType.PLANNED_TRANSSHIP_POINT_DEPARTURE_DATE,
					BCnValueChangeType.MANUALLY,
					plannedTransshipPointDepartureDate,
					aPlannedTransshipPointDepartureDateValueITO == null ? null : aPlannedTransshipPointDepartureDateValueITO.getDescription(),
					userEO,
					currentDate);
		}

		if (catpddException == null && !BCsObjectUtils.objectsEqual(
				correctedActualTransshipPointDepartureDate,
				carEO.getCorrectedActualTransshipPointDepartureDate())) {
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

			carDAO.updateCarValue(
					carEO,
					BCnCarValueType.CORRECTED_ACTUAL_TRANSSHIP_POINT_DEPARTURE_DATE,
					BCnValueChangeType.MANUALLY,
					correctedActualTransshipPointDepartureDate,
					aCorrectedActualTransshipPointDepartureDateValueITO == null
							? null
							: aCorrectedActualTransshipPointDepartureDateValueITO.getDescription(),
					userEO,
					currentDate);
		}

		if (psadException == null && !BCsObjectUtils.objectsEqual(plannedStockArrivalDate, carEO.getPlannedStockArrivalDate())) {
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

			carDAO.updateCarValue(
					carEO,
					BCnCarValueType.PLANNED_STOCK_ARRIVAL_DATE,
					BCnValueChangeType.MANUALLY,
					plannedStockArrivalDate,
					aPlannedStockArrivalDateValueITO == null ? null : aPlannedStockArrivalDateValueITO.getDescription(),
					userEO,
					currentDate);
		}

		if (casadException == null && !BCsObjectUtils.objectsEqual(
				correctedActualStockArrivalDate,
				carEO.getCorrectedActualStockArrivalDate())) {
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

			carDAO.updateCarValue(
					carEO,
					BCnCarValueType.CORRECTED_ACTUAL_STOCK_ARRIVAL_DATE,
					BCnValueChangeType.MANUALLY,
					correctedActualStockArrivalDate,
					aCorrectedActualStockArrivalDateValueITO == null ? null : aCorrectedActualStockArrivalDateValueITO.getDescription(),
					userEO,
					currentDate);
		}

		if (pcddException == null && !BCsObjectUtils.objectsEqual(plannedCustomerDeliveryDate, carEO.getPlannedCustomerDeliveryDate())) {
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

			carDAO.updateCarValue(
					carEO,
					BCnCarValueType.PLANNED_CUSTOMER_DELIVERY_DATE,
					BCnValueChangeType.MANUALLY,
					plannedCustomerDeliveryDate,
					aPlannedCustomerDeliveryDateValueITO == null ? null : aPlannedCustomerDeliveryDateValueITO.getDescription(),
					userEO,
					currentDate);
		}

		carCoreService.updateCarData(aSessionUser, aCarId, aPlanningParameterResolver);
	}

	private Date calculateDateValue(
			BCiSessionUser aSessionUser,
			BCiDateValueHistoryITO aDateValueHistoryITO,
			Date aOriginalValue,
			Date aCurrentValue) {

		validateDateValueModificationType(aDateValueHistoryITO);

		Date updatedDate;
		if (aDateValueHistoryITO == null) {
			updatedDate = aOriginalValue;
		}
		else if (aDateValueHistoryITO.getModificationType() == BCnDateValueModificationType.ABSOLUTE) {
			updatedDate = aDateValueHistoryITO.getValue();
		}
		else if (aDateValueHistoryITO.getModificationType() == BCnDateValueModificationType.DELTA) {
			if (aCurrentValue != null) {
				updatedDate = BCsDateTimeUtils.add(
						aCurrentValue,
						aDateValueHistoryITO.getDeltaInDays() * BCsDateTimeUtils.MILLISECONDS_PER_DAY);
			}
			else {
				updatedDate = aOriginalValue;
			}
		}
		else {
			throw new IllegalStateException("Unsupported date modification type [" + aDateValueHistoryITO.getModificationType() + "]!");
		}

		if (updatedDate != null) {
			updatedDate = BCsDateTimeUtils.resolveStartOfDay(
					updatedDate,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());
		}
		return updatedDate;
	}

	private void validateDateValueModificationType(BCiDateValueHistoryITO aDateValueHistoryITO) {
		if (aDateValueHistoryITO == null) {
			return;
		}

		BCnDateValueModificationType modificationType = aDateValueHistoryITO.getModificationType();
		if (modificationType == null) {
			throw new IllegalStateException("modification type cannot be null");
		}
		else if (modificationType == BCnDateValueModificationType.ABSOLUTE) {
			if (aDateValueHistoryITO.getDeltaInDays() != null) {
				throw new IllegalStateException("deltaInDays should be null when using modification type absolute");
			}
		}
		else if (modificationType == BCnDateValueModificationType.DELTA) {
			if (aDateValueHistoryITO.getDeltaInDays() == null) {
				throw new IllegalStateException("deltaInDays cannot be null when using modification type delta");
			}
			else if (aDateValueHistoryITO.getValue() != null) {
				throw new IllegalStateException("value should be null when using modification type delta");
			}
		}
		else {
			throw new IllegalStateException("Unknown  value modification type");
		}
	}

	@Override
	public List<BCnCarBrand> getAvailableCarBrandList(BCiCarBrandCondition aCarBrandCondition) {

		Set<BCnCarBrand> carBrandSet = aCarBrandCondition.getCarBrandSet();

		List<BCnCarBrand> carBrandList = Stream.of(BCnCarBrand.values())
				.filter(carBrandSet::contains)
				.collect(Collectors.toList());

		return carBrandList;
	}
}
