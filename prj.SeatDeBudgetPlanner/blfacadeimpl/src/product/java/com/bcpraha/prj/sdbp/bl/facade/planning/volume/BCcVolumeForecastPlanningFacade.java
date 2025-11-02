package com.bcpraha.prj.sdbp.bl.facade.planning.volume;

import java.io.ByteArrayInputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCnMonth;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnForecastPeriodType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetState;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnValueContextType;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarModelSetResolver;
import com.bcpraha.prj.sdbp.bl.core.customer.BCiCustomerCategoryCoreService;
import com.bcpraha.prj.sdbp.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiCommonValueLevelData;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiValueLevelKey;
import com.bcpraha.prj.sdbp.bl.core.planning.volume.BCiVolumeForecastPlanningSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.planning.volume.BCiVolumePlanningCoreService;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.forecast.BCcVolumeForecastPlanningTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.forecast.parser.BCcVolumeForecastPlanParser;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.forecast.report.BCiVolumeForecastPlanReportService;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.forecast.report.BCiVolumeForecastPlanTemplateReportService;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.BCcgdNewVolumeForecastPlanOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.BCcgdVolumeForecastPlanDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.BCiNewVolumeForecastPlanITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.BCiNewVolumeForecastPlanOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.BCiVolumeForecastPlanDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.BCigdVolumeForecastPlanDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.parser.BCiVolumeForecastPlanDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.parser.BCiVolumeForecastPlanItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCcgdVolumeForecastPlanCarModelReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCcgdVolumeForecastPlanCarModelTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCcgdVolumeForecastPlanCustomerCategoryReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCcgdVolumeForecastPlanCustomerCategoryTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCcgdVolumeForecastPlanReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCcgdVolumeForecastPlanTemplateReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCiVolumeForecastPlanCarModelReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCiVolumeForecastPlanCarModelTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCiVolumeForecastPlanCustomerCategoryReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCiVolumeForecastPlanCustomerCategoryTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCiVolumeForecastPlanReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCiVolumeForecastPlanTemplateReportDataOTO;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelContextEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcForecastPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcForecastPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetCarModelContextEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetCommonValueEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetCustomerCategoryContextEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcValueContextEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcValueLevelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcPlanningSheetVolumeValueEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetDwhTransmissionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcVolumeForecastPlanningFacade}
 * </p>
 * <p>
 * Description: Volume forecast planning facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.05.2022 10:21
 */
@Service
public class BCcVolumeForecastPlanningFacade extends BCcCommonFacade implements BCiVolumeForecastPlanningFacade {

	private static final String PLANNING_INSTRUMENT_INPUT_ID_PARAM_NAME = "aPlanningInstrumentInputId";
	private static final String VOLUME_FORECAST_PLAN_ID_PARAM_NAME = "aVolumeForecastPlanId";

	@Autowired
	private BCcVolumeForecastPlanningTOHelper volumeForecastPlanningTOHelper;

	@Autowired
	private BCiVolumePlanningCoreService volumePlanningCoreService;

	@Autowired
	private BCiCustomerCategoryCoreService customerCategoryCoreService;

	@Autowired
	private BCiVolumeForecastPlanningSecurityResolver volumeForecastPlanningSecurityResolver;

	@Autowired
	private BCiVolumeForecastPlanTemplateReportService volumeForecastPlanTemplateReportService;

	@Autowired
	private BCiVolumeForecastPlanReportService volumeForecastPlanReportService;

	@Autowired
	private BCcVolumeForecastPlanParser volumeForecastPlanParser;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.VOLUME_FORECAST_PLANNING_SECURITY_ACTION.CREATE_VOLUME_FORECAST_PLAN, paramName = PLANNING_INSTRUMENT_INPUT_ID_PARAM_NAME)
	public BCiNewVolumeForecastPlanOTO getNewVolumeForecastPlan(BCcDataId aPlanningInstrumentInputId) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();
		BCcForecastPlanningInstrumentInputEO forecastPlanningInstrumentInputEO = planningDAO.getForecastPlanningInstrumentInput(
				aPlanningInstrumentInputId,
				LockMode.NONE);

		List<BCnDataSourceType> dataSourceTypeSet = resolveAvailableDataSourceList(forecastPlanningInstrumentInputEO);
		BCiNewVolumeForecastPlanOTO newVolumeForecastPlanOTO = volumeForecastPlanningTOHelper.fillNewVolumeForecastPlanOTO(
				new BCcgdNewVolumeForecastPlanOTO(),
				forecastPlanningInstrumentInputEO,
				dataSourceTypeSet);

		return newVolumeForecastPlanOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.VOLUME_FORECAST_PLANNING_SECURITY_ACTION.CREATE_VOLUME_FORECAST_PLAN, paramName = "aNewVolumeForecastPlanITO.planningInstrumentInputId")
	public BCcDataId createVolumeForecastPlan(BCiNewVolumeForecastPlanITO aNewVolumeForecastPlanITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		BCcForecastPlanningInstrumentInputEO forecastPlanningInstrumentInputEO = planningDAO.getForecastPlanningInstrumentInput(
				aNewVolumeForecastPlanITO.getPlanningInstrumentInputId(),
				LockMode.NONE);
		BCcPlanningInstrumentEO planningInstrumentEO = forecastPlanningInstrumentInputEO.getPlanningInstrument();
		BCcPlanningInstrumentVersionEO planningInstrumentVersionEO = resolvePlanningInstrumentVersion(forecastPlanningInstrumentInputEO);
		BCcCustomerCategoryStructureEO customerCategoryStructureEO = resolvePlanningSheetCustomerCategoryStructure(planningInstrumentVersionEO);

		List<BCnDataSourceType> dataSourceTypeList = resolveAvailableDataSourceList(forecastPlanningInstrumentInputEO);
		if (!dataSourceTypeList.contains(aNewVolumeForecastPlanITO.getDataSourceType())) {
			throw new IllegalArgumentException("Invalid data source type [" + aNewVolumeForecastPlanITO.getDataSourceType() + "]!");
		}

		BCcDocumentEO documentEO = resourceDAO.getDocument(aNewVolumeForecastPlanITO.getDocumentId());

		BCcVolumePlanningSheetEO volumePlanningSheetEO = new BCcVolumePlanningSheetEO();
		volumePlanningSheetEO.setPlanningInstrumentVersion(planningInstrumentVersionEO);
		volumePlanningSheetEO.setDataSourceType(aNewVolumeForecastPlanITO.getDataSourceType());
		volumePlanningSheetEO.setCustomerCategoryStructure(customerCategoryStructureEO);
		volumePlanningSheetEO.setDescription(aNewVolumeForecastPlanITO.getDescription());
		volumePlanningSheetEO.setBasisPlanningSheet(null);
		volumePlanningSheetEO.setDeleted(false);
		volumePlanningSheetEO.setCreatedBy(modificationContext.getCurrentUser());
		volumePlanningSheetEO.setCreatedAt(modificationContext.getCurrentDate());
		volumePlanningSheetEO.setChangedBy(modificationContext.getCurrentUser());
		volumePlanningSheetEO.setChangedAt(modificationContext.getCurrentDate());
		volumePlanningSheetEO.setState(BCnPlanningSheetState.INTERNAL);

		planningDAO.insertVolumePlanningSheet(volumePlanningSheetEO);

		List<BCcCarModelEO> carModelList = resolveCarModelList(
				planningInstrumentEO.getPlanningYear(),
				volumePlanningSheetEO.getDataSourceType());

		for (BCcCarModelEO carModelEO : carModelList) {

			BCcPlanningSheetCarModelContextEO planningSheetCarModelContextEO = new BCcPlanningSheetCarModelContextEO();
			planningSheetCarModelContextEO.setPlanningSheet(volumePlanningSheetEO);
			planningSheetCarModelContextEO.setCarModel(carModelEO);
			planningSheetCarModelContextEO.setActive(true);

			planningDAO.insertPlanningSheetCarModelContext(planningSheetCarModelContextEO);
		}

		List<BCcDataId> customerCategoryIdList = customerCategoryCoreService.getPlanningCustomerCategoryIdList(
				customerCategoryStructureEO.getCustomerCategoryStructureId(),
				volumePlanningSheetEO.getDataSourceType());
		List<BCcCustomerCategoryEO> planningCustomerCategoryList = customerDAO.getCustomerCategoryList(customerCategoryIdList, null, null);

		for (BCcCustomerCategoryEO customerCategoryEO : planningCustomerCategoryList) {

			BCcPlanningSheetCustomerCategoryContextEO planningSheetCustomerCategoryContextEO = new BCcPlanningSheetCustomerCategoryContextEO();
			planningSheetCustomerCategoryContextEO.setPlanningSheet(volumePlanningSheetEO);
			planningSheetCustomerCategoryContextEO.setCustomerCategory(customerCategoryEO);
			planningSheetCustomerCategoryContextEO.setPlanningCustomerCategory(true);
			planningSheetCustomerCategoryContextEO.setActive(true);

			planningDAO.insertPlanningSheetCustomerCategoryContext(planningSheetCustomerCategoryContextEO);
		}

		generateVolumePlanningSheetData(volumePlanningSheetEO, documentEO);

		return volumePlanningSheetEO.getPlanningSheetId();
	}

	private BCcPlanningInstrumentVersionEO resolvePlanningInstrumentVersion(BCcForecastPlanningInstrumentInputEO aForecastPlanningInstrumentInputEO) {
		BCcPlanningInstrumentVersionEO planningInstrumentVersionEO = aForecastPlanningInstrumentInputEO.getPlanningInstrumentVersions().stream()
				.min(Comparator.comparing(BCcCommonPersistentEO::getCreateDate, Comparator.nullsFirst(Comparator.reverseOrder())))
				.orElseThrow(() -> new IllegalStateException("No planning instrument version!"));
		return planningInstrumentVersionEO;
	}

	private void generateVolumePlanningSheetData(BCcVolumePlanningSheetEO aVolumePlanningSheetEO, BCcDocumentEO aDocumentEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcPlanningInstrumentVersionEO planningInstrumentVersionEO = aVolumePlanningSheetEO.getPlanningInstrumentVersion();
		BCcPlanningInstrumentInputEO planningInstrumentInputEO = planningInstrumentVersionEO.getPlanningInstrumentInput();
		BCcPlanningInstrumentEO planningInstrumentEO = planningInstrumentInputEO.getPlanningInstrument();
		BCcPlanningYearEO planningYearEO = planningInstrumentEO.getPlanningYear();

		List<BCcPlanningSheetVolumeValueEO> planningSheetVolumeValueList = planningDAO.getPlanningSheetVolumeValueList(aVolumePlanningSheetEO.getPlanningSheetId());
		if (!planningSheetVolumeValueList.isEmpty()) {
			throw new IllegalStateException("Planning sheet is not empty!");
		}

		byte[] resourceData = BCsCommonDaoUtils.decodeResourceBinaryData(aDocumentEO.getResourceData());
		ByteArrayInputStream is = new ByteArrayInputStream(resourceData);
		BCiVolumeForecastPlanDataITO volumeForecastPlanDataITO = volumeForecastPlanParser.parse(is);

		/* Car models */
		List<BCcCarModelEO> carModelList = resolveCarModelList(planningYearEO, aVolumePlanningSheetEO.getDataSourceType());
		Map<Pair<String, BCnCarBrand>, BCcCarModelEO> planningCarModelMap = aVolumePlanningSheetEO.getCarModelContextCollection().stream()
				.map(BCcPlanningSheetCarModelContextEO::getCarModel)
				.collect(Collectors.toMap(
						e -> Pair.of(e.getCarModelCode(), e.getCarBrand()),
						Function.identity()));

		/* Customer categories */
		BCcCustomerCategoryStructureEO customerCategoryStructureEO = aVolumePlanningSheetEO.getCustomerCategoryStructure();
		List<BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureList = customerDAO.getEffectiveCustomerCategoryStructureList(
				customerCategoryStructureEO.getCustomerCategoryStructureId(),
				null,
				null);

		Set<BCcDataId> customerCategoryIdSet = aVolumePlanningSheetEO.getCustomerCategoryContextCollection().stream()
				.filter(BCcPlanningSheetCustomerCategoryContextEO::isPlanningCustomerCategory)
				.map(BCcPlanningSheetCustomerCategoryContextEO::getCustomerCategory)
				.map(BCcCustomerCategoryEO::getCustomerCategoryId)
				.collect(Collectors.toSet());
		Map<String, BCcEffectiveCustomerCategoryStructureEO> planningCustomerCategoryMap = effectiveCustomerCategoryStructureList.stream()
				.filter(e -> customerCategoryIdSet.contains(e.getCustomerCategoryId()))
				.collect(Collectors.toMap(
						BCcEffectiveCustomerCategoryStructureEO::getCustomerCategoryCode,
						e -> e));

		Map<BCiValueLevelKey, BCcPlanningSheetVolumeValueTemporaryItem> data = new HashMap<>();
		for (BCiVolumeForecastPlanItemITO planItemITO : volumeForecastPlanDataITO.getPlanItemList()) {

			BCcEffectiveCustomerCategoryStructureEO effectiveCustomerCategoryStructureEO = planningCustomerCategoryMap.get(
					planItemITO.getCustomerCategoryCode());
			if (effectiveCustomerCategoryStructureEO == null) {
				throw new IllegalStateException("Unexpected customer category: " + planItemITO.getCustomerCategoryCode());
			}
			BCcCarModelEO carModelEO = planningCarModelMap.get(Pair.of(planItemITO.getCarModelCode(), planItemITO.getCarBrand()));
			if (carModelEO == null) {
				throw new IllegalStateException("Unexpected car model: " + planItemITO.getCarModelCode());
			}

			data.put(
					new BCcValueLevelKey(carModelEO.getCarModelId(), effectiveCustomerCategoryStructureEO.getCustomerCategoryId()),
					createVolumeValueTemporaryItem(planItemITO));
		}

		List<BCcValueLevelEO> valueLevelList = planningDAO.getValueLevelList(
				carModelList.stream()
						.map(BCcCarModelEO::getCarModelId)
						.collect(Collectors.toList()),
				effectiveCustomerCategoryStructureList.stream()
						.map(BCcEffectiveCustomerCategoryStructureEO::getCustomerCategoryId)
						.collect(Collectors.toList()),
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

		volumePlanningCoreService.updateVolumePlanningData(
				data,
				aVolumePlanningSheetEO.getPlanningSheetId(),
				BCcPlanningSheetVolumeValueTemporaryItem::new,
				(tempItem1, tempItem2) -> {
					tempItem2.getValueMap().forEach((month, value) -> tempItem1.getValueMap().merge(month, value, BigDecimal::add));
					return tempItem1;
				},
				tempItem -> generatePlanningSheetVolumeValues(
						tempItem,
						valueLevelMap,
						aVolumePlanningSheetEO
				));

	}

	private BCcPlanningSheetVolumeValueTemporaryItem createVolumeValueTemporaryItem(BCiVolumeForecastPlanItemITO aItemITO) {

		BCcPlanningSheetVolumeValueTemporaryItem ret = new BCcPlanningSheetVolumeValueTemporaryItem();
		Map<BCnMonth, BigDecimal> valueMap = new HashMap<>();
		for (BCnMonth month : BCnMonth.values()) {
			valueMap.put(month, aItemITO.getValueMap().getOrDefault(month, BigDecimal.ZERO));
		}

		ret.setValueMap(valueMap);
		return ret;
	}

	private void generatePlanningSheetVolumeValues(
			BCcPlanningSheetVolumeValueTemporaryItem aTempItem,
			Map<Pair<BCcDataId, BCcDataId>, BCcValueLevelEO> aValueLevelMap,
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		BCcValueLevelEO valueLevelEO = aValueLevelMap.computeIfAbsent(
				Pair.of(aTempItem.getCarModelId(), aTempItem.getCustomerCategoryId()),
				p -> planningDAO.getValueLevel(p.getLeft(), p.getRight()));

		BCcValueContextEO valueContextEO = planningDAO.getValueContext(valueLevelEO.getValueLevelId(), BCnValueContextType.PLANNED_DATA);
		aTempItem.getValueMap().entrySet().stream()
				.filter(Objects::nonNull)
				.forEach(entry -> {

					BigDecimal value = entry.getValue();
					BCnMonth month = entry.getKey();

					BCcPlanningSheetVolumeValueEO volumeValueEO = new BCcPlanningSheetVolumeValueEO();
					volumeValueEO.setValueContext(valueContextEO);
					volumeValueEO.setPlanningSheet(aVolumePlanningSheetEO);

					volumeValueEO.setValue(value.intValue());
					volumeValueEO.setSerialModelPortion(value.intValue());
					volumeValueEO.setSpecialModelPortion(null);
					volumeValueEO.setMonth(BCnPlanningMonth.findMonth(month.getMonthCalendarNumber()));
					volumeValueEO.setYear(null);

					planningDAO.insertPlanningSheetVolumeValue(volumeValueEO);
				});
	}

	private List<BCnDataSourceType> resolveAvailableDataSourceList(BCcForecastPlanningInstrumentInputEO aForecastPlanningInstrumentInputEO) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();
		List<BCcPlanningSheetEO> planningSheetList = planningDAO.getPlanningSheetList(aForecastPlanningInstrumentInputEO.getPlanningInstrumentInputId());

		List<BCnDataSourceType> dataSourceTypeList = new ArrayList<>(BCsCommonConsts.SUPPORTED_VOLUME_FORECAST_PLANNING__DATA_SOURCE_TYPES);
		planningSheetList.stream().filter(e -> BCnPlanningSheetType.VOLUME.equals(e.getPlanningSheetType()))
				.map(BCcPlanningSheetEO::getDataSourceType)
				.forEach(dataSourceTypeList::remove);

		return dataSourceTypeList;
	}

	private BCcCustomerCategoryStructureEO resolvePlanningSheetCustomerCategoryStructure(BCcPlanningInstrumentVersionEO aPlanningInstrumentVersionEO) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerCategoryStructureEO categoryStructureEO = aPlanningInstrumentVersionEO.getPlanningSheetCollection().stream()
				.filter(e -> !e.isDeleted())
				.map(BCcPlanningSheetEO::getCustomerCategoryStructure)
				.findFirst()
				.orElse(customerDAO.getActiveCustomerCategoryStructure());

		return categoryStructureEO;
	}

	private List<BCcCarModelEO> resolveCarModelList(BCcPlanningYearEO aPlanningYearEO, BCnDataSourceType aDataSourceType) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarModelSetEO carModelSeEO = resolveCarModelSet(aPlanningYearEO, aDataSourceType);
		if (carModelSeEO == null) {
			throw new IllegalStateException("No current car model set exists");
		}

		List<BCcCarModelEO> carModelList = carDAO.getCarModelList(carModelSeEO.getCarModelSetId(), true, null);
		return carModelList;
	}

	private BCcCarModelSetEO resolveCarModelSet(BCcPlanningYearEO aPlanningYearEO, BCnDataSourceType aDataSourceType) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCiCarModelSetResolver carModelSetResolver = getApplicationContext().getBean(
				BCiCarModelSetResolver.class);

		BCcDataId carModelSetId = carModelSetResolver.resolveCarModelSetId(
				aPlanningYearEO.getYear(),
				BCnPlanningInstrumentType.VOLUME_FORECAST,
				aDataSourceType);

		return carModelSetId == null ? null : carDAO.getCarModelSet(carModelSetId, LockMode.NONE);
	}

	private int resolveCarModelSortOrder(
			BCcCarModelSetEO aCarModelSetEO,
			BCcCarModelEO aCarModelEO) {

		return aCarModelEO.getCarModelContextCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(aCarModelSetEO, e.getCarModelSet()))
				.findAny()
				.map(BCcCarModelContextEO::getSortOrder)
				.orElse(Integer.MAX_VALUE);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.VOLUME_FORECAST_PLANNING_SECURITY_ACTION.CREATE_VOLUME_FORECAST_PLAN, paramName = PLANNING_INSTRUMENT_INPUT_ID_PARAM_NAME)
	public BCcDataId getVolumeForecastPlanTemplate(
			BCcDataId aPlanningInstrumentInputId,
			BCnDataSourceType aDataSourceType) {
		return createVolumeForecastPlanTemplate(aPlanningInstrumentInputId, aDataSourceType, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.VOLUME_FORECAST_PLANNING_SECURITY_ACTION.CREATE_VOLUME_FORECAST_PLAN, paramName = PLANNING_INSTRUMENT_INPUT_ID_PARAM_NAME)
	public String getVolumeForecastPlanTemplateAsyncProcess(
			BCcDataId aPlanningInstrumentInputId,
			BCnDataSourceType aDataSourceType) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createVolumeForecastPlanTemplate(
				aPlanningInstrumentInputId, aDataSourceType,
				aProcessTask));
		return pId;
	}

	private BCcDataId createVolumeForecastPlanTemplate(
			BCcDataId aPlanningInstrumentInputId,
			BCnDataSourceType aDataSourceType,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				volumeForecastPlanTemplateReportService,
				aProcessTask,
				() -> resolveVolumeForecastPlanTemplateReportData(aPlanningInstrumentInputId, aDataSourceType));
		return docId;
	}

	private BCiVolumeForecastPlanTemplateReportDataOTO resolveVolumeForecastPlanTemplateReportData(
			BCcDataId aPlanningInstrumentInputId,
			BCnDataSourceType aDataSourceType) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcForecastPlanningInstrumentInputEO forecastPlanningInstrumentInputEO = planningDAO.getForecastPlanningInstrumentInput(
				aPlanningInstrumentInputId,
				LockMode.NONE);

		BCcForecastPlanningInstrumentEO forecastPlanningInstrumentEO = forecastPlanningInstrumentInputEO.getForecastPlanningInstrument();
		BCcPlanningInstrumentEO planningInstrumentEO = forecastPlanningInstrumentEO.getPlanningInstrument();
		BCcPlanningYearEO planningYear = planningInstrumentEO.getPlanningYear();

		String planName = resolveVolumeForecastPlanningSheetReportName(forecastPlanningInstrumentInputEO);

		BCcCarModelSetEO carModelSetEO = resolveCarModelSet(planningYear, aDataSourceType);
		List<BCcCarModelEO> carModelList = resolveCarModelList(planningYear, aDataSourceType);
		List<BCiVolumeForecastPlanCarModelTemplateReportItemOTO> carModelTemplateReportItemList = carModelList.stream()
				.sorted(Comparator.comparing(carModelEO -> resolveCarModelSortOrder(carModelSetEO, carModelEO)))
				.map(e -> volumeForecastPlanningTOHelper.fillCarModelTemplateReportItemOTO(
						new BCcgdVolumeForecastPlanCarModelTemplateReportItemOTO(),
						e))
				.collect(Collectors.toList());

		BCcPlanningInstrumentVersionEO planningInstrumentVersionEO = resolvePlanningInstrumentVersion(forecastPlanningInstrumentInputEO);
		BCcCustomerCategoryStructureEO customerCategoryStructureEO = resolvePlanningSheetCustomerCategoryStructure(planningInstrumentVersionEO);

		List<BCcDataId> customerCategoryIdList = customerCategoryCoreService.getPlanningCustomerCategoryIdList(
				customerCategoryStructureEO.getCustomerCategoryStructureId(),
				aDataSourceType);

		List<BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureList = customerDAO.getEffectiveCustomerCategoryStructureList(
				customerCategoryStructureEO.getCustomerCategoryStructureId(),
				customerCategoryIdList,
				true);

		List<BCiVolumeForecastPlanCustomerCategoryTemplateReportItemOTO> customerCategoryTemplateReportItemList = effectiveCustomerCategoryStructureList.stream()
				.map(e -> volumeForecastPlanningTOHelper.fillCustomerCategoryTemplateReportItemOTO(
						new BCcgdVolumeForecastPlanCustomerCategoryTemplateReportItemOTO(),
						e))
				.collect(Collectors.toList());

		BCiVolumeForecastPlanTemplateReportDataOTO volumeForecastPlanTemplateReportDataOTO = volumeForecastPlanningTOHelper.fillVolumeForecastPlanTemplateReportDataOTO(
				new BCcgdVolumeForecastPlanTemplateReportDataOTO(),
				planName,
				forecastPlanningInstrumentInputEO,
				resolveActualMonthList(forecastPlanningInstrumentEO.getForecastPeriodType()),
				resolveForecastMonthList(forecastPlanningInstrumentEO.getForecastPeriodType()),
				aDataSourceType,
				carModelTemplateReportItemList,
				customerCategoryTemplateReportItemList);

		return volumeForecastPlanTemplateReportDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.VOLUME_FORECAST_PLANNING_SECURITY_ACTION.VIEW_VOLUME_FORECAST_PLAN, paramName = VOLUME_FORECAST_PLAN_ID_PARAM_NAME)
	public BCiVolumeForecastPlanDetailOTO getVolumeForecastPlanDetail(BCcDataId aVolumeForecastPlanId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcVolumePlanningSheetEO volumePlanningSheetEO = planningDAO.getVolumePlanningSheet(aVolumeForecastPlanId, LockMode.NONE);
		String planningSheetName = volumePlanningCoreService.resolveVolumePlanningSheetName(aVolumeForecastPlanId);

		BCnPermissionLevel volumeForecastPlanDataExportPermissionLevel = volumeForecastPlanningSecurityResolver.resolveVolumeForecastPlanDataExportPermissionLevel(
				sessionUser,
				aVolumeForecastPlanId);
		BCnPermissionLevel volumeForecastPlanPublishingPermissionLevel = volumeForecastPlanningSecurityResolver.resolveVolumeForecastPlanPublishingPermissionLevel(
				sessionUser,
				aVolumeForecastPlanId);

		BCigdVolumeForecastPlanDetailOTO volumeForecastPlanDetailOTO = volumeForecastPlanningTOHelper.fillVolumeForecastPlanDetailOTO(
				new BCcgdVolumeForecastPlanDetailOTO(),
				volumePlanningSheetEO,
				planningSheetName,
				volumeForecastPlanDataExportPermissionLevel,
				volumeForecastPlanPublishingPermissionLevel);

		return volumeForecastPlanDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.VOLUME_FORECAST_PLANNING_SECURITY_ACTION.EXPORT_VOLUME_FORECAST_PLAN_DATA, paramName = VOLUME_FORECAST_PLAN_ID_PARAM_NAME)
	public BCcDataId getVolumeForecastPlanDataExport(BCcDataId aVolumeForecastPlanId) {
		return createVolumeForecastPlanData(aVolumeForecastPlanId, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.VOLUME_FORECAST_PLANNING_SECURITY_ACTION.EXPORT_VOLUME_FORECAST_PLAN_DATA, paramName = VOLUME_FORECAST_PLAN_ID_PARAM_NAME)
	public String getVolumeForecastPlanDataExportAsyncProcess(BCcDataId aVolumeForecastPlanId) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createVolumeForecastPlanData(
				aVolumeForecastPlanId,
				aProcessTask));
		return pId;
	}

	private BCcDataId createVolumeForecastPlanData(
			BCcDataId aVolumeForecastPlanId,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				volumeForecastPlanReportService,
				aProcessTask,
				() -> resolveVolumeForecastPlanReportData(aVolumeForecastPlanId));
		return docId;
	}

	private BCiVolumeForecastPlanReportDataOTO resolveVolumeForecastPlanReportData(BCcDataId aVolumeForecastPlanId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcVolumePlanningSheetEO volumePlanningSheetEO = planningDAO.getVolumePlanningSheet(aVolumeForecastPlanId, LockMode.NONE);
		BCcPlanningInstrumentVersionEO planningInstrumentVersionEO = volumePlanningSheetEO.getPlanningInstrumentVersion();
		BCcPlanningInstrumentInputEO planningInstrumentInputEO = planningInstrumentVersionEO.getPlanningInstrumentInput();
		BCcForecastPlanningInstrumentInputEO forecastPlanningInstrumentInputEO = planningDAO.getForecastPlanningInstrumentInput(
				planningInstrumentInputEO.getPlanningInstrumentInputId(),
				LockMode.NONE);
		BCcForecastPlanningInstrumentEO forecastPlanningInstrumentEO = forecastPlanningInstrumentInputEO.getForecastPlanningInstrument();
		BCcPlanningInstrumentEO planningInstrumentEO = forecastPlanningInstrumentEO.getPlanningInstrument();
		BCcPlanningYearEO planningYearEO = planningInstrumentEO.getPlanningYear();
		BCnDataSourceType dataSourceType = volumePlanningSheetEO.getDataSourceType();
		BCnForecastPeriodType forecastPeriodType = forecastPlanningInstrumentEO.getForecastPeriodType();

		String planName = resolveVolumeForecastPlanningSheetReportName(forecastPlanningInstrumentInputEO);

		BCcCarModelSetEO carModelSetEO = resolveCarModelSet(planningYearEO, dataSourceType);
		List<BCcCarModelEO> carModelList = resolveCarModelList(planningYearEO, dataSourceType);

		List<BCcPlanningSheetVolumeValueEO> volumeValueList = planningDAO.getPlanningSheetVolumeValueList(
				aVolumeForecastPlanId,
				BCnValueContextType.PLANNED_DATA,
				null,
				null,
				null);

		volumeValueList = volumeValueList.stream().filter(e -> e.getValue() != null).collect(Collectors.toList());

		Map<BCnPlanningMonth, BigDecimal> totalVolumeValueMap = volumeValueList.stream()
				.filter(e -> e.getValueContext().getValueLevel().getCustomerCategory() == null)
				.filter(e -> e.getValueContext().getValueLevel().getCarModel() == null)
				.collect(Collectors.toMap(
						BCcPlanningSheetVolumeValueEO::getMonth,
						e -> BigDecimal.valueOf(e.getValue())
				));

		Map<BCcCarModelEO, Map<BCnPlanningMonth, BigDecimal>> carModelTotalVolumeValueMap = volumeValueList.stream()
				.filter(e -> e.getValueContext().getValueLevel().getCustomerCategory() == null)
				.filter(e -> e.getValueContext().getValueLevel().getCarModel() != null)
				.collect(Collectors.groupingBy(
						e -> e.getValueContext().getValueLevel().getCarModel(),
						Collectors.toMap(
								BCcPlanningSheetCommonValueEO::getMonth,
								e -> BigDecimal.valueOf(e.getValue())
						)
				));

		Map<BCcDataId, Map<BCnPlanningMonth, BigDecimal>> customerCategoryTotalVolumeValueMap = volumeValueList.stream()
				.filter(e -> e.getValueContext().getValueLevel().getCustomerCategory() != null)
				.filter(e -> e.getValueContext().getValueLevel().getCarModel() == null)
				.collect(Collectors.groupingBy(
						e -> e.getValueContext().getValueLevel().getCustomerCategory().getCustomerCategoryId(),
						Collectors.toMap(
								BCcPlanningSheetCommonValueEO::getMonth,
								e -> BigDecimal.valueOf(e.getValue())
						)
				));

		Map<BCcCarModelEO, Map<BCcDataId, Map<BCnPlanningMonth, BigDecimal>>> carModelCustomerCategoryVolumeValueMap = volumeValueList.stream()
				.filter(e -> e.getValueContext().getValueLevel().getCustomerCategory() != null)
				.filter(e -> e.getValueContext().getValueLevel().getCarModel() != null)
				.collect(Collectors.groupingBy(
						e -> e.getValueContext().getValueLevel().getCarModel(),
						Collectors.groupingBy(
								e -> e.getValueContext().getValueLevel().getCustomerCategory().getCustomerCategoryId(),
								Collectors.toMap(
										BCcPlanningSheetCommonValueEO::getMonth,
										e -> BigDecimal.valueOf(e.getValue())
								)
						)
				));

		List<BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureList = customerDAO.getEffectiveCustomerCategoryStructureList(
				volumePlanningSheetEO.getCustomerCategoryStructure().getCustomerCategoryStructureId(),
				null,
				true);

		Map<BCcDataId, List<BCcEffectiveCustomerCategoryStructureEO>> childCustomerCategoryMap = effectiveCustomerCategoryStructureList.stream()
				.filter(e -> e.getParentCustomerCategoryId() != null)
				.collect(Collectors.groupingBy(
						BCcEffectiveCustomerCategoryStructureEO::getParentCustomerCategoryId
				));

		Map<BCcDataId, BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureEOMap = effectiveCustomerCategoryStructureList.stream()
				.collect(Collectors.toMap(
						BCcEffectiveCustomerCategoryStructureEO::getCustomerCategoryId,
						Function.identity()));

		List<BCcDataId> topLevelCustomerCategoryList = effectiveCustomerCategoryStructureList.stream()
				.filter(e -> e.getParentCustomerCategoryId() == null)
				.map(BCcEffectiveCustomerCategoryStructureEO::getCustomerCategoryId)
				.collect(Collectors.toList());

		List<BCiVolumeForecastPlanCarModelReportItemOTO> carModelReportItemList = carModelList.stream()
				.sorted(Comparator.comparing(carModelEO -> resolveCarModelSortOrder(carModelSetEO, carModelEO)))
				.map(carModelEO -> {
					Map<BCcDataId, Map<BCnPlanningMonth, BigDecimal>> customerCategoryVolumeValueMap = carModelCustomerCategoryVolumeValueMap.getOrDefault(
							carModelEO,
							new HashMap<>());

					List<BCiVolumeForecastPlanCustomerCategoryReportItemOTO> customerCategoryReportItemList = topLevelCustomerCategoryList.stream()
							.map(customerCategoryId -> resolveCustomerCategoryReportItemOTO(
									customerCategoryId,
									childCustomerCategoryMap,
									effectiveCustomerCategoryStructureEOMap,
									customerCategoryVolumeValueMap))
							.filter(Objects::nonNull)
							.collect(Collectors.toList());

					Map<BCnPlanningMonth, BigDecimal> valueMap = carModelTotalVolumeValueMap.get(carModelEO);

					return volumeForecastPlanningTOHelper.fillVolumeForecastPlanCarModelReportItemOTO(
							new BCcgdVolumeForecastPlanCarModelReportItemOTO(),
							carModelEO,
							valueMap,
							customerCategoryReportItemList);
				})
				.collect(Collectors.toList());

		List<BCiVolumeForecastPlanCustomerCategoryReportItemOTO> totalCustomerCategoryReportItemList = new ArrayList<>();
		for (BCcDataId customerCategoryId : topLevelCustomerCategoryList) {
			BCiVolumeForecastPlanCustomerCategoryReportItemOTO customerCategoryReportItemOTO = resolveCustomerCategoryReportItemOTO(
					customerCategoryId,
					childCustomerCategoryMap,
					effectiveCustomerCategoryStructureEOMap,
					customerCategoryTotalVolumeValueMap);

			if (customerCategoryReportItemOTO != null) {
				totalCustomerCategoryReportItemList.add(customerCategoryReportItemOTO);
			}
		}

		BCiVolumeForecastPlanReportDataOTO volumeForecastPlanReportDataOTO = volumeForecastPlanningTOHelper.fillVolumeForecastPlanReportDataOTO(
				new BCcgdVolumeForecastPlanReportDataOTO(),
				volumePlanningSheetEO,
				planName,
				forecastPeriodType,
				dataSourceType,
				resolveActualMonthList(forecastPeriodType),
				resolveForecastMonthList(forecastPeriodType),
				carModelReportItemList,
				totalVolumeValueMap,
				totalCustomerCategoryReportItemList);

		return volumeForecastPlanReportDataOTO;
	}

	private BCiVolumeForecastPlanCustomerCategoryReportItemOTO resolveCustomerCategoryReportItemOTO(
			BCcDataId aCustomerCategoryId,
			Map<BCcDataId, List<BCcEffectiveCustomerCategoryStructureEO>> aChildCustomerCategoryMap,
			Map<BCcDataId, BCcEffectiveCustomerCategoryStructureEO> aEffectiveCustomerCategoryStructureMap,
			Map<BCcDataId, Map<BCnPlanningMonth, BigDecimal>> aCustomerCategoryValueMap) {

		Map<BCnPlanningMonth, BigDecimal> valueMap = aCustomerCategoryValueMap.get(aCustomerCategoryId);

		BCcEffectiveCustomerCategoryStructureEO effectiveCustomerCategoryStructureEO = aEffectiveCustomerCategoryStructureMap.get(
				aCustomerCategoryId);

		List<BCcEffectiveCustomerCategoryStructureEO> childCustomerCategoryList = aChildCustomerCategoryMap.get(
				aCustomerCategoryId);

		List<BCiVolumeForecastPlanCustomerCategoryReportItemOTO> childCustomerCategoryReportItemList = null;
		if (childCustomerCategoryList != null && !childCustomerCategoryList.isEmpty()) {
			childCustomerCategoryReportItemList = new ArrayList<>();
			for (BCcEffectiveCustomerCategoryStructureEO childCustomerCategory : childCustomerCategoryList) {

				BCiVolumeForecastPlanCustomerCategoryReportItemOTO childCustomerCategoryReportItemOTO = resolveCustomerCategoryReportItemOTO(
						childCustomerCategory.getCustomerCategoryId(),
						aChildCustomerCategoryMap,
						aEffectiveCustomerCategoryStructureMap,
						aCustomerCategoryValueMap);
				if (childCustomerCategoryReportItemOTO != null) {
					childCustomerCategoryReportItemList.add(childCustomerCategoryReportItemOTO);
				}
			}

		}

		BCiVolumeForecastPlanCustomerCategoryReportItemOTO customerCategoryReportItemOTO = volumeForecastPlanningTOHelper.fillVolumeForecastPlanCustomerCategoryReportItemOTO(
				new BCcgdVolumeForecastPlanCustomerCategoryReportItemOTO(),
				effectiveCustomerCategoryStructureEO.getCustomerCategoryName(),
				valueMap,
				childCustomerCategoryReportItemList);

		return customerCategoryReportItemOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.VOLUME_FORECAST_PLANNING_SECURITY_ACTION.PUBLISH_VOLUME_FORECAST_PLAN, paramName = VOLUME_FORECAST_PLAN_ID_PARAM_NAME)
	public void publishVolumeForecastPlan(
			BCcDataId aVolumeForecastPlanId,
			Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcVolumePlanningSheetEO volumePlanningSheetEO = planningDAO.getVolumePlanningSheet(aVolumeForecastPlanId, LockMode.PESSIMISTIC_WRITE);
		volumePlanningSheetEO.setChangeTimestamp(aChangeTimestamp);

		BCcPlanningInstrumentVersionEO planningInstrumentVersionEO = volumePlanningSheetEO.getPlanningInstrumentVersion();
		BCcPlanningInstrumentInputEO planningInstrumentInputEO = planningInstrumentVersionEO.getPlanningInstrumentInput();

		BCcForecastPlanningInstrumentInputEO forecastPlanningInstrumentInputEO = planningDAO.getForecastPlanningInstrumentInput(
				planningInstrumentInputEO.getPlanningInstrumentInputId(),
				LockMode.NONE);

		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		List<BCcVolumePlanningSheetEO> volumePlanningSheetList = planningDAO.getVolumePlanningSheetList(
				null,
				Set.of(BCnPlanningInstrumentType.VOLUME_FORECAST),
				true,
				null,
				Set.of(volumePlanningSheetEO.getDataSourceType()),
				forecastPlanningInstrumentInputEO.getForecastPlanningInstrument().getForecastPlanningInstrumentId(),
				null,
				null);

		if (volumePlanningSheetList.size() > 1) {
			throw new IllegalStateException("There are more transmitted planning sheet!");
		}
		else if (volumePlanningSheetList.size() == 1) {
			BCcVolumePlanningSheetEO transmittedPlanningSheetEO = volumePlanningSheetList.get(0);
			transmittedPlanningSheetEO.setState(BCnPlanningSheetState.INTERNAL);

			BCcVolumePlanningSheetDwhTransmissionEO lastVolumePlanningSheetDwhTransmissionEO = transmittedPlanningSheetEO.getLastVolumePlanningSheetDwhTransmission();

			lastVolumePlanningSheetDwhTransmissionEO.setTransmitted(false);
			lastVolumePlanningSheetDwhTransmissionEO.setDwhTransmissionEndDate(currentDate);
			lastVolumePlanningSheetDwhTransmissionEO.setDwhTransmissionEndUser(userEO);
		}

		volumePlanningSheetEO.setState(BCnPlanningSheetState.PUBLISHED);

		BCcVolumePlanningSheetDwhTransmissionEO volumePlanningSheetDwhTransmissionEO = new BCcVolumePlanningSheetDwhTransmissionEO();
		volumePlanningSheetDwhTransmissionEO.setVolumePlanningSheet(volumePlanningSheetEO);
		volumePlanningSheetDwhTransmissionEO.setTransmitted(true);
		volumePlanningSheetDwhTransmissionEO.setDwhTransmissionDate(currentDate);
		volumePlanningSheetDwhTransmissionEO.setDwhTransmissionUser(userEO);
		volumePlanningSheetDwhTransmissionEO.setDwhTransmissionEndDate(null);
		volumePlanningSheetDwhTransmissionEO.setDwhTransmissionEndUser(null);

		planningDAO.insertVolumePlanningSheetDwhTransmission(volumePlanningSheetDwhTransmissionEO);

	}

	private String resolveVolumeForecastPlanningSheetReportName(BCcForecastPlanningInstrumentInputEO aForecastPlanningInstrumentInputEO) {

		BCcForecastPlanningInstrumentEO forecastPlanningInstrumentEO = aForecastPlanningInstrumentInputEO.getForecastPlanningInstrument();
		BCcPlanningInstrumentEO planningInstrumentEO = forecastPlanningInstrumentEO.getPlanningInstrument();
		BCcPlanningYearEO planningYearEO = planningInstrumentEO.getPlanningYear();
		BCnForecastPeriodType forecastPeriodType = forecastPlanningInstrumentEO.getForecastPeriodType();

		String planName = BCsCommonUtils.concatenateValues(
				" ",
				BCsLocalizator.getText(forecastPeriodType.getLocalizationKey()),
				"/",
				planningYearEO.getYear().toString(),
				"-",
				aForecastPlanningInstrumentInputEO.getInputName());

		return planName;
	}

	private List<BCnPlanningMonth> resolveActualMonthList(BCnForecastPeriodType aForecastPeriodType) {
		List<BCnPlanningMonth> actualMonthList = new ArrayList<>();
		for (int i = 0; i < aForecastPeriodType.getActualPeriod(); i++) {
			BCnPlanningMonth month = BCnPlanningMonth.findMonth(i);
			actualMonthList.add(month);
		}
		return actualMonthList;
	}

	private List<BCnPlanningMonth> resolveForecastMonthList(BCnForecastPeriodType aForecastPeriodType) {
		List<BCnPlanningMonth> forecastMonthList = new ArrayList<>();
		for (int i = aForecastPeriodType.getActualPeriod(); i < 12; i++) {
			BCnPlanningMonth month = BCnPlanningMonth.findMonth(i);
			forecastMonthList.add(month);
		}
		return forecastMonthList;
	}

	private static class BCcPlanningSheetVolumeValueTemporaryItem implements BCiCommonValueLevelData {

		private BCcDataId customerCategoryId;
		private BCcDataId carModelId;
		private Map<BCnMonth, BigDecimal> valueMap = Arrays.stream(BCnMonth.values()).collect(Collectors.toMap(
				Function.identity(),
				e -> BigDecimal.ZERO));

		@Override
		public BCcDataId getCustomerCategoryId() {
			return customerCategoryId;
		}

		@Override
		public void setCustomerCategoryId(BCcDataId aCustomerCategoryId) {
			customerCategoryId = aCustomerCategoryId;
		}

		@Override
		public BCcDataId getCarModelId() {
			return carModelId;
		}

		@Override
		public void setCarModelId(BCcDataId aCarModelId) {
			carModelId = aCarModelId;
		}

		public Map<BCnMonth, BigDecimal> getValueMap() {
			return valueMap;
		}

		public void setValueMap(Map<BCnMonth, BigDecimal> aValueMap) {
			valueMap = aValueMap;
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
