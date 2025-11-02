package com.bcpraha.prj.sdbp.bl.core.car;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarValueType;
import com.bcpraha.prj.sdbp.bl.common.common.BCnValueChangeType;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDefinitionType;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterType;
import com.bcpraha.prj.sdbp.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.sdbp.bl.core.planning.parameter.BCiPlanningParameter;
import com.bcpraha.prj.sdbp.bl.core.planning.parameter.BCiPlanningParameterResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.parameter.BCiPlanningParameterDAO;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarEquipmentEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarNadinActionEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcDealerEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCarCoreService}
 * </p>
 * <p>
 * Description: The car core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/25/2021 4:17 PM
 */
@Service
public class BCcCarCoreService extends BCcCommonCoreService implements BCiCarCoreService {

	private static final String FORMULA_PATTERN = "%1$s %2$s %3$s %4$s";
	private static final String DEALER_NUMBER = "80010";

	@Override
	public void updateCarData(
			BCiSessionUser aSessionUser,
			BCcDataId aCarId,
			BCiPlanningParameterResolver aPlanningParameterResolver) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		/* Data loading */
		BCcCarEO carEO = carDAO.getCar(aCarId, LockMode.NONE);

		Date productionDate = carEO.getProductionDate();
		Date plannedTransshipPointArrivalDate = carEO.getPlannedTransshipPointArrivalDate();
		Date plannedTransshipPointDepartureDate = carEO.getPlannedTransshipPointDepartureDate();
		Date plannedStockArrivalDate = carEO.getPlannedStockArrivalDate();
		Date plannedCustomerDeliveryDate = carEO.getPlannedCustomerDeliveryDate();

		BCiPlanningParameter planningParameter = BCsCommonUtils.logDuration(
				() -> resolvePlanningParameter(
						carEO,
						aPlanningParameterResolver),
				10,
				"resolvePlanningParameter()",
				getLog());

		collectPlanningParameterRelations(carEO, planningParameter);

		/* The "transshipPoint arrival" date */
		BCcCarDates transshipPointArrivalDates = calculateCarDates(
				isTransshipPointArrivalDateValid(carEO),
				planningParameter,
				productionDate,
				plannedTransshipPointArrivalDate,
				(aReferenceDate, aPlanningParameter) -> calculateCarDate(
						aSessionUser,
						aReferenceDate,
						aPlanningParameter.getTransitInDays()));
		Date calculatedTransshipPointArrivalDate = transshipPointArrivalDates.getCalculatedDate();
		plannedTransshipPointArrivalDate = transshipPointArrivalDates.getPlannedDate();
		Date currentTransshipPointArrivalDate = resolveCurrentValue(
				plannedTransshipPointArrivalDate,
				calculatedTransshipPointArrivalDate,
				carEO.getActualTransshipPointArrivalDate(),
				carEO.getCorrectedActualTransshipPointArrivalDate());
		Date effectiveActualTransshipPointArrivalDate = resolveEffectiveActualValue(
				carEO.getActualTransshipPointArrivalDate(),
				carEO.getCorrectedActualTransshipPointArrivalDate());

		/* The "transshipPoint departure" date */
		BCcCarDates transshipPointDepartureDates = calculateCarDates(
				isTransshipPointDepartureDateValid(carEO),
				planningParameter,
				currentTransshipPointArrivalDate,
				plannedTransshipPointDepartureDate,
				(aReferenceDate, aPlanningParameter) -> calculateCarDate(
						aSessionUser,
						aReferenceDate,
						aPlanningParameter.getTransshipInDays()));
		Date calculatedTransshipPointDepartureDate = transshipPointDepartureDates.getCalculatedDate();
		plannedTransshipPointDepartureDate = transshipPointDepartureDates.getPlannedDate();
		Date currentTransshipPointDepartureDate = resolveCurrentValue(
				plannedTransshipPointDepartureDate,
				calculatedTransshipPointDepartureDate,
				carEO.getActualTransshipPointDepartureDate(),
				carEO.getCorrectedActualTransshipPointDepartureDate());
		Date effectiveTransshipPointDepartureDate = resolveEffectiveActualValue(
				carEO.getActualTransshipPointDepartureDate(),
				carEO.getCorrectedActualTransshipPointDepartureDate());

		/* The "stock arrival" date */
		BCcCarDates stockArrivalDates = calculateCarDates(
				isStockArrivalDateValid(carEO),
				planningParameter,
				currentTransshipPointDepartureDate,
				plannedStockArrivalDate,
				(aReferenceDate, aPlanningParameter) -> calculateCarDate(
						aSessionUser,
						aReferenceDate,
						aPlanningParameter.getTransitToDealerInDays()));
		Date calculatedStockArrivalDate = stockArrivalDates.getCalculatedDate();
		plannedStockArrivalDate = stockArrivalDates.getPlannedDate();
		Date currentStockArrivalDate = resolveCurrentValue(
				plannedStockArrivalDate,
				calculatedStockArrivalDate,
				carEO.getActualStockArrivalDate(),
				carEO.getCorrectedActualTransshipPointDepartureDate());
		Date effectiveStockArrivalDate = resolveEffectiveActualValue(
				carEO.getActualStockArrivalDate(),
				carEO.getCorrectedActualStockArrivalDate());

		/* The "customer delivery" date */
		BCcCarDates customerDeliveryDates = calculateCarDates(
				isCustomerDeliveryDateValid(carEO),
				planningParameter,
				currentTransshipPointDepartureDate,
				plannedCustomerDeliveryDate,
				(aReferenceDate, aPlanningParameter) -> calculateCarDate(
						aSessionUser,
						aReferenceDate,
						aPlanningParameter.getStockInDays()));
		Date calculatedCustomerDeliveryDate = customerDeliveryDates.getCalculatedDate();
		plannedCustomerDeliveryDate = customerDeliveryDates.getPlannedDate();
		Date currentCustomerDeliveryDate = resolveCurrentCustomerDeliveryDate(
				plannedCustomerDeliveryDate,
				calculatedCustomerDeliveryDate,
				carEO.getExpectedCustomerDeliveryDate(),
				carEO.getReportedCustomerDeliveryDate(),
				carEO.getActualCustomerDeliveryDate());
		Date effectiveCustomerDeliveryDate = carEO.getReportedCustomerDeliveryDate();

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		carDAO.updateCarValue(
				carEO,
				BCnCarValueType.PLANNED_TRANSSHIP_POINT_ARRIVAL_DATE,
				BCnValueChangeType.MANUALLY,
				plannedTransshipPointArrivalDate,
				BCsLocalizator.getText(BCrgSDBPBundle.CAR_CORE_MSG_PLANNED_TRANSSHIP_POINT_ARRIVAL_DATE_AUTOMATIC),
				userEO,
				currentDate);
		carDAO.updateCarValue(
				carEO,
				BCnCarValueType.CORRECTED_ACTUAL_TRANSSHIP_POINT_ARRIVAL_DATE,
				BCnValueChangeType.MANUALLY,
				carEO.getCorrectedActualTransshipPointArrivalDate(),
				BCsLocalizator.getText(BCrgSDBPBundle.CAR_CORE_MSG_CORRECTED_ACTUAL_TRANSSHIP_POINT_ARRIVAL_DATE_),
				userEO,
				currentDate);
		carDAO.updateCarValue(
				carEO,
				BCnCarValueType.PLANNED_TRANSSHIP_POINT_DEPARTURE_DATE,
				BCnValueChangeType.MANUALLY,
				plannedTransshipPointDepartureDate,
				BCsLocalizator.getText(BCrgSDBPBundle.CAR_CORE_MSG_PLANNED_TRANSSHIP_POINT_DEPARTURE_DATE_AUTOMAT),
				userEO,
				currentDate);
		carDAO.updateCarValue(
				carEO,
				BCnCarValueType.CORRECTED_ACTUAL_TRANSSHIP_POINT_DEPARTURE_DATE,
				BCnValueChangeType.MANUALLY,
				carEO.getCorrectedActualTransshipPointDepartureDate(),
				BCsLocalizator.getText(BCrgSDBPBundle.CAR_CORE_MSG_CORRECTED_ACTUAL_TRANSSHIP_POINT_DEPARTURE_DAT),
				userEO,
				currentDate);
		carDAO.updateCarValue(
				carEO,
				BCnCarValueType.PLANNED_STOCK_ARRIVAL_DATE,
				BCnValueChangeType.MANUALLY,
				plannedStockArrivalDate,
				BCsLocalizator.getText(BCrgSDBPBundle.CAR_CORE_MSG_PLANNED_STOCK_ARRIVAL_DATE_AUTOMATIC_UPDATE),
				userEO,
				currentDate);
		carDAO.updateCarValue(
				carEO,
				BCnCarValueType.CORRECTED_ACTUAL_STOCK_ARRIVAL_DATE,
				BCnValueChangeType.MANUALLY,
				carEO.getCorrectedActualStockArrivalDate(),
				BCsLocalizator.getText(BCrgSDBPBundle.CAR_CORE_MSG_CORRECTED_ACTUAL_STOCK_ARRIVAL_DATE_AUTOMATIC_),
				userEO,
				currentDate);
		carDAO.updateCarValue(
				carEO,
				BCnCarValueType.PLANNED_CUSTOMER_DELIVERY_DATE,
				BCnValueChangeType.MANUALLY,
				plannedCustomerDeliveryDate,
				BCsLocalizator.getText(BCrgSDBPBundle.CAR_CORE_MSG_PLANNED_CUSTOMER_DELIVERY_DATE_AUTOMATIC_UPDATE),
				userEO,
				currentDate);

		carEO.setCalculatedTransshipPointArrivalDate(calculatedTransshipPointArrivalDate);
		carEO.setCurrentTransshipPointArrivalDate(currentTransshipPointArrivalDate);
		carEO.setEffectiveActualTransshipPointArrivalDate(effectiveActualTransshipPointArrivalDate);

		carEO.setCalculatedTransshipPointDepartureDate(calculatedTransshipPointDepartureDate);
		carEO.setCurrentTransshipPointDepartureDate(currentTransshipPointDepartureDate);
		carEO.setEffectiveActualTransshipPointDepartureDate(effectiveTransshipPointDepartureDate);

		carEO.setCalculatedStockArrivalDate(calculatedStockArrivalDate);
		carEO.setCurrentStockArrivalDate(currentStockArrivalDate);
		carEO.setEffectiveStockArrivalDate(effectiveStockArrivalDate);

		carEO.setCalculatedCustomerDeliveryDate(calculatedCustomerDeliveryDate);
		carEO.setCurrentCustomerDeliveryDate(currentCustomerDeliveryDate);
		carEO.setEffectiveActualCustomerDeliveryDate(effectiveCustomerDeliveryDate);

		carEO.setInconsistencyCount(0);
	}

	private void collectPlanningParameterRelations(BCcCarEO aCarEO, BCiPlanningParameter aPlanningParameter) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		Map<BCnPlanningParameterDefinitionType, Set<BCcDataId>> planningParameterMap = new HashMap<>();

		if (aPlanningParameter != null) {
			collectPlanningParameterRelations(planningParameterMap, aPlanningParameter.getStockInDays());
			collectPlanningParameterRelations(planningParameterMap, aPlanningParameter.getTransitInDays());
			collectPlanningParameterRelations(planningParameterMap, aPlanningParameter.getTransshipInDays());
			collectPlanningParameterRelations(planningParameterMap, aPlanningParameter.getTransitToDealerInDays());
		}

		List<BCcCarPlanningParameterEO> carPlanningParameterList = new ArrayList<>(aCarEO.getCarPlanningParameterCollection());
		for (BCcCarPlanningParameterEO carPlanningParameterEO : carPlanningParameterList) {
			BCnPlanningParameterDefinitionType planningParameterDefinitionType;
			BCcDataId planningParameterId;
			if (carPlanningParameterEO.getTransportPlanningParameter() != null) {
				planningParameterDefinitionType = BCnPlanningParameterDefinitionType.TRANSPORT;
				planningParameterId = carPlanningParameterEO.getTransportPlanningParameter().getTransportPlanningParameterId();
			}
			else if (carPlanningParameterEO.getStockPlanningParameter() != null) {
				planningParameterDefinitionType = BCnPlanningParameterDefinitionType.STOCK;
				planningParameterId = carPlanningParameterEO.getStockPlanningParameter().getStockPlanningParameterId();
			}
			else if (carPlanningParameterEO.getCorrectionPlanningParameter() != null) {
				planningParameterDefinitionType = BCnPlanningParameterDefinitionType.CORRECTION;
				planningParameterId = carPlanningParameterEO.getCorrectionPlanningParameter().getCorrectionPlanningParameterId();
			}
			else {
				throw new IllegalStateException("Invalid planning parameter! [" + carPlanningParameterEO.geCarPlanningParameterId() + "]");
			}

			Set<BCcDataId> planningParameterIdSet = planningParameterMap.getOrDefault(planningParameterDefinitionType, new HashSet<>());
			boolean planningParameterExist = planningParameterIdSet.remove(planningParameterId);
			if (!planningParameterExist) {
				carDAO.deleteCarPlanningParameter(carPlanningParameterEO);
			}
		}

		for (Map.Entry<BCnPlanningParameterDefinitionType, Set<BCcDataId>> entry : planningParameterMap.entrySet()) {
			for (BCcDataId planningParameterId : entry.getValue()) {
				createCarPlanningParameterRelation(aCarEO, planningParameterId, entry.getKey());
			}

		}

	}

	private void collectPlanningParameterRelations(
			Map<BCnPlanningParameterDefinitionType, Set<BCcDataId>> aPlanningParameterMap,
			BCiPlanningParameter.BCiPlanningParameterValue aPlanningParameterValue) {

		if (aPlanningParameterValue == null) {
			return;
		}

		BCnPlanningParameterDefinitionType planningParameterDefinitionType = aPlanningParameterValue.getPlanningParameterDefinitionType();
		Set<BCcDataId> planningParameterIdSet = aPlanningParameterMap.computeIfAbsent(
				planningParameterDefinitionType,
				aPlanningParameterDefinitionType -> new HashSet<>());

		planningParameterIdSet.add(aPlanningParameterValue.getPlanningParameterId());
		Set<BCcDataId> correctionPlanningParameterIdSet = aPlanningParameterMap.computeIfAbsent(
				BCnPlanningParameterDefinitionType.CORRECTION, aPlanningParameterDefinitionType -> new HashSet<>());

		for (BCiPlanningParameter.BCiPlanningParameterCorrectionValue planningParameterCorrectionValue : aPlanningParameterValue.getCorrectionList()) {
			correctionPlanningParameterIdSet.add(planningParameterCorrectionValue.getCorrectionPlanningParameterId());
		}

	}

	private void createCarPlanningParameterRelation(
			BCcCarEO aCarEO,
			BCcDataId aPlanningParameterId,
			BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcCarPlanningParameterEO carPlanningParameterEO = new BCcCarPlanningParameterEO();
		carPlanningParameterEO.setCar(aCarEO);

		switch (aPlanningParameterDefinitionType) {

		case TRANSPORT:
			BCcTransportPlanningParameterEO transportPlanningParameter = planningParameterDAO.getTransportPlanningParameter(
					aPlanningParameterId,
					LockMode.NONE);
			carPlanningParameterEO.setTransportPlanningParameter(transportPlanningParameter);
			break;
		case STOCK:
			BCcStockPlanningParameterEO stockPlanningParameter = planningParameterDAO.getStockPlanningParameter(
					aPlanningParameterId,
					LockMode.NONE);
			carPlanningParameterEO.setStockPlanningParameter(stockPlanningParameter);
			break;
		case CORRECTION:
			BCcCorrectionPlanningParameterEO correctionPlanningParameter = planningParameterDAO.getCorrectionPlanningParameter(
					aPlanningParameterId,
					LockMode.NONE);
			carPlanningParameterEO.setCorrectionPlanningParameter(correctionPlanningParameter);
			break;
		default:
			throw new IllegalStateException("Unknown planning parameter definition type: " + aPlanningParameterDefinitionType);
		}

		carDAO.insertCarPlanningParameter(carPlanningParameterEO);
	}

	private BCcCarDates calculateCarDates(
			boolean aIsValid,
			BCiPlanningParameter aPlanningParameter,
			Date aReferenceCarDate,
			Date aPlannedCarDate,
			BiFunction<Date, BCiPlanningParameter, Date> aCalculatedCarDateFunction) {

		Date plannedCarDate = aPlannedCarDate;
		Date calculatedCarDate;
		if (aIsValid && (aPlanningParameter != null)) {
			if (aReferenceCarDate == null) {
				calculatedCarDate = null;
			}
			else {
				calculatedCarDate = aCalculatedCarDateFunction.apply(aReferenceCarDate, aPlanningParameter);
			}
		}
		else {
			if (!aIsValid) {
				plannedCarDate = null;
			}
			calculatedCarDate = null;
		}

		return new BCcCarDates(plannedCarDate, calculatedCarDate);
	}

	/**
	 * Resolves the planning parameter
	 *
	 * @param aCarEO the car EO
	 * @return the planning parameter or <code>null</code>
	 */
	private BCiPlanningParameter resolvePlanningParameter(
			BCcCarEO aCarEO,
			BCiPlanningParameterResolver aPlanningParameterResolver) {

		Date planningParameterReferenceDate = aCarEO.getProductionDate();
		if (planningParameterReferenceDate == null) {
			return null;
		}

		BCiPlanningParameterResolver planningParameterResolver = aPlanningParameterResolver;
		if (planningParameterResolver == null) {
			planningParameterResolver = getApplicationContext().getBean(BCiPlanningParameterResolver.class);
		}

		List<String> prCodeList = aCarEO.getCarEquipmentCollection().stream()
				.map(BCcCarEquipmentEO::getCarPrCode)
				.collect(Collectors.toList());
		List<String> nadinActionCodeList = aCarEO.getCarNadinActionCollection().stream()
				.map(BCcCarNadinActionEO::getNadinActionCode)
				.collect(Collectors.toList());
		BCcDataId transshipPointId = aCarEO.getTransshipPoint() == null ? null : aCarEO.getTransshipPoint().getTransshipPointId();

		BCiPlanningParameter planningParameter = planningParameterResolver.resolvePlanningParameter(
				aCarEO.getCarBrand(),
				aCarEO.getCarLineCode(),
				aCarEO.getCarModelCode(),
				aCarEO.getCarModelExtensionCode(),
				aCarEO.getCustomerCategoryCode(),
				transshipPointId,
				prCodeList,
				nadinActionCodeList,
				planningParameterReferenceDate);

		return planningParameter;
	}

	@Override
	public BCiCalculatedCarDateFormulas getCalculatedCarDateFormulas(
			BCiSessionUser aSessionUser,
			BCcDataId aCarId,
			BCiPlanningParameterResolver aPlanningParameterResolver) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		/* Data loading */
		BCcCarEO carEO = carDAO.getCar(aCarId, LockMode.NONE);

		BCiPlanningParameter planningParameter = resolvePlanningParameter(
				carEO,
				aPlanningParameterResolver);

		if (planningParameter == null) {
			return new BCcCalculatedCarDateFormulas(null, null, null, null);
		}

		Date productionDate = carEO.getProductionDate();
		BCiCalculatedCarDateFormula transshipPointArrivalDateFormula =
				isTransshipPointArrivalDateValid(carEO) && productionDate != null
						? calculateCarDateFormula(
						aSessionUser,
						productionDate,
						planningParameter.getTransitInDays(),
						BCnPlanningParameterType.TRANSIT,
						BCnCarField.PRODUCTION_DATE,
						BCnCarField.CALCULATED_TRANSSHIP_POINT_ARRIVAL_DATE)
						: null;

		Date currentTransshipPointArrivalDate = carEO.getCurrentTransshipPointArrivalDate();
		BCiCalculatedCarDateFormula transshipPointDepartureDateFormula =
				isTransshipPointDepartureDateValid(carEO) && currentTransshipPointArrivalDate != null ? calculateCarDateFormula(
						aSessionUser,
						currentTransshipPointArrivalDate,
						planningParameter.getTransshipInDays(),
						BCnPlanningParameterType.TRANSSHIP,
						BCnCarField.CURRENT_TRANSSHIP_POINT_ARRIVAL_DATE,
						BCnCarField.CALCULATED_TRANSSHIP_POINT_DEPARTURE_DATE)
						: null;

		Date currentTransshipPointDepartureDate = carEO.getCurrentTransshipPointDepartureDate();
		BCiCalculatedCarDateFormula stockArrivalDateFormula =
				isStockArrivalDateValid(carEO) && currentTransshipPointDepartureDate != null ? calculateCarDateFormula(
						aSessionUser,
						currentTransshipPointDepartureDate,
						planningParameter.getTransitToDealerInDays(),
						BCnPlanningParameterType.TRANSIT_TO_DEALER,
						BCnCarField.CURRENT_TRANSSHIP_POINT_DEPARTURE_DATE,
						BCnCarField.CALCULATED_STOCK_ARRIVAL_DATE)
						: null;

		Date currentStockArrivalDate = carEO.getCurrentStockArrivalDate();
		BCiCalculatedCarDateFormula customerDeliveryDateFormula =
				isCustomerDeliveryDateValid(carEO) && currentStockArrivalDate != null ? calculateCarDateFormula(
						aSessionUser,
						currentStockArrivalDate,
						planningParameter.getStockInDays(),
						BCnPlanningParameterType.STOCK,
						BCnCarField.CURRENT_STOCK_ARRIVAL_DATE,
						BCnCarField.CALCULATED_CUSTOMER_DELIVERY_DATE)
						: null;

		BCcCalculatedCarDateFormulas calculatedDateFormulas = new BCcCalculatedCarDateFormulas(
				transshipPointArrivalDateFormula,
				transshipPointDepartureDateFormula,
				stockArrivalDateFormula,
				customerDeliveryDateFormula);

		return calculatedDateFormulas;
	}

	private boolean isTransshipPointArrivalDateValid(BCcCarEO aCarEO) {
		return true;
	}

	private boolean isTransshipPointDepartureDateValid(BCcCarEO aCarEO) {
		BCcDealerEO dealerEO = aCarEO.getDeliveryDealer() != null ? aCarEO.getDeliveryDealer() : aCarEO.getSellingDealer();

		return aCarEO.isAssignedToCustomer() || aCarEO.isReservedBySeat() || dealerEO == null || !dealerEO.getDealerNumber().equals(
				DEALER_NUMBER);
	}

	private boolean isStockArrivalDateValid(BCcCarEO aCarEO) {
		BCcDealerEO dealerEO = aCarEO.getDeliveryDealer() != null ? aCarEO.getDeliveryDealer() : aCarEO.getSellingDealer();

		return aCarEO.isAssignedToCustomer() || dealerEO == null || !dealerEO.getDealerNumber().equals(DEALER_NUMBER);
	}

	private boolean isCustomerDeliveryDateValid(BCcCarEO aCarEO) {
		return aCarEO.isAssignedToCustomer();
	}

	private BCiCalculatedCarDateFormula calculateCarDateFormula(
			BCiSessionUser aSessionUser,
			Date aInitialDate,
			BCiPlanningParameter.BCiPlanningParameterValue aPlanningParameterValue,
			BCnPlanningParameterType aPlanningParameterType,
			BCnCarField aInitDateCarField,
			BCnCarField aResultDateCarField) {

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		calendar.setTime(aInitialDate);

		List<BCiCalculatedCarDateFormulaStep> formulaStepList = new ArrayList<>();

		calendar.add(Calendar.DATE, aPlanningParameterValue.getValue());
		BCiCalculatedCarDateFormulaStep basicStep = new BCcCalculatedCarDateFormulaStep(
				aPlanningParameterValue.getPlanningParameterId(),
				aPlanningParameterValue.getPlanningParameterDefinitionType(),
				resolveLocalizedFormulaStep(aPlanningParameterValue.getValue(), aPlanningParameterType));
		formulaStepList.add(basicStep);

		if (aPlanningParameterValue.getCorrectionList().isEmpty()) {
			BCcCalculatedCarDateFormulaStep correctionStep = new BCcCalculatedCarDateFormulaStep(
					null,
					BCnPlanningParameterDefinitionType.CORRECTION,
					resolveLocalizedFormulaStep(0, null));

			formulaStepList.add(correctionStep);
		}

		for (BCiPlanningParameter.BCiPlanningParameterCorrectionValue planningParameterCorrectionValue : aPlanningParameterValue.getCorrectionList()) {
			calendar.add(Calendar.DATE, planningParameterCorrectionValue.getValue());
			BCcCalculatedCarDateFormulaStep correctionStep = new BCcCalculatedCarDateFormulaStep(
					planningParameterCorrectionValue.getCorrectionPlanningParameterId(),
					BCnPlanningParameterDefinitionType.CORRECTION,
					resolveLocalizedFormulaStep(planningParameterCorrectionValue.getValue(), null));

			formulaStepList.add(correctionStep);
		}

		String initValue = BCsLocalizator.getText(aInitDateCarField.getLocalizationKey()) + ": "
				+ BCsCommonUtils.formatShortDate(aInitialDate, aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		String resultValue = "= " + BCsLocalizator.getText(aResultDateCarField.getLocalizationKey()) + ": "
				+ BCsCommonUtils.formatShortDate(calendar.getTime(), aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());

		return new BCcCalculatedCarDateFormula(initValue, formulaStepList, resultValue);
	}

	private String resolveLocalizedFormulaStep(int aValue, BCnPlanningParameterType aPlanningParameterType) {

		boolean singular = Math.abs(aValue) == 1;

		return String.format(
				FORMULA_PATTERN,
				aValue < 0 ? "-" : "+",
				Math.abs(aValue),
				BCsLocalizator.getText(singular
						? BCrgSDBPBundle.CAR_CORE_MSG_FORMULA_DAY
						: BCrgSDBPBundle.CAR_CORE_MSG_FORMULADAYS),
				BCsLocalizator.getText(
						aPlanningParameterType == null ? BCrgSDBPBundle.CAR_CORE_MSG_FORMULACORRECTION : aPlanningParameterType.getLocalizationKey()));
	}

	private Date calculateCarDate(
			BCiSessionUser aSessionUser,
			Date aInitialDate,
			BCiPlanningParameter.BCiPlanningParameterValue aPlanningParameterValue) {

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		calendar.setTime(aInitialDate);

		calendar.add(Calendar.DATE, aPlanningParameterValue.getValue());

		for (BCiPlanningParameter.BCiPlanningParameterCorrectionValue planningParameterCorrectionValue : aPlanningParameterValue.getCorrectionList()) {
			calendar.add(Calendar.DATE, planningParameterCorrectionValue.getValue());
		}
		return calendar.getTime();
	}

	private <T> T resolveEffectiveActualValue(T aActualValue, T aActualCorrectedValue) {
		if (aActualCorrectedValue != null) {
			return aActualCorrectedValue;
		}
		return aActualValue;
	}

	private <T> T resolveCurrentValue(
			T aPlannedValue,
			T aCalculatedValue,
			T aActualValue,
			T aCorrectedActualValue) {

		if (aCorrectedActualValue != null) {
			return aCorrectedActualValue;
		}

		if (aActualValue != null) {
			return aActualValue;
		}

		if (aPlannedValue != null) {
			return aPlannedValue;
		}

		return aCalculatedValue;
	}

	private <T> T resolveCurrentCustomerDeliveryDate(
			T aPlannedValue,
			T aExpectedValue,
			T aCalculatedValue,
			T aReportedValue,
			T aActualValue) {

		/* actual value must be ignored */
//		if (aActualValue != null) {
//			return aActualValue;
//		}

		if (aReportedValue != null) {
			return aReportedValue;
		}

		if (aPlannedValue != null) {
			return aPlannedValue;
		}

		if (aExpectedValue != null) {
			return aExpectedValue;
		}

		return aCalculatedValue;
	}

	private static final class BCcCalculatedCarDateFormulas implements BCiCalculatedCarDateFormulas {

		private final BCiCalculatedCarDateFormula calculatedTransshipPointArrivalDateFormula;
		private final BCiCalculatedCarDateFormula calculatedTransshipPointDepartureDateFormula;
		private final BCiCalculatedCarDateFormula calculatedStockArrivalDateFormula;
		private final BCiCalculatedCarDateFormula calculatedCustomerDeliveryDateFormula;

		private BCcCalculatedCarDateFormulas(
				BCiCalculatedCarDateFormula aCalculatedTransshipPointArrivalDateFormula,
				BCiCalculatedCarDateFormula aCalculatedTransshipPointDepartureDateFormula,
				BCiCalculatedCarDateFormula aCalculatedStockArrivalDateFormula,
				BCiCalculatedCarDateFormula aCalculatedCustomerDeliveryDateFormula) {
			calculatedTransshipPointArrivalDateFormula = aCalculatedTransshipPointArrivalDateFormula;
			calculatedTransshipPointDepartureDateFormula = aCalculatedTransshipPointDepartureDateFormula;
			calculatedStockArrivalDateFormula = aCalculatedStockArrivalDateFormula;
			calculatedCustomerDeliveryDateFormula = aCalculatedCustomerDeliveryDateFormula;
		}

		@Override
		public BCiCalculatedCarDateFormula getCalculatedTransshipPointArrivalDateFormula() {
			return calculatedTransshipPointArrivalDateFormula;
		}

		@Override
		public BCiCalculatedCarDateFormula getCalculatedTransshipPointDepartureDateFormula() {
			return calculatedTransshipPointDepartureDateFormula;
		}

		@Override
		public BCiCalculatedCarDateFormula getCalculatedStockArrivalDateFormula() {
			return calculatedStockArrivalDateFormula;
		}

		@Override
		public BCiCalculatedCarDateFormula getCalculatedCustomerDeliveryDateFormula() {
			return calculatedCustomerDeliveryDateFormula;
		}
	}

	private static final class BCcCalculatedCarDateFormula implements BCiCalculatedCarDateFormula {

		private final String initialValue;
		private final List<BCiCalculatedCarDateFormulaStep> formulaStepList;
		private final String resultValue;

		private BCcCalculatedCarDateFormula(
				String aInitialValue,
				List<BCiCalculatedCarDateFormulaStep> aFormulaStepList, String aResultValue) {
			initialValue = aInitialValue;
			formulaStepList = aFormulaStepList;
			resultValue = aResultValue;
		}

		@Override
		public String getInitialValue() {
			return initialValue;
		}

		@Override
		public List<BCiCalculatedCarDateFormulaStep> getFormulaStepList() {
			return formulaStepList;
		}

		@Override
		public String getResultValue() {
			return resultValue;
		}
	}

	private static final class BCcCalculatedCarDateFormulaStep implements BCiCalculatedCarDateFormulaStep {

		private final BCcDataId planningParameterId;
		private final BCnPlanningParameterDefinitionType planningParameterDefinitionType;
		private final String formulaStep;

		private BCcCalculatedCarDateFormulaStep(
				BCcDataId aPlanningParameterId,
				BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
				String aFormulaStep) {

			planningParameterId = aPlanningParameterId;
			planningParameterDefinitionType = aPlanningParameterDefinitionType;
			formulaStep = aFormulaStep;
		}

		@Override
		public BCcDataId getPlanningParameterId() {
			return planningParameterId;
		}

		@Override
		public BCnPlanningParameterDefinitionType getPlanningParameterDefinitionType() {
			return planningParameterDefinitionType;
		}

		@Override
		public String getFormulaStep() {
			return formulaStep;
		}
	}

	private static final class BCcCarDates {

		private final Date plannedDate;
		private final Date calculatedDate;

		/**
		 * Constructs {@link BCcCarDates}
		 *
		 * @param aPlannedDate the planned "car" date
		 * @param aCalculatedDate the calculated "car" date
		 */
		private BCcCarDates(Date aPlannedDate, Date aCalculatedDate) {
			super();
			plannedDate = aPlannedDate;
			calculatedDate = aCalculatedDate;
		}

		/**
		 * @return the plannedDate
		 */
		public Date getPlannedDate() {
			return plannedDate;
		}

		/**
		 * @return the calculatedDate
		 */
		public Date getCalculatedDate() {
			return calculatedDate;
		}

	}
}
