package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.io.ByteArrayInputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnValueContextType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionDocumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionType;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarModelSetResolver;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiCommonValueLevelData;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiValueLevelKey;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.BCiPromoteActionCoreService;
import com.bcpraha.prj.sdbp.bl.core.system.BCiSystemCoreService;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.parser.BCiPromoteActionBudgetPlanParser;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.common.BCiVolumePlanningSheetTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionBudgetPlanCarBrandDataItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionBudgetPlanCarModelDataItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionBudgetPlanCustomerCategoryDataItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionBudgetPlanDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCcgdPromoteActionBudgetPlanCarBrandTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCcgdPromoteActionBudgetPlanCarModelTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCcgdPromoteActionBudgetPlanCustomerCategoryTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCcgdPromoteActionBudgetPlanTemplateReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCcgdPromoteActionTocDocumentReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCcgdPromoteActionTocDocumentReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionBudgetPlanCarBrandTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionBudgetPlanCarModelTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionBudgetPlanCustomerCategoryTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionBudgetPlanTemplateReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionTocDocumentReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionTocDocumentReportItemOTO;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.budget.BCiBudgetDAO;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiPromoteActionDAO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetCustomerCategoryContextEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetItemEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcUpeEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcUpeItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcValueLevelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionBudgetActualItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionBudgetPlanItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSectionDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSectionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTocTextBlockEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcTocTextBlockEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcDocumentEO;

/**
 * <p>
 * Title: {@link BCcPromoteActionTOResolver}
 * </p>
 * <p>
 * Description: promote action TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 07.08.2019 14:04
 */
@Service
public class BCcPromoteActionTOResolver extends BCcCommonTOResolver implements BCiPromoteActionTOResolver, ApplicationContextAware {

	@Autowired
	private BCcPromoteActionTOHelper promoteActionTOHelper;

	@Autowired
	private BCiPromoteActionBudgetPlanParser promoteActionBudgetPlanParser;

	@Autowired
	private BCiVolumePlanningSheetTOResolver volumePlanningSheetTOResolver;

	@Autowired
	private BCiPromoteActionCoreService promoteActionCoreService;

	@Autowired
	private BCiSystemCoreService systemCoreService;

	private ApplicationContext applicationContext;

	@Override
	public void setApplicationContext(ApplicationContext aApplicationContext) throws BeansException {
		applicationContext = aApplicationContext;
	}

	@Override
	public BCiPromoteActionBudgetPlanTemplateReportDataOTO resolvePromoteActionBudgetPlanTemplateReportData(BCcDataId aPromoteActionVersionId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(aPromoteActionVersionId, LockMode.NONE);

		BCcPromoteActionEO promoteActionEO = promoteActionVersionEO.getPromoteAction();

		BCcVolumePlanningSheetEO volumePlanningSheetEO = resolveVolumePlanningSheet(promoteActionVersionEO);
		BCcCustomerCategoryStructureEO customerCategoryStructureEO = volumePlanningSheetEO.getCustomerCategoryStructure();

		Collection<BCcPromoteActionCarModelEO> promoteActionCarModelCollection = promoteActionVersionEO.getPromoteActionCarModelCollection();
		List<BCcDataId> carModelIdList = promoteActionCarModelCollection.stream()
				.map(BCcPromoteActionCarModelEO::getCarModelId)
				.collect(Collectors.toList());

		Collection<BCcPromoteActionCustomerCategoryEO> promoteActionCustomerCategoryCollection = promoteActionVersionEO.getPromoteActionCustomerCategoryCollection();
		List<BCcDataId> promoteActionCustomerCategoryIdList = promoteActionCustomerCategoryCollection.stream()
				.map(BCcPromoteActionCustomerCategoryEO::getCustomerCategoryId)
				.collect(Collectors.toList());

		List<BCcEffectiveCustomerCategoryStructureEO> promoteActionEffectiveCustomerCategoryStructureList = resolveEffectiveCustomerCategoryStructureList(
				customerCategoryStructureEO,
				promoteActionCustomerCategoryIdList);

		BCcDataId carModelSetId = resolveCarModelSet(promoteActionVersionEO);

		List<BCcCarModelEO> carModelList = carDAO.getCarModelList(carModelSetId, null, carModelIdList);
		Map<BCnCarBrand, List<BCcCarModelEO>> carModelMap = carModelList.stream().collect(Collectors.groupingBy(BCcCarModelEO::getCarBrand));

		List<BCcValueLevelEO> valueLevelList = planningDAO.getValueLevelList(
				carModelIdList,
				promoteActionCustomerCategoryIdList,
				false,
				false);
		Map<Map.Entry<BCcDataId, BCcDataId>, BCcValueLevelEO> valueLevelMap = valueLevelList.stream()
				.collect(Collectors.toMap(
						valueLevelEO -> new AbstractMap.SimpleEntry<>(
								valueLevelEO.getCarModel().getCarModelId(),
								valueLevelEO.getCustomerCategory().getCustomerCategoryId()),
						Function.identity()));

		List<Integer> monthIndexList = resolveMonthIndexList(promoteActionVersionEO);
		Map<BCcDataId, Integer> volumeValueMap = volumePlanningSheetTOResolver.getVolumeValueMap(
				volumePlanningSheetEO,
				BCnValueContextType.PLANNED_DATA,
				monthIndexList);

		List<BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureList = resolveEffectiveCustomerCategoryStructureList(
				customerCategoryStructureEO,
				null);

		BCiUpeResolver upeResolver;
		BCcBaselineBudgetEO baselineBudgetEO = promoteActionEO.getBaselineBudget();
		if (baselineBudgetEO == null) {
			upeResolver = new BCcUpeCache(
					customerCategoryStructureEO,
					promoteActionEO,
					carModelList,
					effectiveCustomerCategoryStructureList,
					monthIndexList,
					planningDAO);
		}
		else {
			List<BCcBaselineBudgetCustomerCategoryContextEO> customerCategoryContextList = budgetDAO.getBaselineBudgetCustomerCategoryContextList(
					baselineBudgetEO.getPlanningYear().getPlanningYearId(),
					baselineBudgetEO.getCustomerCategoryStructure().getCustomerCategoryStructureId());

			upeResolver = new BCcBaselineBudgetUpeResolver(baselineBudgetEO, customerCategoryContextList, effectiveCustomerCategoryStructureList);
		}

		List<BCiPromoteActionBudgetPlanCustomerCategoryTemplateReportItemOTO> promoteActionBudgetPlanCustomerCategoryTemplateReportItemList = promoteActionEffectiveCustomerCategoryStructureList.stream()
				.map(customerCategoryEO -> {

					List<BCiPromoteActionBudgetPlanCarBrandTemplateReportItemOTO> carBrandTemplateReportItemList = Arrays.stream(BCnCarBrand.values())
							.filter(carModelMap::containsKey)
							.map(carBrand -> {

								List<BCiPromoteActionBudgetPlanCarModelTemplateReportItemOTO> carModelTemplateReportItemList = carModelMap.get(carBrand).stream()
										.map(carModelEO -> {

											Map.Entry<BCcDataId, BCcDataId> valueLevelKey = new AbstractMap.SimpleEntry<>(
													carModelEO.getCarModelId(),
													customerCategoryEO.getCustomerCategoryId());
											BCcValueLevelEO valueLevelEO = valueLevelMap.get(valueLevelKey);

											Integer volumeValue = volumeValueMap.get(valueLevelEO.getValueLevelId());
											BigDecimal upe = upeResolver.getUpeValue(customerCategoryEO, carModelEO);

											return promoteActionTOHelper.fillPromoteActionBudgetPlanCarModelTemplateReportItemOTO(
													new BCcgdPromoteActionBudgetPlanCarModelTemplateReportItemOTO(),
													carModelEO,
													volumeValue,
													upe
											);
										})
										.collect(Collectors.toList());

								return promoteActionTOHelper.fillPromoteActionBudgetPlanCarBrandTemplateReportItemOTO(
										new BCcgdPromoteActionBudgetPlanCarBrandTemplateReportItemOTO(),
										carBrand,
										carModelTemplateReportItemList);
							})
							.collect(Collectors.toList());

					return promoteActionTOHelper.fillPromoteActionBudgetPlanCustomerCategoryTemplateReportItemOTO(
							new BCcgdPromoteActionBudgetPlanCustomerCategoryTemplateReportItemOTO(),
							customerCategoryEO.getCustomerCategoryCode(),
							customerCategoryEO.getCustomerCategoryName(),
							carBrandTemplateReportItemList
					);
				})
				.collect(Collectors.toList());

		Date validSince = promoteActionVersionEO.getValidSince();
		BigDecimal vatRate = systemCoreService.getVatRate(validSince);

		BCiPromoteActionBudgetPlanTemplateReportDataOTO promoteActionPlanTemplateReportDataOTO = promoteActionTOHelper.fillPromoteActionBudgetPlanTemplateReportDataOTO(
				new BCcgdPromoteActionBudgetPlanTemplateReportDataOTO(),
				promoteActionVersionEO,
				vatRate,
				promoteActionBudgetPlanCustomerCategoryTemplateReportItemList);

		return promoteActionPlanTemplateReportDataOTO;
	}

	private List<Integer> resolveMonthIndexList(BCcPromoteActionVersionEO aPromoteActionVersionEO) {

		Calendar validSince = Calendar.getInstance();
		validSince.setTime(aPromoteActionVersionEO.getValidSince());
		int validSinceMonth = validSince.get(Calendar.MONTH);

		Calendar validUntil = Calendar.getInstance();
		validUntil.setTime(aPromoteActionVersionEO.getValidUntil());
		int validUntilMonth = validUntil.get(Calendar.MONTH);

		return IntStream
				.range(validSinceMonth, validUntilMonth + 1)
				.boxed()
				.collect(Collectors.toList());
	}

	@Override
	public BCiPromoteActionTocDocumentReportDataOTO resolvePromoteActionTocDocumentReportData(
			BCcDataId aPromoteActionVersionId,
			BCnPromoteActionSectionDocumentType aDocumentType) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(aPromoteActionVersionId, LockMode.NONE);

		List<BCiPromoteActionTocDocumentReportItemOTO> reportItemList = promoteActionVersionEO.getPromoteActionTocTextBlockCollection().stream()
				.sorted(Comparator.comparing(BCcPromoteActionTocTextBlockEO::getSortOrder))
				.map(BCcPromoteActionTocTextBlockEO::getTocTextBlock)
				.filter(tocTextBlockEO -> resolveIsActiveTocTextBlock(tocTextBlockEO, aDocumentType))
				.map(tocTextBlockEO -> promoteActionTOHelper.fillPromoteActionTocDocumentReportItemOTO(
						new BCcgdPromoteActionTocDocumentReportItemOTO(),
						tocTextBlockEO))
				.collect(Collectors.toList());

		BCiPromoteActionTocDocumentReportDataOTO reportDataOTO = promoteActionTOHelper.fillPromoteActionTocDocumentReportDataOTO(
				new BCcgdPromoteActionTocDocumentReportDataOTO(),
				aDocumentType,
				promoteActionVersionEO,
				reportItemList);
		return reportDataOTO;
	}

	private boolean resolveIsActiveTocTextBlock(BCcTocTextBlockEO aTocTextBlockEO, BCnPromoteActionSectionDocumentType aDocumentType) {

		/* HPTASK roman.kunovsky 27.10.2022 17:31 It still has to be clarified with Dominique  */
//		if (!aTocTextBlockEO.isActive()) {
//			return false;
//		}
		switch (aDocumentType) {
		case INTERNAL:
			return aTocTextBlockEO.isForInternal();
		case DEALER:
			return aTocTextBlockEO.isForDealer();
		case CUSTOMER:
			return aTocTextBlockEO.isForCustomer();
		default:
			throw new IllegalStateException("Unexpected value: " + aDocumentType);
		}
	}

	@Override
	public void updatePromoteActionBudgetPlanData(BCcDataId aPromoteActionVersionId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(aPromoteActionVersionId, LockMode.NONE);

		BCcPromoteActionSectionEO promoteActionSectionEO = promoteActionVersionEO.getPromoteActionSection(BCnPromoteActionSectionType.BUDGET);
		if (promoteActionSectionEO == null) {
			throw new IllegalStateException(
					"The budget promote action section is not available for the version [" + aPromoteActionVersionId + "]!");
		}

		// If planned data is changed we have to delete all existing actual items so the data integrity is maintained
		deletePromoteActionBudgetActualItems(promoteActionSectionEO.getPromoteActionBudgetActualItemCollection());

		Collection<BCcPromoteActionBudgetPlanItemEO> promoteActionBudgetPlanItemCollection = promoteActionSectionEO.getPromoteActionBudgetPlanItemCollection();
		BCcPromoteActionSectionDocumentEO promoteActionSectionDocumentEO = promoteActionSectionEO.getPromoteActionSectionDocument(
				BCnPromoteActionSectionDocumentType.BUDGET_PLAN);
		if (promoteActionSectionDocumentEO == null) {
			deletePromoteActionBudgetPlanItems(promoteActionBudgetPlanItemCollection);
			return;
		}
		BCcDocumentEO documentEO = promoteActionSectionDocumentEO.getDocument();

		byte[] resourceData = BCsCommonDaoUtils.decodeResourceBinaryData(documentEO.getResourceData());
		ByteArrayInputStream is = new ByteArrayInputStream(resourceData);
		BCiPromoteActionBudgetPlanDataITO budgetPlanDataITO = promoteActionBudgetPlanParser.parse(is);

		Set<BCcPromoteActionBudgetPlanItemEO> promoteActionBudgetPlanItemToDeleteSet = new HashSet<>(
				promoteActionBudgetPlanItemCollection);
		Map<BCcDataId, BCcPromoteActionBudgetPlanItemEO> planItemMap = promoteActionBudgetPlanItemCollection.stream()
				.collect(Collectors.toMap(
						pi -> pi.getValueLevel().getValueLevelId(),
						pi -> pi
				));

		BCcVolumePlanningSheetEO volumePlanningSheetEO = resolveVolumePlanningSheet(promoteActionVersionEO);
		BCcCustomerCategoryStructureEO customerCategoryStructureEO = volumePlanningSheetEO.getCustomerCategoryStructure();

		List<BCcCarModelEO> carModelList = resolveCarModelList(promoteActionVersionEO);
		Map<BCnCarBrand, Map<String, BCcCarModelEO>> carBrandModelMap = resolveCarModelCodeCarModelMap(carModelList);
		List<BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureList = resolveEffectiveCustomerCategoryStructureList(
				customerCategoryStructureEO, null);
		Map<String, BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureMap = resolveCustomerCategoryCodeEffectiveCustomerCategoryStructureMap(
				effectiveCustomerCategoryStructureList);

		validatePromoteActionBudgetPlanData(promoteActionVersionEO, effectiveCustomerCategoryStructureMap, budgetPlanDataITO);

		Map<BCiValueLevelKey, BCcPromoteActionBudgetPlanTemporaryItem> data = new HashMap<>();

		for (BCiPromoteActionBudgetPlanCustomerCategoryDataItemITO customerCategoryItem : budgetPlanDataITO.getCustomerCategoryDataItemList()) {
			BCcEffectiveCustomerCategoryStructureEO customerCategory = effectiveCustomerCategoryStructureMap.get(customerCategoryItem.getCustomerCategoryCode());

			for (BCiPromoteActionBudgetPlanCarBrandDataItemITO carBrandItem : customerCategoryItem.getCarBrandDataItemList()) {
				Map<String, BCcCarModelEO> carModelMap = carBrandModelMap.get(carBrandItem.getCarBrand());
				for (BCiPromoteActionBudgetPlanCarModelDataItemITO carModelItem : carBrandItem.getCarModelDataItemList()) {
					BCcCarModelEO carModel = carModelMap.get(carModelItem.getCarModelCode());
					data.put(
							new BCcValueLevelKey(carModel.getCarModelId(), customerCategory.getCustomerCategoryId()),
							createPromoteActionBudgetPlanTemporaryItem(carModelItem));
				}
			}
		}

		List<BCcValueLevelEO> valueLevelList = planningDAO.getValueLevelList(
				carModelList.stream().map(BCcCarModelEO::getCarModelId).collect(Collectors.toList()),
				effectiveCustomerCategoryStructureList.stream().map(BCcEffectiveCustomerCategoryStructureEO::getCustomerCategoryId).collect(
						Collectors.toList()),
				true,
				true
		);
		Map<Pair<BCcDataId, BCcDataId>, BCcValueLevelEO> valueLevelMap = valueLevelList.stream()
				.collect(Collectors.toMap(
						vl -> Pair.of(
								vl.getCarModel() == null ? null : vl.getCarModel().getCarModelId(),
								vl.getCustomerCategory() == null ? null : vl.getCustomerCategory().getCustomerCategoryId()),
						vl -> vl
				));

		promoteActionCoreService.updatePromoteActionBudgetData(
				data,
				aPromoteActionVersionId,
				BCcPromoteActionBudgetPlanTemporaryItem::new,
				(tempItem1, tempItem2) -> {
					tempItem1.setUpeSum(tempItem1.getUpeSum().add(tempItem2.getUpeSum()));
					tempItem1.setUpeCount(tempItem1.getUpeCount() + tempItem2.getUpeCount());
					tempItem1.setDefaultPlannedBudgetPerCar(null);
					tempItem1.setPlannedBudget(tempItem1.getPlannedBudget().add(tempItem2.getPlannedBudget()));
					tempItem1.setTotalVolumeValue(BCsCommonUtils.sumIntegers(tempItem1.getTotalVolumeValue(), tempItem2.getTotalVolumeValue()));
					tempItem1.setVolumeValue(tempItem1.getVolumeValue() + tempItem2.getVolumeValue());
					tempItem1.setPlannedVolumeValue(tempItem1.getPlannedVolumeValue() + tempItem2.getPlannedVolumeValue());
					return tempItem1;
				},
				tempItem -> {
					BCcPromoteActionBudgetPlanItemEO itemEO = createPromoteActionBudgetPlanItemEO(
							tempItem,
							planItemMap,
							valueLevelMap,
							promoteActionSectionEO);

					promoteActionBudgetPlanItemToDeleteSet.remove(itemEO);
					promoteActionDAO.insertPromoteActionBudgetPlanItem(itemEO);
				});

		deletePromoteActionBudgetPlanItems(promoteActionBudgetPlanItemToDeleteSet);
	}

	private void deletePromoteActionBudgetActualItems(Collection<BCcPromoteActionBudgetActualItemEO> aItemCollection) {
		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();
		List<BCcPromoteActionBudgetActualItemEO> promoteActionBudgetActualItemList = new ArrayList<>(aItemCollection);
		for (BCcPromoteActionBudgetActualItemEO promoteActionBudgetActualItemEO : promoteActionBudgetActualItemList) {
			promoteActionDAO.deletePromoteActionBudgetActualItem(promoteActionBudgetActualItemEO);
		}

	}

	private void deletePromoteActionBudgetPlanItems(Collection<BCcPromoteActionBudgetPlanItemEO> aItemCollection) {
		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();
		List<BCcPromoteActionBudgetPlanItemEO> promoteActionBudgetPlanItemList = new ArrayList<>(aItemCollection);
		for (BCcPromoteActionBudgetPlanItemEO item : promoteActionBudgetPlanItemList) {
			promoteActionDAO.deletePromoteActionBudgetPlanItem(item);
		}
	}

	@Override
	public List<BCcCarModelEO> resolveCarModelList(BCcPromoteActionVersionEO aPromoteActionVersionEO) {
		List<BCcCarModelEO> carModelList = aPromoteActionVersionEO.getPromoteActionCarModelCollection().stream()
				.map(BCcPromoteActionCarModelEO::getCarModel)
				.collect(Collectors.toList());

		if (carModelList.isEmpty()) {
			return carModelList;
		}

		BCcDataId carModelSetId = resolveCarModelSet(aPromoteActionVersionEO);
		carModelList = BCsCommonDaoUtils.sortCarModelList(carModelSetId, carModelList);

		return carModelList;
	}

	private BCcDataId resolveCarModelSet(BCcPromoteActionVersionEO aPromoteActionVersionEO) {

		BCcVolumePlanningSheetEO volumePlanningSheetEO = resolveVolumePlanningSheet(aPromoteActionVersionEO);
		BCnDataSourceType dataSourceType = volumePlanningSheetEO.getDataSourceType();

		BCcPlanningInstrumentInputEO planningInstrumentInputEO = volumePlanningSheetEO.getPlanningInstrumentVersion().getPlanningInstrumentInput();
		BCcPlanningInstrumentEO planningInstrumentEO = planningInstrumentInputEO.getPlanningInstrument();
		Integer year = planningInstrumentEO.getPlanningYear().getYear();
		BCnPlanningInstrumentType planningInstrumentType = planningInstrumentEO.getPlanningInstrumentType();

		final BCiCarModelSetResolver carModelSetResolver = applicationContext.getBean(BCiCarModelSetResolver.class);

		BCcDataId carModelSetId = carModelSetResolver.resolveCarModelSetId(year, planningInstrumentType, dataSourceType);
		return carModelSetId;
	}

	private Map<BCnCarBrand, Map<String, BCcCarModelEO>> resolveCarModelCodeCarModelMap(List<BCcCarModelEO> aCarModelList) {

		return aCarModelList.stream().collect(Collectors.groupingBy(
				BCcCarModelEO::getCarBrand,
				Collectors.toMap(BCcCarModelEO::getCarModelCode, m -> m)));
	}

	private List<BCcEffectiveCustomerCategoryStructureEO> resolveEffectiveCustomerCategoryStructureList(
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO,
			List<BCcDataId> aCustomerCategoryIdList) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcEffectiveCustomerCategoryStructureEO> ret = customerDAO.getEffectiveCustomerCategoryStructureList(
				aCustomerCategoryStructureEO.getCustomerCategoryStructureId(),
				aCustomerCategoryIdList,
				true);

		return ret;
	}

	private Map<String, BCcEffectiveCustomerCategoryStructureEO> resolveCustomerCategoryCodeEffectiveCustomerCategoryStructureMap(List<BCcEffectiveCustomerCategoryStructureEO> aEffectiveCustomerCategoryStructureList) {
		Map<String, BCcEffectiveCustomerCategoryStructureEO> ret = aEffectiveCustomerCategoryStructureList.stream()
				.collect(Collectors.toMap(
						BCcEffectiveCustomerCategoryStructureEO::getCustomerCategoryCode,
						e -> e));
		return ret;
	}

	private void validatePromoteActionBudgetPlanData(
			BCcPromoteActionVersionEO aPromoteActionVersion,
			Map<String, BCcEffectiveCustomerCategoryStructureEO> aEffectiveCustomerCategoryStructureMap,
			BCiPromoteActionBudgetPlanDataITO aBudgetPlanDataITO) {

		BCnDataSourceType expectedDataSourceType = aPromoteActionVersion.getPromoteAction().getDataSourceType();
		if (!expectedDataSourceType.equals(aBudgetPlanDataITO.getDataSourceType())) {
			throw localizableException(
					BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_REPORT_WRONG_DATA_SOURCE_TYPE),
					BCnMessageType.ERROR);
		}

		Set<BCcDataId> customerCategoryIdSet = aPromoteActionVersion.getPromoteActionCustomerCategoryCollection().stream()
				.map(BCcPromoteActionCustomerCategoryEO::getCustomerCategory)
				.map(BCcCustomerCategoryEO::getCustomerCategoryId)
				.collect(Collectors.toSet());
		Map<BCnCarBrand, Set<String>> carBrandModelCodeMap = aPromoteActionVersion.getPromoteActionCarModelCollection().stream()
				.map(BCcPromoteActionCarModelEO::getCarModel)
				.collect(Collectors.groupingBy(BCcCarModelEO::getCarBrand, Collectors.mapping(BCcCarModelEO::getCarModelCode, Collectors.toSet())));

		boolean removed;
		for (BCiPromoteActionBudgetPlanCustomerCategoryDataItemITO customerCategoryItem : aBudgetPlanDataITO.getCustomerCategoryDataItemList()) {

			BCcEffectiveCustomerCategoryStructureEO effectiveCustomerCategoryStructureEO = aEffectiveCustomerCategoryStructureMap.get(
					customerCategoryItem.getCustomerCategoryCode());
			removed = customerCategoryIdSet.remove(effectiveCustomerCategoryStructureEO.getCustomerCategoryId());
			if (!removed) {
				throw localizableException(
						BCsLocalizator.getText(
								BCrgSDBPBundle.PLANNING_MONETARY_ACTION_REPORT_EXTRA_CUSTOMER_CATEGORY),
						BCnMessageType.ERROR);
			}

			Map<BCnCarBrand, Set<String>> localCarBrandModelCodeMap = new HashMap<>(carBrandModelCodeMap);
			for (BCiPromoteActionBudgetPlanCarBrandDataItemITO carBrandItem : customerCategoryItem.getCarBrandDataItemList()) {
				Set<String> carModelCodeSet = localCarBrandModelCodeMap.remove(carBrandItem.getCarBrand());
				carModelCodeSet = carModelCodeSet == null ? new HashSet<>() : new HashSet<>(carModelCodeSet);
				for (BCiPromoteActionBudgetPlanCarModelDataItemITO carModelItem : carBrandItem.getCarModelDataItemList()) {
					removed = carModelCodeSet.remove(carModelItem.getCarModelCode());
					if (!removed) {
						throw localizableException(
								BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_REPORT_EXTRA_CAR_MODEL),
								BCnMessageType.ERROR);
					}

					if (carModelItem.getAverageUpe() == null) {
						throw localizableException(
								BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_REPORT_EMPTY_UPE),
								BCnMessageType.ERROR);
					}

					if (carModelItem.getVolumeValue() == null && carModelItem.getPlannedVolumeValue() == null) {
						throw localizableException(
								BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_REPORT_VOLUME_VALUE_MUST_BE_FILLED),
								BCnMessageType.ERROR);
					}
					if ((carModelItem.getPlannedVolumeValue() == null && carModelItem.getPlannedVolumeValueRate() == null) || (
							carModelItem.getPlannedVolumeValue() != null && carModelItem.getPlannedVolumeValueRate() != null)) {
						throw localizableException(
								BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_REPORT_UNIQUE_PLANNED_VOLUME_VALUE),
								BCnMessageType.ERROR);
					}
					if ((carModelItem.getPlannedBudgetPerCar() == null && carModelItem.getPlannedBudgetPerCarRate() == null) || (
							carModelItem.getPlannedBudgetPerCar() != null && carModelItem.getPlannedBudgetPerCarRate() != null)) {
						throw localizableException(
								BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_REPORT_UNIQUE_BUDGET_PER_CAR),
								BCnMessageType.ERROR);
					}
				}
				if (!carModelCodeSet.isEmpty()) {
					throw localizableException(
							BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_REPORT_MISSING_CAR_MODEL),
							BCnMessageType.ERROR);
				}
			}

			if (!localCarBrandModelCodeMap.isEmpty()) {
				throw localizableException(
						BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_REPORT_MISSING_CAR_MODEL),
						BCnMessageType.ERROR);
			}

		}
		if (!customerCategoryIdSet.isEmpty()) {
			throw localizableException(
					BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_REPORT_MISSING_CUSTOMER_CATEGORY),
					BCnMessageType.ERROR);
		}
	}

	public BCcVolumePlanningSheetEO resolveVolumePlanningSheet(BCcPromoteActionVersionEO aPromoteActionVersionEO) {

		BCcVolumePlanningSheetEO volumePlanningSheetEO = aPromoteActionVersionEO.getVolumePlanningSheet();
		if (volumePlanningSheetEO == null) {
			throw new IllegalStateException(
					"The volume planning sheet is not specified! Invalid promote action version ["
							+ aPromoteActionVersionEO.getPromoteActionVersionId() + "]!");
		}

		return volumePlanningSheetEO;
	}

	private BCcPromoteActionBudgetPlanTemporaryItem createPromoteActionBudgetPlanTemporaryItem(BCiPromoteActionBudgetPlanCarModelDataItemITO aCarModelDataITO) {

		BCcPromoteActionBudgetPlanTemporaryItem ret = new BCcPromoteActionBudgetPlanTemporaryItem();

		Integer plannedVolumeValue = aCarModelDataITO.getPlannedVolumeValue();
		if (plannedVolumeValue == null) {
			plannedVolumeValue = aCarModelDataITO.getPlannedVolumeValueRate().multiply(BigDecimal.valueOf(aCarModelDataITO.getVolumeValue()))
					.setScale(0, RoundingMode.HALF_UP).intValue();
		}
		ret.setPlannedVolumeValue(plannedVolumeValue);

		int upeCount = plannedVolumeValue > 0 ? plannedVolumeValue : 1;
		ret.setUpeSum(BCsCommonUtils.multiplyBigDecimals(aCarModelDataITO.getAverageUpe(), upeCount, aCarModelDataITO.getAverageUpe().scale()));
		ret.setUpeCount(upeCount);

		ret.setTotalVolumeValue(aCarModelDataITO.getTotalVolumeValue());
		ret.setVolumeValue(aCarModelDataITO.getVolumeValue());

		BigDecimal plannedBudgetPerCar = aCarModelDataITO.getPlannedBudgetPerCar();
		if (plannedBudgetPerCar == null) {
			plannedBudgetPerCar = aCarModelDataITO.getPlannedBudgetPerCarRate().multiply(aCarModelDataITO.getAverageUpe());
		}

		ret.setDefaultPlannedBudgetPerCar(plannedBudgetPerCar);
		ret.setPlannedBudget(plannedBudgetPerCar.multiply(BigDecimal.valueOf(plannedVolumeValue)));

		return ret;

	}

	private BCcPromoteActionBudgetPlanItemEO createPromoteActionBudgetPlanItemEO(
			BCcPromoteActionBudgetPlanTemporaryItem aTemporaryItem,
			Map<BCcDataId, BCcPromoteActionBudgetPlanItemEO> aPlanItemMap,
			Map<Pair<BCcDataId, BCcDataId>, BCcValueLevelEO> aValueLevelMap,
			BCcPromoteActionSectionEO aPromoteActionSectionEO) {

		BCcValueLevelEO valueLevelEO = aValueLevelMap.computeIfAbsent(
				Pair.of(aTemporaryItem.getCarModelId(), aTemporaryItem.getCustomerCategoryId()),
				p -> getDaoManager().getPlanningDAO().getValueLevel(p.getLeft(), p.getRight()));

		BCcPromoteActionBudgetPlanItemEO itemEO = aPlanItemMap.computeIfAbsent(
				valueLevelEO.getValueLevelId(),
				valueLevelId -> {
					BCcPromoteActionBudgetPlanItemEO ret = new BCcPromoteActionBudgetPlanItemEO();
					ret.setValueLevel(valueLevelEO);
					ret.setPromoteActionSection(aPromoteActionSectionEO);
					return ret;
				});

		itemEO.setPlannedVolumeValue(aTemporaryItem.getPlannedVolumeValue());
		itemEO.setTotalVolumeValue(aTemporaryItem.getTotalVolumeValue());
		itemEO.setVolumeValue(aTemporaryItem.getVolumeValue());
		itemEO.setPlannedBudget(aTemporaryItem.getPlannedBudget());

		BigDecimal plannedBudgetPerCar;
		if (aTemporaryItem.getPlannedVolumeValue() > 0) {
			plannedBudgetPerCar = aTemporaryItem.getPlannedBudget()
					.divide(BigDecimal.valueOf(aTemporaryItem.getPlannedVolumeValue()), RoundingMode.HALF_UP);
		}
		else {
			if (BCsCommonUtils.bigDecimalsEqual(aTemporaryItem.getPlannedBudget(), BigDecimal.ZERO)) {
				if (aTemporaryItem.getDefaultPlannedBudgetPerCar() != null) {
					plannedBudgetPerCar = aTemporaryItem.getDefaultPlannedBudgetPerCar();
				}
				else {
					plannedBudgetPerCar = BigDecimal.ZERO;
				}
			}
			else {
				throw new IllegalStateException(
						"The planned volume value is zero while the planned budget is greater than 0. Something is wrong here");
			}
		}

		BigDecimal upe;
		if (aTemporaryItem.getUpeCount() > 0) {
			upe = BCsCommonUtils.divideBigDecimals(
					aTemporaryItem.getUpeSum(),
					aTemporaryItem.getUpeCount(),
					0);
		}
		else {
			if (BCsCommonUtils.bigDecimalsEqual(aTemporaryItem.getUpeSum(), BigDecimal.ZERO)) {
				upe = BigDecimal.ZERO;
			}
			else {
				throw new IllegalStateException(
						"The amount of upes is zero while the sum of the zero upes is greater than 0. Something is wrong here");
			}
		}

		if (BCsCommonUtils.bigDecimalsEqual(
				upe,
				BigDecimal.ZERO)) { // this is here because we are not sure yet, whether the zero value is allowed or not
			throw localizableException(BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_REPORT_ZERO_UPE), BCnMessageType.ERROR);
		}

		BigDecimal totalVolumeValueRate;
		if (aTemporaryItem.getTotalVolumeValue() != null && aTemporaryItem.getTotalVolumeValue() > 0) {
			totalVolumeValueRate = BCsCommonUtils.divideIntegersAsPercentage(
							aTemporaryItem.getPlannedVolumeValue(),
							aTemporaryItem.getTotalVolumeValue())
					.setScale(4, RoundingMode.HALF_UP);
		}
		else {
			if (aTemporaryItem.getPlannedVolumeValue().equals(0)) {
				totalVolumeValueRate = BigDecimal.ZERO;
			}
			else {
				totalVolumeValueRate = null;
			}
		}

		BigDecimal plannedVolumeValueRate;
		if (aTemporaryItem.getVolumeValue() > 0) {
			plannedVolumeValueRate = BCsCommonUtils.divideIntegersAsPercentage(
							aTemporaryItem.getPlannedVolumeValue(),
							aTemporaryItem.getVolumeValue())
					.setScale(4, RoundingMode.HALF_UP);
		}
		else {
			if (aTemporaryItem.getPlannedVolumeValue().equals(0)) {
				plannedVolumeValueRate = BigDecimal.ZERO;
			}
			else {
				plannedVolumeValueRate = null;
			}
		}

		BigDecimal plannedBudgetPerCarRate;
		if (!BCsCommonUtils.bigDecimalsEqual(upe, BigDecimal.ZERO)) {
			plannedBudgetPerCarRate = BCsCommonUtils.divideBigDecimalsAsPercentage(
							plannedBudgetPerCar,
							upe)
					.setScale(1, RoundingMode.HALF_UP);
		}
		else {
			if (BCsCommonUtils.bigDecimalsEqual(plannedBudgetPerCar, BigDecimal.ZERO)) {
				plannedBudgetPerCarRate = BigDecimal.ZERO;
			}
			else {
				plannedBudgetPerCarRate = null;
			}
		}

		itemEO.setUpe(upe);
		itemEO.setPlannedBudgetPerCar(plannedBudgetPerCar.setScale(5, RoundingMode.HALF_UP));
		itemEO.setTotalVolumeValueRate(totalVolumeValueRate);
		itemEO.setPlannedVolumeValueRate(plannedVolumeValueRate);
		itemEO.setPlannedBudgetPerCarRate(plannedBudgetPerCarRate);
		itemEO.setPlannedBudget(itemEO.getPlannedBudget().setScale(0, RoundingMode.HALF_UP));

		return itemEO;
	}

	private interface BCiUpeResolver {
		BigDecimal getUpeValue(BCcEffectiveCustomerCategoryStructureEO aCustomerCategoryEO, BCcCarModelEO aCarModelEO);
	}

	private static final class BCcUpeCache implements BCiUpeResolver {

		private final BCcDataId customerCategoryStructureId;
		private final Integer year;
		private final List<BCcDataId> carModelIdList;
		private final List<BCnPlanningMonth> monthList;
		private final Map<BCcDataId, BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureMap;
		private final BCiPlanningDAO planningDAO;

		private final Map<BCcDataId, Map<BCcCarModelEO, BigDecimal>> cache = new HashMap<>();

		private BCcUpeCache(
				BCcCustomerCategoryStructureEO aCustomerCategoryStructure,
				BCcPromoteActionEO aPromoteActionEO,
				List<BCcCarModelEO> aCarModelList,
				List<BCcEffectiveCustomerCategoryStructureEO> aEffectiveCustomerCategoryStructureList,
				List<Integer> aMonthIndexList,
				BCiPlanningDAO aPlanningDAO) {

			customerCategoryStructureId = aCustomerCategoryStructure.getCustomerCategoryStructureId();
			year = aPromoteActionEO.getPlanningYear().getYear();
			carModelIdList = aCarModelList.stream().map(BCcCarModelEO::getCarModelId).collect(Collectors.toList());
			monthList = aMonthIndexList.stream().map(BCnPlanningMonth::findMonth).collect(Collectors.toList());
			effectiveCustomerCategoryStructureMap = aEffectiveCustomerCategoryStructureList.stream().collect(Collectors.toMap(
					BCcEffectiveCustomerCategoryStructureEO::getCustomerCategoryId,
					c -> c));
			planningDAO = aPlanningDAO;
		}

		@Override
		public BigDecimal getUpeValue(BCcEffectiveCustomerCategoryStructureEO aCustomerCategory, BCcCarModelEO aCarModelEO) {
			BCcDataId currCustomerCategoryId = aCustomerCategory.getCustomerCategoryId();
			List<BCcDataId> customerCategoryIdList = new ArrayList<>();

			while (true) {

				Map<BCcCarModelEO, BigDecimal> carModelUpeValueMap = cache.get(currCustomerCategoryId);
				if (carModelUpeValueMap != null) {
					for (BCcDataId customerCategoryId : customerCategoryIdList) {
						cache.put(customerCategoryId, carModelUpeValueMap);
					}
					return carModelUpeValueMap.get(aCarModelEO);
				}

				customerCategoryIdList.add(currCustomerCategoryId);

				BCcUpeEO currUpe;
				if (currCustomerCategoryId != null) {

					currUpe = planningDAO.findUpe(
							customerCategoryStructureId,
							currCustomerCategoryId,
							false,
							true,
							BCnPlanningInstrumentType.SALES_SUPPORT_FORECAST,
							year);
					if (currUpe == null) {
						BCcEffectiveCustomerCategoryStructureEO currCustomerCategory = effectiveCustomerCategoryStructureMap.get(
								currCustomerCategoryId);
						currCustomerCategoryId = currCustomerCategory.getParentCustomerCategoryId();
						continue;
					}
				}
				else {
					currUpe = planningDAO.findUpe(
							customerCategoryStructureId,
							null,
							true,
							true,
							BCnPlanningInstrumentType.SALES_SUPPORT_FORECAST,
							year);
					if (currUpe == null) {
						return null;
					}
				}

				Map<BCcCarModelEO, List<BCcUpeItemEO>> carModelUpeItemListMap = planningDAO.getUpeItemList(
								currUpe.getUpeId(),
								null,
								carModelIdList,
								monthList)
						.stream()
						.collect(Collectors.groupingBy(BCcUpeItemEO::getCarModel));

				Map<BCcCarModelEO, BigDecimal> currCarModelUpeValueMap = carModelUpeItemListMap.entrySet().stream()
						.collect(Collectors.toMap(
								Map.Entry::getKey,
								e -> {
									List<BCcUpeItemEO> currUpeItemList = e.getValue();
									BigDecimal currUpeSum = currUpeItemList.stream()
											.map(BCcUpeItemEO::getUpeValue)
											.reduce(BigDecimal.ZERO, BigDecimal::add);
									return currUpeSum.divide(BigDecimal.valueOf(currUpeItemList.size()), 0, RoundingMode.HALF_UP);
								}
						));

				for (BCcDataId customerCategoryId : customerCategoryIdList) {
					cache.put(customerCategoryId, currCarModelUpeValueMap);
				}
				return currCarModelUpeValueMap.get(aCarModelEO);

			}
		}
	}

	private static class BCcBaselineBudgetUpeResolver implements BCiUpeResolver {

		private final Map<Pair<BCcDataId, BCcDataId>, BigDecimal> upeMap;
		private final Map<BCcDataId, BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureMap;
		private final BCcDataId defaultCustomerCategoryId;

		BCcBaselineBudgetUpeResolver(
				BCcBaselineBudgetEO aBaselineBudgetEO,
				List<BCcBaselineBudgetCustomerCategoryContextEO> aCustomerCategoryContextList,
				List<BCcEffectiveCustomerCategoryStructureEO> aEffectiveCustomerCategoryStructureList) {

			defaultCustomerCategoryId = aCustomerCategoryContextList.stream()
					.filter(BCcBaselineBudgetCustomerCategoryContextEO::isDefault)
					.map(BCcBaselineBudgetCustomerCategoryContextEO::getCustomerCategory)
					.map(BCcCustomerCategoryEO::getCustomerCategoryId).findFirst()
					.orElse(null);

			upeMap = aBaselineBudgetEO.getBaselineBudgetItemCollection().stream()
					.filter(e -> e.getUpe() != null)
					.collect(Collectors.toMap(
							bbi -> Pair.of(
									bbi.getValueLevel().getCustomerCategory().getCustomerCategoryId(),
									bbi.getValueLevel().getCarModel().getCarModelId()),
							BCcBaselineBudgetItemEO::getUpe
					));

			effectiveCustomerCategoryStructureMap = aEffectiveCustomerCategoryStructureList.stream().collect(Collectors.toMap(
					BCcEffectiveCustomerCategoryStructureEO::getCustomerCategoryId,
					c -> c));
		}

		@Override
		public BigDecimal getUpeValue(BCcEffectiveCustomerCategoryStructureEO aCustomerCategoryEO, BCcCarModelEO aCarModelEO) {

			BCcDataId customerCategoryId = aCustomerCategoryEO.getCustomerCategoryId();
			List<Pair<BCcDataId, BCcDataId>> keyList = new ArrayList<>();

			Pair<BCcDataId, BCcDataId> key = Pair.of(customerCategoryId, aCarModelEO.getCarModelId());

			while (true) {

				BigDecimal upe = upeMap.get(key);
				if (upe != null) {
					for (Pair<BCcDataId, BCcDataId> currKey : keyList) {
						upeMap.put(currKey, upe);
					}
					return upe;
				}

				keyList.add(key);

				if (BCsObjectUtils.objectsEqual(key.getLeft(), defaultCustomerCategoryId)) {
					return null;
				}

				if (key.getLeft() == null) {
					key = Pair.of(defaultCustomerCategoryId, aCarModelEO.getCarModelId());
				}
				else {
					BCcEffectiveCustomerCategoryStructureEO currCustomerCategoryEO = effectiveCustomerCategoryStructureMap.get(
							customerCategoryId);
					if (currCustomerCategoryEO == null) {
						return null;
					}
					customerCategoryId = currCustomerCategoryEO.getParentCustomerCategoryId();
					key = Pair.of(customerCategoryId, aCarModelEO.getCarModelId());
				}

			}
		}
	}

	private static class BCcPromoteActionBudgetPlanTemporaryItem implements BCiCommonValueLevelData {

		private BCcDataId customerCategoryId;
		private BCcDataId carModelId;
		private BigDecimal upeSum = BigDecimal.ZERO;
		private int upeCount = 0;
		private Integer totalVolumeValue = 0;
		private Integer volumeValue = 0;
		private BigDecimal defaultPlannedBudgetPerCar = null;
		private Integer plannedVolumeValue = 0;
		private BigDecimal plannedBudget = BigDecimal.ZERO;

		@Override
		public BCcDataId getCustomerCategoryId() {
			return customerCategoryId;
		}

		public void setCustomerCategoryId(BCcDataId aCustomerCategoryId) {
			customerCategoryId = aCustomerCategoryId;
		}

		public BCcDataId getCarModelId() {
			return carModelId;
		}

		public void setCarModelId(BCcDataId aCarModelId) {
			carModelId = aCarModelId;
		}

		public BigDecimal getUpeSum() {
			return upeSum;
		}

		public void setUpeSum(BigDecimal aUpeSum) {
			upeSum = aUpeSum;
		}

		public int getUpeCount() {
			return upeCount;
		}

		public void setUpeCount(int aUpeCount) {
			upeCount = aUpeCount;
		}

		public Integer getTotalVolumeValue() {
			return totalVolumeValue;
		}

		public void setTotalVolumeValue(Integer aTotalVolumeValue) {
			totalVolumeValue = aTotalVolumeValue;
		}

		public Integer getVolumeValue() {
			return volumeValue;
		}

		public void setVolumeValue(Integer aVolumeValue) {
			volumeValue = aVolumeValue;
		}

		public BigDecimal getDefaultPlannedBudgetPerCar() {
			return defaultPlannedBudgetPerCar;
		}

		public void setDefaultPlannedBudgetPerCar(BigDecimal aDefaultPlannedBudgetPerCar) {
			defaultPlannedBudgetPerCar = aDefaultPlannedBudgetPerCar;
		}

		public Integer getPlannedVolumeValue() {
			return plannedVolumeValue;
		}

		public void setPlannedVolumeValue(Integer aPlannedVolumeValue) {
			plannedVolumeValue = aPlannedVolumeValue;
		}

		public BigDecimal getPlannedBudget() {
			return plannedBudget;
		}

		public void setPlannedBudget(BigDecimal aPlannedBudget) {
			plannedBudget = aPlannedBudget;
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
