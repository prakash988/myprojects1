package com.bcpraha.prj.sdbp.bl.core.planning.volume;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarFilterType;
import com.bcpraha.prj.sdbp.bl.common.common.BCnConditionAssignmentType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnForecastPeriodType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCiPotentialVolumePlanCarCondition;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCiPotentialVolumePlanCondition;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSectionDealerType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSectionType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSheetState;
import com.bcpraha.prj.sdbp.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.sdbp.bl.core.customer.BCcCustomerCategoryHelper;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiCommonValueLevelData;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiValueLevelKey;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiVolumeLevelDataUpdater;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcForecastPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcForecastPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcMonthlyPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcMonthlyPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionCarEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionNadinActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSheetTotalItemEO;

/**
 * <p>
 * Title: {@link BCcVolumePlanningCoreService}
 * </p>
 * <p>
 * Description: Volume planning core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.10.2021 10:40
 */
@Service
public class BCcVolumePlanningCoreService extends BCcCommonCoreService implements BCiVolumePlanningCoreService {

	private static final String DEFAULT_DEALER_NUMBER = "80010";
	/* HPTASK simon.kohout 22.09.2022 18:34  */
	private static final Set<String> EXCLUDED_CAR_STATUS_CODE_SET = null;
	private static final BCcDateRange ORDER_DATE_RANGE;

	private static final int BUFFER_THRESHOLD = 1000;
	private static final int LOAD_THRESHOLD = 10000;

	static {

		Date date;
		try {
			date = BCsDateTimeUtils.parseDatetimeStringInDefaultFormat("2018-01-01 00:00:00.000");
		}
		catch (ParseException ex) {
			throw new IllegalStateException(ex);
		}

		ORDER_DATE_RANGE = BCcDateRange.of(date, null);
	}

	@Autowired
	private BCcCustomerCategoryHelper customerCategoryHelper;

	@Autowired
	private BCiVolumeLevelDataUpdater volumeLevelDataUpdater;

	@Override
	public String resolvePotentialVolumePlanningSheetName(BCcDataId aPlanningSheetId) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();
		BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = planningDAO.getPotentialVolumePlanningSheet(
				aPlanningSheetId,
				LockMode.NONE);

		BCcPlanningInstrumentInputEO planningInstrumentInputEO = potentialVolumePlanningSheetEO.getPlanningInstrumentInput();
		BCcMonthlyPlanningInstrumentInputEO monthlyPlanningInstrumentInputEO = planningDAO.getMonthlyPlanningInstrumentInput(
				planningInstrumentInputEO.getPlanningInstrumentInputId(),
				LockMode.NONE);

		BCcMonthlyPlanningInstrumentEO monthlyPlanningInstrumentEO = monthlyPlanningInstrumentInputEO.getMonthlyPlanningInstrument();
		BCnPlanningMonth month = monthlyPlanningInstrumentEO.getMonth();
		Integer year = monthlyPlanningInstrumentEO.getPlanningInstrument().getPlanningYear().getYear();
		BCnDataSourceType dataSource = potentialVolumePlanningSheetEO.getDataSourceType();
		String planName =
				month.getItemCode() + "/" + year + " " + monthlyPlanningInstrumentInputEO.getInputName() + " " + dataSource.getItemCode();

		return planName;
	}

	@Override
	public void updatePotentialVolumePlanningSheetData(
			BCiSessionUser aSessionUser,
			BCcDataId aPlanningSheetId) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		List<BCcDataId> potentialVolumePlanningSectionIdList = getTransactionalConcurrencyMediator().execute(() -> {
			BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = planningDAO.getPotentialVolumePlanningSheet(
					aPlanningSheetId,
					LockMode.NONE);

			return potentialVolumePlanningSheetEO.getPotentialVolumePlanningSectionCollection().stream()
					.map(BCcPotentialVolumePlanningSectionEO::getPotentialVolumePlanningSectionId).collect(
							Collectors.toList());

		}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Section id resolving");

		for (BCcDataId potentialVolumePlanningSectionId : potentialVolumePlanningSectionIdList) {
			updatePotentialVolumePlanningSectionCars(aSessionUser, potentialVolumePlanningSectionId);
		}

		getTransactionalConcurrencyMediator().execute(() -> {
			BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = planningDAO.getPotentialVolumePlanningSheet(
					aPlanningSheetId,
					LockMode.NONE);

			for (BCcPotentialVolumePlanningSectionEO potentialVolumePlanningSectionEO : potentialVolumePlanningSheetEO.getPotentialVolumePlanningSectionCollection()) {
				updatePotentialVolumePlanningSectionStatistics(aSessionUser, potentialVolumePlanningSectionEO);
			}

			planningDAO.flush();
			updatePotentialVolumeTotalData(aSessionUser, potentialVolumePlanningSheetEO);

		}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Planning sheet statistics/total data calculation");

	}

	@Override
	public void updatePotentialVolumePlanningTotalSheetData(BCiSessionUser aSessionUser, BCcDataId aPlanningSheetId) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = planningDAO.getPotentialVolumePlanningSheet(
				aPlanningSheetId,
				LockMode.NONE);
		updatePotentialVolumeTotalData(aSessionUser, potentialVolumePlanningSheetEO);
	}

	private void updatePotentialVolumeTotalData(
			BCiSessionUser aSessionUser,
			BCcPotentialVolumePlanningSheetEO aPotentialVolumePlanningSheetEO) {

		List<BCcDataId> potentialVolumePlanningSectionIdList = aPotentialVolumePlanningSheetEO.getPotentialVolumePlanningSectionCollection().stream()
				.map(BCcPotentialVolumePlanningSectionEO::getPotentialVolumePlanningSectionId)
				.collect(Collectors.toList());

		Map<BCcDataId, BCiPotentialVolumePlanCarModelStatistic> potentialVolumePlanCarModelStatisticMap = getPotentialVolumePlanCarModelStatisticMap(
				aSessionUser,
				aPotentialVolumePlanningSheetEO.getPlanningSheetId(),
				potentialVolumePlanningSectionIdList);

		for (BCcPotentialVolumePlanningSheetTotalItemEO potentialVolumePlanningSheetTotalItemEO : aPotentialVolumePlanningSheetEO.getPotentialVolumePlanningSheetTotalItemCollection()) {

			BCcCarModelEO carModelEO = potentialVolumePlanningSheetTotalItemEO.getCarModel();
			BCiPotentialVolumePlanCarModelStatistic potentialVolumePlanCarModelStatistic = potentialVolumePlanCarModelStatisticMap.get(
					carModelEO.getCarModelId());
			if (potentialVolumePlanCarModelStatistic != null) {
				BigDecimal plannedVolumeRate = BCsCommonUtils.divideIntegersAsPercentage(
						potentialVolumePlanCarModelStatistic.getPlannedVolumeValue(),
						potentialVolumePlanCarModelStatistic.getPotentialVolumeValue());

				potentialVolumePlanningSheetTotalItemEO.setPotentialVolumeValue(potentialVolumePlanCarModelStatistic.getPotentialVolumeValue());
				potentialVolumePlanningSheetTotalItemEO.setActualVolumePortion(potentialVolumePlanCarModelStatistic.getActualVolumePortionValue());
				potentialVolumePlanningSheetTotalItemEO.setPlannedVolumeValue(potentialVolumePlanCarModelStatistic.getPlannedVolumeValue());
				potentialVolumePlanningSheetTotalItemEO.setPlannedVolumeRate(plannedVolumeRate);
			}
			else {
				potentialVolumePlanningSheetTotalItemEO.setPotentialVolumeValue(null);
				potentialVolumePlanningSheetTotalItemEO.setActualVolumePortion(null);
				potentialVolumePlanningSheetTotalItemEO.setPlannedVolumeValue(null);
				potentialVolumePlanningSheetTotalItemEO.setPlannedVolumeRate(null);
			}
		}
	}

	@Override
	public void updatePotentialVolumePlanningSectionData(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSectionId) {

		updatePotentialVolumePlanningSectionCars(aSessionUser, aPotentialVolumePlanningSectionId);

		getTransactionalConcurrencyMediator().execute(() -> {
			BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();
			BCcPotentialVolumePlanningSectionEO potentialVolumePlanningSectionEO = planningDAO.getPotentialVolumePlanningSection(
					aPotentialVolumePlanningSectionId,
					LockMode.NONE);

			updatePotentialVolumePlanningSectionStatistics(aSessionUser, potentialVolumePlanningSectionEO);
			planningDAO.flush();
			updatePotentialVolumeTotalData(aSessionUser, potentialVolumePlanningSectionEO.getPotentialVolumePlanningSheet());
		}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "");

	}

	private void updatePotentialVolumePlanningSectionStatistics(
			BCiSessionUser aSessionUser,
			BCcPotentialVolumePlanningSectionEO aPotentialVolumePlanningSectionEO) {

		BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = aPotentialVolumePlanningSectionEO.getPotentialVolumePlanningSheet();

		Map<BCcDataId, BCiPotentialVolumePlanCarModelStatistic> potentialVolumePlanCarModelStatisticMap = getPotentialVolumePlanCarModelStatisticMap(
				aSessionUser,
				potentialVolumePlanningSheetEO.getPlanningSheetId(),
				List.of(aPotentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionId()));

		for (BCcPotentialVolumePlanningSectionItemEO potentialVolumePlanningSectionItemEO : aPotentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionItemCollection()) {
			BCcCarModelEO carModelEO = potentialVolumePlanningSectionItemEO.getCarModel();

			BCiPotentialVolumePlanCarModelStatistic potentialVolumePlanCarModelStatistic = potentialVolumePlanCarModelStatisticMap.get(
					carModelEO.getCarModelId());

			if (potentialVolumePlanCarModelStatistic == null) {
				throw new IllegalStateException("Statistics can not be null for [" + carModelEO.getCarModelId() + "]!");
			}

			BigDecimal plannedVolumeRate;
			Integer plannedVolumeValue;
			if (potentialVolumePlanningSectionItemEO.getPlannedVolumeRate() != null) {
				plannedVolumeRate = potentialVolumePlanningSectionItemEO.getPlannedVolumeRate();

				Integer potentialVolumeValue = potentialVolumePlanCarModelStatistic.getPotentialVolumeValue();
				if (potentialVolumeValue != null) {
					plannedVolumeValue = BCsCommonUtils.multiplyBigDecimals(
							plannedVolumeRate,
							new BigDecimal(potentialVolumeValue),
							0,
							true).intValue();
				}
				else {
					plannedVolumeValue = null;
				}
			}
			else {
				plannedVolumeRate = null;
				plannedVolumeValue = potentialVolumePlanCarModelStatistic.getPlannedVolumeValue();
			}

			potentialVolumePlanningSectionItemEO.setPotentialVolumeValue(potentialVolumePlanCarModelStatistic.getPotentialVolumeValue());
			potentialVolumePlanningSectionItemEO.setActualVolumePortion(potentialVolumePlanCarModelStatistic.getActualVolumePortionValue());
			potentialVolumePlanningSectionItemEO.setPlannedVolumeValue(plannedVolumeValue);
			potentialVolumePlanningSectionItemEO.setPlannedVolumeRate(plannedVolumeRate);
		}
	}

	private void updatePotentialVolumePlanningSectionCars(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSectionId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcPotentialVolumePlanningSectionConfiguration potentialVolumePlanningSectionConfiguration = getTransactionalConcurrencyMediator().execute(
				() -> resolvePotentialVolumePlanningSectionConfiguration(
						aSessionUser,
						aPotentialVolumePlanningSectionId),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Plan configuration resolver");

		if (!BCnPotentialVolumePlanningSheetState.NOT_PUBLISHED.equals(potentialVolumePlanningSectionConfiguration.getPotentialVolumePlanningSheetState())) {
			return;
		}

		BCcPotentialVolumePlanningSectionCondition<String> nadinActionCondition = potentialVolumePlanningSectionConfiguration.getNadinActionCondition();
		BCcPotentialVolumePlanningSectionCondition<String> customerCategoryCondition = potentialVolumePlanningSectionConfiguration.getCustomerCategoryCondition();
		BCcPotentialVolumePlanningSectionCondition<BCcDataId> sellingDealerCondition = potentialVolumePlanningSectionConfiguration.getSellingDealerCondition();
		BCcPotentialVolumePlanningSectionCondition<BCcDataId> supplierDealerCondition = potentialVolumePlanningSectionConfiguration.getSupplierDealerCondition();

		BCcPotentialVolumePlanCondition potentialVolumePlanCondition = new BCcPotentialVolumePlanCondition(
				BCiPotentialVolumePlanCondition.BCnPotentialVolumePlanConditionType.NEW_OR_UPDATE_CAR_EXIST,
				potentialVolumePlanningSectionConfiguration.getPotentialVolumePlanningSheetId(),
				List.of(aPotentialVolumePlanningSectionId),
				null,
				null,
				null,
				null,
				null);

		executeInPagedBatch((BCcDataId aLastId, Integer aRecordCount) -> carDAO.getCarIdList(
						EXCLUDED_CAR_STATUS_CODE_SET,
						ORDER_DATE_RANGE,
						null,
						potentialVolumePlanningSectionConfiguration.getDealerNumber(),
						potentialVolumePlanningSectionConfiguration.getExcludedDealerNumber(),
						null,
						potentialVolumePlanningSectionConfiguration.getCarModelCodeList(),
						customerCategoryCondition.getIncludedSet(),
						customerCategoryCondition.getExcludedSet(),
						null,
						nadinActionCondition.getIncludedSet(),
						nadinActionCondition.getExcludedSet(),
						sellingDealerCondition.getIncludedSet(),
						sellingDealerCondition.getExcludedSet(),
						supplierDealerCondition.getIncludedSet(),
						supplierDealerCondition.getExcludedSet(),
						potentialVolumePlanningSectionConfiguration.getReservedBySeat(),
						potentialVolumePlanningSectionConfiguration.getCustomerAssignmentDateNull(),
						potentialVolumePlanningSectionConfiguration.getImporterArrivalDateRange(),
						potentialVolumePlanningSectionConfiguration.getTransshipPointDepartureDateRange(),
						potentialVolumePlanningSectionConfiguration.getStockArrivalDateRange(),
						potentialVolumePlanningSectionConfiguration.getCustomerDeliveryDateRange(),
						potentialVolumePlanCondition,
						aLastId,
						aRecordCount), aCarIdList -> {
					List<BCcCarEO> carList = carDAO.getCarList(
							aCarIdList,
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
					List<BCcPotentialVolumePlanningSectionCarEO> potentialVolumePlanningSectionCarList = planningDAO.getPotentialVolumePlanningSectionCarList(
							aPotentialVolumePlanningSectionId,
							aCarIdList,
							null);
					BCcPotentialVolumePlanningSectionEO potentialVolumePlanningSectionEO = planningDAO.getPotentialVolumePlanningSection(
							aPotentialVolumePlanningSectionId,
							LockMode.NONE);

					Map<BCcDataId, BCcPotentialVolumePlanningSectionCarEO> carMap = potentialVolumePlanningSectionCarList.stream()
							.collect(Collectors.toMap(e -> e.getCar().getCarId(), e -> e));
					for (BCcCarEO carEO : carList) {
						BCcPotentialVolumePlanningSectionCarEO potentialVolumePlanningSectionCarEO = carMap.remove(carEO.getCarId());
						if (potentialVolumePlanningSectionCarEO != null) {
							potentialVolumePlanningSectionCarEO.setEffectiveActualCustomerDeliveryDate(carEO.getEffectiveActualCustomerDeliveryDate());
							potentialVolumePlanningSectionCarEO.setEffectiveActualTransshipPointArrivalDate(carEO.getEffectiveActualTransshipPointArrivalDate());
							continue;
						}

						potentialVolumePlanningSectionCarEO = new BCcPotentialVolumePlanningSectionCarEO();
						potentialVolumePlanningSectionCarEO.setCar(carEO);
						potentialVolumePlanningSectionCarEO.setPotentialVolumePlanningSection(potentialVolumePlanningSectionEO);
						potentialVolumePlanningSectionCarEO.setEffectiveActualCustomerDeliveryDate(carEO.getEffectiveActualCustomerDeliveryDate());
						potentialVolumePlanningSectionCarEO.setEffectiveActualTransshipPointArrivalDate(carEO.getEffectiveActualTransshipPointArrivalDate());

						planningDAO.insertPotentialVolumePlanningSectionCar(potentialVolumePlanningSectionCarEO);
					}

				}, LOAD_THRESHOLD, BUFFER_THRESHOLD,
				getTransactionalConcurrencyMediator(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);

		executeInPagedBatch((BCcDataId aLastId, Integer aRecordCount) -> {
					List<BCcDataId> potentialVolumePlanningSectionCarIdList = planningDAO.getPotentialVolumePlanningSectionCarIdList(
							aPotentialVolumePlanningSectionId,
							false,
							EXCLUDED_CAR_STATUS_CODE_SET,
							ORDER_DATE_RANGE,
							potentialVolumePlanningSectionConfiguration.getDealerNumber(),
							potentialVolumePlanningSectionConfiguration.getExcludedDealerNumber(),
							potentialVolumePlanningSectionConfiguration.getCarModelCodeList(),
							customerCategoryCondition.getIncludedSet(),
							customerCategoryCondition.getExcludedSet(),
							nadinActionCondition.getIncludedSet(),
							nadinActionCondition.getExcludedSet(),
							sellingDealerCondition.getIncludedSet(),
							sellingDealerCondition.getExcludedSet(),
							supplierDealerCondition.getIncludedSet(),
							supplierDealerCondition.getExcludedSet(),
							potentialVolumePlanningSectionConfiguration.getReservedBySeat(),
							potentialVolumePlanningSectionConfiguration.getCustomerAssignmentDateNull(),
							potentialVolumePlanningSectionConfiguration.getImporterArrivalDateRange(),
							potentialVolumePlanningSectionConfiguration.getTransshipPointDepartureDateRange(),
							potentialVolumePlanningSectionConfiguration.getStockArrivalDateRange(),
							potentialVolumePlanningSectionConfiguration.getCustomerDeliveryDateRange(),
							aLastId,
							aRecordCount);
					return potentialVolumePlanningSectionCarIdList;

				}, aPotentialVolumePlanningSectionCarIdList -> {

					List<BCcPotentialVolumePlanningSectionCarEO> potentialVolumePlanningSectionCarList = planningDAO.getPotentialVolumePlanningSectionCarList(
							null,
							null,
							aPotentialVolumePlanningSectionCarIdList);
					for (BCcPotentialVolumePlanningSectionCarEO potentialVolumePlanningSectionCarEO : potentialVolumePlanningSectionCarList) {
						planningDAO.deletePotentialVolumePlanningSectionCar(potentialVolumePlanningSectionCarEO);
					}

				},
				LOAD_THRESHOLD, BUFFER_THRESHOLD,
				getTransactionalConcurrencyMediator(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);

	}

	private BCcPotentialVolumePlanningSectionConfiguration resolvePotentialVolumePlanningSectionConfiguration(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanningSectionId) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();
		BCcPotentialVolumePlanningSectionEO potentialVolumePlanningSectionEO = planningDAO.getPotentialVolumePlanningSection(
				aPotentialVolumePlanningSectionId,
				LockMode.NONE);
		BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = potentialVolumePlanningSectionEO.getPotentialVolumePlanningSheet();

		List<Pair<BCnCarBrand, String>> carModelCodeList = potentialVolumePlanningSheetEO.getPotentialVolumePlanningSheetTotalItemCollection()
				.stream().map(BCcPotentialVolumePlanningSheetTotalItemEO::getCarModel)
				.map(e -> new ImmutablePair<>(e.getCarBrand(), e.getCarModelCode()))
				.collect(Collectors.toList());
		List<String> customerCategoryCodeList = customerCategoryHelper.normalizeActiveCustomerCategoryData(
				potentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionCustomerCategoryCollection(),
				BCcPotentialVolumePlanningSectionCustomerCategoryEO::getCustomerCategory,
				(aCustomerCategoryInfo, aIsActiveCustomerCategory) -> aCustomerCategoryInfo.getCustomerCategoryCode(),
				ArrayList::new);

		BCcPotentialVolumePlanningSectionCondition<String> customerCategoryCondition = resolveConditionCodeSet(
				customerCategoryCodeList,
				potentialVolumePlanningSectionEO.getCustomerCategoryAssignmentType());
		List<String> nadinActionCodeList = potentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionNadinActionCollection().stream()
				.map(BCcPotentialVolumePlanningSectionNadinActionEO::getNadinActionCode)
				.collect(Collectors.toList());
		BCcPotentialVolumePlanningSectionCondition<String> nadinActionCondition = resolveConditionCodeSet(
				nadinActionCodeList,
				potentialVolumePlanningSectionEO.getNadinActionAssignmentType());

		BCcDateRange planRange = resolvePotentialVolumePlanRange(aSessionUser, potentialVolumePlanningSheetEO);

		BCnPotentialVolumePlanningSectionType planningSectionType = potentialVolumePlanningSectionEO.getPlanningSectionType();
		BCcPotentialVolumePlanningSectionConfiguration potentialVolumePlanningSectionConfiguration;
		if (BCnPotentialVolumePlanningSectionType.CUSTOMER_DELIVERY.equals(planningSectionType)) {
			BCcDateRange importerArrivalDateRange = resolveDateRange(
					potentialVolumePlanningSectionEO.getImporterArrivalDateOperator(),
					potentialVolumePlanningSectionEO.getImporterArrivalDate(),
					null);
			BCcDateRange stockArrivalDateRange = resolveDateRange(
					potentialVolumePlanningSectionEO.getStockArrivalDateOperator(),
					potentialVolumePlanningSectionEO.getStockArrivalDate(),
					null);

			List<BCcDataId> sellingDealerList = potentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionDealerCollection()
					.stream()
					.filter(dealer -> BCnPotentialVolumePlanningSectionDealerType.SELLING_DEALER.equals(dealer.getDealerType()))
					.map(dealer -> dealer.getDealer().getDealerId())
					.collect(Collectors.toList());
			BCcPotentialVolumePlanningSectionCondition<BCcDataId> sellingDealerActionCondition = resolveConditionCodeSet(
					sellingDealerList,
					potentialVolumePlanningSectionEO.getSellingDealerAssignmentType());
			List<BCcDataId> supplierDealerList = potentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionDealerCollection()
					.stream()
					.filter(dealer -> BCnPotentialVolumePlanningSectionDealerType.SUPPLIER_DEALER.equals(dealer.getDealerType()))
					.map(dealer -> dealer.getDealer().getDealerId())
					.collect(Collectors.toList());
			BCcPotentialVolumePlanningSectionCondition<BCcDataId> supplierDealerActionCondition = resolveConditionCodeSet(
					supplierDealerList,
					potentialVolumePlanningSectionEO.getSupplierDealerAssignmentType());

			potentialVolumePlanningSectionConfiguration = new BCcPotentialVolumePlanningSectionConfiguration(
					potentialVolumePlanningSheetEO.getPlanningSheetId(),
					potentialVolumePlanningSheetEO.getPotentialVolumePlanningSheetState(),
					null,
					null,
					false,
					null,
					stockArrivalDateRange,
					planRange,
					importerArrivalDateRange,
					null,
					carModelCodeList,
					customerCategoryCondition,
					nadinActionCondition,
					sellingDealerActionCondition,
					supplierDealerActionCondition);
		}
		else if (BCnPotentialVolumePlanningSectionType.STOCK_ARRIVAL.equals(planningSectionType)) {
			BCcDateRange importerArrivalDateRange = resolveDateRange(
					potentialVolumePlanningSectionEO.getImporterArrivalDateOperator(),
					potentialVolumePlanningSectionEO.getImporterArrivalDate(),
					null);
			BCcDateRange stockArrivalDateRange = resolveDateRange(
					potentialVolumePlanningSectionEO.getStockArrivalDateOperator(),
					potentialVolumePlanningSectionEO.getStockArrivalDate(),
					BCcDateRange.of(null, planRange.getEndDate()));

			potentialVolumePlanningSectionConfiguration = new BCcPotentialVolumePlanningSectionConfiguration(
					potentialVolumePlanningSheetEO.getPlanningSheetId(),
					potentialVolumePlanningSheetEO.getPotentialVolumePlanningSheetState(),
					null,
					DEFAULT_DEALER_NUMBER,
					true,
					null,
					stockArrivalDateRange,
					null,
					importerArrivalDateRange,
					null,
					carModelCodeList,
					customerCategoryCondition,
					nadinActionCondition,
					null,
					null);
		}
		else if (BCnPotentialVolumePlanningSectionType.DEALER_DELIVERY.equals(planningSectionType)) {
			BCcDateRange importerArrivalDateRange = resolveDateRange(
					potentialVolumePlanningSectionEO.getImporterArrivalDateOperator(),
					potentialVolumePlanningSectionEO.getImporterArrivalDate(),
					null);
			BCcDateRange stockArrivalDateRange = resolveDateRange(
					potentialVolumePlanningSectionEO.getStockArrivalDateOperator(),
					potentialVolumePlanningSectionEO.getStockArrivalDate(),
					null);

			potentialVolumePlanningSectionConfiguration = new BCcPotentialVolumePlanningSectionConfiguration(
					potentialVolumePlanningSheetEO.getPlanningSheetId(),
					potentialVolumePlanningSheetEO.getPotentialVolumePlanningSheetState(),
					null,
					DEFAULT_DEALER_NUMBER,
					null,
					planRange,
					stockArrivalDateRange,
					null,
					importerArrivalDateRange,
					null,
					carModelCodeList,
					customerCategoryCondition,
					nadinActionCondition,
					null,
					null);
		}
		else if (BCnPotentialVolumePlanningSectionType.IMPORTER_ARRIVAL.equals(planningSectionType)) {
			BCcDateRange importerArrivalDateRange = resolveDateRange(
					potentialVolumePlanningSectionEO.getImporterArrivalDateOperator(),
					potentialVolumePlanningSectionEO.getImporterArrivalDate(),
					BCcDateRange.of(null, planRange.getEndDate()));
			BCcDateRange stockArrivalDateRange = resolveDateRange(
					potentialVolumePlanningSectionEO.getStockArrivalDateOperator(),
					potentialVolumePlanningSectionEO.getStockArrivalDate(),
					null);

			potentialVolumePlanningSectionConfiguration = new BCcPotentialVolumePlanningSectionConfiguration(
					potentialVolumePlanningSheetEO.getPlanningSheetId(),
					potentialVolumePlanningSheetEO.getPotentialVolumePlanningSheetState(),
					DEFAULT_DEALER_NUMBER,
					null,
					true,
					null,
					stockArrivalDateRange,
					null,
					importerArrivalDateRange,
					false,
					carModelCodeList,
					customerCategoryCondition,
					nadinActionCondition,
					null,
					null);

		}
		else {
			throw new IllegalArgumentException("Unsupported section type [" + planningSectionType + "]!");
		}

		return potentialVolumePlanningSectionConfiguration;

	}

	private BCcDateRange resolvePotentialVolumePlanRange(
			BCiSessionUser aSessionUser,
			BCcPotentialVolumePlanningSheetEO aPotentialVolumePlanningSheetEO) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		BCcPlanningInstrumentInputEO planningInstrumentInputEO = aPotentialVolumePlanningSheetEO.getPlanningInstrumentInput();
		BCcMonthlyPlanningInstrumentInputEO monthlyPlanningInstrumentInputEO = planningDAO.getMonthlyPlanningInstrumentInput(
				planningInstrumentInputEO.getPlanningInstrumentInputId(),
				LockMode.NONE);

		BCcMonthlyPlanningInstrumentEO monthlyPlanningInstrumentEO = monthlyPlanningInstrumentInputEO.getMonthlyPlanningInstrument();
		BCcPlanningInstrumentEO planningInstrumentEO = monthlyPlanningInstrumentEO.getPlanningInstrument();
		BCcPlanningYearEO planningYearEO = planningInstrumentEO.getPlanningYear();

		BCnPlanningMonth month = monthlyPlanningInstrumentEO.getMonth();

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		BCsDateTimeUtils.resolveStartOfMonth(calendar);

		calendar.set(Calendar.MONTH, month.getMonth().getMonthCalendarNumber());
		calendar.set(Calendar.YEAR, planningYearEO.getYear());
		Date planningPeriodStartDate = BCsDateTimeUtils.getStartOfMonth(calendar);
		Date planningPeriodEndDate = BCsDateTimeUtils.getEndOfMonth(calendar);

		return BCcDateRange.of(planningPeriodStartDate, planningPeriodEndDate);

	}

	private BCcDateRange resolveDateRange(BCnComparisonOperator aComparisonOperator, Date aDate, BCcDateRange aDefaultDateRange) {

		if (aComparisonOperator == null || aDate == null) {
			return aDefaultDateRange;
		}
		if (BCnComparisonOperator.GREATER_THAN_OR_EQUALS.equals(aComparisonOperator)) {
			if (aDefaultDateRange == null) {
				return BCcDateRange.of(aDate, null);
			}
			else {
				Date startDate = aDefaultDateRange.getStartDate();
				if (startDate == null) {
					return BCcDateRange.of(aDate, aDefaultDateRange.getEndDate());
				}
				else {
					return BCcDateRange.of(BCsCommonUtils.resolveMaxValue(aDate, startDate), aDefaultDateRange.getEndDate());
				}
			}
		}
		if (BCnComparisonOperator.LESS_THAN_OR_EQUALS.equals(aComparisonOperator)) {
			if (aDefaultDateRange == null) {
				return BCcDateRange.of(null, aDate);
			}
			else {
				Date endDate = aDefaultDateRange.getEndDate();
				if (endDate == null) {
					return BCcDateRange.of(aDefaultDateRange.getStartDate(), endDate);
				}
				else {
					return BCcDateRange.of(aDefaultDateRange.getStartDate(), BCsCommonUtils.resolveMinValue(endDate, aDate));
				}
			}
		}
		throw new IllegalArgumentException("Unsupported operator [" + aComparisonOperator + "]");
	}

	private <T> BCcPotentialVolumePlanningSectionCondition<T> resolveConditionCodeSet(
			Collection<T> aSourceDataCollection,
			BCnConditionAssignmentType aConditionAssignmentType) {

		if (aConditionAssignmentType == null || BCnConditionAssignmentType.IGNORE.equals(aConditionAssignmentType)) {
			return new BCcPotentialVolumePlanningSectionCondition<>(null, null);
		}

		if (BCnConditionAssignmentType.INCLUDE.equals(aConditionAssignmentType)) {
			return new BCcPotentialVolumePlanningSectionCondition<>(aSourceDataCollection, null);
		}
		else if (BCnConditionAssignmentType.EXCLUDE.equals(aConditionAssignmentType)) {
			return new BCcPotentialVolumePlanningSectionCondition<>(null, aSourceDataCollection);
		}
		throw new IllegalArgumentException("Unsupported assignmnet type [" + aConditionAssignmentType + "]!");
	}

	@Override
	public Map<BCcDataId, BCiPotentialVolumePlanCarModelStatistic> getPotentialVolumePlanCarModelStatisticMap(
			BCiSessionUser aSessionUser,
			BCcDataId aPlanningSheetId, List<BCcDataId> aPotentialVolumePlanningSectionIdList) {

		if (aPotentialVolumePlanningSectionIdList.isEmpty()) {
			return Collections.emptyMap();
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = planningDAO.getPotentialVolumePlanningSheet(
				aPlanningSheetId,
				LockMode.NONE);

		BCcPotentialVolumePlanConfiguration potentialVolumePlanConfiguration = resolvePotentialVolumePlanConfiguration(
				aSessionUser,
				potentialVolumePlanningSheetEO);

		BCnPotentialVolumePlanningSheetState state = potentialVolumePlanningSheetEO.getPotentialVolumePlanningSheetState();

		Map<BCcDataId, ? extends Number> potentialVolumeValueMap = planningDAO.getPotentialVolumePlanningSectionCarModelCountMap(
				aPotentialVolumePlanningSectionIdList,
				null);

		Map<BCcDataId, ? extends Number> actualVolumePortionValueMap;
		if (BCnPotentialVolumePlanningSheetState.NOT_PUBLISHED.equals(state)) {
			actualVolumePortionValueMap = planningDAO.getPotentialVolumePlanningSectionCarModelCountMap(
					aPotentialVolumePlanningSectionIdList,
					new BCcPotentialVolumePlanCarCondition(
							true,
							null,
							potentialVolumePlanConfiguration.getActualCustomerDeliveryDateRange(),
							null,
							potentialVolumePlanConfiguration.getActualTransshipPointDeliveryDateRange()));
		}
		else {
			actualVolumePortionValueMap = planningDAO.getPotentialVolumePlanningSectionCarModelCountMap(
					aPotentialVolumePlanningSectionIdList,
					new BCcPotentialVolumePlanCarCondition(
							false,
							null,
							potentialVolumePlanConfiguration.getActualCustomerDeliveryDateRange(),
							null,
							potentialVolumePlanConfiguration.getActualTransshipPointDeliveryDateRange()));
		}

		Map<BCcDataId, Long> actualVolumeValueMap = planningDAO.getPotentialVolumePlanningSectionCarModelCountMap(
				aPotentialVolumePlanningSectionIdList,
				new BCcPotentialVolumePlanCarCondition(
						true,
						potentialVolumePlanConfiguration.getActualCustomerDeliveryDateNull(),
						null,
						potentialVolumePlanConfiguration.getActualTransshipPointDateNull(),
						null));
		Map<BCcDataId, Integer> plannedVolumeValueMap = planningDAO.getPotentialVolumePlanningSectionTotalPlannedVolumeValueMap(
				aPotentialVolumePlanningSectionIdList);

		Map<BCcDataId, BCiPotentialVolumePlanCarModelStatistic> potentialVolumePlanCarModelStatisticMap = potentialVolumePlanningSheetEO.getPotentialVolumePlanningSheetTotalItemCollection().stream().collect(
				Collectors.toMap(
						e -> e.getCarModel().getCarModelId(),
						e -> {
							BCcCarModelEO carModelEO = e.getCarModel();
							int potentialVolumeValue = BCsCommonUtils.coalesce(potentialVolumeValueMap.get(carModelEO.getCarModelId()), 0L)
									.intValue();
							int actualVolumePortionValue = BCsCommonUtils.coalesce(actualVolumePortionValueMap.get(carModelEO.getCarModelId()), 0L)
									.intValue();
							int actualVolumeValue = BCsCommonUtils.coalesce(actualVolumeValueMap.get(carModelEO.getCarModelId()), 0L)
									.intValue();
							Integer plannedVolumeValue = plannedVolumeValueMap.get(carModelEO.getCarModelId());

							return new BCcPotentialVolumePlanCarModelStatistic(
									carModelEO.getCarModelId(),
									potentialVolumeValue,
									actualVolumePortionValue,
									actualVolumeValue,
									plannedVolumeValue);
						}));

		return potentialVolumePlanCarModelStatisticMap;
	}

	private BCcPotentialVolumePlanConfiguration resolvePotentialVolumePlanConfiguration(
			BCiSessionUser aSessionUser,
			BCcPotentialVolumePlanningSheetEO aPotentialVolumePlanningSheetEO) {

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		calendar.add(Calendar.DATE, -1);

		Date previousDay = BCsDateTimeUtils.getEndOfDay(calendar);
		BCcDateRange pastDateRange = BCcDateRange.of(null, previousDay);

		Boolean isActualCustomerDeliveryDateNull = null;
		BCcDateRange actualCustomerDeliveryDateRange = null;
		Boolean isActualTransshipPointDateNull = null;
		BCcDateRange actualTransshipPointDeliveryDateRange = null;

		if (BCnDataSourceType.DELIVERY_TO_CUSTOMER.equals(aPotentialVolumePlanningSheetEO.getDataSourceType())) {
			isActualCustomerDeliveryDateNull = false;
			actualCustomerDeliveryDateRange = pastDateRange;
		}
		else if (BCnDataSourceType.WHOLESALE.equals(aPotentialVolumePlanningSheetEO.getDataSourceType())) {
			isActualTransshipPointDateNull = false;
			actualTransshipPointDeliveryDateRange = pastDateRange;
		}

		return new BCcPotentialVolumePlanConfiguration(
				isActualCustomerDeliveryDateNull,
				actualCustomerDeliveryDateRange,
				isActualTransshipPointDateNull,
				actualTransshipPointDeliveryDateRange);

	}

	@Override
	public BCiPotentialVolumePlanCondition createPotentialVolumePlanCondition(
			BCiSessionUser aSessionUser,
			BCnCarFilterType aCarFilterType,
			BCcDataId aPlanningSheetId,
			List<BCcDataId> aPotentialVolumePlanningSectionIdList,
			BCnCarBrand aCarBrand,
			BCcDataId aCarModelId) {

		if (aCarFilterType == null) {
			return null;
		}

		BCnCarBrand carBrand = null;
		String carModelCode = null;
		if (aCarBrand != null) {
			carBrand = aCarBrand;
		}
		if (aCarModelId != null) {
			BCiCarDAO carDAO = getDaoManager().getCarDAO();

			BCcCarModelEO carModelEO = carDAO.getCarModel(aCarModelId, LockMode.NONE);
			carBrand = carModelEO.getCarBrand();
			carModelCode = carModelEO.getCarModelCode();

			if (aCarBrand != null && !BCsObjectUtils.objectsEqual(aCarBrand, carBrand)) {
				throw new IllegalArgumentException("Invalid car brand!");
			}
		}

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();
		BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = planningDAO.getPotentialVolumePlanningSheet(
				aPlanningSheetId,
				LockMode.NONE);

		if (BCnCarFilterType.POTENTIAL_VOLUME_PLAN_POTENTIAL_CARS.equals(aCarFilterType)) {
			return new BCcPotentialVolumePlanCondition(
					BCiPotentialVolumePlanCondition.BCnPotentialVolumePlanConditionType.SIMPLE,
					aPlanningSheetId,
					aPotentialVolumePlanningSectionIdList,
					null,
					null,
					carBrand,
					carModelCode,
					null);
		}
		else if (BCnCarFilterType.POTENTIAL_VOLUME_PLAN_OVERLAPPING_CARS.equals(aCarFilterType)) {
			return new BCcPotentialVolumePlanCondition(
					BCiPotentialVolumePlanCondition.BCnPotentialVolumePlanConditionType.DUPLICATES,
					aPlanningSheetId,
					aPotentialVolumePlanningSectionIdList,
					null,
					null,
					carBrand,
					carModelCode,
					null);
		}
		if (BCnCarFilterType.POTENTIAL_VOLUME_PLAN_NOT_FITTING_CARS.equals(aCarFilterType)) {
			String excludedDealerNumber = null;
			Boolean isCustomerAssignmentDateNull = null;
			BCcDateRange actualCustomerDeliveryDateRange = null;
			BCcDateRange actualTransshipPointDeliveryDateRange = null;

			BCcDateRange planRange = resolvePotentialVolumePlanRange(aSessionUser, potentialVolumePlanningSheetEO);
			if (BCnDataSourceType.DELIVERY_TO_CUSTOMER.equals(potentialVolumePlanningSheetEO.getDataSourceType())) {
				isCustomerAssignmentDateNull = false;
				actualCustomerDeliveryDateRange = planRange;
			}
			else if (BCnDataSourceType.WHOLESALE.equals(potentialVolumePlanningSheetEO.getDataSourceType())) {
				excludedDealerNumber = DEFAULT_DEALER_NUMBER;
				actualTransshipPointDeliveryDateRange = planRange;
			}

			return new BCcPotentialVolumePlanCondition(
					BCiPotentialVolumePlanCondition.BCnPotentialVolumePlanConditionType.MISSING_CARS,
					aPlanningSheetId,
					aPotentialVolumePlanningSectionIdList,
					excludedDealerNumber,
					isCustomerAssignmentDateNull,
					carBrand,
					carModelCode,
					new BCcPotentialVolumePlanCarCondition(
							true,
							null,
							actualCustomerDeliveryDateRange,
							null,
							actualTransshipPointDeliveryDateRange));

		}
		else if (BCnCarFilterType.POTENTIAL_VOLUME_PLAN_ACTUAL_CARS.equals(aCarFilterType)
				|| BCnCarFilterType.POTENTIAL_VOLUME_PLAN_ACTUAL_PORTION_CARS.equals(aCarFilterType)) {

			BCcPotentialVolumePlanConfiguration potentialVolumePlanConfiguration = resolvePotentialVolumePlanConfiguration(
					aSessionUser,
					potentialVolumePlanningSheetEO);

			if (BCnCarFilterType.POTENTIAL_VOLUME_PLAN_ACTUAL_CARS.equals(aCarFilterType)) {
				return new BCcPotentialVolumePlanCondition(
						BCiPotentialVolumePlanCondition.BCnPotentialVolumePlanConditionType.SIMPLE,
						aPlanningSheetId,
						null,
						null,
						null,
						carBrand,
						carModelCode,
						new BCcPotentialVolumePlanCarCondition(
								true,
								potentialVolumePlanConfiguration.getActualCustomerDeliveryDateNull(),
								null,
								potentialVolumePlanConfiguration.getActualTransshipPointDateNull(),
								null));
			}
			else {
				return new BCcPotentialVolumePlanCondition(
						BCiPotentialVolumePlanCondition.BCnPotentialVolumePlanConditionType.SIMPLE,
						aPlanningSheetId,
						aPotentialVolumePlanningSectionIdList,
						null,
						null,
						carBrand,
						carModelCode,
						new BCcPotentialVolumePlanCarCondition(
								BCnPotentialVolumePlanningSheetState.NOT_PUBLISHED.equals(potentialVolumePlanningSheetEO.getPotentialVolumePlanningSheetState()),
								null,
								potentialVolumePlanConfiguration.getActualCustomerDeliveryDateRange(),
								null,
								potentialVolumePlanConfiguration.getActualTransshipPointDeliveryDateRange()));
			}
		}
		else {
			throw new IllegalArgumentException("Unsupported car filter [" + aCarFilterType + "]!");
		}

	}

	private <T, S> void executeInPagedBatch(
			BiFunction<T, Integer, List<T>> aPageLoader,
			Consumer<List<T>> aFunction,
			int aPageSize,
			int aBufferSize,
			BCiTransactionalConcurrencyMediator aTransactionalConcurrencyMediator,
			BCiTransactionalConcurrencyMediator.BCnCommandType aCommandType) {

		AtomicReference<T> lastIdReference = new AtomicReference<>(null);
		boolean availableData = true;
		while (availableData) {

			List<T> dataPage = aTransactionalConcurrencyMediator.execute(
					() -> aPageLoader.apply(lastIdReference.get(), aPageSize),
					aCommandType,
					"PAGE LOADING");

			if (!dataPage.isEmpty()) {
				BCsConcurrencyUtils.executeInBatch(dataPage, aBuffer -> {

					aFunction.accept(aBuffer);
					lastIdReference.set(aBuffer.get(aBuffer.size() - 1));

				}, aBufferSize, aTransactionalConcurrencyMediator, aCommandType);
			}
			if (aPageSize > dataPage.size()) {
				availableData = false;
			}
		}
	}

	@Override
	public String resolveVolumePlanningSheetName(BCcDataId aPlanningSheetId) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();
		BCcPlanningSheetEO planningSheetEO = planningDAO.getPlanningSheet(aPlanningSheetId, LockMode.NONE);

		BCcPlanningInstrumentVersionEO planningInstrumentVersionEO = planningSheetEO.getPlanningInstrumentVersion();
		BCcPlanningInstrumentInputEO planningInstrumentInputEO;
		if (planningInstrumentVersionEO == null) {
			planningInstrumentInputEO = planningSheetEO.getPlanningInstrumentInput();
		}
		else {
			planningInstrumentInputEO = planningInstrumentVersionEO.getPlanningInstrumentInput();
		}

		BCcPlanningInstrumentEO planningInstrumentEO = planningInstrumentInputEO.getPlanningInstrument();
		BCnPlanningInstrumentType planningInstrumentType = planningInstrumentEO.getPlanningInstrumentType();

		String planningInstrumentName;
		String planningInstrumentInputName;
		if (BCnPlanningInstrumentType.VOLUME_FORECAST.equals(planningInstrumentType)) {
			BCcForecastPlanningInstrumentInputEO forecastPlanningInstrumentInputEO = planningDAO.getForecastPlanningInstrumentInput(
					planningInstrumentInputEO.getPlanningInstrumentInputId(),
					LockMode.NONE);
			BCcForecastPlanningInstrumentEO forecastPlanningInstrumentEO = forecastPlanningInstrumentInputEO.getForecastPlanningInstrument();
			BCnForecastPeriodType forecastPeriodType = forecastPlanningInstrumentEO.getForecastPeriodType();

			planningInstrumentName = BCsLocalizator.getText(forecastPeriodType.getLocalizationKey());
			planningInstrumentInputName = forecastPlanningInstrumentInputEO.getInputName();
		}
		else if (BCnPlanningInstrumentType.VOLUME_BUDGET.equals(planningInstrumentType)) {
			planningInstrumentName = "Budget";
			planningInstrumentInputName = planningInstrumentInputEO.getInputName();
		}
		else {
			throw new IllegalStateException("Unsuppoerted planning instrument type [" + planningInstrumentType + "]!");
		}

		String planName = BCsCommonUtils.concatenateValues(
				" ",
				planningInstrumentName,
				"/",
				planningInstrumentEO.getPlanningYear().getYear().toString(),
				"-",
				planningInstrumentInputName,
				BCsLocalizator.getText(planningSheetEO.getDataSourceType().getLocalizationKey()));

		return planName;
	}

	@Override
	public <T extends BCiCommonValueLevelData> void updateVolumePlanningData(
			Map<BCiValueLevelKey, T> aData,
			BCcDataId aPlanningSheetId,
			Supplier<T> aTemporaryItemSupplier,
			BiFunction<T, T, T> aTemporaryItemMerger,
			Consumer<T> aOutputItemConsumer) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcVolumePlanningSheetEO volumePlanningSheetEO = planningDAO.getVolumePlanningSheet(aPlanningSheetId, LockMode.NONE);
		BCcCustomerCategoryStructureEO customerCategoryStructureEO = volumePlanningSheetEO.getCustomerCategoryStructure();

		Map<BCcDataId, BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureMap = resolveCustomerCategoryCodeEffectiveCustomerCategoryStructureMap(
				customerCategoryStructureEO);

		Map<Map.Entry<BCcEffectiveCustomerCategoryStructureEO, BCcCarModelEO>, T> convertedData = aData.entrySet().stream()
				.collect(Collectors.toMap(
						e -> {
							BCcDataId carModelId = e.getKey().getCarModelId();
							BCcDataId customerCategoryId = e.getKey().getCustomerCategoryId();

							BCcCarModelEO carModelEO = carDAO.getCarModel(carModelId, LockMode.NONE);
							BCcEffectiveCustomerCategoryStructureEO customerCategory = effectiveCustomerCategoryStructureMap.get(customerCategoryId);

							return new AbstractMap.SimpleEntry<>(customerCategory, carModelEO);
						},
						Map.Entry::getValue
				));

		volumeLevelDataUpdater.update(
				convertedData,
				customerCategoryStructureEO,
				aTemporaryItemSupplier,
				aTemporaryItemMerger,
				aOutputItemConsumer);
	}

	private Map<BCcDataId, BCcEffectiveCustomerCategoryStructureEO> resolveCustomerCategoryCodeEffectiveCustomerCategoryStructureMap(
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureList = customerDAO.getEffectiveCustomerCategoryStructureList(
				aCustomerCategoryStructureEO.getCustomerCategoryStructureId(),
				null,
				null);

		Map<BCcDataId, BCcEffectiveCustomerCategoryStructureEO> ret = effectiveCustomerCategoryStructureList.stream()
				.collect(Collectors.toMap(
						BCcEffectiveCustomerCategoryStructureEO::getCustomerCategoryId,
						e -> e));
		return ret;
	}

	private static final class BCcPotentialVolumePlanningSectionCondition<T> {
		private final Collection<T> includedSet;
		private final Collection<T> excludedSet;

		private BCcPotentialVolumePlanningSectionCondition(Collection<T> aIncludedSet, Collection<T> aExcludedSet) {
			includedSet = aIncludedSet;
			excludedSet = aExcludedSet;
		}

		public Collection<T> getIncludedSet() {
			return includedSet;
		}

		public Collection<T> getExcludedSet() {
			return excludedSet;
		}
	}

	private static final class BCcPotentialVolumePlanConfiguration {

		private final Boolean isActualCustomerDeliveryDateNull;
		private final BCcDateRange actualCustomerDeliveryDateRange;
		private final Boolean isActualTransshipPointDateNull;
		private final BCcDateRange actualTransshipPointDeliveryDateRange;

		private BCcPotentialVolumePlanConfiguration(
				Boolean aIsActualCustomerDeliveryDateNull,
				BCcDateRange aActualCustomerDeliveryDateRange,
				Boolean aIsActualTransshipPointDateNull,
				BCcDateRange aActualTransshipPointDeliveryDateRange) {
			isActualCustomerDeliveryDateNull = aIsActualCustomerDeliveryDateNull;
			actualCustomerDeliveryDateRange = aActualCustomerDeliveryDateRange;
			isActualTransshipPointDateNull = aIsActualTransshipPointDateNull;
			actualTransshipPointDeliveryDateRange = aActualTransshipPointDeliveryDateRange;
		}

		/**
		 * @return actual customer delivery date null
		 */
		public Boolean getActualCustomerDeliveryDateNull() {
			return isActualCustomerDeliveryDateNull;
		}

		/**
		 * @return actual customer delivery date range
		 */
		public BCcDateRange getActualCustomerDeliveryDateRange() {
			return actualCustomerDeliveryDateRange;
		}

		/**
		 * @return transship point date null
		 */
		public Boolean getActualTransshipPointDateNull() {
			return isActualTransshipPointDateNull;
		}

		/**
		 * @return actual transship point delivery date range
		 */
		public BCcDateRange getActualTransshipPointDeliveryDateRange() {
			return actualTransshipPointDeliveryDateRange;
		}
	}

	private static final class BCcPotentialVolumePlanningSectionConfiguration {

		private final BCcDataId potentialVolumePlanningSheetId;
		private final BCnPotentialVolumePlanningSheetState potentialVolumePlanningSheetState;
		private final String dealerNumber;
		private final String excludedDealerNumber;
		private final Boolean isCustomerAssignmentDateNull;
		private final BCcDateRange transshipPointDepartureDateRange;
		private final BCcDateRange stockArrivalDateRange;
		private final BCcDateRange customerDeliveryDateRange;
		private final BCcDateRange importerArrivalDateRange;
		private final Boolean isReservedBySeat;
		private final List<Pair<BCnCarBrand, String>> carModelCodeList;
		private final BCcPotentialVolumePlanningSectionCondition<String> customerCategoryCondition;
		private final BCcPotentialVolumePlanningSectionCondition<String> nadinActionCondition;
		private final BCcPotentialVolumePlanningSectionCondition<BCcDataId> sellingDealerCondition;
		private final BCcPotentialVolumePlanningSectionCondition<BCcDataId> supplierDealerCondition;

		private BCcPotentialVolumePlanningSectionConfiguration(
				BCcDataId aPotentialVolumePlanningSheetId,
				BCnPotentialVolumePlanningSheetState aPotentialVolumePlanningSheetState,
				String aDealerNumber,
				String aExcludedDealerNumber,
				Boolean aIsCustomerAssignmentDateNull,
				BCcDateRange aTransshipPointDepartureDateRange,
				BCcDateRange aStockArrivalDateRange,
				BCcDateRange aCustomerDeliveryDateRange,
				BCcDateRange aImporterArrivalDateRange,
				Boolean aIsReservedBySeat,
				List<Pair<BCnCarBrand, String>> aCarModelCodeList,
				BCcPotentialVolumePlanningSectionCondition<String> aCustomerCategoryCondition,
				BCcPotentialVolumePlanningSectionCondition<String> aNadinActionCondition,
				BCcPotentialVolumePlanningSectionCondition<BCcDataId> aSellingDealerCondition,
				BCcPotentialVolumePlanningSectionCondition<BCcDataId> aSupplierDealerCondition) {
			potentialVolumePlanningSheetId = aPotentialVolumePlanningSheetId;
			potentialVolumePlanningSheetState = aPotentialVolumePlanningSheetState;
			dealerNumber = aDealerNumber;
			excludedDealerNumber = aExcludedDealerNumber;
			isCustomerAssignmentDateNull = aIsCustomerAssignmentDateNull;
			transshipPointDepartureDateRange = aTransshipPointDepartureDateRange;
			stockArrivalDateRange = aStockArrivalDateRange;
			customerDeliveryDateRange = aCustomerDeliveryDateRange;
			importerArrivalDateRange = aImporterArrivalDateRange;
			isReservedBySeat = aIsReservedBySeat;
			carModelCodeList = aCarModelCodeList;
			customerCategoryCondition = aCustomerCategoryCondition;
			nadinActionCondition = aNadinActionCondition;
			sellingDealerCondition = aSellingDealerCondition;
			supplierDealerCondition = aSupplierDealerCondition;
		}

		/**
		 * @return sheet id
		 */
		public BCcDataId getPotentialVolumePlanningSheetId() {
			return potentialVolumePlanningSheetId;
		}

		/**
		 * @return sheet state
		 */
		public BCnPotentialVolumePlanningSheetState getPotentialVolumePlanningSheetState() {
			return potentialVolumePlanningSheetState;
		}

		/**
		 * @return dealer number
		 */
		public String getDealerNumber() {
			return dealerNumber;
		}

		/**
		 * @return excluded dealer number
		 */
		public String getExcludedDealerNumber() {
			return excludedDealerNumber;
		}

		/**
		 * @return customer assignment date null
		 */
		public Boolean getCustomerAssignmentDateNull() {
			return isCustomerAssignmentDateNull;
		}

		public BCcDateRange getTransshipPointDepartureDateRange() {
			return transshipPointDepartureDateRange;
		}

		/**
		 * @return stock arrival date range
		 */
		public BCcDateRange getStockArrivalDateRange() {
			return stockArrivalDateRange;
		}

		/**
		 * @return customer delivery date range
		 */
		public BCcDateRange getCustomerDeliveryDateRange() {
			return customerDeliveryDateRange;
		}

		/**
		 * @return importer arrival date range
		 */
		public BCcDateRange getImporterArrivalDateRange() {
			return importerArrivalDateRange;
		}

		/**
		 * @return reserved by seat
		 */
		public Boolean getReservedBySeat() {
			return isReservedBySeat;
		}

		/**
		 * @return car model list
		 */
		public List<Pair<BCnCarBrand, String>> getCarModelCodeList() {
			return carModelCodeList;
		}

		/**
		 * @return customer category condition
		 */
		public BCcVolumePlanningCoreService.BCcPotentialVolumePlanningSectionCondition<String> getCustomerCategoryCondition() {
			return customerCategoryCondition;
		}

		/**
		 * @return nadin action condition
		 */
		public BCcPotentialVolumePlanningSectionCondition<String> getNadinActionCondition() {
			return nadinActionCondition;
		}

		/**
		 * @return the sellingDealerCondition
		 */
		public BCcPotentialVolumePlanningSectionCondition<BCcDataId> getSellingDealerCondition() {
			return sellingDealerCondition;
		}

		/**
		 * @return the supplierDealerCondition
		 */
		public BCcPotentialVolumePlanningSectionCondition<BCcDataId> getSupplierDealerCondition() {
			return supplierDealerCondition;
		}
	}

	private static final class BCcPotentialVolumePlanCarModelStatistic implements BCiPotentialVolumePlanCarModelStatistic {
		private final BCcDataId carModelId;
		private final Integer potentialVolumeValue;
		private final Integer actualVolumePortionValue;
		private final Integer actualVolumeValue;
		private final Integer plannedVolumeValue;

		BCcPotentialVolumePlanCarModelStatistic(
				BCcDataId aCarModelId,
				Integer aPotentialVolumeValue,
				Integer aActualVolumePortionValue, Integer aActualVolumeValue, Integer aPlannedVolumeValue) {
			carModelId = aCarModelId;
			potentialVolumeValue = aPotentialVolumeValue;
			actualVolumePortionValue = aActualVolumePortionValue;
			actualVolumeValue = aActualVolumeValue;
			plannedVolumeValue = aPlannedVolumeValue;
		}

		@Override
		public BCcDataId getCarModelId() {
			return carModelId;
		}

		@Override
		public Integer getPotentialVolumeValue() {
			return potentialVolumeValue;
		}

		@Override
		public Integer getActualVolumePortionValue() {
			return actualVolumePortionValue;
		}

		@Override
		public Integer getActualVolumeValue() {
			return actualVolumeValue;
		}

		@Override
		public Integer getPlannedVolumeValue() {
			return plannedVolumeValue;
		}
	}

	private static final class BCcPotentialVolumePlanCondition implements BCiPotentialVolumePlanCondition {

		private final BCnPotentialVolumePlanConditionType conditionType;
		private final BCcDataId potentialVolumePlanningSheetId;
		private final List<BCcDataId> potentialVolumePlanningSectionIdList;
		private final String excludedSellingDealerNumber;
		private final Boolean isCustomerAssignmentDateNull;
		private final BCnCarBrand carBrand;
		private final String carModelCode;
		private final BCiPotentialVolumePlanCarCondition carCondition;

		private BCcPotentialVolumePlanCondition(
				BCnPotentialVolumePlanConditionType aConditionType,
				BCcDataId aPotentialVolumePlanningSheetId,
				List<BCcDataId> aPotentialVolumePlanningSectionIdList,
				String aExcludedSellingDealerNumber,
				Boolean aIsCustomerAssignmentDateNull,
				BCnCarBrand aCarBrand, String aCarModelCode, BCiPotentialVolumePlanCarCondition aCarCondition) {
			conditionType = aConditionType;
			potentialVolumePlanningSheetId = aPotentialVolumePlanningSheetId;
			potentialVolumePlanningSectionIdList =
					aPotentialVolumePlanningSectionIdList == null || aPotentialVolumePlanningSectionIdList.isEmpty()
							? null
							: aPotentialVolumePlanningSectionIdList;
			excludedSellingDealerNumber = aExcludedSellingDealerNumber;
			isCustomerAssignmentDateNull = aIsCustomerAssignmentDateNull;
			carBrand = aCarBrand;
			carModelCode = aCarModelCode;
			carCondition = aCarCondition;
		}

		@Override
		public BCnPotentialVolumePlanConditionType getConditionType() {
			return conditionType;
		}

		@Override
		public BCcDataId getPotentialVolumePlanningSheetId() {
			return potentialVolumePlanningSheetId;
		}

		@Override
		public List<BCcDataId> getPotentialVolumePlanningSectionIdList() {
			return potentialVolumePlanningSectionIdList;
		}

		@Override
		public BCiPotentialVolumePlanCarCondition getCarCondition() {
			return carCondition;
		}

		@Override
		public String getExcludedSellingDealerNumber() {
			return excludedSellingDealerNumber;
		}

		@Override
		public Boolean getIsCustomerAssignmentDateNull() {
			return isCustomerAssignmentDateNull;
		}

		@Override
		public BCnCarBrand getCarBrand() {
			return carBrand;
		}

		@Override
		public String getCarModelCode() {
			return carModelCode;
		}
	}

	private static final class BCcPotentialVolumePlanCarCondition implements BCiPotentialVolumePlanCarCondition {

		private final boolean carRecordUsed;
		private final Boolean isActualCustomerDeliveryDateNull;
		private final BCcDateRange actualCustomerDeliveryDate;
		private final Boolean isActualTransshipPointDepartureDateNull;
		private final BCcDateRange actualTransshipPointDepartureDate;

		private BCcPotentialVolumePlanCarCondition(
				boolean aCarRecordUsed,
				Boolean aIsActualCustomerDeliveryDateNull,
				BCcDateRange aActualCustomerDeliveryDate,
				Boolean aIsActualTransshipPointDepartureDateNull,
				BCcDateRange aActualTransshipPointDepartureDate) {
			carRecordUsed = aCarRecordUsed;
			isActualCustomerDeliveryDateNull = aIsActualCustomerDeliveryDateNull;
			actualCustomerDeliveryDate = aActualCustomerDeliveryDate;
			isActualTransshipPointDepartureDateNull = aIsActualTransshipPointDepartureDateNull;
			actualTransshipPointDepartureDate = aActualTransshipPointDepartureDate;
		}

		@Override
		public boolean isCarRecordUsed() {
			return carRecordUsed;
		}

		@Override
		public Boolean getActualCustomerDeliveryDateNull() {
			return isActualCustomerDeliveryDateNull;
		}

		@Override
		public BCcDateRange getActualCustomerDeliveryDate() {
			return actualCustomerDeliveryDate;
		}

		@Override
		public Boolean getActualTransshipPointDepartureDateNull() {
			return isActualTransshipPointDepartureDateNull;
		}

		@Override
		public BCcDateRange getActualTransshipPointDepartureDate() {
			return actualTransshipPointDepartureDate;
		}

	}

}
