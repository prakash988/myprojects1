package com.bcpraha.prj.sdbp.bl.facade.planning.monetary;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcAbstractDataId;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCcMonthYear;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.car.BCiCarBrandCondition;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryStructureState;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnValueContextType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarModelSetResolver;
import com.bcpraha.prj.sdbp.bl.core.customer.BCiCustomerCategoryCoreService;
import com.bcpraha.prj.sdbp.bl.core.extsys.vkf.BCiExternalVkfProvider;
import com.bcpraha.prj.sdbp.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiValueLevelKey;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.BCiPromoteActionSecurityCondition;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.BCiPromoteActionSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.planning.volume.BCiVolumePlanningCoreService;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdbp.bl.facade.planning.BCcPlanningTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.BCcPromoteActionTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.analysis.BCcPromoteActionAnalysisTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.report.BCiPromoteActionAnalysisReportService;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.common.BCiVolumePlanningSheetTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCcgdPlanningSheetKeyValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningSheetKeyValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCcgdPromoteActionAnalysisDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCcgdPromoteActionAnalysisFilterBaselineBudgetOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCcgdPromoteActionAnalysisFilterOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCcgdPromoteActionAnalysisItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCiPromoteActionAnalysisDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCiPromoteActionAnalysisFilterBaselineBudgetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCiPromoteActionAnalysisFilterBaselineBudgetOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCiPromoteActionAnalysisFilterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCiPromoteActionAnalysisFilterOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCiPromoteActionAnalysisItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCnPromoteActionAnalysisType;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCcgdPromoteActionAnalysisReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionAnalysisReportDataOTO;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.budget.BCiBudgetDAO;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiPromoteActionDAO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetCustomerCategoryContextEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetItemEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureItemEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcValueLevelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionAnalysisItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;

/**
 * <p>
 * Title: {@link BCcPromoteActionAnalysisFacade}
 * </p>
 * <p>
 * Description: Promote Action Analysis Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 27.03.2023 10:36
 */
@Service
public class BCcPromoteActionAnalysisFacade extends BCcCommonFacade implements BCiPromoteActionAnalysisFacade {

	@Autowired
	private BCcPromoteActionAnalysisTOHelper promoteActionAnalysisTOHelper;

	@Autowired
	private BCcPromoteActionTOHelper promoteActionTOHelper;

	@Autowired
	private BCcPlanningTOHelper planningTOHelper;

	@Autowired
	private BCiPromoteActionSecurityResolver promoteActionSecurityResolver;

	@Autowired
	private BCiPromoteActionAnalysisReportService promoteActionAnalysisReportService;

	@Autowired
	private BCiVolumePlanningCoreService volumePlanningCoreService;

	@Autowired
	private BCiVolumePlanningSheetTOResolver volumePlanningSheetTOResolver;

	@Autowired
	private BCiExternalVkfProvider externalVkfProvider;

	@Autowired
	private BCiCustomerCategoryCoreService customerCategoryCoreService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.VIEW_PROMOTE_ACTION_ANALYSIS_DATA)
	public BCiPromoteActionAnalysisFilterOTO getPromoteActionAnalysisFilter(
			BCnPromoteActionAnalysisType aPromoteActionAnalysisType,
			BCiPromoteActionAnalysisFilterITO aPromoteActionAnalysisFilterITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		List<BCnCarBrand> carBrandList = resolveAvailableCarBrandList(sessionUser);

		Map<BCnCarBrand, BCiKeyValueOTO<BCcDataId, String>> baselineBudgetMap;
		if (aPromoteActionAnalysisFilterITO == null || aPromoteActionAnalysisFilterITO.getBaselineBudgetList() == null) {
			baselineBudgetMap = new HashMap<>();
		}
		else {
			baselineBudgetMap = aPromoteActionAnalysisFilterITO.getBaselineBudgetList().stream()
					.filter(e -> e.getBaselineBudgetId() != null)
					.collect(Collectors.toMap(
							BCiPromoteActionAnalysisFilterBaselineBudgetITO::getCarBrand, e -> {

								BCcBaselineBudgetEO baselineBudgetEO = budgetDAO.getBaselineBudget(e.getBaselineBudgetId(), LockMode.NONE);
								BCiKeyValueOTO<BCcDataId, String> baselineBudgetOTO = promoteActionTOHelper.fillBaselineBudgetKeyValueOTO(
										new BCcgdKeyValueOTO<>(),
										baselineBudgetEO);

								return baselineBudgetOTO;
							}));
		}

		List<BCiPromoteActionAnalysisFilterBaselineBudgetOTO> baselineBudgetList = new ArrayList<>(carBrandList.size());
		for (BCnCarBrand carBrand : carBrandList) {

			BCiKeyValueOTO<BCcDataId, String> baselineBudgetOTO = baselineBudgetMap.remove(carBrand);

			BCiPromoteActionAnalysisFilterBaselineBudgetOTO promoteActionAnalysisFilterBaselineBudgetOTO = promoteActionAnalysisTOHelper.fillPromoteActionAnalysisFilterBaselineBudgetOTO(
					new BCcgdPromoteActionAnalysisFilterBaselineBudgetOTO(),
					carBrand,
					baselineBudgetOTO);

			baselineBudgetList.add(promoteActionAnalysisFilterBaselineBudgetOTO);
		}

		BCiPromoteActionAnalysisFilterOTO promoteActionAnalysisFilterOTO = promoteActionAnalysisTOHelper.fillPromoteActionAnalysisFilterOTO(
				new BCcgdPromoteActionAnalysisFilterOTO(),
				baselineBudgetList);

		return promoteActionAnalysisFilterOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.VIEW_PROMOTE_ACTION_ANALYSIS_DATA)
	public BCiPromoteActionAnalysisDataOTO getPromoteActionAnalysisData(
			BCnPromoteActionAnalysisType aPromoteActionAnalysisType,
			BCiPromoteActionAnalysisFilterITO aPromoteActionAnalysisFilterITO) {

		BCiSessionUser sessionUser = getSessionUser();

		Date validSince = normalizeValidSince(sessionUser, aPromoteActionAnalysisFilterITO.getValidSince());
		Date validUntil = normalizeValidUntil(sessionUser, aPromoteActionAnalysisFilterITO.getValidUntil());

		validatePromoteActionAnalysisFilter(sessionUser, aPromoteActionAnalysisType, aPromoteActionAnalysisFilterITO, validSince, validUntil);

		BCnPermissionLevel promoteActionAnalysisReportGeneratingPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionAnalysisReportGeneratingPermissionLevel(
				sessionUser);

		return resolvePromoteActionAnalysisData(
				aPromoteActionAnalysisType,
				aPromoteActionAnalysisFilterITO,
				validSince,
				validUntil,
				(itemList, totalItem) -> promoteActionAnalysisTOHelper.fillPromoteActionAnalysisDataOTO(
						new BCcgdPromoteActionAnalysisDataOTO(),
						itemList,
						totalItem,
						promoteActionAnalysisReportGeneratingPermissionLevel));
	}

	private <T> T resolvePromoteActionAnalysisData(
			BCnPromoteActionAnalysisType aPromoteActionAnalysisType,
			BCiPromoteActionAnalysisFilterITO aPromoteActionAnalysisFilterITO,
			Date aValidSince,
			Date aValidUntil,
			BiFunction<List<BCiPromoteActionAnalysisItemOTO>, BCiPromoteActionAnalysisItemOTO, T> aDataFiller) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcMonthYear startMonthYear = BCsDateTimeUtils.createMonthYearOfDate(
				aValidSince,
				sessionUser.getCurrentTimeZone(),
				sessionUser.getCurrentLocale());
		BCcMonthYear endMonthYear = BCsDateTimeUtils.createMonthYearOfDate(
				aValidUntil,
				sessionUser.getCurrentTimeZone(),
				sessionUser.getCurrentLocale());

		int year = startMonthYear.getYear();
		int startMonth = startMonthYear.getMonth() - 1;
		int endMonth = endMonthYear.getMonth() - 1;

		List<BCcDataId> promoteActionTypeGroupIdList = aPromoteActionAnalysisFilterITO.getPromoteActionTypeGroupIdList();
		if (promoteActionTypeGroupIdList == null) {
			List<BCcPromoteActionTypeGroupEO> promoteActionTypeGroupList = resolveAvailablePromoteActionTypeGroupList();
			promoteActionTypeGroupIdList = promoteActionTypeGroupList.stream()
					.map(BCcPromoteActionTypeGroupEO::getPromoteActionTypeGroupId)
					.collect(Collectors.toList());
		}

		List<BCcDataId> customerCategoryIdList;
		if (aPromoteActionAnalysisFilterITO.getCustomerCategoryIdList() == null) {
			customerCategoryIdList = resolveAvailableCustomerCategoryIdList(sessionUser, null, year);
		}
		else {
			customerCategoryIdList = aPromoteActionAnalysisFilterITO.getCustomerCategoryIdList();
		}

		List<BCcDataId> carModelIdList = aPromoteActionAnalysisFilterITO.getCarModelIdList();
		List<BCcCarModelEO> carModelList = null;
		if (carModelIdList == null) {
			carModelList = resolveAvailableCarModelList(year);
			carModelIdList = carModelList.stream()
					.map(BCcCarModelEO::getCarModelId)
					.collect(Collectors.toList());
		}

		if (carModelList == null) {
			BCiCarModelSetResolver carModelSetResolver = getApplicationContext().getBean(BCiCarModelSetResolver.class);
			BCcDataId carModelSetId = carModelSetResolver.resolveCarModelSetId(
					year,
					BCnPlanningInstrumentType.VOLUME_FORECAST,
					null);
			carModelList = carDAO.getCarModelList(carModelSetId, null, carModelIdList);
		}

		List<BCcDataId> selectedItemIdList = aPromoteActionAnalysisFilterITO.getSelectedItemIdList() == null
				? List.of()
				: aPromoteActionAnalysisFilterITO.getSelectedItemIdList();

		List<BCiPromoteActionAnalysisItemOTO> promoteActionAnalysisItemOTOList;
		BCiPromoteActionAnalysisItemOTO totalItemOTO;
		if (BCnPromoteActionAnalysisType.PROMOTE_ACTION.equals(aPromoteActionAnalysisType)) {

			List<BCcPromoteActionEO> promoteActionList = promoteActionDAO.getPromoteActionList(
					aPromoteActionAnalysisFilterITO.isShowOnlySelectedItems() ? selectedItemIdList : null,
					promoteActionTypeGroupIdList,
					aPromoteActionAnalysisFilterITO.getDataSourceTypeList(),
					customerCategoryIdList,
					carModelIdList,
					BCcDateRange.of(null, aValidUntil),
					BCcDateRange.of(aValidSince, null),
					BCnPromoteActionVersionState.PUBLISHED);

			Map<BCcDataId, BCcPromoteActionAnalysisItemData> dataMap = promoteActionList.stream()
					.sorted(Comparator.comparing(BCcPromoteActionEO::getPromoteActionName))
					.map(e -> new BCcPromoteActionAnalysisItemData(
							e.getPromoteActionId(),
							e.getPromoteActionName(),
							e.getPromoteActionCode(),
							BigDecimal.ZERO,
							BigDecimal.ZERO,
							BigDecimal.ZERO,
							BigDecimal.ZERO,
							BigDecimal.ZERO,
							BigDecimal.ZERO,
							BigDecimal.ZERO,
							BigDecimal.ZERO,
							BigDecimal.ZERO))
					.collect(Collectors.toMap(
							BCcPromoteActionAnalysisItemData::getItemId,
							Function.identity(),
							(e1, e2) -> {
								throw new IllegalStateException("Two promote actions with the same id were found");
							},
							LinkedHashMap::new));

			List<BCcPromoteActionAnalysisItemEO> promoteActionAnalysisItemList = promoteActionDAO.getPromoteActionAnalysisItemList(
					aPromoteActionAnalysisFilterITO.isShowOnlySelectedItems() ? selectedItemIdList : null,
					carModelIdList,
					customerCategoryIdList,
					promoteActionTypeGroupIdList,
					aPromoteActionAnalysisFilterITO.getDataSourceTypeList(),
					BCcDateRange.of(null, aValidUntil),
					BCcDateRange.of(aValidSince, null),
					BCnPromoteActionVersionState.PUBLISHED);

			promoteActionAnalysisItemList.stream()
					.filter(e -> e.getMonth().getMonth().getMonthCalendarNumber() >= startMonth)
					.filter(e -> e.getMonth().getMonth().getMonthCalendarNumber() <= endMonth)
					.map(e -> BCcPromoteActionAnalysisItemData.fromPromoteActionAnalysisItemEO(
							e,
							e.getPromoteActionSection().getPromoteActionVersion().getPromoteActionId(),
							e.getPromoteActionSection().getPromoteActionVersion().getPromoteAction().getPromoteActionName(),
							e.getPromoteActionSection().getPromoteActionVersion().getPromoteAction().getPromoteActionCode()))
					.collect(Collectors.toMap(
							BCcPromoteActionAnalysisItemData::getItemId,
							Function.identity(),
							BCcPromoteActionAnalysisItemData::add))
					.forEach((k, v) -> dataMap.merge(k, v, (a, b) -> b));

			Collection<BCcPromoteActionAnalysisItemData> itemDataList = dataMap.values();

			promoteActionAnalysisItemOTOList = itemDataList.stream()
					.map(e -> resolvePromoteActionAnalysisItemOTO(aPromoteActionAnalysisType, e))
					.collect(Collectors.toList());
			BCcPromoteActionAnalysisItemData totalItemData = resolvePromoteActionAnalysisTotalItemData(itemDataList);
			totalItemOTO = resolvePromoteActionAnalysisItemOTO(aPromoteActionAnalysisType, totalItemData);
		}
		else if (BCnPromoteActionAnalysisType.CAR_MODEL.equals(aPromoteActionAnalysisType)) {

			List<BCcPromoteActionAnalysisItemEO> promoteActionAnalysisItemList = promoteActionDAO.getPromoteActionAnalysisItemList(
					aPromoteActionAnalysisFilterITO.getPromoteActionIdList(),
					aPromoteActionAnalysisFilterITO.isShowOnlySelectedItems() ? selectedItemIdList : carModelIdList,
					customerCategoryIdList,
					promoteActionTypeGroupIdList,
					aPromoteActionAnalysisFilterITO.getDataSourceTypeList(),
					BCcDateRange.of(null, aValidUntil),
					BCcDateRange.of(aValidSince, null),
					BCnPromoteActionVersionState.PUBLISHED);

			Map<BCcDataId, BCcPromoteActionAnalysisItemData> dataMap = promoteActionAnalysisItemList.stream()
					.filter(e -> e.getMonth().getMonth().getMonthCalendarNumber() >= startMonth)
					.filter(e -> e.getMonth().getMonth().getMonthCalendarNumber() <= endMonth)
					.map(e -> BCcPromoteActionAnalysisItemData.fromPromoteActionAnalysisItemEO(
							e,
							e.getValueLevel().getCarModel().getCarModelId(),
							e.getValueLevel().getCarModel().getCarModelName(),
							e.getValueLevel().getCarModel().getCarModelCode()))
					.collect(Collectors.toMap(
							BCcPromoteActionAnalysisItemData::getItemId,
							Function.identity(),
							BCcPromoteActionAnalysisItemData::add));

			Collection<BCcPromoteActionAnalysisItemData> itemDataList = dataMap.values();

			promoteActionAnalysisItemOTOList = itemDataList.stream()
					.map(e -> resolvePromoteActionAnalysisItemOTO(aPromoteActionAnalysisType, e))
					.collect(Collectors.toList());
			BCcPromoteActionAnalysisItemData totalItemData = resolvePromoteActionAnalysisTotalItemData(itemDataList);
			totalItemOTO = resolvePromoteActionAnalysisItemOTO(aPromoteActionAnalysisType, totalItemData);
		}
		else if (BCnPromoteActionAnalysisType.OVERALL_OVERVIEW.equals(aPromoteActionAnalysisType)) {

			if (aPromoteActionAnalysisFilterITO.isShowOnlySelectedItems()) {
				carModelList = carModelList.stream()
						.filter(e -> selectedItemIdList.contains(e.getCarModelId()))
						.collect(Collectors.toList());
			}

			Map<BCnCarBrand, List<BCcDataId>> carModelIdMap = carModelList.stream()
					.collect(Collectors.groupingBy(
							BCcCarModelEO::getCarBrand,
							Collectors.mapping(BCcCarModelEO::getCarModelId, Collectors.toList())));

			List<BCcPromoteActionAnalysisItemData> itemDataList = new ArrayList<>();
			Map<BCcDataId, BCiPromoteActionAnalysisItemOTO> dataMap = carModelList.stream()
					.map(e -> promoteActionAnalysisTOHelper.fillPromoteActionAnalysisItemOTO(
							new BCcgdPromoteActionAnalysisItemOTO(),
							e.getCarModelId(),
							e.getCarModelName(),
							e.getCarModelCode(),
							0,
							0,
							0,
							0,
							BigDecimal.ZERO,
							BigDecimal.ZERO,
							BigDecimal.ZERO,
							BigDecimal.ZERO,
							BigDecimal.ZERO,
							BigDecimal.ZERO,
							BigDecimal.ZERO,
							BigDecimal.ZERO,
							BigDecimal.ZERO,
							BigDecimal.ZERO,
							BigDecimal.ZERO))
					.collect(Collectors.toMap(
							BCiPromoteActionAnalysisItemOTO::getItemId,
							Function.identity(),
							(e1, e2) -> {
								throw new IllegalStateException("Two car models with the same id were found");
							},
							LinkedHashMap::new));

			Map<BCcDataId, Integer> volumeValueMapA = resolveVolumeValueMap(
					aPromoteActionAnalysisFilterITO.getPlanningSheetAId(), startMonth, endMonth);

			Map<BCcDataId, Integer> volumeValueMapB = resolveVolumeValueMap(
					aPromoteActionAnalysisFilterITO.getPlanningSheetBId(), startMonth, endMonth);

			BCnDataSourceType dataSourceType = resolvePlanningSheetDataSourceType(aPromoteActionAnalysisFilterITO.getPlanningSheetAId());

			List<BCcValueLevelEO> valueLevelList = planningDAO.getValueLevelList(carModelIdList, customerCategoryIdList, false, false);
			Map<Pair<BCcDataId, BCcDataId>, BCcValueLevelEO> valueLevelMap = valueLevelList.stream().collect(Collectors.toMap(
					e -> Pair.of(
							e.getCarModel().getCarModelId(),
							e.getCustomerCategory().getCustomerCategoryId()),
					Function.identity()));

			HashSet<BCcDataId> customerCategoryIdSet = new HashSet<>(customerCategoryIdList);

			BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

			Map<BCnCarBrand, BCcBaselineBudgetCustomerCategoryContextEO> defaultBaselineBudgetCustomerCategoryContextMap = new HashMap<>(2);
			Map<BCnCarBrand, Map<BCcDataId, Set<String>>> carBrandCustomerCategoryLeafMap = new HashMap<>();

			Map<BCnCarBrand, Map<BCiValueLevelKey, BCcBaselineBudgetItemEO>> carBrandBaselineBudgetItemMap = aPromoteActionAnalysisFilterITO.getBaselineBudgetList().stream()
					.collect(Collectors.toMap(
							BCiPromoteActionAnalysisFilterBaselineBudgetITO::getCarBrand,
							baselineBudgetITO -> {
								BCcBaselineBudgetEO baselineBudgetEO = budgetDAO.getBaselineBudget(baselineBudgetITO.getBaselineBudgetId(), LockMode.NONE);
								defaultBaselineBudgetCustomerCategoryContextMap.put(
										baselineBudgetITO.getCarBrand(),
										budgetDAO.findDefaultBaselineBudgetCustomerCategoryContext(
												baselineBudgetEO.getPlanningYear().getPlanningYearId(),
												baselineBudgetEO.getCustomerCategoryStructure().getCustomerCategoryStructureId()));
								carBrandCustomerCategoryLeafMap.put(
										baselineBudgetITO.getCarBrand(),
										resolveLeafCustomerCategoryMap(
												baselineBudgetEO.getCustomerCategoryStructure().getCustomerCategoryStructureId(),
												customerCategoryIdSet));

								return baselineBudgetEO.getBaselineBudgetItemCollection().stream().collect(Collectors.toMap(
										baselineBudgetItemEO -> new BCcValueLevelKey(
												baselineBudgetItemEO.getValueLevel().getCarModel().getCarModelId(),
												baselineBudgetItemEO.getValueLevel().getCustomerCategory().getCustomerCategoryId()),
										Function.identity()
								));
							}));

			BCcDateRange validityDateRange = BCcDateRange.of(aValidSince, aValidUntil);

			Map<BCcDataId, Map<BCcDataId, Long>> actualUpeCountMapMap = new HashMap<>();
			Map<BCcDataId, Map<BCcDataId, BigDecimal>> actualUpeMapMap = new HashMap<>();
			Map<BCcDataId, Map<BCcDataId, Long>> actualCarCountMapMap = new HashMap<>();
			Map<BCcDataId, Map<BCcDataId, BigDecimal>> actualAmountSumMapMap = new HashMap<>();

			carModelIdMap.forEach((carBrand, currCarModelIdList) -> {

				Map<BCcDataId, Set<String>> customerCategoryLeafMap = carBrandCustomerCategoryLeafMap.get(carBrand);

				for (BCcDataId customerCategoryId : customerCategoryIdList) {

					Set<String> customerCategoryLeafCodeSet = customerCategoryLeafMap.get(customerCategoryId);

					Map<BCcDataId, Long> upeCountMap = externalVkfProvider.resolveExternalVkfCarCountMap(
							currCarModelIdList,
							customerCategoryLeafCodeSet,
							dataSourceType,
							validityDateRange,
							true);
					actualUpeCountMapMap.merge(customerCategoryId, upeCountMap, (originalMap, newMap) -> {
						originalMap.putAll(newMap);
						return originalMap;
					});

					Map<BCcDataId, BigDecimal> actualUpeMap = externalVkfProvider.resolveExternalVkfCarUpeSumMap(
							currCarModelIdList,
							customerCategoryLeafCodeSet,
							dataSourceType,
							validityDateRange);
					actualUpeMapMap.merge(customerCategoryId, actualUpeMap, (originalMap, newMap) -> {
						originalMap.putAll(newMap);
						return originalMap;
					});

					Map<BCcDataId, Long> actualCarCountMap = externalVkfProvider.resolveExternalVkfCarCountMap(
							currCarModelIdList,
							customerCategoryLeafCodeSet,
							dataSourceType,
							validityDateRange,
							null);
					actualCarCountMapMap.merge(customerCategoryId, actualCarCountMap, (originalMap, newMap) -> {
						originalMap.putAll(newMap);
						return originalMap;
					});

					Map<BCcDataId, BigDecimal> actualAmountSumMap = externalVkfProvider.resolveExternalVkfCarApplicationAmountSumMap(
							currCarModelIdList,
							customerCategoryLeafCodeSet,
							dataSourceType,
							validityDateRange,
							aPromoteActionAnalysisFilterITO.getDataSourceTypeList(),
							aPromoteActionAnalysisFilterITO.getPromoteActionTypeGroupIdList());
					actualAmountSumMapMap.merge(customerCategoryId, actualAmountSumMap, (originalMap, newMap) -> {
						originalMap.putAll(newMap);
						return originalMap;
					});
				}

			});

			for (BCcCarModelEO carModelEO : carModelList) {

				BCcDataId carModelId = carModelEO.getCarModelId();
				Map<BCiValueLevelKey, BCcBaselineBudgetItemEO> baselineBudgetItemMap = carBrandBaselineBudgetItemMap.get(carModelEO.getCarBrand());

				BCcBaselineBudgetCustomerCategoryContextEO defaultBaselineBudgetCustomerCategoryContextEO = defaultBaselineBudgetCustomerCategoryContextMap.get(
						carModelEO.getCarBrand());

				BigDecimal planningSheetAUnitsSum = BigDecimal.ZERO;
				BigDecimal planningSheetBUnitsSum = BigDecimal.ZERO;

				BigDecimal baselineBudgetUpeSum = BigDecimal.ZERO;
				BigDecimal actualUpeSum = BigDecimal.ZERO;
				Long actualUpeCountSum = 0L;

				BigDecimal baselineBudgetAmountPerUnitSum = BigDecimal.ZERO;
				BigDecimal actualAmountPerUnitSum = BigDecimal.ZERO;
				Long actualCarCountSum = 0L;

				for (BCcDataId customerCategoryId : customerCategoryIdList) {

					BCiValueLevelKey valueLevelKey = new BCcValueLevelKey(carModelId, customerCategoryId);

					BCcValueLevelEO valueLevelEO = valueLevelMap.get(Pair.of(carModelId, customerCategoryId));

					Integer planningSheetAUnitsValue = BCsCommonUtils.coalesce(volumeValueMapA.get(valueLevelEO.getValueLevelId()), 0);
					BigDecimal planningSheetAUnits = BigDecimal.valueOf(planningSheetAUnitsValue);
					planningSheetAUnitsSum = planningSheetAUnitsSum.add(planningSheetAUnits);

					Integer planningSheetBUnitsValue = BCsCommonUtils.coalesce(volumeValueMapB.get(valueLevelEO.getValueLevelId()), 0);
					BigDecimal planningSheetBUnits = BigDecimal.valueOf(planningSheetBUnitsValue);
					planningSheetBUnitsSum = planningSheetBUnitsSum.add(planningSheetBUnits);

					BigDecimal baselineBudgetUpe = resolveBaselineBudgetValue(
							defaultBaselineBudgetCustomerCategoryContextEO,
							baselineBudgetItemMap,
							valueLevelKey,
							BCcBaselineBudgetItemEO::getUpe);
					baselineBudgetUpeSum = baselineBudgetUpeSum.add(baselineBudgetUpe.multiply(planningSheetAUnits));

					Long actualUpeCount = resolveCustomerCategoryCarModelValue(actualUpeCountMapMap, customerCategoryId, carModelId, 0L);
					actualUpeCountSum += actualUpeCount;

					BigDecimal actualUpe = resolveCustomerCategoryCarModelValue(actualUpeMapMap, customerCategoryId, carModelId, BigDecimal.ZERO);
					actualUpeSum = actualUpeSum.add(actualUpe);

					BigDecimal baselineBudgetAmountPerUnit = resolveBaselineBudgetValue(
							defaultBaselineBudgetCustomerCategoryContextEO,
							baselineBudgetItemMap,
							valueLevelKey,
							BCcBaselineBudgetItemEO::getBudget);
					baselineBudgetAmountPerUnitSum = baselineBudgetAmountPerUnitSum.add(baselineBudgetAmountPerUnit.multiply(planningSheetAUnits));

					Long actualCarCount = resolveCustomerCategoryCarModelValue(actualCarCountMapMap, customerCategoryId, carModelId, 0L);
					actualCarCountSum += actualCarCount;

					BigDecimal amountSum = resolveCustomerCategoryCarModelValue(
							actualAmountSumMapMap,
							customerCategoryId,
							carModelId,
							BigDecimal.ZERO);
					actualAmountPerUnitSum = actualAmountPerUnitSum.add(amountSum);
				}

				int planningSheetAUnits = planningSheetAUnitsSum.setScale(0, RoundingMode.HALF_UP).intValue();
				int planningSheetBUnits = planningSheetBUnitsSum.setScale(0, RoundingMode.HALF_UP).intValue();

				BigDecimal baselineBudgetUpe = divideBigDecimals(baselineBudgetUpeSum, planningSheetAUnitsSum);
				BigDecimal actualUpe = divideBigDecimals(actualUpeSum, BigDecimal.valueOf(actualUpeCountSum));

				BigDecimal baselineAmountPerUnit = divideBigDecimals(baselineBudgetAmountPerUnitSum, planningSheetAUnitsSum);
				BigDecimal actualAmountPerUnit = divideBigDecimals(actualAmountPerUnitSum, BigDecimal.valueOf(actualCarCountSum));

				BigDecimal amountA = planningSheetAUnitsSum.multiply(baselineAmountPerUnit);
				BigDecimal amountB = planningSheetBUnitsSum.multiply(actualAmountPerUnit);

				BCcPromoteActionAnalysisItemData promoteActionAnalysisItemData = BCcPromoteActionAnalysisItemData.fromPromoteActionAnalysisOverallOverviewValues(
						planningSheetAUnitsSum,
						planningSheetBUnitsSum,
						baselineBudgetUpe,
						actualUpe,
						amountA,
						amountB,
						carModelEO);
				itemDataList.add(promoteActionAnalysisItemData);

				BCiPromoteActionAnalysisItemOTO promoteActionAnalysisItemOTO = promoteActionAnalysisTOHelper.fillPromoteActionAnalysisItemOTO(
						new BCcgdPromoteActionAnalysisItemOTO(),
						carModelId,
						carModelEO.getCarModelName(),
						carModelEO.getCarModelCode(),
						planningSheetAUnits,
						planningSheetBUnits,
						null,
						planningSheetAUnits - planningSheetBUnits,
						baselineBudgetUpe,
						actualUpe,
						baselineBudgetUpe.subtract(actualUpe),
						baselineAmountPerUnit,
						null,
						actualAmountPerUnit,
						baselineAmountPerUnit.subtract(actualAmountPerUnit),
						amountA,
						amountB,
						null,
						amountA.subtract(amountB));

				dataMap.put(carModelId, promoteActionAnalysisItemOTO);
			}
			promoteActionAnalysisItemOTOList = new ArrayList<>(dataMap.values());

			BCcPromoteActionAnalysisItemData totalItemData = resolvePromoteActionAnalysisTotalItemData(itemDataList);
			totalItemOTO = resolvePromoteActionAnalysisItemOTO(aPromoteActionAnalysisType, totalItemData);

		}
		else {
			throw new IllegalStateException("Unknown promote action analysis type [" + aPromoteActionAnalysisType + "]!");
		}

		return aDataFiller.apply(
				promoteActionAnalysisItemOTOList,
				totalItemOTO);
	}

	private <T> T resolveCustomerCategoryCarModelValue(
			Map<BCcDataId, Map<BCcDataId, T>> aValueMap,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCarModelId,
			T aDefaultValue) {

		Map<BCcDataId, T> carModelValueMap = aValueMap.get(aCustomerCategoryId);
		if (carModelValueMap == null) {
			throw new IllegalStateException("The car model map was not found for the customer category [" + aCustomerCategoryId + "]!");
		}

		T value = carModelValueMap.get(aCarModelId);
		return BCsCommonUtils.coalesce(value, aDefaultValue);
	}

	private Map<BCcDataId, Set<String>> resolveLeafCustomerCategoryMap(
			BCcDataId aCustomerCategoryStructureId,
			Set<BCcDataId> aCustomerCategoryIdSet) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcDataId customerCategoryStructureId = aCustomerCategoryStructureId != null
				? aCustomerCategoryStructureId
				: customerDAO.getActiveCustomerCategoryStructure().getCustomerCategoryStructureId();

		Map<BCcDataId, Set<String>> leafCustomerCategoryCodeMap = customerCategoryCoreService.getLeafCustomerCategoryCodeMap(
				customerCategoryStructureId,
				aCustomerCategoryIdSet);

		return leafCustomerCategoryCodeMap;
	}

	private BigDecimal divideBigDecimals(BigDecimal aDividend, BigDecimal aDivisor) {
		if (BCsCommonUtils.bigDecimalsEqual(aDivisor, BigDecimal.ZERO)) {
			return BigDecimal.ZERO;
		}

		return BCsCommonUtils.divideBigDecimals(aDividend, aDivisor, 2);
	}

	private BCnDataSourceType resolvePlanningSheetDataSourceType(BCcDataId aPlanningSheetId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcVolumePlanningSheetEO volumePlanningSheet = planningDAO.getVolumePlanningSheet(aPlanningSheetId, LockMode.NONE);
		return volumePlanningSheet.getDataSourceType();
	}

	private BigDecimal resolveBaselineBudgetValue(
			BCcBaselineBudgetCustomerCategoryContextEO aDefaultContext,
			Map<BCiValueLevelKey, BCcBaselineBudgetItemEO> aBaselineBudgetItemMap,
			BCiValueLevelKey aValueLevelKey,
			Function<BCcBaselineBudgetItemEO, BigDecimal> aValueResolver) {

		BCiValueLevelKey valueLevelKey = aValueLevelKey;

		BCcBaselineBudgetItemEO baselineBudgetItemEO = aBaselineBudgetItemMap.get(valueLevelKey);
		BigDecimal value;
		if (baselineBudgetItemEO != null) {
			value = aValueResolver.apply(baselineBudgetItemEO);
			if (value != null) {
				return value;
			}
		}

		valueLevelKey = new BCcValueLevelKey(valueLevelKey.getCarModelId(), aDefaultContext.getCustomerCategory().getCustomerCategoryId());
		baselineBudgetItemEO = aBaselineBudgetItemMap.get(valueLevelKey);

		if (baselineBudgetItemEO != null) {
			value = aValueResolver.apply(baselineBudgetItemEO);
			if (value != null) {
				return value;
			}
		}

		return BigDecimal.ZERO;
	}

	private Map<BCcDataId, Integer> resolveVolumeValueMap(
			BCcDataId aPlanningSheetId,
			int aStartMonth,
			int aEndMonth) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcVolumePlanningSheetEO volumePlanningSheetEO = planningDAO.getVolumePlanningSheet(
				aPlanningSheetId,
				LockMode.NONE);
		Map<BCcDataId, Integer> volumeValueMap = volumePlanningSheetTOResolver.getVolumeValueMap(
				volumePlanningSheetEO,
				BCnValueContextType.PLANNED_DATA,
				IntStream.rangeClosed(aStartMonth, aEndMonth).boxed().collect(Collectors.toList()));

		return volumeValueMap;
	}

	private BCcPromoteActionAnalysisItemData resolvePromoteActionAnalysisTotalItemData(Collection<BCcPromoteActionAnalysisItemData> aItemDataCollection) {

		BCcPromoteActionAnalysisItemData totalItem = aItemDataCollection.stream()
				.reduce(
						new BCcPromoteActionAnalysisItemData(
								null,
								null,
								null,
								BigDecimal.ZERO,
								BigDecimal.ZERO,
								BigDecimal.ZERO,
								BigDecimal.ZERO,
								BigDecimal.ZERO,
								BigDecimal.ZERO,
								BigDecimal.ZERO,
								BigDecimal.ZERO,
								BigDecimal.ZERO),
						BCcPromoteActionAnalysisItemData::add);

		return totalItem;
	}

	private BCiPromoteActionAnalysisItemOTO resolvePromoteActionAnalysisItemOTO(
			BCnPromoteActionAnalysisType aPromoteActionAnalysisType,
			BCcPromoteActionAnalysisItemData aPromoteActionAnalysisTotalItemData) {

		Integer plannedUnits = aPromoteActionAnalysisTotalItemData.getPlannedUnits().setScale(0, RoundingMode.HALF_UP).intValue();
		Integer forecastUnits = aPromoteActionAnalysisTotalItemData.getForecastUnits().setScale(0, RoundingMode.HALF_UP).intValue();
		Integer actualUnits = aPromoteActionAnalysisTotalItemData.getActualUnits().setScale(0, RoundingMode.HALF_UP).intValue();

		BigDecimal plannedUpe = divideBigDecimals(
				aPromoteActionAnalysisTotalItemData.getPlannedUpeSum(),
				aPromoteActionAnalysisTotalItemData.getPlannedUnits());
		BigDecimal forecastUpe = divideBigDecimals(
				aPromoteActionAnalysisTotalItemData.getForecastUpeSum(),
				aPromoteActionAnalysisTotalItemData.getForecastUnits());

		BigDecimal plannedAmountPerUnit = divideBigDecimals(
				aPromoteActionAnalysisTotalItemData.getPlannedAmount(),
				aPromoteActionAnalysisTotalItemData.getPlannedUnits());
		BigDecimal forecastAmountPerUnit = divideBigDecimals(
				aPromoteActionAnalysisTotalItemData.getForecastAmount(),
				aPromoteActionAnalysisTotalItemData.getForecastUnits());
		BigDecimal actualAmountPerUnit = divideBigDecimals(
				aPromoteActionAnalysisTotalItemData.getActualAmount(),
				aPromoteActionAnalysisTotalItemData.getActualUnits());

		return promoteActionAnalysisTOHelper.fillPromoteActionAnalysisItemOTO(
				new BCcgdPromoteActionAnalysisItemOTO(),
				aPromoteActionAnalysisTotalItemData.getItemId(),
				aPromoteActionAnalysisTotalItemData.getItemName(),
				aPromoteActionAnalysisTotalItemData.getItemCode(),
				plannedUnits,
				forecastUnits,
				actualUnits,
				BCnPromoteActionAnalysisType.OVERALL_OVERVIEW.equals(aPromoteActionAnalysisType)
						? plannedUnits - forecastUnits
						: forecastUnits - plannedUnits,
				BCnPromoteActionAnalysisType.OVERALL_OVERVIEW.equals(aPromoteActionAnalysisType)
						? null
						: plannedUpe,
				BCnPromoteActionAnalysisType.OVERALL_OVERVIEW.equals(aPromoteActionAnalysisType)
						? null
						: forecastUpe,
				BCnPromoteActionAnalysisType.OVERALL_OVERVIEW.equals(aPromoteActionAnalysisType)
						? null
						: forecastUpe.subtract(plannedUpe),
				plannedAmountPerUnit,
				forecastAmountPerUnit,
				BCnPromoteActionAnalysisType.OVERALL_OVERVIEW.equals(aPromoteActionAnalysisType)
						? forecastAmountPerUnit
						: actualAmountPerUnit,
				BCnPromoteActionAnalysisType.OVERALL_OVERVIEW.equals(aPromoteActionAnalysisType)
						? plannedAmountPerUnit.subtract(forecastAmountPerUnit)
						: forecastAmountPerUnit.subtract(plannedAmountPerUnit),
				aPromoteActionAnalysisTotalItemData.getPlannedAmount(),
				aPromoteActionAnalysisTotalItemData.getForecastAmount(),
				aPromoteActionAnalysisTotalItemData.getActualAmount(),
				BCnPromoteActionAnalysisType.OVERALL_OVERVIEW.equals(aPromoteActionAnalysisType)
						? aPromoteActionAnalysisTotalItemData.getPlannedAmount().subtract(aPromoteActionAnalysisTotalItemData.getForecastAmount())
						: aPromoteActionAnalysisTotalItemData.getForecastAmount().subtract(aPromoteActionAnalysisTotalItemData.getPlannedAmount())
		);
	}

	private void validatePromoteActionAnalysisFilter(
			BCiSessionUser aSessionUser,
			BCnPromoteActionAnalysisType aPromoteActionAnalysisType,
			BCiPromoteActionAnalysisFilterITO aPromoteActionAnalysisFilterITO,
			Date aFilterValidSince,
			Date aFilterValidUntil) {

		validateFilterDateRange(aFilterValidSince, aFilterValidUntil);

		if (BCnPromoteActionAnalysisType.PROMOTE_ACTION.equals(aPromoteActionAnalysisType)) {
			if (aPromoteActionAnalysisFilterITO.getPromoteActionIdList() != null) {
				throw new IllegalArgumentException(
						"Promote Action filter cannot be used for promote action analysis type: " + aPromoteActionAnalysisType);
			}
		}
		else if (BCnPromoteActionAnalysisType.CAR_MODEL.equals(aPromoteActionAnalysisType)) {
			if (aPromoteActionAnalysisFilterITO.getCarModelIdList() != null) {
				throw new IllegalArgumentException(
						"Car Model filter cannot be used for promote action analysis type: " + aPromoteActionAnalysisType);
			}
			if (aPromoteActionAnalysisFilterITO.getPromoteActionTypeGroupIdList() != null) {
				throw new IllegalArgumentException(
						"Promote Action Type Group filter cannot be used for promote action analysis type: " + aPromoteActionAnalysisType);
			}
			if (aPromoteActionAnalysisFilterITO.getDataSourceTypeList() != null) {
				throw new IllegalArgumentException(
						"Data Source Type filter cannot be used for promote action analysis type: " + aPromoteActionAnalysisType);
			}
		}
		else if (BCnPromoteActionAnalysisType.OVERALL_OVERVIEW.equals(aPromoteActionAnalysisType)) {
			if (aPromoteActionAnalysisFilterITO.getPromoteActionIdList() != null) {
				throw new IllegalArgumentException(
						"Promote Action filter cannot be used for promote action analysis type: " + aPromoteActionAnalysisType);
			}
			if (aPromoteActionAnalysisFilterITO.getCarModelIdList() != null) {
				throw new IllegalArgumentException(
						"Promote Action filter cannot be used for promote action analysis type: " + aPromoteActionAnalysisType);
			}
		}
		else {
			throw new IllegalStateException("Unknown promote action analysis type [" + aPromoteActionAnalysisType + "]!");
		}

		Calendar validSinceCalendar = Calendar.getInstance(BCsLocaleContextHolder.getTimeZone(), BCsLocaleContextHolder.getLocale());
		validSinceCalendar.setTime(aFilterValidSince);

		int year = validSinceCalendar.get(Calendar.YEAR);

		if (aPromoteActionAnalysisFilterITO.getPromoteActionIdList() != null) {
			Set<BCcDataId> availablePromoteActionIdList = resolveAvailablePromoteActionList(
					aFilterValidSince,
					aFilterValidUntil,
					aPromoteActionAnalysisFilterITO.getCustomerCategoryIdList())
					.stream()
					.map(BCcPromoteActionEO::getPromoteActionId)
					.collect(Collectors.toSet());
			List<BCcDataId> invalidPromoteActionIdList = aPromoteActionAnalysisFilterITO.getPromoteActionIdList().stream()
					.filter(e -> !availablePromoteActionIdList.contains(e))
					.collect(Collectors.toList());
			if (!invalidPromoteActionIdList.isEmpty()) {
				String promoteActionIdsString = invalidPromoteActionIdList.stream()
						.map(BCcDataId::toString)
						.collect(Collectors.joining(", "));
				throw new IllegalArgumentException("Promote actions with ids: [" + promoteActionIdsString + "] are not valid for the date period");
			}
		}

		if (aPromoteActionAnalysisFilterITO.getCarModelIdList() != null) {
			Set<BCcDataId> availableCarModelIdList = resolveAvailableCarModelList(year)
					.stream()
					.map(BCcCarModelEO::getCarModelId)
					.collect(Collectors.toSet());
			List<BCcDataId> invalidCarModelIdList = aPromoteActionAnalysisFilterITO.getCarModelIdList().stream()
					.filter(e -> !availableCarModelIdList.contains(e))
					.collect(Collectors.toList());
			if (!invalidCarModelIdList.isEmpty()) {
				String carModelIdsString = invalidCarModelIdList.stream()
						.map(BCcAbstractDataId::toString)
						.collect(Collectors.joining(", "));
				throw new IllegalArgumentException("Car Models with ids: [" + carModelIdsString + "] are not valid for the year: " + year);
			}
		}

		if (aPromoteActionAnalysisFilterITO.getCustomerCategoryIdList() != null) {
			List<BCcDataId> availableCustomerCategoryIdList = resolveAvailableCustomerCategoryIdList(aSessionUser, null, year);
			List<BCcDataId> invalidCustomerCategoryIdList = aPromoteActionAnalysisFilterITO.getCustomerCategoryIdList().stream()
					.filter(e -> !availableCustomerCategoryIdList.contains(e))
					.collect(Collectors.toList());
			if (!invalidCustomerCategoryIdList.isEmpty()) {
				String customerCategoryIdsString = invalidCustomerCategoryIdList.stream()
						.map(BCcAbstractDataId::toString)
						.collect(Collectors.joining(", "));
				throw new IllegalArgumentException(
						"Customer Categories with ids: [" + customerCategoryIdsString + "] are not valid for the year: " + year);
			}
		}

		if (aPromoteActionAnalysisFilterITO.getPromoteActionTypeGroupIdList() != null) {
			Set<BCcDataId> availablePromoteActionTypeGroupIdList = resolveAvailablePromoteActionTypeGroupList()
					.stream()
					.map(BCcPromoteActionTypeGroupEO::getPromoteActionTypeGroupId)
					.collect(Collectors.toSet());
			List<BCcDataId> invalidPromoteActionTypeGroupIdList = aPromoteActionAnalysisFilterITO.getPromoteActionTypeGroupIdList().stream()
					.filter(e -> !availablePromoteActionTypeGroupIdList.contains(e))
					.collect(Collectors.toList());
			if (!invalidPromoteActionTypeGroupIdList.isEmpty()) {
				String promoteActionGroupTypeIdsString = invalidPromoteActionTypeGroupIdList.stream()
						.map(BCcAbstractDataId::toString)
						.collect(Collectors.joining(", "));
				throw new IllegalArgumentException("Promote Action Type Groups with ids: [" + promoteActionGroupTypeIdsString + "] are not valid");
			}
		}

		if (aPromoteActionAnalysisFilterITO.getDataSourceTypeList() != null) {
			Set<BCnDataSourceType> availableDataSourceTypeList = new HashSet<>(resolveAvailableDataSourceTypeList());
			List<BCnDataSourceType> invalidDataSourceTypeList = aPromoteActionAnalysisFilterITO.getDataSourceTypeList().stream()
					.filter(e -> !availableDataSourceTypeList.contains(e))
					.collect(Collectors.toList());
			if (!invalidDataSourceTypeList.isEmpty()) {
				String dataSourceTypesString = invalidDataSourceTypeList.stream()
						.map(Enum::toString)
						.collect(Collectors.joining(", "));
				throw new IllegalArgumentException("The data source types [" + dataSourceTypesString + "] are not valid");
			}
		}

		if (aPromoteActionAnalysisFilterITO.getPlanningSheetAId() != null) {
			if (!BCnPromoteActionAnalysisType.OVERALL_OVERVIEW.equals(aPromoteActionAnalysisType)) {
				throw new IllegalArgumentException(
						"The planning sheet A is not supported for the analysis [" + aPromoteActionAnalysisType + "]!");
			}

			validateFilterPlanningSheet(
					aPromoteActionAnalysisFilterITO.getPlanningSheetAId(),
					year,
					aPromoteActionAnalysisFilterITO.getDataSourceTypeList());
		}
		else {
			if (BCnPromoteActionAnalysisType.OVERALL_OVERVIEW.equals(aPromoteActionAnalysisType)) {
				throw new IllegalArgumentException("The planning sheet A is mandatory for the analysis [" + aPromoteActionAnalysisType + "]!");
			}
		}

		if (aPromoteActionAnalysisFilterITO.getPlanningSheetBId() != null) {
			if (!BCnPromoteActionAnalysisType.OVERALL_OVERVIEW.equals(aPromoteActionAnalysisType)) {
				throw new IllegalArgumentException(
						"The planning sheet B is not supported for the analysis [" + aPromoteActionAnalysisType + "]!");
			}

			validateFilterPlanningSheet(
					aPromoteActionAnalysisFilterITO.getPlanningSheetBId(),
					year,
					aPromoteActionAnalysisFilterITO.getDataSourceTypeList());
		}
		else {
			if (BCnPromoteActionAnalysisType.OVERALL_OVERVIEW.equals(aPromoteActionAnalysisType)) {
				throw new IllegalArgumentException("The planning sheet B is mandatory for the analysis [" + aPromoteActionAnalysisType + "]!");
			}
		}

		if (BCnPromoteActionAnalysisType.OVERALL_OVERVIEW.equals(aPromoteActionAnalysisType)) {
			validateFilterPlanningSheets(
					aPromoteActionAnalysisFilterITO.getPlanningSheetAId(),
					aPromoteActionAnalysisFilterITO.getPlanningSheetBId());
		}

		if (aPromoteActionAnalysisFilterITO.getBaselineBudgetList() != null) {
			if (!BCnPromoteActionAnalysisType.OVERALL_OVERVIEW.equals(aPromoteActionAnalysisType)) {
				throw new IllegalArgumentException(
						"The baseline budget is not supported for the analysis [" + aPromoteActionAnalysisType + "]!");
			}

			Map<BCnCarBrand, BCcDataId> baselineBudgetMap = aPromoteActionAnalysisFilterITO.getBaselineBudgetList().stream()
					.collect(Collectors.toMap(
							BCiPromoteActionAnalysisFilterBaselineBudgetITO::getCarBrand,
							BCiPromoteActionAnalysisFilterBaselineBudgetITO::getBaselineBudgetId));

			List<BCnCarBrand> carBrandList = resolveAvailableCarBrandList(aSessionUser);
			for (BCnCarBrand carBrand : carBrandList) {
				BCcDataId baselineBudgetId = baselineBudgetMap.remove(carBrand);
				if (baselineBudgetId == null) {
					throw new IllegalArgumentException(
							"The baseline budget is missing for the car brand [" + carBrand + "]");
				}

				boolean isBaselineBudgetValid = resolveAvailableBaselineBudgetList(year, carBrand)
						.stream()
						.map(BCcBaselineBudgetEO::getBaselineBudgetId)
						.anyMatch(e -> e.equals(baselineBudgetId));
				if (!isBaselineBudgetValid) {
					throw new IllegalArgumentException(
							"The baseline budget with id: [" + baselineBudgetId + "] is not valid for the given year [" + year + "] and car brand ["
									+ carBrand + "]");
				}
			}

			if (!baselineBudgetMap.isEmpty()) {
				String carBrandValues = StringUtils.join(baselineBudgetMap.values(), ",");
				throw new IllegalArgumentException("The baseline budgets for the car brands [" + carBrandValues + "] are not supported!");
			}
		}
		else {
			if (BCnPromoteActionAnalysisType.OVERALL_OVERVIEW.equals(aPromoteActionAnalysisType)) {
				throw new IllegalArgumentException("The baseline budget(s) are mandatory for the analysis [" + aPromoteActionAnalysisType + "]!");
			}
		}
	}

	private void validateFilterDateRange(Date aValidSince, Date aValidUntil) {

		if (!aValidSince.before(aValidUntil)) {
			throw new IllegalStateException("Valid since has to be before valid until");
		}

		Calendar validSinceCalendar = Calendar.getInstance(BCsLocaleContextHolder.getTimeZone(), BCsLocaleContextHolder.getLocale());
		validSinceCalendar.setTime(aValidSince);

		Calendar validUntilCalendar = Calendar.getInstance(BCsLocaleContextHolder.getTimeZone(), BCsLocaleContextHolder.getLocale());
		validUntilCalendar.setTime(aValidUntil);

		if (validSinceCalendar.get(Calendar.YEAR) != validUntilCalendar.get(Calendar.YEAR)) {
			throw new IllegalArgumentException("Valid since and valid until has to be in the same year");
		}
	}

	private void validateFilterPlanningSheet(BCcDataId aPlanningSheetId, int aYear, Collection<BCnDataSourceType> aDataSourceTypeCollection) {
		boolean isPlanningSheetValid = resolveAvailablePlanningSheetList(aYear, aDataSourceTypeCollection)
				.stream()
				.map(BCcPlanningSheetEO::getPlanningSheetId)
				.anyMatch(aPlanningSheetId::equals);
		if (!isPlanningSheetValid) {
			String message = "Planning sheet with id: [" + aPlanningSheetId + "] is not valid for the given year [" + aYear + "]";
			if (aDataSourceTypeCollection != null && !aDataSourceTypeCollection.isEmpty()) {
				String dataSourceTypes = StringUtils.join(aDataSourceTypeCollection, ",");
				message = message + " and the data source type(s) [" + dataSourceTypes + "]";
			}
			throw new IllegalArgumentException(message);
		}
	}

	private void validateFilterPlanningSheets(BCcDataId aPlanningSheetAId, BCcDataId aPlanningSheetBId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcVolumePlanningSheetEO planningSheetA = planningDAO.getVolumePlanningSheet(aPlanningSheetAId, LockMode.NONE);
		BCcVolumePlanningSheetEO planningSheetB = planningDAO.getVolumePlanningSheet(aPlanningSheetBId, LockMode.NONE);

		if (!planningSheetA.getDataSourceType().equals(planningSheetB.getDataSourceType())) {
			throw new IllegalArgumentException(
					"Planning sheets have to have the same data source type. Found: " + planningSheetA.getDataSourceType() + " and "
							+ planningSheetB.getDataSourceType());
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.GENERATE_PROMOTE_ACTION_ANALYSIS_REPORT)
	public String getPromoteActionAnalysisReportAsyncProcess(
			BCnPromoteActionAnalysisType aPromoteActionAnalysisType,
			BCiPromoteActionAnalysisFilterITO aPromoteActionAnalysisFilterITO) {

		BCiSessionUser sessionUser = getSessionUser();

		Date validSince = normalizeValidSince(sessionUser, aPromoteActionAnalysisFilterITO.getValidSince());
		Date validUntil = normalizeValidUntil(sessionUser, aPromoteActionAnalysisFilterITO.getValidUntil());

		validatePromoteActionAnalysisFilter(sessionUser, aPromoteActionAnalysisType, aPromoteActionAnalysisFilterITO, validSince, validUntil);

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask ->
				createPromoteActionAnalysisReport(
						aPromoteActionAnalysisType,
						aPromoteActionAnalysisFilterITO,
						validSince,
						validUntil,
						aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.GENERATE_PROMOTE_ACTION_ANALYSIS_REPORT)
	public BCcDataId getPromoteActionAnalysisReport(
			BCnPromoteActionAnalysisType aPromoteActionAnalysisType,
			BCiPromoteActionAnalysisFilterITO aPromoteActionAnalysisFilterITO) {

		BCiSessionUser sessionUser = getSessionUser();

		Date validSince = normalizeValidSince(sessionUser, aPromoteActionAnalysisFilterITO.getValidSince());
		Date validUntil = normalizeValidUntil(sessionUser, aPromoteActionAnalysisFilterITO.getValidUntil());

		validatePromoteActionAnalysisFilter(sessionUser, aPromoteActionAnalysisType, aPromoteActionAnalysisFilterITO, validSince, validUntil);

		return createPromoteActionAnalysisReport(
				aPromoteActionAnalysisType,
				aPromoteActionAnalysisFilterITO,
				validSince,
				validUntil,
				null);
	}

	private BCcDataId createPromoteActionAnalysisReport(
			BCnPromoteActionAnalysisType aPromoteActionAnalysisType,
			BCiPromoteActionAnalysisFilterITO aPromoteActionAnalysisFilterITO,
			Date aValidSince,
			Date aValidUntil,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId dataId = getDataReportExecutor().generateReport(
				promoteActionAnalysisReportService,
				aProcessTask,
				() -> resolvePromoteActionAnalysisReportData(
						aPromoteActionAnalysisType,
						aPromoteActionAnalysisFilterITO,
						aValidSince,
						aValidUntil));

		return dataId;
	}

	private BCiPromoteActionAnalysisReportDataOTO resolvePromoteActionAnalysisReportData(
			BCnPromoteActionAnalysisType aPromoteActionAnalysisType,
			BCiPromoteActionAnalysisFilterITO aPromoteActionAnalysisFilterITO,
			Date aValidSince,
			Date aValidUntil) {

		return resolvePromoteActionAnalysisData(
				aPromoteActionAnalysisType,
				aPromoteActionAnalysisFilterITO,
				aValidSince,
				aValidUntil,
				(itemList, totalItem) -> promoteActionAnalysisTOHelper.fillPromoteActionAnalysisReportDataOTO(
						new BCcgdPromoteActionAnalysisReportDataOTO(),
						aPromoteActionAnalysisType,
						itemList,
						totalItem));
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiPlanningSheetKeyValueOTO> getAvailablePlanningSheetList(
			Integer aYear,
			List<BCnDataSourceType> aDataSourceTypeList) {

		List<BCcVolumePlanningSheetEO> volumePlanningSheetList = resolveAvailablePlanningSheetList(aYear, aDataSourceTypeList);

		return volumePlanningSheetList.stream()
				.map(e -> planningTOHelper.fillPlanningSheetKeyValueOTO(
						new BCcgdPlanningSheetKeyValueOTO(),
						e,
						(aPlanningSheetEO) -> volumePlanningCoreService.resolveVolumePlanningSheetName(aPlanningSheetEO.getPlanningSheetId())))
				.collect(Collectors.toList());
	}

	private List<BCcVolumePlanningSheetEO> resolveAvailablePlanningSheetList(
			Integer aYear,
			Collection<BCnDataSourceType> aDataSourceTypeCollection) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		List<BCcVolumePlanningSheetEO> volumePlanningSheetList = planningDAO.getVolumePlanningSheetList(
				aYear,
				List.of(BCnPlanningInstrumentType.VOLUME_FORECAST, BCnPlanningInstrumentType.VOLUME_BUDGET),
				true,
				null,
				aDataSourceTypeCollection,
				null,
				null,
				null);

		return volumePlanningSheetList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableBaselineBudgetList(Integer aYear, BCnCarBrand aCarBrand) {

		List<BCcBaselineBudgetEO> baselineBudgetList = resolveAvailableBaselineBudgetList(aYear, aCarBrand);

		return baselineBudgetList.stream()
				.map(e -> promoteActionTOHelper.fillBaselineBudgetKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e))
				.collect(Collectors.toList());
	}

	private List<BCcBaselineBudgetEO> resolveAvailableBaselineBudgetList(Integer aYear, BCnCarBrand aCarBrand) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcPlanningYearEO planningYearEO = planningDAO.findPlanningYear(aYear);

		if (planningYearEO == null) {
			return Collections.emptyList();
		}

		List<BCcBaselineBudgetEO> baselineBudgetList = budgetDAO.getBaselineBudgetList(
				planningYearEO.getPlanningYearId(),
				aCarBrand,
				null,
				null);

		return baselineBudgetList;
	}

	private List<BCnCarBrand> resolveAvailableCarBrandList(BCiSessionUser aSessionUser) {

		BCiPromoteActionSecurityCondition promoteActionSecurityCondition = promoteActionSecurityResolver.resolvePromoteActionSecurityCondition(
				aSessionUser,
				false);
		BCiCarBrandCondition carBrandCondition = promoteActionSecurityCondition.getCarBrandCondition();
		List<BCnCarBrand> carBrandList = carBrandCondition.getCarBrandSet().stream().sorted().collect(Collectors.toList());

		return carBrandList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePromoteActionList(
			Date aValidSince,
			Date aValidUntil,
			List<BCcDataId> aCustomerCategoryIdList) {

		BCiSessionUser sessionUser = getSessionUser();

		Date validSince = normalizeValidSince(sessionUser, aValidSince);
		Date validUntil = normalizeValidUntil(sessionUser, aValidUntil);

		validateFilterDateRange(validSince, validUntil);

		List<BCcPromoteActionEO> promoteActionList = resolveAvailablePromoteActionList(
				validSince,
				validUntil,
				aCustomerCategoryIdList);

		return promoteActionList.stream()
				.sorted(Comparator.comparing(BCcPromoteActionEO::getPromoteActionName))
				.map(e -> promoteActionAnalysisTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getPromoteActionId(),
						resolveAvailablePromoteActionDisplayName(e)
				))
				.collect(Collectors.toList());
	}

	private String resolveAvailablePromoteActionDisplayName(BCcPromoteActionEO aPromoteActionEO) {
		return aPromoteActionEO.getPromoteActionName() + " (" + aPromoteActionEO.getPromoteActionCode() + ")";
	}

	private List<BCcPromoteActionEO> resolveAvailablePromoteActionList(
			Date aValidSince,
			Date aValidUntil,
			List<BCcDataId> aCustomerCategoryIdList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		List<BCcPromoteActionTypeGroupEO> promoteActionTypeGroupList = resolveAvailablePromoteActionTypeGroupList();
		List<BCcDataId> promoteActionTypeGroupIdList = promoteActionTypeGroupList.stream().map(BCcPromoteActionTypeGroupEO::getPromoteActionTypeGroupId).collect(
				Collectors.toList());

		List<BCcDataId> customerCategoryIdList;
		if (aCustomerCategoryIdList != null) {

			Calendar validSinceCalendar = Calendar.getInstance(BCsLocaleContextHolder.getTimeZone(), BCsLocaleContextHolder.getLocale());
			validSinceCalendar.setTime(aValidSince);
			int year = validSinceCalendar.get(Calendar.YEAR);

			BCcDataId customerCategoryStructureId = resolveCustomerCategoryStructureId(year);

			Map<BCcDataId, Set<BCcDataId>> customerCategoryDescendantMap = aCustomerCategoryIdList.stream()
					.collect(Collectors.toMap(
							e -> e,
							cc -> Stream.of(cc).collect(Collectors.toSet())));

			customerCategoryCoreService.traverseCustomerCategoryStructure(
					customerCategoryStructureId,
					Function.identity(),
					(id, effectiveCustomerCategoryStructureInfo) -> effectiveCustomerCategoryStructureInfo.getParentCustomerCategoryId() != null,
					(parentId, childId) -> {

						Set<BCcDataId> parentDescendantsSet = customerCategoryDescendantMap.computeIfAbsent(
								parentId,
								k -> Stream.of(parentId).collect(Collectors.toSet()));
						Set<BCcDataId> childDescendantsSet = customerCategoryDescendantMap.computeIfAbsent(
								childId,
								k -> Stream.of(childId).collect(Collectors.toSet()));

						parentDescendantsSet.addAll(childDescendantsSet);
					});

			customerCategoryIdList = aCustomerCategoryIdList.stream()
					.flatMap(e -> customerCategoryDescendantMap.get(e).stream())
					.collect(Collectors.toList());
		}
		else {
			customerCategoryIdList = null;
		}

		List<BCcPromoteActionEO> promoteActionList = promoteActionDAO.getPromoteActionList(
				null,
				List.of(BCnPromoteActionVersionState.PUBLISHED),
				promoteActionTypeGroupIdList,
				customerCategoryIdList,
				BCcDateRange.of(null, aValidUntil),
				BCcDateRange.of(aValidSince, null));
		return promoteActionList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarModelList(Integer aYear) {

		List<BCcCarModelEO> carModelList = resolveAvailableCarModelList(aYear);

		return carModelList.stream()
				.map(e -> promoteActionAnalysisTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getCarModelId(),
						e.getCarModelName()))
				.collect(Collectors.toList());
	}

	private List<BCcCarModelEO> resolveAvailableCarModelList(Integer aYear) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCiCarModelSetResolver carModelSetResolver = getApplicationContext().getBean(BCiCarModelSetResolver.class);
		BCcDataId carModelSetId;
		try {
			carModelSetId = carModelSetResolver.resolveCarModelSetId(
					aYear,
					BCnPlanningInstrumentType.VOLUME_FORECAST,
					null);
		}
		catch (BCxDataNotFoundException e) {
			return List.of();
		}

		List<BCcCarModelEO> carModelList = carDAO.getCarModelList(
				carModelSetId,
				true,
				null);
		return carModelList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCustomerCategoryList(Integer aYear) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcDataId customerCategoryStructureId = resolveCustomerCategoryStructureId(aYear);

		List<BCcDataId> customerCategoryIdList = resolveAvailableCustomerCategoryIdList(sessionUser, customerCategoryStructureId, aYear);
		List<BCcEffectiveCustomerCategoryStructureEO> customerCategoryList = customerDAO.getEffectiveCustomerCategoryStructureList(
				customerCategoryStructureId,
				customerCategoryIdList,
				true);

		return customerCategoryList.stream()
				.map(e -> promoteActionAnalysisTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getCustomerCategoryId(),
						e.getCustomerCategoryName()))
				.collect(Collectors.toList());
	}

	private List<BCcDataId> resolveAvailableCustomerCategoryIdList(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryStructureId,
			Integer aYear) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCnMandant currentMandant = aSessionUser.getCurrentMandant();

		BCcDataId customerCategoryStructureId;
		if (aCustomerCategoryStructureId != null) {
			customerCategoryStructureId = aCustomerCategoryStructureId;
		}
		else if (aYear != null) {
			customerCategoryStructureId = resolveCustomerCategoryStructureId(aYear);
		}
		else {
			throw new IllegalArgumentException("Neither customer category structure nor year was specified!");
		}

		if (BCnMandant.AUDI.equals(currentMandant)) {
			BCcCustomerCategoryStructureEO customerCategoryStructureEO = customerDAO.getCustomerCategoryStructure(
					customerCategoryStructureId,
					LockMode.NONE);

			List<BCcDataId> customerCategoryIdList = customerCategoryStructureEO.getCustomerCategoryStructureItemCollection().stream()
					.filter(BCcCustomerCategoryStructureItemEO::isDefaultPlanningCustomerCategory)
					.map(BCcCustomerCategoryStructureItemEO::getCustomerCategory)
					.map(BCcCustomerCategoryEO::getCustomerCategoryId)
					.collect(Collectors.toList());
			return customerCategoryIdList;
		}
		else {
			List<BCcDataId> customerCategoryIdList = customerDAO.getCustomerCategory2ndLevelIdList(
					customerCategoryStructureId,
					null);
			return customerCategoryIdList;
		}
	}

	private BCcDataId resolveCustomerCategoryStructureId(int aYear) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		Integer currentYear = BCsDateTimeUtils.createYearOfDate(
				BCsDateTimeUtils.createCurrentDate(),
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		if (aYear >= currentYear) {
			return customerDAO.getActiveCustomerCategoryStructure().getCustomerCategoryStructureId();
		}
		else {
			return customerDAO.getCustomerCategoryStructureList(null, null)
					.stream()
					.filter(e -> BCnCustomerCategoryStructureState.ACTIVE.equals(e.getCustomerCategoryStructureState())
							|| BCnCustomerCategoryStructureState.EXPIRED.equals(e.getCustomerCategoryStructureState()))
					.filter(e -> BCsDateTimeUtils.createYearOfDate(
							e.getValidUntil(),
							BCsLocaleContextHolder.getTimeZone(),
							BCsLocaleContextHolder.getLocale()).equals(aYear))
					.max(Comparator.comparing(BCcCustomerCategoryStructureEO::getValidUntil))
					.orElseThrow(() -> new IllegalStateException("No customer category structure found for year " + aYear))
					.getCustomerCategoryStructureId();
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePromoteActionTypeGroupList() {

		List<BCcPromoteActionTypeGroupEO> promoteActionTypeGroupList = resolveAvailablePromoteActionTypeGroupList();

		return promoteActionTypeGroupList.stream()
				.sorted(Comparator.comparing(BCcPromoteActionTypeGroupEO::getSortOrder))
				.map(e -> promoteActionAnalysisTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getPromoteActionTypeGroupId(),
						e.getPromoteActionTypeGroupName()
				))
				.collect(Collectors.toList());
	}

	private List<BCcPromoteActionTypeGroupEO> resolveAvailablePromoteActionTypeGroupList() {
		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		List<BCcPromoteActionTypeGroupEO> promoteActionTypeGroupList = promoteActionDAO.getPromoteActionTypeGroupList(true, true);
		return promoteActionTypeGroupList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnDataSourceType> getAvailableDataSourceTypeList() {
		return resolveAvailableDataSourceTypeList();
	}

	private List<BCnDataSourceType> resolveAvailableDataSourceTypeList() {
		return List.of(BCnDataSourceType.DESY_ORDERS, BCnDataSourceType.DELIVERY_TO_CUSTOMER, BCnDataSourceType.WHOLESALE);
	}

	private Date normalizeValidSince(BCiSessionUser aSessionUser, Date aValidSince) {
		return normalizeValidSince(aSessionUser, aValidSince, true);
	}

	private Date normalizeValidUntil(BCiSessionUser aSessionUser, Date aValidUntil) {
		return normalizeValidUntil(aSessionUser, aValidUntil, true);
	}

	private static class BCcPromoteActionAnalysisItemData {

		private BCcDataId itemId;
		private String itemName;
		private String itemCode;

		private BigDecimal plannedUnits;
		private BigDecimal forecastUnits;
		private BigDecimal actualUnits;

		private BigDecimal plannedUpeSum;
		private BigDecimal forecastUpeSum;
		private BigDecimal actualUpeSum;

		private BigDecimal plannedAmount;
		private BigDecimal forecastAmount;
		private BigDecimal actualAmount;

		BCcPromoteActionAnalysisItemData(
				BCcDataId aItemId,
				String aItemName,
				String aItemCode,
				BigDecimal aPlannedUnits,
				BigDecimal aForecastUnits,
				BigDecimal aActualUnits,
				BigDecimal aPlannedUpeSum,
				BigDecimal aForecastUpeSum,
				BigDecimal aActualUpeSum,
				BigDecimal aPlannedAmount,
				BigDecimal aForecastAmount,
				BigDecimal aActualAmount) {

			itemId = aItemId;
			itemName = aItemName;
			itemCode = aItemCode;
			plannedUnits = aPlannedUnits;
			forecastUnits = aForecastUnits;
			actualUnits = aActualUnits;
			plannedUpeSum = aPlannedUpeSum;
			forecastUpeSum = aForecastUpeSum;
			actualUpeSum = aActualUpeSum;
			plannedAmount = aPlannedAmount;
			forecastAmount = aForecastAmount;
			actualAmount = aActualAmount;
		}

		/**
		 * @return the itemId
		 */
		public BCcDataId getItemId() {
			return itemId;
		}

		/**
		 * @param aItemId the itemId
		 */
		public void setItemId(BCcDataId aItemId) {
			itemId = aItemId;
		}

		/**
		 * @return the itemName
		 */
		public String getItemName() {
			return itemName;
		}

		/**
		 * @param aItemName the itemName
		 */
		public void setItemName(String aItemName) {
			itemName = aItemName;
		}

		/**
		 * @return the itemCode
		 */
		public String getItemCode() {
			return itemCode;
		}

		/**
		 * @param aItemCode the itemCode
		 */
		public void setItemCode(String aItemCode) {
			itemCode = aItemCode;
		}

		/**
		 * @return the plannedUnits
		 */
		public BigDecimal getPlannedUnits() {
			return plannedUnits;
		}

		/**
		 * @param aPlannedUnits the plannedUnits
		 */
		public void setPlannedUnits(BigDecimal aPlannedUnits) {
			plannedUnits = aPlannedUnits;
		}

		/**
		 * @return the forecastUnits
		 */
		public BigDecimal getForecastUnits() {
			return forecastUnits;
		}

		/**
		 * @param aForecastUnits the forecastUnits
		 */
		public void setForecastUnits(BigDecimal aForecastUnits) {
			forecastUnits = aForecastUnits;
		}

		/**
		 * @return the actualUnits
		 */
		public BigDecimal getActualUnits() {
			return actualUnits;
		}

		/**
		 * @param aActualUnits the actualUnits
		 */
		public void setActualUnits(BigDecimal aActualUnits) {
			actualUnits = aActualUnits;
		}

		/**
		 * @return the plannedUpeSum
		 */
		public BigDecimal getPlannedUpeSum() {
			return plannedUpeSum;
		}

		/**
		 * @param aPlannedUpeSum the plannedUpeSum
		 */
		public void setPlannedUpeSum(BigDecimal aPlannedUpeSum) {
			plannedUpeSum = aPlannedUpeSum;
		}

		/**
		 * @return the forecastUpeSum
		 */
		public BigDecimal getForecastUpeSum() {
			return forecastUpeSum;
		}

		/**
		 * @param aForecastUpeSum the forecastUpeSum
		 */
		public void setForecastUpeSum(BigDecimal aForecastUpeSum) {
			forecastUpeSum = aForecastUpeSum;
		}

		/**
		 * @return the actualUpeSum
		 */
		public BigDecimal getActualUpeSum() {
			return actualUpeSum;
		}

		/**
		 * @param aActualUpeSum the actualUpeSum
		 */
		public void setActualUpeSum(BigDecimal aActualUpeSum) {
			actualUpeSum = aActualUpeSum;
		}

		/**
		 * @return the plannedAmount
		 */
		public BigDecimal getPlannedAmount() {
			return plannedAmount;
		}

		/**
		 * @param aPlannedAmount the plannedAmount
		 */
		public void setPlannedAmount(BigDecimal aPlannedAmount) {
			plannedAmount = aPlannedAmount;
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
		 * @return the actualAmount
		 */
		public BigDecimal getActualAmount() {
			return actualAmount;
		}

		/**
		 * @param aActualAmount the actualAmount
		 */
		public void setActualAmount(BigDecimal aActualAmount) {
			actualAmount = aActualAmount;
		}

		public static BCcPromoteActionAnalysisItemData fromPromoteActionAnalysisItemEO(
				BCcPromoteActionAnalysisItemEO aPromoteActionAnalysisItemEO,
				BCcDataId aItemId,
				String aItemName,
				String aItemCode) {

			BigDecimal plannedUnits = BCsCommonUtils.coalesce(aPromoteActionAnalysisItemEO.getPlannedUnits(), BigDecimal.ZERO);
			BigDecimal forecastUnits = BCsCommonUtils.coalesce(aPromoteActionAnalysisItemEO.getForecastUnits(), BigDecimal.ZERO);
			BigDecimal actualUnits = BCsCommonUtils.coalesce(aPromoteActionAnalysisItemEO.getActualUnits(), BigDecimal.ZERO);
			return new BCcPromoteActionAnalysisItemData(
					aItemId,
					aItemName,
					aItemCode,
					plannedUnits,
					forecastUnits,
					actualUnits,
					BCsCommonUtils.coalesce(aPromoteActionAnalysisItemEO.getPlannedUpe(), BigDecimal.ZERO).multiply(plannedUnits),
					BCsCommonUtils.coalesce(aPromoteActionAnalysisItemEO.getForecastUpe(), BigDecimal.ZERO).multiply(forecastUnits),
					BCsCommonUtils.coalesce(aPromoteActionAnalysisItemEO.getActualUpe(), BigDecimal.ZERO).multiply(actualUnits),
					BCsCommonUtils.coalesce(aPromoteActionAnalysisItemEO.getPlannedAmount(), BigDecimal.ZERO),
					BCsCommonUtils.coalesce(aPromoteActionAnalysisItemEO.getForecastAmount(), BigDecimal.ZERO),
					BCsCommonUtils.coalesce(aPromoteActionAnalysisItemEO.getActualAmount(), BigDecimal.ZERO));
		}

		public static BCcPromoteActionAnalysisItemData fromPromoteActionAnalysisOverallOverviewValues(
				BigDecimal aUnitsA,
				BigDecimal aUnitsB,
				BigDecimal aBaselineBudgetUpe,
				BigDecimal aActualUpe,
				BigDecimal aAmountA,
				BigDecimal aAmountB,
				BCcCarModelEO aCarModelEO) {

			return new BCcPromoteActionAnalysisItemData(
					aCarModelEO.getCarModelId(),
					aCarModelEO.getCarModelName(),
					aCarModelEO.getCarModelCode(),
					aUnitsA,
					aUnitsB,
					null,
					aBaselineBudgetUpe,
					aActualUpe,
					null,
					aAmountA,
					aAmountB,
					null);
		}

		public static BCcPromoteActionAnalysisItemData add(
				BCcPromoteActionAnalysisItemData aData1,
				BCcPromoteActionAnalysisItemData aData2) {
			BCcDataId itemId = null;
			String itemName = null;
			String itemCode = null;

			if (Objects.equals(aData1.getItemId(), aData2.getItemId())) {
				itemId = aData1.getItemId();
				itemName = aData1.getItemName();
				itemCode = aData1.getItemCode();
			}

			return new BCcPromoteActionAnalysisItemData(
					itemId,
					itemName,
					itemCode,
					BCsCommonUtils.sumBigDecimals(aData1.getPlannedUnits(), aData2.getPlannedUnits()),
					BCsCommonUtils.sumBigDecimals(aData1.getForecastUnits(), aData2.getForecastUnits()),
					BCsCommonUtils.sumBigDecimals(aData1.getActualUnits(), aData2.getActualUnits()),
					BCsCommonUtils.sumBigDecimals(aData1.getPlannedUpeSum(), aData2.getPlannedUpeSum()),
					BCsCommonUtils.sumBigDecimals(aData1.getForecastUpeSum(), aData2.getForecastUpeSum()),
					BCsCommonUtils.sumBigDecimals(aData1.getActualUpeSum(), aData2.getActualUpeSum()),
					BCsCommonUtils.sumBigDecimals(aData1.getPlannedAmount(), aData2.getPlannedAmount()),
					BCsCommonUtils.sumBigDecimals(aData1.getForecastAmount(), aData2.getForecastAmount()),
					BCsCommonUtils.sumBigDecimals(aData1.getActualAmount(), aData2.getActualAmount()));
		}
	}

	private static final class BCcValueLevelKey implements BCiValueLevelKey {

		private final BCcDataId carModelId;
		private final BCcDataId customerCategoryId;

		private BCcValueLevelKey(BCcDataId aCarModelId, BCcDataId aCustomerCategoryId) {
			carModelId = aCarModelId;
			customerCategoryId = aCustomerCategoryId;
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
}
