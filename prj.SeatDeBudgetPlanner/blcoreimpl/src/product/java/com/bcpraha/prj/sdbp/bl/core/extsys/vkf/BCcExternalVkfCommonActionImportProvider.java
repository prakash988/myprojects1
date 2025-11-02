package com.bcpraha.prj.sdbp.bl.core.extsys.vkf;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcMonthYear;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCsPromoteActionUtils;
import com.bcpraha.prj.sdbp.bl.core.customer.BCiCustomerCategoryCoreService;
import com.bcpraha.prj.sdbp.bl.core.extsys.common.BCcExternalCommonImportProvider;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiCommonValueLevelData;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiVolumeLevelDataUpdater;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.BCiPromoteActionCoreService;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiPromoteActionDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcValueLevelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionAnalysisItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionBudgetActualItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionBudgetPlanItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSectionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;

/**
 * <p>
 * Title: {@link BCcExternalVkfCommonActionImportProvider}
 * </p>
 * <p>
 * Description: External VKF common action import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.06.2020 16:31
 */
public abstract class BCcExternalVkfCommonActionImportProvider extends BCcExternalCommonImportProvider
		implements BCiExternalVkfCommonActionImportProvider {

	private static final int PROMOTE_ACTION_ANALYSIS_VALUE_SCALE = 5;

	@Autowired
	private BCiCustomerCategoryCoreService customerCategoryCoreService;

	@Autowired
	private BCiPromoteActionCoreService promoteActionCoreService;

	@Autowired
	private BCiVolumeLevelDataUpdater volumeLevelDataUpdater;

	@Override
	public void afterExternalActionImport(BCiSessionUser aSessionUser, BCcPromoteActionEO aPromoteActionEO) {

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		aPromoteActionEO.setExternalDataUpdatedAt(currentDate);

		BCcPromoteActionTypeEO promoteActionTypeEO = aPromoteActionEO.getPromoteActionType();
		BCcPromoteActionTypeGroupEO promoteActionTypeGroupEO = promoteActionTypeEO.getPromoteActionTypeGroup();

		for (BCcPromoteActionVersionEO e : aPromoteActionEO.getPromoteActionVersionCollection()) {
			e.setActualDataReferenceDate(currentDate);
			if (promoteActionTypeGroupEO.isCarRelated()) {
				updateCarRelatedPromoteActionBudgetData(e);
			}
			else {
				updateCarUnrelatedPromoteActionBudgetData(e);
			}
		}

		promoteActionDAO.flush();
		promoteActionCoreService.updatePromoteActionStatistics(aPromoteActionEO.getPromoteActionId());

	}

	protected abstract void updateCarUnrelatedPromoteActionBudgetData(BCcPromoteActionVersionEO aPromoteActionVersionEO);

	protected void updateCarRelatedPromoteActionBudgetData(BCcPromoteActionVersionEO aPromoteActionVersionEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		Set<BCcDataId> externalActionIdSet = resolveExternalActionIdSet(aPromoteActionVersionEO);

		BCcVolumePlanningSheetEO volumePlanningSheetEO = aPromoteActionVersionEO.getVolumePlanningSheet();
		if (volumePlanningSheetEO == null) {
			throw new IllegalStateException(
					"The volume planning sheet is not specified! Invalid promote action version ["
							+ aPromoteActionVersionEO.getPromoteActionVersionId() + "]!");
		}

		BCcCustomerCategoryStructureEO customerCategoryStructureEO = volumePlanningSheetEO.getCustomerCategoryStructure();

		Collection<BCcPromoteActionCarModelEO> promoteActionCarModelCollection = aPromoteActionVersionEO.getPromoteActionCarModelCollection();
		Collection<BCcPromoteActionCustomerCategoryEO> promoteActionCustomerCategoryCollection = aPromoteActionVersionEO.getPromoteActionCustomerCategoryCollection();

		Set<BCcDataId> customerCategoryIdSet = promoteActionCustomerCategoryCollection.stream().map(BCcPromoteActionCustomerCategoryEO::getCustomerCategoryId).collect(
				Collectors.toSet());
		Set<BCcDataId> carModelIdSet = promoteActionCarModelCollection.stream().map(BCcPromoteActionCarModelEO::getCarModelId).collect(
				Collectors.toSet());

		List<BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureList = customerDAO.getEffectiveCustomerCategoryStructureList(
				customerCategoryStructureEO.getCustomerCategoryStructureId(),
				customerCategoryIdSet,
				null);

		Map<BCcDataId, Set<String>> leafCustomerCategoryCodeMap = customerCategoryCoreService.getLeafCustomerCategoryCodeMap(
				customerCategoryStructureEO.getCustomerCategoryStructureId(),
				customerCategoryIdSet);

		Set<String> nadinActionCodeSet = aPromoteActionVersionEO.getPromoteActionExternalActionCollection().stream()
				.map(e -> e.getNadinActionDefinition().getNadinActionCode())
				.collect(Collectors.toSet());
		BCcExternalVkfCarDateRestrictions carDateRestrictions = resolveCarDateRestrictions(aPromoteActionVersionEO);

		BCcPromoteActionSectionEO promoteActionSectionEO = aPromoteActionVersionEO.getPromoteActionSection(BCnPromoteActionSectionType.BUDGET);

		Map<BCcValueLevelKey, BCcPromoteActionBudgetPlanItemEO> promoteActionBudgetPlanItemMap = promoteActionSectionEO.getPromoteActionBudgetPlanItemCollection().stream()
				.collect(Collectors.toMap(e -> new BCcValueLevelKey(e.getValueLevel()), e -> e));
		Map<BCcValueLevelKey, BCcPromoteActionBudgetActualItemEO> promoteActionBudgetActualItemMap = promoteActionSectionEO.getPromoteActionBudgetActualItemCollection().stream()
				.collect(Collectors.toMap(e -> new BCcValueLevelKey(e.getValueLevel()), e -> e));
		Map<Pair<BCcValueLevelKey, BCnPlanningMonth>, BCcPromoteActionAnalysisItemEO> promoteActionAnalysisItemMap = promoteActionSectionEO.getPromoteActionAnalysisItemCollection().stream()
				.collect(Collectors.toMap(
						e -> {
							BCcValueLevelKey valueLevelKey = new BCcValueLevelKey(e.getValueLevel());
							return Pair.of(valueLevelKey, e.getMonth());
						},
						e -> e));

		/* Leaves data */
		Map<Map.Entry<BCcEffectiveCustomerCategoryStructureEO, BCcCarModelEO>, BCcPromoteActionAnalysisItemData> data = new HashMap<>();
		for (BCcPromoteActionCarModelEO promoteActionCarModelEO : promoteActionCarModelCollection) {
			BCcCarModelEO carModelEO = promoteActionCarModelEO.getCarModel();

			for (BCcEffectiveCustomerCategoryStructureEO effectiveCustomerCategoryStructureEO : effectiveCustomerCategoryStructureList) {
				Set<String> leafCustomerCategoryCodeSet = leafCustomerCategoryCodeMap.get(effectiveCustomerCategoryStructureEO.getCustomerCategoryId());
				if (leafCustomerCategoryCodeSet == null || leafCustomerCategoryCodeSet.isEmpty()) {
					throw new IllegalStateException("Invalid customer categories!");
				}

				BCcPromoteActionBudgetPlanItemEO promoteActionBudgetPlanItemEO = promoteActionBudgetPlanItemMap.get(
						new BCcValueLevelKey(carModelEO.getCarModelId(), effectiveCustomerCategoryStructureEO.getCustomerCategoryId()));

				BCcPromoteActionAnalysisItemData promoteActionBudgetActualTemporaryItemData = resolvePromoteActionAnalysisData(
						aPromoteActionVersionEO,
						externalActionIdSet,
						promoteActionBudgetPlanItemEO,
						carModelEO.getCarModelId(),
						effectiveCustomerCategoryStructureEO.getCustomerCategoryId(),
						leafCustomerCategoryCodeSet,
						nadinActionCodeSet.isEmpty() ? null : nadinActionCodeSet,
						carDateRestrictions);

				data.put(
						new AbstractMap.SimpleEntry<>(effectiveCustomerCategoryStructureEO, carModelEO),
						promoteActionBudgetActualTemporaryItemData);
			}
		}

		/* Aggregated fields */
		Map<BCcValueLevelKey, BCcValueLevelEO> valueLevelMap = resolveValueLevelMap(customerCategoryStructureEO, carModelIdSet);

		volumeLevelDataUpdater.update(
				data,
				customerCategoryStructureEO,
				BCcPromoteActionAnalysisItemData::new,
				(aParent, aChild) -> {
					aParent.setActualVolumeValue(BCsCommonUtils.sumIntegers(aParent.getActualVolumeValue(), aChild.getActualVolumeValue()));
					aParent.setActualAmount(BCsCommonUtils.sumBigDecimals(aParent.getActualAmount(), aChild.getActualAmount()));
					aParent.setActualCarCount(BCsCommonUtils.sumIntegers(aParent.getActualCarCount(), aChild.getActualCarCount()));
					aParent.setActualUpeSum(BCsCommonUtils.sumBigDecimals(aParent.getActualUpeSum(), aChild.getActualUpeSum()));

					aParent.setForecastAmount(BCsCommonUtils.sumBigDecimals(aParent.getForecastAmount(), aChild.getForecastAmount()));
					aParent.setForecastCarCount(BCsCommonUtils.sumIntegers(aParent.getForecastCarCount(), aChild.getForecastCarCount()));
					aParent.setForecastUpeSum(BCsCommonUtils.sumBigDecimals(aParent.getForecastUpeSum(), aChild.getForecastUpeSum()));

					aParent.setTotalAmount(BCsCommonUtils.sumBigDecimals(aParent.getTotalAmount(), aChild.getTotalAmount()));
					aParent.setTotalCarCount(BCsCommonUtils.sumIntegers(aParent.getTotalCarCount(), aChild.getTotalCarCount()));
					aParent.setTotalUpeSum(BCsCommonUtils.sumBigDecimals(aParent.getTotalUpeSum(), aChild.getTotalUpeSum()));

					aParent.setForecastWithoutPrognosisPlannedCarCount(BCsCommonUtils.sumIntegers(
							aParent.getForecastWithoutPrognosisPlannedCarCount(),
							aChild.getForecastWithoutPrognosisPlannedCarCount()));
					aParent.setForecastWithoutPrognosisForecastAmount(BCsCommonUtils.sumBigDecimals(
							aParent.getForecastWithoutPrognosisForecastAmount(),
							aChild.getForecastWithoutPrognosisForecastAmount()));

					aParent.setForecastWithPrognosisPlannedCarCount(BCsCommonUtils.sumBigDecimals(
							aParent.getForecastWithPrognosisPlannedCarCount(),
							aChild.getForecastWithPrognosisPlannedCarCount()));
					aParent.setForecastWithPrognosisActualCarCount(BCsCommonUtils.sumBigDecimals(
							aParent.getForecastWithPrognosisActualCarCount(),
							aChild.getForecastWithPrognosisActualCarCount()));
					aParent.setForecastWithPrognosisActualAmount(BCsCommonUtils.sumBigDecimals(
							aParent.getForecastWithPrognosisActualAmount(),
							aChild.getForecastWithPrognosisActualAmount()));
					aParent.setForecastWithPrognosisForecastAmount(BCsCommonUtils.sumBigDecimals(
							aParent.getForecastWithPrognosisForecastAmount(),
							aChild.getForecastWithPrognosisForecastAmount()));

					aChild.getMonthlyDataMap().forEach(
							(k, v) -> aParent.getMonthlyDataMap().merge(k, v, (parentMonthlyData, childMonthlyData) -> {
								BCcPromoteActionAnalysisItemMonthlyData resultMonthlyData = new BCcPromoteActionAnalysisItemMonthlyData();
								resultMonthlyData.setActualCarCount(BCsCommonUtils.sumIntegers(
										parentMonthlyData.getActualCarCount(),
										childMonthlyData.getActualCarCount()));
								resultMonthlyData.setTotalVolumeValue(BCsCommonUtils.sumIntegers(
										parentMonthlyData.getTotalVolumeValue(),
										childMonthlyData.getTotalVolumeValue()));

								return resultMonthlyData;
							}));

					return aParent;
				},
				(aItem) -> {
					BCcValueLevelKey valueLevelKey = new BCcValueLevelKey(aItem.getCarModelId(), aItem.getCustomerCategoryId());

					BCcValueLevelEO valueLevelEO = valueLevelMap.get(valueLevelKey);
					BCcPromoteActionBudgetPlanItemEO promoteActionBudgetPlanItemEO = promoteActionBudgetPlanItemMap.get(valueLevelKey);

					// update budget actual item EO
					BCcPromoteActionBudgetActualItemEO promoteActionBudgetActualItemEO = promoteActionBudgetActualItemMap.remove(valueLevelKey);
					if (promoteActionBudgetActualItemEO == null) {
						promoteActionBudgetActualItemEO = new BCcPromoteActionBudgetActualItemEO();
						promoteActionBudgetActualItemEO.setValueLevel(valueLevelEO);
						promoteActionBudgetActualItemEO.setPromoteActionSection(promoteActionSectionEO);
					}

					BigDecimal actualAverageUpe = resolveAverageValue(aItem.getActualUpeSum(), aItem.getActualCarCount());

					promoteActionBudgetActualItemEO.setActualAmount(aItem.getActualAmount());
					promoteActionBudgetActualItemEO.setActualVolumeValue(aItem.getActualVolumeValue());
					promoteActionBudgetActualItemEO.setActualCarCount(aItem.getActualCarCount());
					promoteActionBudgetActualItemEO.setActualAmountPerCar(resolveAverageValue(aItem.getActualAmount(), aItem.getActualCarCount()));
					promoteActionBudgetActualItemEO.setActualUpe(actualAverageUpe);

					promoteActionBudgetActualItemEO.setForecastAmount(aItem.getForecastAmount());
					promoteActionBudgetActualItemEO.setForecastCarCount(aItem.getForecastCarCount());
					promoteActionBudgetActualItemEO.setForecastAmountPerCar(resolveAverageValue(
							aItem.getForecastAmount(),
							aItem.getForecastCarCount()));
					promoteActionBudgetActualItemEO.setForecastUpe(resolveAverageValue(aItem.getForecastUpeSum(), aItem.getForecastCarCount()));

					promoteActionBudgetActualItemEO.setTotalAmount(aItem.getTotalAmount());
					promoteActionBudgetActualItemEO.setTotalCarCount(aItem.getTotalCarCount());
					promoteActionBudgetActualItemEO.setTotalAmountPerCar(resolveAverageValue(aItem.getTotalAmount(), aItem.getTotalCarCount()));
					promoteActionBudgetActualItemEO.setTotalUpe(resolveAverageValue(aItem.getTotalUpeSum(), aItem.getTotalCarCount()));

					promoteActionBudgetActualItemEO.setForecastWithoutPrognosisPlannedCarCount(
							aItem.getForecastWithoutPrognosisPlannedCarCount());
					promoteActionBudgetActualItemEO.setForecastWithoutPrognosisForecastAmount(
							aItem.getForecastWithoutPrognosisForecastAmount());

					promoteActionBudgetActualItemEO.setForecastWithPrognosisPlannedCarCount(
							aItem.getForecastWithPrognosisPlannedCarCount());
					promoteActionBudgetActualItemEO.setForecastWithPrognosisActualCarCount(
							aItem.getForecastWithPrognosisActualCarCount());
					promoteActionBudgetActualItemEO.setForecastWithPrognosisActualAmount(
							aItem.getForecastWithPrognosisActualAmount());
					promoteActionBudgetActualItemEO.setForecastWithPrognosisForecastAmount(
							aItem.getForecastWithPrognosisForecastAmount());

					if (promoteActionBudgetActualItemEO.getPromoteActionBudgetActualItemId() == null) {
						promoteActionDAO.insertPromoteActionBudgetActualItem(promoteActionBudgetActualItemEO);
					}

					BCcMonthYear actualDataReferenceMonthYear = BCsDateTimeUtils.createMonthYearOfDate(
							aPromoteActionVersionEO.getActualDataReferenceDate(),
							LocaleContextHolder.getTimeZone(),
							LocaleContextHolder.getLocale());
					BCcMonthYear validSinceMonthYear = BCsDateTimeUtils.createMonthYearOfDate(
							aPromoteActionVersionEO.getValidSince(),
							LocaleContextHolder.getTimeZone(),
							LocaleContextHolder.getLocale());

					BCnPlanningMonth referenceMonth = BCnPlanningMonth.findMonth(actualDataReferenceMonthYear.getMonth() - 1);

					/* HPTASK roman.kunovsky 09.04.2023 10:06 - overit, jestli promoteActionBudgetPlanItemEO je NULL jen v testu; muze to nastat i v realu? */
					BigDecimal totalVolumeValueRate =
							promoteActionBudgetPlanItemEO == null ? null : promoteActionBudgetPlanItemEO.getTotalVolumeValueRate();
					BigDecimal upe = promoteActionBudgetPlanItemEO == null ? null : promoteActionBudgetPlanItemEO.getUpe();
					BigDecimal plannedBudgetPerCar =
							promoteActionBudgetPlanItemEO == null ? null : promoteActionBudgetPlanItemEO.getPlannedBudgetPerCar();

					long elapsedDaysCount = BCsCommonUtils.daysCountBetween(
							aPromoteActionVersionEO.getValidSince(),
							aPromoteActionVersionEO.getActualDataReferenceDate());

					BigDecimal averageDailyCarCount = BCsCommonUtils.divideBigDecimals(
							BigDecimal.valueOf(aItem.getActualCarCount()),
							(int) elapsedDaysCount,
							2);

					// update analysis item EO
					for (Map.Entry<BCnPlanningMonth, BCcPromoteActionAnalysisItemMonthlyData> monthlyDataEntry : aItem.getMonthlyDataMap().entrySet()) {
						BCnPlanningMonth month = monthlyDataEntry.getKey();
						BCcPromoteActionAnalysisItemMonthlyData promoteActionAnalysisItemMonthlyData = monthlyDataEntry.getValue();

						BCcPromoteActionAnalysisItemEO promoteActionAnalysisItemEO = promoteActionAnalysisItemMap.remove(Pair.of(valueLevelKey, month));
						if (promoteActionAnalysisItemEO == null) {
							promoteActionAnalysisItemEO = new BCcPromoteActionAnalysisItemEO();
							promoteActionAnalysisItemEO.setValueLevel(valueLevelEO);
							promoteActionAnalysisItemEO.setPromoteActionSection(promoteActionSectionEO);
							promoteActionAnalysisItemEO.setMonth(month);
						}

						BigDecimal forecastUnits;

						if (validSinceMonthYear.getYear().compareTo(actualDataReferenceMonthYear.getYear()) < 0) {
							forecastUnits = BigDecimal.valueOf(promoteActionAnalysisItemMonthlyData.getActualCarCount());
						}
						else if (validSinceMonthYear.getYear().compareTo(actualDataReferenceMonthYear.getYear()) == 0) {
							if (month.getArrayIndex() < referenceMonth.getArrayIndex()) {
								forecastUnits = BigDecimal.valueOf(promoteActionAnalysisItemMonthlyData.getActualCarCount());
							}
							else if (month.getArrayIndex() == referenceMonth.getArrayIndex()) {
								Integer actualCarCount = promoteActionAnalysisItemMonthlyData.getActualCarCount();

								long remainingDaysCount = BCsCommonUtils.daysCountBetween(
										BCsCommonUtils.normalizeValidSince(aPromoteActionVersionEO.getActualDataReferenceDate()),
										BCsCommonUtils.resolveMinValue(aPromoteActionVersionEO.getValidUntil(), BCsDateTimeUtils.resolveEndOfMonth(
												aPromoteActionVersionEO.getActualDataReferenceDate(),
												LocaleContextHolder.getTimeZone(),
												LocaleContextHolder.getLocale()))) + 1;

								BigDecimal forecastCarCount = BCsCommonUtils.multiplyBigDecimals(averageDailyCarCount, (int) remainingDaysCount, 2);
								forecastUnits = BCsCommonUtils.sumBigDecimals(BigDecimal.valueOf(actualCarCount), forecastCarCount);
							}
							else {
								BCcMonthYear currentMonthYear = new BCcMonthYear();
								currentMonthYear.setMonth(month.getMonthNumber());
								currentMonthYear.setYear(actualDataReferenceMonthYear.getYear());

								Date monthReferenceDate = BCsDateTimeUtils.convertMonthYearToDate(
										currentMonthYear,
										LocaleContextHolder.getTimeZone(),
										LocaleContextHolder.getLocale());

								long remainingDaysCount = BCsCommonUtils.daysCountBetween(
										BCsCommonUtils.resolveMaxValue(aPromoteActionVersionEO.getValidSince(), BCsDateTimeUtils.resolveStartOfMonth(
												monthReferenceDate,
												LocaleContextHolder.getTimeZone(),
												LocaleContextHolder.getLocale())),
										BCsCommonUtils.resolveMinValue(aPromoteActionVersionEO.getValidUntil(), BCsDateTimeUtils.resolveEndOfMonth(
												monthReferenceDate,
												LocaleContextHolder.getTimeZone(),
												LocaleContextHolder.getLocale()))) + 1;

								BigDecimal forecastCarCount = BCsCommonUtils.multiplyBigDecimals(averageDailyCarCount, (int) remainingDaysCount, 2);
								forecastUnits = BCsCommonUtils.coalesce(forecastCarCount, BigDecimal.ZERO);
							}
						}
						else {
							forecastUnits = BigDecimal.ZERO;
						}

						Integer totalVolumeValue = BCsCommonUtils.coalesce(promoteActionAnalysisItemMonthlyData.getTotalVolumeValue(), 0);

						promoteActionAnalysisItemEO.setPlannedUnits(BCsCommonUtils.multiplyBigDecimals(
								BigDecimal.valueOf(totalVolumeValue),
								totalVolumeValueRate,
								PROMOTE_ACTION_ANALYSIS_VALUE_SCALE,
								true));
						promoteActionAnalysisItemEO.setForecastUnits(forecastUnits);
						promoteActionAnalysisItemEO.setActualUnits(BigDecimal.valueOf(promoteActionAnalysisItemMonthlyData.getActualCarCount()));

						promoteActionAnalysisItemEO.setPlannedUpe(upe);
						promoteActionAnalysisItemEO.setForecastUpe(actualAverageUpe);
						promoteActionAnalysisItemEO.setActualUpe(null);

						promoteActionAnalysisItemEO.setPlannedAmountPerUnit(plannedBudgetPerCar);
						promoteActionAnalysisItemEO.setForecastAmountPerUnit(promoteActionBudgetActualItemEO.getActualAmountPerCar());
						promoteActionAnalysisItemEO.setActualAmountPerUnit(promoteActionBudgetActualItemEO.getActualAmountPerCar());

						promoteActionAnalysisItemEO.setPlannedAmount(
								BCsCommonUtils.multiplyBigDecimals(
										promoteActionAnalysisItemEO.getPlannedUnits(),
										promoteActionAnalysisItemEO.getPlannedAmountPerUnit(),
										PROMOTE_ACTION_ANALYSIS_VALUE_SCALE,
										false));
						promoteActionAnalysisItemEO.setForecastAmount(
								BCsCommonUtils.multiplyBigDecimals(
										promoteActionAnalysisItemEO.getForecastUnits(),
										promoteActionAnalysisItemEO.getForecastAmountPerUnit(),
										PROMOTE_ACTION_ANALYSIS_VALUE_SCALE,
										false));
						promoteActionAnalysisItemEO.setActualAmount(
								BCsCommonUtils.multiplyBigDecimals(
										promoteActionAnalysisItemEO.getActualUnits(),
										promoteActionAnalysisItemEO.getActualAmountPerUnit(),
										PROMOTE_ACTION_ANALYSIS_VALUE_SCALE,
										false));

						if (promoteActionAnalysisItemEO.getPromoteActionAnalysisItemId() == null) {
							promoteActionDAO.insertPromoteActionAnalysisItem(promoteActionAnalysisItemEO);
						}
					}

				});

		for (BCcPromoteActionBudgetActualItemEO promoteActionBudgetActualItemEO : promoteActionBudgetActualItemMap.values()) {
			promoteActionDAO.deletePromoteActionBudgetActualItem(promoteActionBudgetActualItemEO);
		}

		for (BCcPromoteActionAnalysisItemEO promoteActionAnalysisItemEO : promoteActionAnalysisItemMap.values()) {
			promoteActionDAO.deletePromoteActionAnalysisItem(promoteActionAnalysisItemEO);
		}
	}

	private Map<BCcValueLevelKey, BCcValueLevelEO> resolveValueLevelMap(
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO,
			Set<BCcDataId> aCarModelIdSet) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		List<BCcDataId> customerCategoryIdList = customerDAO.getEffectiveCustomerCategoryStructureIdList(aCustomerCategoryStructureEO.getCustomerCategoryStructureId());
		List<BCcValueLevelEO> valueLevelList = planningDAO.getValueLevelList(
				aCarModelIdSet,
				customerCategoryIdList,
				true,
				true);

		Map<BCcValueLevelKey, BCcValueLevelEO> valueLevelMap = valueLevelList.stream()
				.collect(Collectors.toMap(BCcValueLevelKey::new, vl -> vl));

		return valueLevelMap;
	}

	protected BCcExternalVkfCarDateRestrictions resolveCarDateRestrictions(BCcPromoteActionVersionEO aPromoteActionVersionEO) {
		return resolveCarDateRestrictions(
				aPromoteActionVersionEO,
				aPromoteActionVersionEO.getValidSince(),
				aPromoteActionVersionEO.getValidUntil());
	}

	protected BCcExternalVkfCarDateRestrictions resolveCarDateRestrictions(
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			Date aValidSince,
			Date aValidUntil) {

		BCcPromoteActionEO promoteActionEO = aPromoteActionVersionEO.getPromoteAction();

		BCcExternalVkfCarDateRestrictions promoteActionDateRestrictions = BCcExternalVkfCarDateRestrictions.of(
				promoteActionEO.getDataSourceType(),
				aValidSince,
				aValidUntil);
		return promoteActionDateRestrictions;
	}

	protected BCcExternalVkfCarDateRestrictions resolveDateRestrictionsIntersection(
			BCcExternalVkfCarDateRestrictions aCarDateRestrictions1,
			BCcExternalVkfCarDateRestrictions aCarDateRestrictions2) {

		Date akStartDate = resolveMoreSpecificValidSince(aCarDateRestrictions1.getAkStartDate(), aCarDateRestrictions2.getAkStartDate());
		Date akEndDate = resolveMoreSpecificValidUntil(aCarDateRestrictions1.getAkEndDate(), aCarDateRestrictions2.getAkEndDate());

		Date aeStartDate = resolveMoreSpecificValidSince(aCarDateRestrictions1.getAeStartDate(), aCarDateRestrictions2.getAeStartDate());
		Date aeEndDate = resolveMoreSpecificValidUntil(aCarDateRestrictions1.getAeEndDate(), aCarDateRestrictions2.getAeEndDate());

		Date invoiceStartDate = resolveMoreSpecificValidSince(
				aCarDateRestrictions1.getInvoiceStartDate(),
				aCarDateRestrictions2.getInvoiceStartDate());
		Date invoiceEndDate = resolveMoreSpecificValidUntil(
				aCarDateRestrictions1.getInvoiceEndDate(),
				aCarDateRestrictions2.getInvoiceEndDate());

		return BCcExternalVkfCarDateRestrictions.of(akStartDate, akEndDate, aeStartDate, aeEndDate, invoiceStartDate, invoiceEndDate);
	}

	private Date resolveMoreSpecificValidSince(Date aValidSince1, Date aValidSince2) {
		if (aValidSince1 == null) {
			return aValidSince2;
		}
		else {
			return aValidSince1.after(aValidSince2)
					? aValidSince1
					: aValidSince2;
		}
	}

	private Date resolveMoreSpecificValidUntil(Date aValidUntil1, Date aValidUntil2) {
		if (aValidUntil1 == null) {
			return aValidUntil2;
		}
		else {
			return aValidUntil1.before(aValidUntil2)
					? aValidUntil1
					: aValidUntil2;
		}
	}

	protected Date normalizeValidSince(Date aValidSince, Integer aDayOffset) {
		if (aValidSince == null) {
			return null;
		}

		return BCsCommonUtils.normalizeValidSince(aValidSince, aDayOffset);
	}

	protected Date normalizeValidUntil(Date aValidUntil, Integer aDayOffset) {
		if (aValidUntil == null) {
			return null;
		}

		return BCsCommonUtils.normalizeValidUntil(aValidUntil, aDayOffset);
	}

	protected List<BCnPlanningMonth> resolveMonthList(Date aStartDate, Date aEndDate) {
		BCcMonthYear startMonthYear = BCsDateTimeUtils.createMonthYearOfDate(
				aStartDate,
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
		BCcMonthYear endMonthYear = BCsDateTimeUtils.createMonthYearOfDate(
				aEndDate,
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());

		return Arrays.stream(BCnPlanningMonth.values(), startMonthYear.getMonth() - 1, endMonthYear.getMonth())
				.collect(Collectors.toList());
	}

	protected abstract Set<BCcDataId> resolveExternalActionIdSet(BCcPromoteActionVersionEO aPromoteActionVersionEO);

	protected abstract BCcPromoteActionAnalysisItemData resolvePromoteActionAnalysisData(
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			Set<BCcDataId> aExternalActionIdSet,
			BCcPromoteActionBudgetPlanItemEO aPromoteActionBudgetPlanItemEO,
			BCcDataId aCarModelId,
			BCcDataId aCustomerCategoryId,
			Set<String> aCustomerCategoryCodeSet,
			Set<String> aNadinActionCodeSet,
			BCcExternalVkfCarDateRestrictions aCarDateRestrictions);

	protected BCcPromoteActionAnalysisItemData fillPromoteActionAnalysisItemData(
			BCcPromoteActionAnalysisItemData aPromoteActionBudgetActualItemData,
			BCcDataId aCarModelId,
			BCcDataId aCustomerCategoryId,
			BigDecimal aElapsedPeriodPortion,
			BigDecimal aTotalVolumeValueRate,
			Long aActualVolumeValue,
			Long aActualCarCount,
			BigDecimal aActualAmount,
			Long aActualUpeCount,
			BigDecimal aActualUpeSum,
			BigDecimal aPlannedUpe,
			Long aForecastCarCount,
			BigDecimal aForecastAmount,
			BigDecimal aForecastUpeSum,
			Map<BCnPlanningMonth, BCcPromoteActionAnalysisItemMonthlyData> aMonthlyDataMap) {

		BigDecimal totalVolumeValueRate = BCsCommonUtils.coalesce(aTotalVolumeValueRate, BigDecimal.ZERO);
		Integer actualVolumeValue = BCsCommonUtils.coalesce(aActualVolumeValue, 0L).intValue();
		Integer actualCarCount = BCsCommonUtils.coalesce(aActualCarCount, 0L).intValue();
		Integer forecastCarCount = BCsCommonUtils.coalesce(aForecastCarCount, 0L).intValue();

		if (BCsObjectUtils.objectsEqual(actualVolumeValue, 0) && actualCarCount > 0) {
			/* Correction recommended by Axel - 27.4.2023 */
			actualVolumeValue = 1;
		}

		BigDecimal forecastAmount = BCsCommonUtils.coalesce(aForecastAmount, BigDecimal.ZERO);
		BigDecimal actualAmount = BCsCommonUtils.coalesce(aActualAmount, BigDecimal.ZERO);
		BigDecimal plannedUpe = BCsCommonUtils.coalesce(aPlannedUpe, BigDecimal.ZERO);

		Integer actualUpeCount = BCsCommonUtils.coalesce(aActualUpeCount, 0L).intValue();

		BigDecimal actualUpeSum = aActualUpeSum;
		if (actualCarCount > actualUpeCount) {
			int delta = actualCarCount - actualUpeCount;
			BigDecimal nullActualUpeCount = BigDecimal.valueOf(delta);
			actualUpeSum = BCsCommonUtils.sumBigDecimals(actualUpeSum, plannedUpe.multiply(nullActualUpeCount));
		}

		Integer totalCount = BCsCommonUtils.sumIntegers(actualCarCount, forecastCarCount);
		BigDecimal totalAmount = BCsCommonUtils.sumBigDecimals(actualAmount, forecastAmount);
		BigDecimal totalUpeSum = BCsCommonUtils.sumBigDecimals(actualUpeSum, aForecastUpeSum);

		BigDecimal actualAmountPerCar = resolveAverageValue(actualAmount, actualCarCount);
		if (actualAmountPerCar == null) {
			actualAmountPerCar = BigDecimal.ZERO;
		}

		BigDecimal actualVolumeValueRate = actualVolumeValue.equals(0)
				? BigDecimal.ZERO
				: BCsCommonUtils.divideIntegersAsPercentage(actualCarCount, actualVolumeValue);

		Integer forecastWithoutPrognosisPlannedCarCount =
				totalVolumeValueRate.multiply(BigDecimal.valueOf(actualVolumeValue))
						.divide(BigDecimal.valueOf(100), 0, RoundingMode.HALF_UP).intValue();

		BigDecimal forecastWithoutPrognosisForecastAmount =
				actualAmountPerCar.multiply(BigDecimal.valueOf(actualVolumeValue))
						.multiply(totalVolumeValueRate)
						.divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
		int forecastWithPrognosisCarCount = BCsPromoteActionUtils.calculateForecastWithPrognosisCarCount(
				aElapsedPeriodPortion,
				actualVolumeValue);

		BigDecimal forecastWithPrognosisForecastAmount;
		if (aElapsedPeriodPortion == null || aElapsedPeriodPortion.equals(BigDecimal.ZERO)) {
			forecastWithPrognosisForecastAmount = BigDecimal.ZERO;
		}
		else {
			forecastWithPrognosisForecastAmount = BigDecimal.valueOf(forecastWithPrognosisCarCount)
					.multiply(actualAmountPerCar)
					.multiply(totalVolumeValueRate)
					.divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
		}

		aPromoteActionBudgetActualItemData.setCarModelId(aCarModelId);
		aPromoteActionBudgetActualItemData.setCustomerCategoryId(aCustomerCategoryId);

		aPromoteActionBudgetActualItemData.setActualVolumeValue(actualVolumeValue);
		aPromoteActionBudgetActualItemData.setActualAmount(actualAmount);
		aPromoteActionBudgetActualItemData.setActualCarCount(actualCarCount);
		aPromoteActionBudgetActualItemData.setActualUpeSum(actualUpeSum);

		aPromoteActionBudgetActualItemData.setForecastAmount(forecastAmount);
		aPromoteActionBudgetActualItemData.setForecastCarCount(forecastCarCount);
		aPromoteActionBudgetActualItemData.setForecastUpeSum(aForecastUpeSum);

		aPromoteActionBudgetActualItemData.setTotalCarCount(totalCount);
		aPromoteActionBudgetActualItemData.setTotalAmount(totalAmount);
		aPromoteActionBudgetActualItemData.setTotalUpeSum(totalUpeSum);

		aPromoteActionBudgetActualItemData.setForecastWithoutPrognosisPlannedCarCount(
				forecastWithoutPrognosisPlannedCarCount);
		aPromoteActionBudgetActualItemData.setForecastWithoutPrognosisForecastAmount(
				forecastWithoutPrognosisForecastAmount);

		aPromoteActionBudgetActualItemData.setForecastWithPrognosisPlannedCarCount(
				BCsPromoteActionUtils.calculateForecastWithPrognosisPlannedCarCount(
						aTotalVolumeValueRate,
						forecastWithPrognosisCarCount));
		aPromoteActionBudgetActualItemData.setForecastWithPrognosisActualCarCount(
				BCsPromoteActionUtils.calculateForecastWithPrognosisActualCarCount(
						actualVolumeValueRate,
						forecastWithPrognosisCarCount));
		aPromoteActionBudgetActualItemData.setForecastWithPrognosisForecastAmount(
				forecastWithPrognosisForecastAmount);
		aPromoteActionBudgetActualItemData.setForecastWithPrognosisActualAmount(
				BCsPromoteActionUtils.calculateForecastWithPrognosisActualAmount(
						aElapsedPeriodPortion,
						actualVolumeValue,
						forecastWithPrognosisCarCount,
						actualAmount));

		aPromoteActionBudgetActualItemData.setMonthlyDataMap(aMonthlyDataMap);

		return aPromoteActionBudgetActualItemData;
	}

	protected BCcPromoteActionAnalysisItemMonthlyData fillPromoteActionAnalysisItemMonthlyData(
			BCcPromoteActionAnalysisItemMonthlyData aPromoteActionAnalysisItemMonthlyData,
			Integer aTotalVolumeValue,
			Integer aActualCarCount) {

		aPromoteActionAnalysisItemMonthlyData.setTotalVolumeValue(aTotalVolumeValue);
		aPromoteActionAnalysisItemMonthlyData.setActualCarCount(aActualCarCount);

		return aPromoteActionAnalysisItemMonthlyData;
	}

	private BigDecimal resolveAverageValue(BigDecimal aValue, Integer aCarCount) {
		if (aValue == null || aCarCount == null || aCarCount == 0) {
			return null;
		}

		return aValue.divide(BigDecimal.valueOf(aCarCount), RoundingMode.HALF_UP);
	}

	protected static final class BCcValueLevelKey {

		private final BCcDataId carModelId;

		private final BCcDataId customerCategoryId;

		private BCcValueLevelKey(BCcDataId aCarModelId, BCcDataId aCustomerCategoryId) {
			carModelId = aCarModelId;
			customerCategoryId = aCustomerCategoryId;
		}

		private BCcValueLevelKey(BCcValueLevelEO aValueLevelEO) {
			carModelId = aValueLevelEO.getCarModel() == null ? null : aValueLevelEO.getCarModel().getCarModelId();
			customerCategoryId = aValueLevelEO.getCustomerCategory() == null ? null : aValueLevelEO.getCustomerCategory().getCustomerCategoryId();
		}

		/**
		 * @return the carModelId
		 */
		public BCcDataId getCarModelId() {
			return carModelId;
		}

		/**
		 * @return the customerCategoryId
		 */
		public BCcDataId getCustomerCategoryId() {
			return customerCategoryId;
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}
			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}
			BCcValueLevelKey that = (BCcValueLevelKey) aO;
			return Objects.equals(carModelId, that.carModelId)
					&& Objects.equals(customerCategoryId, that.customerCategoryId);
		}

		@Override
		public int hashCode() {
			return Objects.hash(carModelId, customerCategoryId);
		}
	}

	protected static final class BCcPromoteActionAnalysisItemData implements BCiCommonValueLevelData {

		private BCcDataId customerCategoryId;

		private BCcDataId carModelId;

		private Integer actualVolumeValue;

		private Integer actualCarCount;

		private BigDecimal actualAmount;

		private BigDecimal actualUpeSum;

		private Integer forecastCarCount;

		private BigDecimal forecastAmount;

		private BigDecimal forecastUpeSum;

		private Integer totalCarCount;

		private BigDecimal totalAmount;

		private BigDecimal totalUpeSum;

		private Integer forecastWithoutPrognosisPlannedCarCount;

		private BigDecimal forecastWithoutPrognosisForecastAmount;

		private BigDecimal forecastWithPrognosisPlannedCarCount;

		private BigDecimal forecastWithPrognosisActualCarCount;

		private BigDecimal forecastWithPrognosisActualAmount;

		private BigDecimal forecastWithPrognosisForecastAmount;

		private Map<BCnPlanningMonth, BCcPromoteActionAnalysisItemMonthlyData> monthlyDataMap = new HashMap<>();

		public BCcPromoteActionAnalysisItemData() {
		}

		/**
		 * @return the customerCategoryId
		 */
		@Override
		public BCcDataId getCustomerCategoryId() {
			return customerCategoryId;
		}

		/**
		 * @param aCustomerCategoryId the customerCategoryId
		 */
		@Override
		public void setCustomerCategoryId(BCcDataId aCustomerCategoryId) {
			customerCategoryId = aCustomerCategoryId;
		}

		/**
		 * @return the carModelId
		 */
		@Override
		public BCcDataId getCarModelId() {
			return carModelId;
		}

		/**
		 * @param aCarModelId the carModelId
		 */
		@Override
		public void setCarModelId(BCcDataId aCarModelId) {
			carModelId = aCarModelId;
		}

		/**
		 * @return the aActualVolumeValue
		 */
		public Integer getActualVolumeValue() {
			return actualVolumeValue;
		}

		/**
		 * @param aActualVolumeValue the aActualVolumeValue
		 */
		public void setActualVolumeValue(Integer aActualVolumeValue) {
			actualVolumeValue = aActualVolumeValue;
		}

		/**
		 * @return the aActualCarCount
		 */
		public Integer getActualCarCount() {
			return actualCarCount;
		}

		/**
		 * @param aActualCarCount the aActualCarCount
		 */
		public void setActualCarCount(Integer aActualCarCount) {
			actualCarCount = aActualCarCount;
		}

		/**
		 * @return the aActualAmount
		 */
		public BigDecimal getActualAmount() {
			return actualAmount;
		}

		/**
		 * @param aActualAmount the aActualAmount
		 */
		public void setActualAmount(BigDecimal aActualAmount) {
			actualAmount = aActualAmount;
		}

		/**
		 * @return actual upe
		 */
		public BigDecimal getActualUpeSum() {
			return actualUpeSum;
		}

		/**
		 * @param aActualUpeSum actual upe
		 */
		public void setActualUpeSum(BigDecimal aActualUpeSum) {
			actualUpeSum = aActualUpeSum;
		}

		/**
		 * @return the forecastCarCount
		 */
		public Integer getForecastCarCount() {
			return forecastCarCount;
		}

		/**
		 * @param aForecastCarCount the forecastCarCount
		 */
		public void setForecastCarCount(Integer aForecastCarCount) {
			forecastCarCount = aForecastCarCount;
		}

		/**
		 * @return the forecastAmount
		 */
		public BigDecimal getForecastAmount() {
			return forecastAmount;
		}

		/**
		 * @param aForecastAmount the forecastAmount
		 */
		public void setForecastAmount(BigDecimal aForecastAmount) {
			forecastAmount = aForecastAmount;
		}

		/**
		 * @return forecast upe
		 */
		public BigDecimal getForecastUpeSum() {
			return forecastUpeSum;
		}

		/**
		 * @param aForecastUpeSum forecast upe
		 */
		public void setForecastUpeSum(BigDecimal aForecastUpeSum) {
			forecastUpeSum = aForecastUpeSum;
		}

		/**
		 * @return the totalCarCount
		 */
		public Integer getTotalCarCount() {
			return totalCarCount;
		}

		/**
		 * @param aTotalCarCount the totalCarCount
		 */
		public void setTotalCarCount(Integer aTotalCarCount) {
			totalCarCount = aTotalCarCount;
		}

		/**
		 * @return the totalAmount
		 */
		public BigDecimal getTotalAmount() {
			return totalAmount;
		}

		/**
		 * @param aTotalAmount the totalAmount
		 */
		public void setTotalAmount(BigDecimal aTotalAmount) {
			totalAmount = aTotalAmount;
		}

		/**
		 * @return total upe
		 */
		public BigDecimal getTotalUpeSum() {
			return totalUpeSum;
		}

		/**
		 * @param aTotalUpeSum total upe
		 */
		public void setTotalUpeSum(BigDecimal aTotalUpeSum) {
			totalUpeSum = aTotalUpeSum;
		}

		/**
		 * @return the forecastWithoutPrognosisPlannedCarCount
		 */
		public Integer getForecastWithoutPrognosisPlannedCarCount() {
			return forecastWithoutPrognosisPlannedCarCount;
		}

		/**
		 * @param aForecastWithoutPrognosisPlannedCarCount the forecastWithoutPrognosisPlannedCarCount
		 */
		public void setForecastWithoutPrognosisPlannedCarCount(Integer aForecastWithoutPrognosisPlannedCarCount) {
			forecastWithoutPrognosisPlannedCarCount = aForecastWithoutPrognosisPlannedCarCount;
		}

		/**
		 * @return the forecastWithoutPrognosisForecastAmount
		 */
		public BigDecimal getForecastWithoutPrognosisForecastAmount() {
			return forecastWithoutPrognosisForecastAmount;
		}

		/**
		 * @param aForecastWithoutPrognosisForecastAmount the forecastWithoutPrognosisForecastAmount
		 */
		public void setForecastWithoutPrognosisForecastAmount(BigDecimal aForecastWithoutPrognosisForecastAmount) {
			forecastWithoutPrognosisForecastAmount = aForecastWithoutPrognosisForecastAmount;
		}

		/**
		 * @return the forecastWithPrognosisPlannedCarCount
		 */
		public BigDecimal getForecastWithPrognosisPlannedCarCount() {
			return forecastWithPrognosisPlannedCarCount;
		}

		/**
		 * @param aForecastWithPrognosisPlannedCarCount the forecastWithPrognosisPlannedCarCount
		 */
		public void setForecastWithPrognosisPlannedCarCount(BigDecimal aForecastWithPrognosisPlannedCarCount) {
			forecastWithPrognosisPlannedCarCount = aForecastWithPrognosisPlannedCarCount;
		}

		/**
		 * @return the forecastWithPrognosisActualCarCount
		 */
		public BigDecimal getForecastWithPrognosisActualCarCount() {
			return forecastWithPrognosisActualCarCount;
		}

		/**
		 * @param aForecastWithPrognosisActualCarCount the forecastWithPrognosisActualCarCount
		 */
		public void setForecastWithPrognosisActualCarCount(BigDecimal aForecastWithPrognosisActualCarCount) {
			forecastWithPrognosisActualCarCount = aForecastWithPrognosisActualCarCount;
		}

		/**
		 * @return the forecastWithPrognosisActualAmount
		 */
		public BigDecimal getForecastWithPrognosisActualAmount() {
			return forecastWithPrognosisActualAmount;
		}

		/**
		 * @param aForecastWithPrognosisActualAmount the forecastWithPrognosisActualAmount
		 */
		public void setForecastWithPrognosisActualAmount(BigDecimal aForecastWithPrognosisActualAmount) {
			forecastWithPrognosisActualAmount = aForecastWithPrognosisActualAmount;
		}

		/**
		 * @return the forecastWithPrognosisForecastAmount
		 */
		public BigDecimal getForecastWithPrognosisForecastAmount() {
			return forecastWithPrognosisForecastAmount;
		}

		/**
		 * @param aForecastWithPrognosisForecastAmount the forecastWithPrognosisForecastAmount
		 */
		public void setForecastWithPrognosisForecastAmount(BigDecimal aForecastWithPrognosisForecastAmount) {
			forecastWithPrognosisForecastAmount = aForecastWithPrognosisForecastAmount;
		}

		/**
		 * @return the monthlyDataMap
		 */
		public Map<BCnPlanningMonth, BCcPromoteActionAnalysisItemMonthlyData> getMonthlyDataMap() {
			return monthlyDataMap;
		}

		/**
		 * @param aMonthlyDataMap the monthlyDataMap
		 */
		public void setMonthlyDataMap(Map<BCnPlanningMonth, BCcPromoteActionAnalysisItemMonthlyData> aMonthlyDataMap) {
			monthlyDataMap = aMonthlyDataMap;
		}
	}

	protected static final class BCcPromoteActionAnalysisItemMonthlyData {

		private Integer totalVolumeValue;

		private Integer actualCarCount;

		public BCcPromoteActionAnalysisItemMonthlyData() {
		}

		/**
		 * @return the totalVolumeValue
		 */
		public Integer getTotalVolumeValue() {
			return totalVolumeValue;
		}

		/**
		 * @param aTotalVolumeValue the totalVolumeValue
		 */
		public void setTotalVolumeValue(Integer aTotalVolumeValue) {
			totalVolumeValue = aTotalVolumeValue;
		}

		/**
		 * @return the actualCarCount
		 */
		public Integer getActualCarCount() {
			return actualCarCount;
		}

		/**
		 * @param aActualCarCount the actualCarCount
		 */
		public void setActualCarCount(Integer aActualCarCount) {
			actualCarCount = aActualCarCount;
		}
	}

}
