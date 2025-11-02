package com.bcpraha.prj.sdbp.bl.facade.budget.analysis;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import javax.annotation.PostConstruct;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisGroupingType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisKpiType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisMonetaryBasisType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiCustomerCategoryInfo;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnValueContextType;
import com.bcpraha.prj.sdbp.bl.core.customer.BCiCustomerCategoryCoreService;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCcgdBudgetAnalysisChartValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCcgdBudgetAnalysisDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisChartValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCigdBudgetAnalysisChartValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCnBudgetAnalysisTargetType;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetCarModelContextEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetCustomerCategoryContextEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeBudgetGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;

/**
 * <p>
 * Title: {@link BCcBudgetAnalysisDataResolver}
 * </p>
 * <p>
 * Description: Budget analysis data resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.05.2021 10:30
 */
@Component
public class BCcBudgetAnalysisDataResolver extends BCcCommonTOResolver implements BCiBudgetAnalysisDataResolver, ApplicationContextAware {

	@Autowired
	private BCiCustomerCategoryCoreService customerCategoryCoreService;

	@Autowired
	private BCcBudgetAnalysisTOHelper budgetAnalysisTOHelper;

	private ApplicationContext applicationContext;

	private Map<BCnBudgetAnalysisMonetaryBasisType, BCiBudgetAnalysisCalculator> calculatorMap;

	/**
	 * Initializes the external system provider
	 */
	@PostConstruct
	protected void initialize() {
		calculatorMap = new HashMap<>();
		calculatorMap.put(
				BCnBudgetAnalysisMonetaryBasisType.BASELINE_BUDGET,
				applicationContext.getBean(BCcBaselineBudgetDataCalculator.class));
		calculatorMap.put(
				BCnBudgetAnalysisMonetaryBasisType.PROMOTE_ACTION_PLAN,
				applicationContext.getBean(BCcPromoteActionPlannedDataCalculator.class));
		calculatorMap.put(
				BCnBudgetAnalysisMonetaryBasisType.PROMOTE_ACTION_ACTUAL,
				applicationContext.getBean(BCcPromoteActionActualDataCalculator.class));
		calculatorMap.put(
				BCnBudgetAnalysisMonetaryBasisType.PROMOTE_ACTION_ACTUAL_AND_FORECAST,
				applicationContext.getBean(BCcPromoteActionTotalDataCalculator.class));
		calculatorMap.put(
				BCnBudgetAnalysisMonetaryBasisType.PENETRATION_PERCENTAGE,
				applicationContext.getBean(BCcPenetrationPercentageDataCalculator.class));

	}

	@Override
	public BCiBudgetAnalysisDataOTO resolveBudgetAnalysisData(
			BCnBudgetAnalysisGroupingType aGroupingType,
			BCnBudgetAnalysisKpiType aKpiType,
			BCcCarModelSetEO aCarModelSetEO,
			BCnCarBrand aCarBrand,
			Date aValidSince,
			Date aValidUntil,
			BCnBudgetAnalysisMonetaryBasisType aSourceMonetaryBasisType,
			BCcBaselineBudgetEO aSourceBaselineBudgetEO,
			BCnDataSourceType aSourceDataSourceType,
			BCcPlanningInstrumentVersionEO aSourceVolumeBasisVersionEO,
			BigDecimal aSourcePenetrationPercentage, BCnBudgetAnalysisMonetaryBasisType aTargetMonetaryBasisType,
			BCcBaselineBudgetEO aTargetBaselineBudgetEO,
			BCcPlanningInstrumentVersionEO aTargetVolumeBasisVersionEO,
			BCnDataSourceType aTargetDataSourceType,
			BigDecimal aTargetPenetrationPercentage,
			List<BCcPromoteActionTypeBudgetGroupEO> aPromoteActionTypeBudgetGroupList,
			List<BCcPromoteActionVersionEO> aPromoteActionVersionList,
			List<BCcDataId> aCarModelIdList,
			List<BCcDataId> aCustomerCategoryIdList) {

		List<BCcBudgetAnalysisGroupingKey> groupingKeyList = resolveGroupingKeyList(
				aGroupingType,
				aCarModelSetEO,
				aCarBrand,
				aSourceVolumeBasisVersionEO,
				aSourceDataSourceType,
				aTargetVolumeBasisVersionEO,
				aTargetDataSourceType,
				aPromoteActionVersionList,
				aCarModelIdList,
				aCustomerCategoryIdList);
		BCcBudgetAnalysisGroupingKey totalGroupingKey = new BCcBudgetAnalysisGroupingKey(
				true,
				null,
				BCsLocalizator.getText(BCrgSDBPBundle.FACADE_DUGET_ANALYSIS_TOTALCATEGORY),
				null);

		List<Integer> monthList = resolveMonthList(aValidSince, aValidUntil);

		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> sourceData = calculateBudgetAnalysisData(
				groupingKeyList,
				totalGroupingKey,
				aKpiType,
				monthList,
				aSourceMonetaryBasisType,
				aSourceBaselineBudgetEO,
				aSourceVolumeBasisVersionEO,
				aSourceDataSourceType,
				aSourcePenetrationPercentage,
				aPromoteActionTypeBudgetGroupList);
		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> targetData = calculateBudgetAnalysisData(
				groupingKeyList,
				totalGroupingKey,
				aKpiType,
				monthList,
				aTargetMonetaryBasisType,
				aTargetBaselineBudgetEO,
				aTargetVolumeBasisVersionEO,
				aTargetDataSourceType,
				aTargetPenetrationPercentage,
				aPromoteActionTypeBudgetGroupList);

		List<BCiBudgetAnalysisChartValueOTO> valueList = groupingKeyList.stream().map(e -> {

			BigDecimal sourceValue = BCsCommonUtils.coalesce(sourceData.get(e), BigDecimal.ZERO);
			BigDecimal targetValue = BCsCommonUtils.coalesce(targetData.get(e), BigDecimal.ZERO);

			return budgetAnalysisTOHelper.fillBudgetAnalysisChartValueOTO(
					new BCcgdBudgetAnalysisChartValueOTO(),
					e.getLabel(),
					sourceValue,
					targetValue);

		}).collect(Collectors.toList());

		BigDecimal totalSourceValue = BCsCommonUtils.coalesce(sourceData.get(totalGroupingKey), BigDecimal.ZERO);
		BigDecimal totalTargetValue = BCsCommonUtils.coalesce(targetData.get(totalGroupingKey), BigDecimal.ZERO);

		BCigdBudgetAnalysisChartValueOTO totalChartValueOTO = budgetAnalysisTOHelper.fillBudgetAnalysisChartValueOTO(
				new BCcgdBudgetAnalysisChartValueOTO(),
				totalGroupingKey.getLabel(),
				totalSourceValue,
				totalTargetValue);

		BCiBudgetAnalysisDataOTO budgetAnalysisDataOTO = budgetAnalysisTOHelper.fillBudgetAnalysisDataOTO(
				new BCcgdBudgetAnalysisDataOTO(),
				aGroupingType,
				aKpiType,
				BCnBudgetAnalysisTargetType.MIN,
				totalChartValueOTO,
				valueList);

		return budgetAnalysisDataOTO;
	}

	private List<Integer> resolveMonthList(Date aValidSince, Date aValidUntil) {
		Calendar validSince = Calendar.getInstance();
		validSince.setTime(aValidSince);
		int validSinceMonth = validSince.get(Calendar.MONTH);
		int validSinceYear = validSince.get(Calendar.YEAR);

		Calendar validUntil = Calendar.getInstance();
		validUntil.setTime(aValidUntil);
		int validUntilMonth = validUntil.get(Calendar.MONTH);
		int validUntilYear = validUntil.get(Calendar.YEAR);

		if (validSinceYear != validUntilYear) {
			throw new IllegalArgumentException("Invalid validity period!");
		}

		return IntStream
				.range(validSinceMonth, validUntilMonth + 1)
				.boxed()
				.collect(Collectors.toList());
	}

	private Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculateBudgetAnalysisData(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			BCnBudgetAnalysisKpiType aKpiType,
			List<Integer> aMonthList,
			BCnBudgetAnalysisMonetaryBasisType aMonetaryBasisType,
			BCcBaselineBudgetEO aBaselineBudgetEO,
			BCcPlanningInstrumentVersionEO aVolumeBasisVersionEO,
			BCnDataSourceType aDataSourceType,
			BigDecimal aPenetrationPercentage,
			List<BCcPromoteActionTypeBudgetGroupEO> aPromoteActionTypeBudgetGroupList) {

		BCiBudgetAnalysisCalculator calculator = calculatorMap.get(aMonetaryBasisType);
		if (calculator == null) {
			throw new IllegalStateException("Unsupported monetary basis type [" + aMonetaryBasisType + "]");
		}

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		BCcVolumePlanningSheetEO volumePlanningSheetEO = aVolumeBasisVersionEO != null && aDataSourceType != null
				? planningDAO.findVolumePlanningSheet(aVolumeBasisVersionEO.getPlanningInstrumentVersionId(), aDataSourceType)
				: null;

		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> data = calculator.calculateValues(
				aGroupingKeyList,
				aTotalGroupingKey,
				aKpiType,
				aMonthList,
				aMonetaryBasisType,
				aBaselineBudgetEO,
				volumePlanningSheetEO,
				aPenetrationPercentage,
				aPromoteActionTypeBudgetGroupList);

		return data;
	}

	private List<BCcBudgetAnalysisGroupingKey> resolveGroupingKeyList(
			BCnBudgetAnalysisGroupingType aGroupingType,
			BCcCarModelSetEO aCarModelSetEO,
			BCnCarBrand aCarBrand,
			BCcPlanningInstrumentVersionEO aSourceVolumeBasisVersionEO,
			BCnDataSourceType aSourceDataSourceType,
			BCcPlanningInstrumentVersionEO aTargetVolumeBasisVersionEO,
			BCnDataSourceType aTargetDataSourceType,
			List<BCcPromoteActionVersionEO> aPromoteActionVersionList,
			List<BCcDataId> aCarModelIdList,
			List<BCcDataId> aCustomerCategoryIdList) {

		List<BCcCarModelEO> carModelList;
		if (aCarModelIdList == null || aCarModelIdList.isEmpty()) {
			carModelList = resolveSupportedCarModelList(
					aCarModelSetEO,
					aCarBrand,
					aSourceVolumeBasisVersionEO,
					aSourceDataSourceType,
					aTargetVolumeBasisVersionEO,
					aTargetDataSourceType,
					aPromoteActionVersionList,
					Function.identity());
		}
		else {
			BCiCarDAO carDAO = getDaoManager().getCarDAO();
			carModelList = carDAO.getCarModelList(aCarModelSetEO.getCarModelSetId(), null, aCarModelIdList);
		}

		List<? extends BCiCustomerCategoryInfo> customerCategoryInfoList;
		if (aCustomerCategoryIdList == null || aCustomerCategoryIdList.isEmpty()) {
			BCiBudgetAnalysisCustomerCategoryData budgetAnalysisCustomerCategoryData = resolveSupportedCustomerCategoryData(
					aSourceVolumeBasisVersionEO,
					aSourceDataSourceType,
					aTargetVolumeBasisVersionEO,
					aTargetDataSourceType,
					aPromoteActionVersionList);
			customerCategoryInfoList = budgetAnalysisCustomerCategoryData.getCustomerCategoryList();
		}
		else {
			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
			customerCategoryInfoList = customerDAO.getCustomerCategoryList(aCustomerCategoryIdList, null, null);
		}

		List<BCcBudgetAnalysisGroupingKey> groupingKeyList;
		if (BCnBudgetAnalysisGroupingType.CUSTOMER_CATEGORY.equals(aGroupingType)) {
			if (aCustomerCategoryIdList != null && !aCustomerCategoryIdList.isEmpty()) {
				throw new IllegalArgumentException("Customer category selection must be null!");
			}

			groupingKeyList = customerCategoryInfoList.stream()
					.map(e -> new BCcBudgetAnalysisGroupingKey(
							false,
							e.getCustomerCategoryId(),
							e.getCustomerCategoryName(),
							createConditionSet(
									carModelList,
									Set.of(e),
									aPromoteActionVersionList)))
					.collect(Collectors.toList());
		}
		else if (BCnBudgetAnalysisGroupingType.PROMOTE_ACTION.equals(aGroupingType)) {

			groupingKeyList = aPromoteActionVersionList.stream().map(e ->
							new BCcBudgetAnalysisGroupingKey(
									false,
									e.getPromoteActionVersionId(),
									e.getPromoteAction().getPromoteActionName(),
									createConditionSet(carModelList, customerCategoryInfoList, List.of(e))))
					.collect(Collectors.toList());

		}
		else if (BCnBudgetAnalysisGroupingType.CAR_MODEL.equals(aGroupingType)) {
			if (aCarModelIdList != null && !aCarModelIdList.isEmpty()) {
				throw new IllegalArgumentException("Car model must be null!");
			}

			groupingKeyList = carModelList.stream()
					.map(e -> new BCcBudgetAnalysisGroupingKey(
							false,
							e.getCarModelId(),
							e.getCarModelName(),
							createConditionSet(List.of(e), customerCategoryInfoList, aPromoteActionVersionList)))
					.collect(Collectors.toList());
		}
		else {
			throw new IllegalArgumentException("Unsupported grouping type [" + aGroupingType + "]");
		}

		return groupingKeyList;
	}

	private Set<BCcBudgetAnalysisCondition> createConditionSet(
			Collection<BCcCarModelEO> aCarModelList,
			Collection<? extends BCiCustomerCategoryInfo> aCustomerCategoryInfoList,
			Collection<BCcPromoteActionVersionEO> aPromoteActionVersionList) {

		Set<BCcBudgetAnalysisCondition> conditionSet = new HashSet<>();
		if (aPromoteActionVersionList == null || aPromoteActionVersionList.isEmpty()) {
			aCarModelList.forEach(aCarModel ->
					aCustomerCategoryInfoList.forEach(aCustomerCategoryInfo -> conditionSet.add(new BCcBudgetAnalysisCondition(
							aCarModel.getCarModelId(),
							aCustomerCategoryInfo.getCustomerCategoryId(),
							null)))
			);
		}
		else {
			aPromoteActionVersionList.stream().map(BCcPromoteActionVersionEO::getPromoteActionVersionId).forEach(aPromoteActionVersionId -> aCarModelList.forEach(
					aCarModel ->
							aCustomerCategoryInfoList.forEach(aCustomerCategoryInfo -> conditionSet.add(new BCcBudgetAnalysisCondition(
									aCarModel.getCarModelId(),
									aCustomerCategoryInfo.getCustomerCategoryId(),
									aPromoteActionVersionId)))
			));
		}

		return conditionSet;
	}

	@Override
	public <T> List<T> resolveSupportedCarModelList(
			BCcCarModelSetEO aCarModelSetEO,
			BCnCarBrand aCarBrand,
			BCcPlanningInstrumentVersionEO aSourceVolumeBasisVersionEO,
			BCnDataSourceType aSourceDataSourceType,
			BCcPlanningInstrumentVersionEO aTargetVolumeBasisVersionEO,
			BCnDataSourceType aTargetDataSourceType,
			List<BCcPromoteActionVersionEO> aPromoteActionVersionList,
			Function<BCcCarModelEO, T> aConverter) {

		Set<BCcDataId> relevantCarModelSet = new HashSet<>();

		aPromoteActionVersionList.stream()
				.flatMap(promoteActionVersionEO -> promoteActionVersionEO.getPromoteActionCarModelCollection().stream())
				.map(BCcPromoteActionCarModelEO::getCarModel)
				.filter(e -> BCsObjectUtils.objectsEqual(e.getCarBrand(), aCarBrand))
				.map(BCcCarModelEO::getCarModelId)
				.forEach(relevantCarModelSet::add);
		appendRelevantCarModelSet(aSourceVolumeBasisVersionEO, aSourceDataSourceType, aCarBrand, relevantCarModelSet);
		appendRelevantCarModelSet(aTargetVolumeBasisVersionEO, aTargetDataSourceType, aCarBrand, relevantCarModelSet);

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		List<BCcCarModelEO> carModelList = carDAO.getCarModelList(aCarBrand, List.of(aCarModelSetEO.getCarModelSetId()), true);
		List<T> convertedCarModelList = new ArrayList<>();

		for (BCcCarModelEO carModelEO : carModelList) {
			relevantCarModelSet.remove(carModelEO.getCarModelId());
			convertedCarModelList.add(aConverter.apply(carModelEO));
		}

		if (!relevantCarModelSet.isEmpty()) {
			List<BCcCarModelEO> missingCarModelList = carDAO.getCarModelList(null, null, relevantCarModelSet);
			missingCarModelList.forEach(e -> convertedCarModelList.add(aConverter.apply(e)));
		}

		return convertedCarModelList;
	}

	private void appendRelevantCarModelSet(
			BCcPlanningInstrumentVersionEO aVolumeBasisVersionEO,
			BCnDataSourceType aDataSourceType,
			BCnCarBrand aCarBrand,
			Set<BCcDataId> aCarModelIdSet) {

		if (aVolumeBasisVersionEO != null) {
			aVolumeBasisVersionEO.getPlanningSheetCollection().stream()
					.filter((ps -> !ps.isDeleted()))
					.filter(ps -> ps.getDataSourceType().equals(aDataSourceType))
					.flatMap(ps -> ps.getCarModelContextCollection().stream())
					.map(BCcPlanningSheetCarModelContextEO::getCarModel)
					.filter(e -> BCsObjectUtils.objectsEqual(e.getCarBrand(), aCarBrand))
					.map(BCcCarModelEO::getCarModelId)
					.forEach(aCarModelIdSet::add);
		}
	}

	@Override
	public BCiBudgetAnalysisCustomerCategoryData resolveSupportedCustomerCategoryData(
			BCcPlanningInstrumentVersionEO aSourceVolumeBasisVersionEO,
			BCnDataSourceType aSourceDataSourceType,
			BCcPlanningInstrumentVersionEO aTargetVolumeBasisVersionEO,
			BCnDataSourceType aTargetDataSourceType,
			List<BCcPromoteActionVersionEO> aPromoteActionVersionList) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		Set<BCcDataId> relevantCustomerCategorySet = new HashSet<>();
		Set<BCcDataId> customerCategoryStructureIdSet = new HashSet<>();

		for (BCcPromoteActionVersionEO promoteActionVersionEO : aPromoteActionVersionList) {
			BCcVolumePlanningSheetEO volumePlanningSheetEO = promoteActionVersionEO.getVolumePlanningSheet();
			if (volumePlanningSheetEO != null) {
				customerCategoryStructureIdSet.add(volumePlanningSheetEO.getCustomerCategoryStructure().getCustomerCategoryStructureId());
			}

			promoteActionVersionEO.getPromoteActionCustomerCategoryCollection().stream()
					.map(BCcPromoteActionCustomerCategoryEO::getCustomerCategory)
					.map(BCcCustomerCategoryEO::getCustomerCategoryId)
					.forEach(relevantCustomerCategorySet::add);
		}

		appendRelevantCustomerCategorySet(
				aSourceVolumeBasisVersionEO,
				aSourceDataSourceType,
				relevantCustomerCategorySet,
				customerCategoryStructureIdSet);
		appendRelevantCustomerCategorySet(
				aTargetVolumeBasisVersionEO,
				aTargetDataSourceType,
				relevantCustomerCategorySet,
				customerCategoryStructureIdSet);

		boolean isCategoryStructureCompatible = customerCategoryCoreService.checkCustomerCategoryStructureCompatibility(
				customerCategoryStructureIdSet);
		if (!isCategoryStructureCompatible) {
			throw BCsExceptionFactory.localizableException(
					BCsLocalizator.getText(
							BCrgSDBPBundle.FACADE_BUDGET_ANALYSIS_INCOMPATIBLECUSTOMERCATEGORYSTRUCTUR),
					BCnMessageType.WARNING);
		}

		BCcCustomerCategoryStructureEO customerCategoryStructureEO = resolveCustomerCategoryStructure(customerCategoryStructureIdSet);

		Map<BCcDataId, List<BCcDataId>> customerCategoryListEOMap = relevantCustomerCategorySet.stream()
				.collect(Collectors.toMap(
						e -> e,
						cc -> Stream.of(cc).collect(Collectors.toList())));

		Set<BCcDataId> resultCustomerCategoryIdSet = new HashSet<>(relevantCustomerCategorySet);

		customerCategoryCoreService.traverseCustomerCategoryStructure(
				customerCategoryStructureEO.getCustomerCategoryStructureId(),
				Function.identity(),
				(id, effectiveCustomerCategoryStructureInfo) -> effectiveCustomerCategoryStructureInfo.getParentCustomerCategoryId() != null,
				(parentId, childId) -> {
					List<BCcDataId> parentDescendantsList = customerCategoryListEOMap.computeIfAbsent(parentId, k -> new ArrayList<>());
					List<BCcDataId> childDescendantsList = customerCategoryListEOMap.computeIfAbsent(childId, k -> new ArrayList<>());

					if (relevantCustomerCategorySet.contains(parentId)) {
						resultCustomerCategoryIdSet.removeAll(childDescendantsList);
					}
					else {
						parentDescendantsList.addAll(childDescendantsList);
					}
				});

		List<BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureList = customerDAO.getEffectiveCustomerCategoryStructureList(
				customerCategoryStructureEO.getCustomerCategoryStructureId(),
				resultCustomerCategoryIdSet,
				true);

		List<BCiCustomerCategoryInfo> customerCategoryInfoList = new ArrayList<>();
		for (BCcEffectiveCustomerCategoryStructureEO effectiveCustomerCategoryStructureEO : effectiveCustomerCategoryStructureList) {
			customerCategoryInfoList.add(effectiveCustomerCategoryStructureEO);
			resultCustomerCategoryIdSet.remove(effectiveCustomerCategoryStructureEO.getCustomerCategoryId());
		}
		if (!resultCustomerCategoryIdSet.isEmpty()) {
			List<BCcCustomerCategoryEO> customerCategoryList = customerDAO.getCustomerCategoryList(resultCustomerCategoryIdSet, null, null);
			customerCategoryList.stream()
					.sorted(Comparator.comparing(BCcCustomerCategoryEO::getCustomerCategoryName))
					.forEach(customerCategoryInfoList::add);
		}

		return new BCcBudgetAnalysisCustomerCategoryData(customerCategoryStructureEO, customerCategoryInfoList);

	}

	private BCcCustomerCategoryStructureEO resolveCustomerCategoryStructure(Set<BCcDataId> aCustomerCategoryStructureIdSet) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcCustomerCategoryStructureEO> customerCategoryStructureList = customerDAO.getCustomerCategoryStructureList(
				aCustomerCategoryStructureIdSet, null);

		BCcCustomerCategoryStructureEO customerCategoryStructureEO = customerCategoryStructureList.stream()
				.filter(BCcCustomerCategoryStructureEO::isActive).findAny().orElse(null);

		if (customerCategoryStructureEO != null) {
			return customerCategoryStructureEO;
		}

		customerCategoryStructureEO = customerCategoryStructureList.stream()
				.max(Comparator.comparing(BCcCustomerCategoryStructureEO::getCustomerCategoryStructureCode))
				.orElse(customerDAO.getActiveCustomerCategoryStructure());

		return customerCategoryStructureEO;
	}

	private void appendRelevantCustomerCategorySet(
			BCcPlanningInstrumentVersionEO aVolumeBasisVersionEO,
			BCnDataSourceType aDataSourceType,
			Set<BCcDataId> aCustomerCategoryIdSet,
			Set<BCcDataId> aCustomerCategoryStructureIdSet) {

		if (aVolumeBasisVersionEO != null) {
			BCiDaoManager daoManager = getDaoManager();
			BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
			BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

			BCcPlanningSheetEO planningSheetEO = resolvePlanningSheet(aVolumeBasisVersionEO, aDataSourceType);
			BCcCustomerCategoryStructureEO customerCategoryStructureEO = planningSheetEO.getCustomerCategoryStructure();

			aCustomerCategoryStructureIdSet.add(customerCategoryStructureEO.getCustomerCategoryStructureId());

			Set<BCcDataId> planningCustomerCategoryIdSet = new HashSet<>();
			Map<BCcDataId, Set<BCcDataId>> descendantIdMap = new HashMap<>();

			Set<BCcDataId> customerCategoryIdSet = new HashSet<>(customerDAO.getEffectiveCustomerCategoryStructureIdList(
					customerCategoryStructureEO.getCustomerCategoryStructureId()));

			planningSheetEO.getCustomerCategoryContextCollection().stream()
					.filter(BCcPlanningSheetCustomerCategoryContextEO::isPlanningCustomerCategory)
					.map(BCcPlanningSheetCustomerCategoryContextEO::getCustomerCategory)
					.map(BCcCustomerCategoryEO::getCustomerCategoryId)
					.forEach(planningCustomerCategoryIdSet::add);

			customerCategoryCoreService.traverseCustomerCategoryStructure(
					customerCategoryStructureEO.getCustomerCategoryStructureId(),
					AtomicReference::new,
					(aCustomerCategoryId, aEffectiveCustomerCategoryStructureEO) -> {
						// I don't want to continue merging with parents if the category is a planning category
						if (planningCustomerCategoryIdSet.contains(aCustomerCategoryId.get())) {
							return false;
						}
						return true;
					},
					(aParent, aChild) -> {
						// we want only leaves in customerCategoryIdSet
						customerCategoryIdSet.remove(aParent.get());
						// If one of the ancestors is planning category, we don't want it in customerCategoryIdSet either
						Set<BCcDataId> childrenDescendants = descendantIdMap.get(aChild.get());
						Set<BCcDataId> parentsDescendants = descendantIdMap.computeIfAbsent(aParent.get(), p -> new HashSet<>());
						parentsDescendants.add(aChild.get());
						if (childrenDescendants != null) {
							parentsDescendants.addAll(childrenDescendants);
						}
						if (planningCustomerCategoryIdSet.contains(aParent.get())) {
							customerCategoryIdSet.removeAll(parentsDescendants);
						}
					});

			List<BCcDataId> customerCategoryIdList = planningDAO.getVolumePlanningSheetCustomerCategoryIdList(
					BCnValueContextType.PLANNED_DATA,
					planningSheetEO.getPlanningSheetId(),
					customerCategoryIdSet,
					true);

			aCustomerCategoryIdSet.addAll(planningCustomerCategoryIdSet);
			aCustomerCategoryIdSet.addAll(customerCategoryIdList);
		}
	}

	private BCcPlanningSheetEO resolvePlanningSheet(BCcPlanningInstrumentVersionEO aVolumeBasisVersionEO, BCnDataSourceType aDataSourceType) {
		BCcPlanningSheetEO planningSheetEO = aVolumeBasisVersionEO.getPlanningSheetCollection().stream()
				.filter(ps -> ps.getDataSourceType().equals(aDataSourceType))
				.filter(ps -> !ps.isDeleted()).findAny().orElseThrow(() -> new IllegalStateException("No valid planning sheet exists"));

		return planningSheetEO;
	}

	@Override
	public void setApplicationContext(ApplicationContext aApplicationContext) throws BeansException {
		applicationContext = aApplicationContext;
	}

	private static final class BCcBudgetAnalysisCustomerCategoryData implements BCiBudgetAnalysisCustomerCategoryData {

		private final BCcCustomerCategoryStructureEO customerCategoryStructure;
		private final List<BCiCustomerCategoryInfo> customerCategoryList;

		/**
		 * @param aCustomerCategoryStructureEO structure
		 * @param aCustomerCategoryList customer categories
		 */
		private BCcBudgetAnalysisCustomerCategoryData(
				BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO,
				List<BCiCustomerCategoryInfo> aCustomerCategoryList) {
			customerCategoryStructure = aCustomerCategoryStructureEO;
			customerCategoryList = aCustomerCategoryList;
		}

		@Override
		public BCcCustomerCategoryStructureEO getCustomerCategoryStructure() {
			return customerCategoryStructure;
		}

		@Override
		public List<BCiCustomerCategoryInfo> getCustomerCategoryList() {
			return customerCategoryList;
		}
	}
}
