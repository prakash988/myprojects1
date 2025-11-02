package com.bcpraha.prj.sdbp.bl.facade.planning.volume;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarFilterType;
import com.bcpraha.prj.sdbp.bl.common.common.BCnConditionAssignmentType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetState;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCiPotentialVolumePlanCondition;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSectionDealerType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSectionType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSheetState;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarModelSetResolver;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiPlanningSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.planning.volume.BCiPotentialVolumePlanningSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.planning.volume.BCiVolumePlanningCoreService;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdbp.bl.facade.customer.BCiCustomerCategoryTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.potential.BCcPotentialVolumePlanningTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.potential.report.BCiPotentialVolumePlanReportService;
import com.bcpraha.prj.sdbp.bl.facade.system.BCcSystemTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.sdbp.bl.facade.to.customer.BCiCustomerCategorySelectableTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdChangedPotentialVolumePlanningSectionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdNewPotentialVolumePlanOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdPotentialVolumePlanCarModelDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdPotentialVolumePlanCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdPotentialVolumePlanDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdPotentialVolumePlanOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdPotentialVolumePlanTotalDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdPotentialVolumePlanValidationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdPotentialVolumePlanningSectionConditionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdPotentialVolumePlanningSectionConditionsOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdPotentialVolumePlanningSectionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdPotentialVolumePlanningSectionDateConditionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdPotentialVolumePlanningSectionViewDescriptorOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiChangedPotentialVolumePlanningSectionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiChangedPotentialVolumePlanningSectionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiNewPotentialVolumePlanITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiNewPotentialVolumePlanOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiNewPotentialVolumePlanningSectionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanCarModelDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanCarModelItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanTotalDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanValidationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanningSectionConditionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanningSectionConditionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanningSectionConditionsOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanningSectionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanningSectionDateConditionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanningSectionDateConditionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanningSectionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanningSectionViewDescriptorOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdNewPotentialVolumePlanOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdPotentialVolumePlanDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdPotentialVolumePlanningSectionViewDescriptorOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.report.BCcgdPotentialVolumePlanningReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.report.BCcgdPotentialVolumePlanningSectionReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.report.BCiPotentialVolumePlanningReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.report.BCiPotentialVolumePlanningSectionReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.report.BCigdPotentialVolumePlanningSectionReportDataOTO;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelContextEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcMonthlyPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionDealerEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionNadinActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSheetTotalItemEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcDealerEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcPotentialVolumePlanningFacade}
 * </p>
 * <p>
 * Description: Potential volume planning facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.09.2021 13:34
 */
@Service
public class BCcPotentialVolumePlanningFacade extends BCcCommonFacade implements BCiPotentialVolumePlanningFacade {

	private static final String POTENTIAL_VOLUME_PLAN_ID_PARAM_NAME = "aPotentialVolumePlanId";
	private static final String POTENTIAL_VOLUME_PLANNING_SECTION_ID_PARAM_NAME = "aPotentialVolumePlanningSectionId";

	private static final Map<BCnDataSourceType, BCnPotentialVolumePlanningSectionType> DEFAULT_SECTION_TYPE_MAP = Map.of(
			BCnDataSourceType.DELIVERY_TO_CUSTOMER, BCnPotentialVolumePlanningSectionType.CUSTOMER_DELIVERY,
			BCnDataSourceType.WHOLESALE, BCnPotentialVolumePlanningSectionType.DEALER_DELIVERY);

	@Autowired
	private BCiCarSecurityResolver carSecurityResolver;

	@Autowired
	private BCiCustomerCategoryTOResolver customerCategoryTOResolver;

	@Autowired
	private BCiVolumePlanningCoreService volumePlanningCoreService;

	@Autowired
	private BCcPotentialVolumePlanningTOHelper potentialVolumePlanningTOHelper;

	@Autowired
	private BCcSystemTOHelper systemTOHelper;

	@Autowired
	private BCiPlanningSecurityResolver planningSecurityResolver;

	@Autowired
	private BCiPotentialVolumePlanningSecurityResolver potentialVolumePlanningSecurityResolver;

	@Autowired
	private BCiPotentialVolumePlanReportService potentialVolumePlanReportService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.POTENTIAL_VOLUME_PLANNING_SECURITY_ACTION.VIEW_POTENTIAL_VOLUME_PLAN_OVERVIEW)
	public BCiPotentialVolumePlanOverviewOTO getPotentialVolumePlanOverview() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		BCcDateRange pastDateRange = BCcDateRange.of(
				null,
				normalizeValidSince(sessionUser, BCsDateTimeUtils.createCurrentDate(), false));

		BCnPermissionLevel carListViewingPermissionLevel = carSecurityResolver.resolveCarListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel planningDataViewingPermissionLevel = planningSecurityResolver.resolvePlanningDataViewingPermissionLevel(sessionUser);

		Long transshipPointDelayedArrivalCarCount = carDAO.getCarCount(
				null,
				null,
				null,
				null,
				null,
				null,
				pastDateRange,
				null,
				null,
				null,
				true,
				null,
				null,
				null,
				null,
				null,
				null,
				null);
		Long transshipPointDelayedDepartureCarCount = carDAO.getCarCount(
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				pastDateRange,
				null,
				null,
				null,
				true,
				null,
				null,
				null,
				null,
				null,
				null);
		Long stockDelayedArrivalCarCount = carDAO.getCarCount(
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				pastDateRange,
				null,
				null,
				null,
				true,
				null,
				null,
				null,
				null,
				null);
		Long customerDelayedDeliveryCarCount = carDAO.getCarCount(
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				pastDateRange,
				null,
				null,
				null,
				true,
				null,
				null,
				null,
				null);

		BCiPotentialVolumePlanOverviewOTO potentialVolumePlanOverviewOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanOverviewOTO(
				new BCcgdPotentialVolumePlanOverviewOTO(),
				transshipPointDelayedArrivalCarCount,
				transshipPointDelayedDepartureCarCount,
				stockDelayedArrivalCarCount,
				customerDelayedDeliveryCarCount,
				carListViewingPermissionLevel,
				planningDataViewingPermissionLevel);
		return potentialVolumePlanOverviewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.POTENTIAL_VOLUME_PLANNING_SECURITY_ACTION.CREATE_POTENTIAL_VOLUME_PLAN, paramName = "aPlanningInstrumentInputId")
	public BCiNewPotentialVolumePlanOTO getNewPotentialVolumePlan(BCcDataId aPlanningInstrumentInputId) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();
		BCcMonthlyPlanningInstrumentInputEO monthlyPlanningInstrumentInputEO = planningDAO.getMonthlyPlanningInstrumentInput(
				aPlanningInstrumentInputId,
				LockMode.NONE);

		List<BCnDataSourceType> dataSourceTypeSet = resolveAvailableDataSourceList(monthlyPlanningInstrumentInputEO);
		BCigdNewPotentialVolumePlanOTO newPotentialVolumePlanOTO = potentialVolumePlanningTOHelper.fillNewPotentialVolumePlanOTO(
				new BCcgdNewPotentialVolumePlanOTO(),
				monthlyPlanningInstrumentInputEO,
				dataSourceTypeSet);

		return newPotentialVolumePlanOTO;
	}

	private List<BCnDataSourceType> resolveAvailableDataSourceList(BCcMonthlyPlanningInstrumentInputEO aMonthlyPlanningInstrumentInputEO) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();
		List<BCcPlanningSheetEO> planningSheetList = planningDAO.getPlanningSheetList(aMonthlyPlanningInstrumentInputEO.getPlanningInstrumentInputId());

		List<BCnDataSourceType> dataSourceTypeList = new ArrayList<>(BCsCommonConsts.SUPPORTED_POTENTIAL_VOLUME_PLANNING__DATA_SOURCE_TYPES);
		planningSheetList.stream().filter(e -> BCnPlanningSheetType.POTENTIAL_VOLUME.equals(e.getPlanningSheetType()))
				.map(BCcPlanningSheetEO::getDataSourceType)
				.forEach(dataSourceTypeList::remove);

		return dataSourceTypeList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.POTENTIAL_VOLUME_PLANNING_SECURITY_ACTION.CREATE_POTENTIAL_VOLUME_PLAN, paramName = "aNewPotentialBasedVolumePlanOTO.PlanningInstrumentInputId")
	public BCcDataId createPotentialVolumePlan(BCiNewPotentialVolumePlanITO aNewPotentialBasedVolumePlanOTO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
		BCcCustomerCategoryStructureEO customerCategoryStructure = customerDAO.getActiveCustomerCategoryStructure();
		BCcMonthlyPlanningInstrumentInputEO monthlyPlanningInstrumentInputEO = planningDAO.getPlanningInstrumentInput(
				BCcMonthlyPlanningInstrumentInputEO.class,
				aNewPotentialBasedVolumePlanOTO.getPlanningInstrumentInputId(),
				LockMode.NONE);

		List<BCnDataSourceType> dataSourceTypeSet = resolveAvailableDataSourceList(monthlyPlanningInstrumentInputEO);
		if (!dataSourceTypeSet.contains(aNewPotentialBasedVolumePlanOTO.getDataSourceType())) {
			throw new IllegalStateException("Unsupported Data Source Type: " + aNewPotentialBasedVolumePlanOTO.getDataSourceType().getName());
		}

		Integer year = monthlyPlanningInstrumentInputEO.getPlanningInstrument().getPlanningYear().getYear();

		BCiCarModelSetResolver carModelSetResolver = getApplicationContext().getBean(
				BCiCarModelSetResolver.class);

		BCcDataId carModelSetId = carModelSetResolver.resolveCarModelSetId(
				year,
				BCnPlanningInstrumentType.VOLUME_FORECAST,
				aNewPotentialBasedVolumePlanOTO.getDataSourceType());
		BCcCarModelSetEO carModelSetEO = carDAO.getCarModelSet(carModelSetId, LockMode.NONE);

		if (carModelSetEO == null) {
			throw new IllegalStateException("No current car model set exists");
		}

		BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = new BCcPotentialVolumePlanningSheetEO();

		potentialVolumePlanningSheetEO.setPlanningInstrumentInput(monthlyPlanningInstrumentInputEO);
		potentialVolumePlanningSheetEO.setCustomerCategoryStructure(customerCategoryStructure);

		potentialVolumePlanningSheetEO.setPotentialVolumePlanningSheetState(BCnPotentialVolumePlanningSheetState.NOT_PUBLISHED);
		potentialVolumePlanningSheetEO.setPotentialVolumePlanningSheetStateChangedBy(userEO);
		potentialVolumePlanningSheetEO.setPotentialVolumePlanningSheetStateChangedAt(currentDate);
		potentialVolumePlanningSheetEO.setCarModelSet(carModelSetEO);

		potentialVolumePlanningSheetEO.setState(BCnPlanningSheetState.DRAFT);
		potentialVolumePlanningSheetEO.setDataSourceType(aNewPotentialBasedVolumePlanOTO.getDataSourceType());
		potentialVolumePlanningSheetEO.setChangedAt(currentDate);
		potentialVolumePlanningSheetEO.setChangedBy(userEO);
		potentialVolumePlanningSheetEO.setCreatedAt(currentDate);
		potentialVolumePlanningSheetEO.setCreatedBy(userEO);

		BCcDataId sourcePotentialVolumePlanId = aNewPotentialBasedVolumePlanOTO.getSourcePotentialVolumePlanId();
		BCcPotentialVolumePlanningSheetEO sourcePotentialVolumePlanningSheetEO =
				sourcePotentialVolumePlanId == null
						? null
						: planningDAO.getPotentialVolumePlanningSheet(
								sourcePotentialVolumePlanId,
								LockMode.NONE);
		potentialVolumePlanningSheetEO.setBasisPlanningSheet(sourcePotentialVolumePlanningSheetEO);

		BCcPotentialVolumePlanningSheetEO reloadedPotentialVolumePlanningSheetEO = planningDAO.insertPotentialVolumePlanningSheet(
				potentialVolumePlanningSheetEO);

		List<BCcCarModelEO> carModelList = carDAO.getCarModelList(carModelSetEO.getCarModelSetId(), true, null);
		List<BCcPotentialVolumePlanningSheetTotalItemEO> potentialVolumePlanningSheetTotalItemList = new ArrayList<>(carModelList.size());
		for (BCcCarModelEO carModelEO : carModelList) {
			BCcPotentialVolumePlanningSheetTotalItemEO potentialVolumePlanningSheetTotalItemEO = new BCcPotentialVolumePlanningSheetTotalItemEO();
			potentialVolumePlanningSheetTotalItemEO.setPotentialVolumePlanningSheet(reloadedPotentialVolumePlanningSheetEO);
			potentialVolumePlanningSheetTotalItemEO.setCarModel(carModelEO);
			potentialVolumePlanningSheetTotalItemEO.setPlannedVolumeValue(null);
			potentialVolumePlanningSheetTotalItemEO.setPlannedVolumeRate(null);
			potentialVolumePlanningSheetTotalItemEO.setPotentialVolumeValue(null);
			potentialVolumePlanningSheetTotalItemEO.setActualVolumeValue(null);
			potentialVolumePlanningSheetTotalItemEO.setActualVolumePortion(null);
			potentialVolumePlanningSheetTotalItemEO.setActualVolumeValue(null);

			BCcPotentialVolumePlanningSheetTotalItemEO reloadedPotentialVolumePlanningSheetTotalItemEO = planningDAO.insertPotentialVolumePlanningSheetTotalItemEO(
					potentialVolumePlanningSheetTotalItemEO);
			potentialVolumePlanningSheetTotalItemList.add(reloadedPotentialVolumePlanningSheetTotalItemEO);
		}

		if (sourcePotentialVolumePlanningSheetEO != null) {

			for (BCcPotentialVolumePlanningSectionEO sourcePotentialVolumePlanningSectionEO : sourcePotentialVolumePlanningSheetEO.getPotentialVolumePlanningSectionCollection()) {
				copyPotentialVolumePlanSection(
						sourcePotentialVolumePlanningSectionEO,
						reloadedPotentialVolumePlanningSheetEO,
						potentialVolumePlanningSheetTotalItemList);
			}
		}

		volumePlanningCoreService.updatePotentialVolumePlanningSheetData(
				sessionUser,
				reloadedPotentialVolumePlanningSheetEO.getPlanningSheetId());

		return reloadedPotentialVolumePlanningSheetEO.getPlanningSheetId();
	}

	private void copyPotentialVolumePlanSection(
			BCcPotentialVolumePlanningSectionEO aSourcePotentialVolumePlanningSectionEO,
			BCcPotentialVolumePlanningSheetEO aPotentialVolumePlanningSheetEO,
			List<BCcPotentialVolumePlanningSheetTotalItemEO> aPotentialVolumePlanningSheetTotalItemList) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		BCcPotentialVolumePlanningSectionEO potentialVolumePlanningSectionEO = new BCcPotentialVolumePlanningSectionEO();
		potentialVolumePlanningSectionEO.setPotentialVolumePlanningSheet(aPotentialVolumePlanningSheetEO);
		potentialVolumePlanningSectionEO.setPlanningSectionName(aSourcePotentialVolumePlanningSectionEO.getPlanningSectionName());
		potentialVolumePlanningSectionEO.setPlanningSectionType(aSourcePotentialVolumePlanningSectionEO.getPlanningSectionType());
		potentialVolumePlanningSectionEO.setCalculatedAt(aSourcePotentialVolumePlanningSectionEO.getCalculatedAt());
		potentialVolumePlanningSectionEO.setSelected(aSourcePotentialVolumePlanningSectionEO.isSelected());
		potentialVolumePlanningSectionEO.setCustomerCategoryAssignmentType(aSourcePotentialVolumePlanningSectionEO.getCustomerCategoryAssignmentType());
		potentialVolumePlanningSectionEO.setImporterArrivalDate(aSourcePotentialVolumePlanningSectionEO.getImporterArrivalDate());
		potentialVolumePlanningSectionEO.setImporterArrivalDateOperator(aSourcePotentialVolumePlanningSectionEO.getImporterArrivalDateOperator());
		potentialVolumePlanningSectionEO.setNadinActionAssignmentType(aSourcePotentialVolumePlanningSectionEO.getNadinActionAssignmentType());
		potentialVolumePlanningSectionEO.setSellingDealerAssignmentType(aSourcePotentialVolumePlanningSectionEO.getSellingDealerAssignmentType());
		potentialVolumePlanningSectionEO.setSupplierDealerAssignmentType(aSourcePotentialVolumePlanningSectionEO.getSupplierDealerAssignmentType());
		potentialVolumePlanningSectionEO.setSortOrder(aSourcePotentialVolumePlanningSectionEO.getSortOrder());
		potentialVolumePlanningSectionEO.setStockArrivalDate(aSourcePotentialVolumePlanningSectionEO.getStockArrivalDate());
		potentialVolumePlanningSectionEO.setStockArrivalDateOperator(aSourcePotentialVolumePlanningSectionEO.getStockArrivalDateOperator());

		BCcPotentialVolumePlanningSectionEO reloadedPotentialVolumePlanningSectionEO = planningDAO.insertPotentialVolumePlanningSection(
				potentialVolumePlanningSectionEO);

		Map<BCcCarModelEO, BCcPotentialVolumePlanningSectionItemEO> potentialVolumePlanningSectionItemMap = aSourcePotentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionItemCollection().stream()
				.collect(Collectors.toMap(
						BCcPotentialVolumePlanningSectionItemEO::getCarModel,
						Function.identity()));

		for (BCcPotentialVolumePlanningSheetTotalItemEO potentialVolumePlanningSheetTotalItemEO : aPotentialVolumePlanningSheetTotalItemList) {
			BCcPotentialVolumePlanningSectionItemEO potentialVolumePlanningSectionItemEO = new BCcPotentialVolumePlanningSectionItemEO();
			potentialVolumePlanningSectionItemEO.setPotentialVolumePlanningSection(reloadedPotentialVolumePlanningSectionEO);
			potentialVolumePlanningSectionItemEO.setCarModel(potentialVolumePlanningSheetTotalItemEO.getCarModel());

			BCcPotentialVolumePlanningSectionItemEO sourcePotentialVolumePlanningSectionItemEO = potentialVolumePlanningSectionItemMap.get(
					potentialVolumePlanningSheetTotalItemEO.getCarModel());
			if (sourcePotentialVolumePlanningSectionItemEO != null) {
				potentialVolumePlanningSectionItemEO.setPlannedVolumeValue(sourcePotentialVolumePlanningSectionItemEO.getPlannedVolumeValue());
				potentialVolumePlanningSectionItemEO.setPlannedVolumeRate(sourcePotentialVolumePlanningSectionItemEO.getPlannedVolumeRate());
			}

			planningDAO.insertPotentialVolumePlanningSectionItem(potentialVolumePlanningSectionItemEO);
		}

		for (BCcPotentialVolumePlanningSectionCustomerCategoryEO sourcePotentialVolumePlanningSectionCustomerCategoryEO : aSourcePotentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionCustomerCategoryCollection()) {
			BCcPotentialVolumePlanningSectionCustomerCategoryEO potentialVolumePlanningSectionCustomerCategoryEO = new BCcPotentialVolumePlanningSectionCustomerCategoryEO();
			potentialVolumePlanningSectionCustomerCategoryEO.setPotentialVolumePlanningSection(reloadedPotentialVolumePlanningSectionEO);
			potentialVolumePlanningSectionCustomerCategoryEO.setCustomerCategory(sourcePotentialVolumePlanningSectionCustomerCategoryEO.getCustomerCategory());

			planningDAO.insertPotentialVolumePlanningSectionCustomerCategory(potentialVolumePlanningSectionCustomerCategoryEO);
		}

		for (BCcPotentialVolumePlanningSectionNadinActionEO sourcePotentialVolumePlanningSectionNadinActionEO : aSourcePotentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionNadinActionCollection()) {
			BCcPotentialVolumePlanningSectionNadinActionEO potentialVolumePlanningSectionNadinActionEO = new BCcPotentialVolumePlanningSectionNadinActionEO();
			potentialVolumePlanningSectionNadinActionEO.setPotentialVolumePlanningSection(reloadedPotentialVolumePlanningSectionEO);
			potentialVolumePlanningSectionNadinActionEO.setNadinActionCode(sourcePotentialVolumePlanningSectionNadinActionEO.getNadinActionCode());

			planningDAO.insertPotentialVolumePlanningSectionNadinAction(potentialVolumePlanningSectionNadinActionEO);
		}

		for (BCcPotentialVolumePlanningSectionDealerEO sourcePotentialVolumePlanningSectionDealerEO : aSourcePotentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionDealerCollection()) {
			BCcPotentialVolumePlanningSectionDealerEO potentialVolumePlanningSectionDealerEO = new BCcPotentialVolumePlanningSectionDealerEO();
			potentialVolumePlanningSectionDealerEO.setPotentialVolumePlanningSection(reloadedPotentialVolumePlanningSectionEO);
			potentialVolumePlanningSectionDealerEO.setDealer(sourcePotentialVolumePlanningSectionDealerEO.getDealer());
			potentialVolumePlanningSectionDealerEO.setDealerType(sourcePotentialVolumePlanningSectionDealerEO.getDealerType());

			planningDAO.insertPotentialVolumePlanningSectionDealer(potentialVolumePlanningSectionDealerEO);
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.POTENTIAL_VOLUME_PLANNING_SECURITY_ACTION.VIEW_POTENTIAL_VOLUME_PLAN, paramName = POTENTIAL_VOLUME_PLAN_ID_PARAM_NAME)
	public BCiPotentialVolumePlanDetailOTO getPotentialVolumePlanDetail(BCcDataId aPotentialVolumePlanId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = planningDAO.getPotentialVolumePlanningSheet(
				aPotentialVolumePlanId,
				LockMode.NONE);

		String planningSheetName = volumePlanningCoreService.resolvePotentialVolumePlanningSheetName(potentialVolumePlanningSheetEO.getPlanningSheetId());
		List<BCiPotentialVolumePlanningSectionViewDescriptorOTO> potentialVolumePlanningSectionList = new ArrayList<>(
				potentialVolumePlanningSheetEO.getPotentialVolumePlanningSectionCollection().size());
		for (BCcPotentialVolumePlanningSectionEO potentialVolumePlanningSectionEO : potentialVolumePlanningSheetEO.getPotentialVolumePlanningSectionCollection()) {
			BCigdPotentialVolumePlanningSectionViewDescriptorOTO potentialVolumePlanningSectionViewDescriptorOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanningSectionViewDescriptorOTO(
					new BCcgdPotentialVolumePlanningSectionViewDescriptorOTO(),
					potentialVolumePlanningSectionEO);
			potentialVolumePlanningSectionList.add(potentialVolumePlanningSectionViewDescriptorOTO);
		}

		BCnPermissionLevel potentialVolumePlanFreezingPermissionLevel = potentialVolumePlanningSecurityResolver.resolvePotentialVolumePlanFreezingPermissionLevel(
				sessionUser,
				aPotentialVolumePlanId);
		BCnPermissionLevel potentialVolumePlanPublishingPermissionLevel = potentialVolumePlanningSecurityResolver.resolvePotentialVolumePlanPublishingPermissionLevel(
				sessionUser,
				aPotentialVolumePlanId);
		BCnPermissionLevel potentialVolumePlanValidationPermissionLevel = potentialVolumePlanningSecurityResolver.resolvePotentialVolumePlanValidationPermissionLevel(
				sessionUser,
				aPotentialVolumePlanId);
		BCnPermissionLevel potentialVolumePlanDataCalculationPermissionLevel = potentialVolumePlanningSecurityResolver.resolvePotentialVolumePlanDataCalculationPermissionLevel(
				sessionUser,
				aPotentialVolumePlanId);
		BCnPermissionLevel potentialVolumePlanReportGenerationPermissionLevel = potentialVolumePlanningSecurityResolver.resolvePotentialVolumePlanReportGenerationPermissionLevel(
				sessionUser,
				aPotentialVolumePlanId);
		BCnPermissionLevel potentialVolumePlanningSectionCreationPermissionLevel = potentialVolumePlanningSecurityResolver.resolvePotentialVolumePlanningSectionCreationPermissionLevel(
				sessionUser,
				aPotentialVolumePlanId);
		BCnPermissionLevel viewPotentialBasedVolumePlanTotalDataPermissionLevel = potentialVolumePlanningSecurityResolver.resolvePotentialVolumePlanTotalDataViewingPermissionLevel(
				sessionUser,
				aPotentialVolumePlanId);

		BCigdPotentialVolumePlanDetailOTO potentialVolumePlanDetailOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanDetailOTO(
				new BCcgdPotentialVolumePlanDetailOTO(),
				potentialVolumePlanningSheetEO,
				planningSheetName,
				potentialVolumePlanningSectionList,
				potentialVolumePlanFreezingPermissionLevel,
				potentialVolumePlanPublishingPermissionLevel,
				potentialVolumePlanValidationPermissionLevel,
				potentialVolumePlanDataCalculationPermissionLevel,
				potentialVolumePlanReportGenerationPermissionLevel,
				potentialVolumePlanningSectionCreationPermissionLevel, viewPotentialBasedVolumePlanTotalDataPermissionLevel);

		return potentialVolumePlanDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.POTENTIAL_VOLUME_PLANNING_SECURITY_ACTION.VIEW_POTENTIAL_VOLUME_PLAN_TOTAL_DATA, paramName = POTENTIAL_VOLUME_PLAN_ID_PARAM_NAME)
	public BCiPotentialVolumePlanTotalDataOTO getPotentialVolumePlanTotalData(
			BCcDataId aPotentialVolumePlanId,
			List<BCcDataId> aSelectedPotentialVolumePlanningSectionIdList) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = planningDAO.getPotentialVolumePlanningSheet(
				aPotentialVolumePlanId,
				LockMode.NONE);

		List<BCcPotentialVolumePlanningSectionEO> selectedPotentialVolumePlanningSectionList;
		if (aSelectedPotentialVolumePlanningSectionIdList == null || aSelectedPotentialVolumePlanningSectionIdList.isEmpty()) {
			selectedPotentialVolumePlanningSectionList = potentialVolumePlanningSheetEO.getPotentialVolumePlanningSectionCollection().stream().filter(
							BCcPotentialVolumePlanningSectionEO::isSelected)
					.sorted(Comparator.comparing(BCcPotentialVolumePlanningSectionEO::getSortOrder))
					.collect(Collectors.toList());
		}
		else {
			selectedPotentialVolumePlanningSectionList = aSelectedPotentialVolumePlanningSectionIdList.stream()
					.map(e -> planningDAO.getPotentialVolumePlanningSection(e, LockMode.NONE))
					.sorted(Comparator.comparing(BCcPotentialVolumePlanningSectionEO::getSortOrder))
					.collect(Collectors.toList());

			List<BCcDataId> invalidPotentialVolumePlanningSectionIdList = selectedPotentialVolumePlanningSectionList.stream()
					.filter(e -> !BCsObjectUtils.objectsEqual(aPotentialVolumePlanId, e.getPotentialVolumePlanningSheet().getPlanningSheetId()))
					.map(BCcPotentialVolumePlanningSectionEO::getPotentialVolumePlanningSectionId)
					.collect(Collectors.toList());
			if (!invalidPotentialVolumePlanningSectionIdList.isEmpty()) {
				throw new IllegalArgumentException("Invalid selected section ids! [" + invalidPotentialVolumePlanningSectionIdList + "]!");
			}
		}

		List<BCcDataId> potentialVolumePlanningSectionIdList = selectedPotentialVolumePlanningSectionList.stream().map(
				BCcPotentialVolumePlanningSectionEO::getPotentialVolumePlanningSectionId).collect(
				Collectors.toList());

		Map<BCcDataId, BCiVolumePlanningCoreService.BCiPotentialVolumePlanCarModelStatistic> potentialVolumePlanCarModelStatisticMap = volumePlanningCoreService.getPotentialVolumePlanCarModelStatisticMap(
				sessionUser,
				potentialVolumePlanningSheetEO.getPlanningSheetId(),
				potentialVolumePlanningSectionIdList);

		BCnPermissionLevel carListViewingPermissionLevel = carSecurityResolver.resolveCarListViewingPermissionLevel(sessionUser);

		List<BCiPotentialVolumePlanCarModelItemOTO> potentialVolumePlanCarModelItemList = potentialVolumePlanningSheetEO.getPotentialVolumePlanningSheetTotalItemCollection().stream()
				.sorted(createCarModelComparator(potentialVolumePlanningSheetEO, BCcPotentialVolumePlanningSheetTotalItemEO::getCarModel))
				.map(e -> {
					Integer potentialVolumeValue = null;
					Integer actualVolumePortionValue = null;
					Integer actualVolumeValue = null;
					Integer plannedVolumeValue = null;

					BCcCarModelEO carModelEO = e.getCarModel();
					BCiVolumePlanningCoreService.BCiPotentialVolumePlanCarModelStatistic potentialVolumePlanCarModelStatistic = potentialVolumePlanCarModelStatisticMap.get(
							carModelEO.getCarModelId());
					if (potentialVolumePlanCarModelStatistic != null) {
						potentialVolumeValue = potentialVolumePlanCarModelStatistic.getPotentialVolumeValue();
						actualVolumePortionValue = potentialVolumePlanCarModelStatistic.getActualVolumePortionValue();
						actualVolumeValue = potentialVolumePlanCarModelStatistic.getActualVolumeValue();
						plannedVolumeValue = potentialVolumePlanCarModelStatistic.getPlannedVolumeValue();
					}

					BCiPotentialVolumePlanCarModelItemOTO potentialVolumePlanCarModelItemOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanCarModelItemOTO(
							new BCcgdPotentialVolumePlanCarModelItemOTO(),
							carModelEO,
							potentialVolumeValue,
							actualVolumePortionValue,
							actualVolumeValue,
							plannedVolumeValue,
							BCsCommonUtils.divideIntegersAsPercentage(plannedVolumeValue, potentialVolumeValue),
							BCnPermissionLevel.DISABLED,
							BCnPermissionLevel.DISABLED,
							carListViewingPermissionLevel);
					return potentialVolumePlanCarModelItemOTO;
				})
				.collect(Collectors.toList());

		BCiPotentialVolumePlanCarModelDataOTO potentialVolumePlanCarModelDataOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanCarModelDataOTO(
				new BCcgdPotentialVolumePlanCarModelDataOTO(),
				potentialVolumePlanCarModelItemList,
				true,
				true,
				true,
				true,
				true,
				carListViewingPermissionLevel);

		BCiPotentialVolumePlanTotalDataOTO potentialVolumePlanTotalDataOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanTotalDataOTO(
				new BCcgdPotentialVolumePlanTotalDataOTO(),
				potentialVolumePlanningSheetEO,
				potentialVolumePlanningSectionIdList,
				potentialVolumePlanCarModelDataOTO);

		return potentialVolumePlanTotalDataOTO;
	}

	private <T extends BCcCommonPersistentEO> Comparator<T> createCarModelComparator(
			BCcPotentialVolumePlanningSheetEO aPotentialVolumePlanningSheetEO,
			Function<T, BCcCarModelEO> aCarModelExtractor) {

		BCcCarModelSetEO carModelSetEO = aPotentialVolumePlanningSheetEO.getCarModelSet();
		Map<BCcDataId, Integer> carModelSortOrderCache = new HashMap<>();
		return (o1, o2) -> {
			BCcCarModelEO carModelEO1 = aCarModelExtractor.apply(o1);
			BCcCarModelEO carModelEO2 = aCarModelExtractor.apply(o2);

			int brandComparisonResult = carModelEO1.getCarBrand().compareTo(carModelEO2.getCarBrand());
			if (brandComparisonResult != 0) {
				return brandComparisonResult;
			}

			if (carModelSetEO == null) {
				return o1.getDataId().compareTo(o2.getDataId());
			}

			Integer sortOrder1 = resolveCarModelSortOrder(carModelSetEO, carModelEO1, carModelSortOrderCache);
			Integer sortOrder2 = resolveCarModelSortOrder(carModelSetEO, carModelEO2, carModelSortOrderCache);

			int sortOrderComparisonResult = sortOrder1.compareTo(sortOrder2);
			if (sortOrderComparisonResult != 0) {
				return brandComparisonResult;
			}

			return o1.getDataId().compareTo(o2.getDataId());
		};
	}

	private int resolveCarModelSortOrder(
			BCcCarModelSetEO aCarModelSetEO,
			BCcCarModelEO aCarModelEO,
			Map<BCcDataId, Integer> aCarModelSortOrderCache) {

		Integer sortOrder = aCarModelSortOrderCache.get(aCarModelEO.getCarModelId());
		if (sortOrder != null) {
			return sortOrder;
		}

		BCcCarModelContextEO carModelContextEO = aCarModelEO.getCarModelContextCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(aCarModelSetEO, e.getCarModelSet()))
				.findAny()
				.orElse(null);

		sortOrder = carModelContextEO != null ? carModelContextEO.getSortOrder() : Integer.MAX_VALUE;
		aCarModelSortOrderCache.put(aCarModelEO.getCarModelId(), sortOrder);

		return sortOrder;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.POTENTIAL_VOLUME_PLANNING_SECURITY_ACTION.VIEW_POTENTIAL_VOLUME_PLAN_SECTION_DATA, paramName = POTENTIAL_VOLUME_PLANNING_SECTION_ID_PARAM_NAME)
	public BCiPotentialVolumePlanningSectionDataOTO getPotentialVolumePlanningSectionData(BCcDataId aPotentialVolumePlanningSectionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcPotentialVolumePlanningSectionEO potentialVolumePlanningSectionEO = planningDAO.getPotentialVolumePlanningSection(
				aPotentialVolumePlanningSectionId,
				LockMode.NONE);
		BCnPotentialVolumePlanningSectionType potentialVolumePlanningSectionType = potentialVolumePlanningSectionEO.getPlanningSectionType();
		BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = potentialVolumePlanningSectionEO.getPotentialVolumePlanningSheet();

		List<BCnPotentialVolumePlanningSectionType> availableSectionTypeList = resolveAvailablePotentialVolumePlanningSectionTypes(
				potentialVolumePlanningSheetEO);

		boolean manualPlanningSupported = resolveIsManualPlanningSupported(potentialVolumePlanningSectionType);
		BCnPermissionLevel carListViewingPermissionLevel = carSecurityResolver.resolveCarListViewingPermissionLevel(sessionUser);

		List<BCiPotentialVolumePlanCarModelItemOTO> potentialVolumePlanCarModelItemList = potentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionItemCollection().stream()
				.sorted(createCarModelComparator(
						potentialVolumePlanningSectionEO.getPotentialVolumePlanningSheet(),
						BCcPotentialVolumePlanningSectionItemEO::getCarModel))
				.map(pvpsi -> {

					BCiPotentialVolumePlanCarModelItemOTO potentialVolumePlanCarModelItemOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanCarModelItemOTO(
							new BCcgdPotentialVolumePlanCarModelItemOTO(),
							pvpsi.getCarModel(),
							pvpsi.getPotentialVolumeValue(),
							pvpsi.getActualVolumePortion(),
							null,
							pvpsi.getPlannedVolumeValue(),
							pvpsi.getEffectivePlannedVolumeRate(),
							manualPlanningSupported ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED,
							manualPlanningSupported ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED,
							carListViewingPermissionLevel);
					return potentialVolumePlanCarModelItemOTO;
				})
				.collect(Collectors.toList());

		BCiPotentialVolumePlanCarModelDataOTO potentialVolumePlanCarModelDataOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanCarModelDataOTO(
				new BCcgdPotentialVolumePlanCarModelDataOTO(),
				potentialVolumePlanCarModelItemList,
				resolveIsActualVolumePortionSupportedForSection(potentialVolumePlanningSectionType),
				true,
				true,
				false,
				false,
				carListViewingPermissionLevel);

		BCiPotentialVolumePlanningSectionConditionsOTO potentialVolumePlanningSectionConditionsOTO = resolveConditions(
				sessionUser,
				potentialVolumePlanningSectionType,
				potentialVolumePlanningSectionEO);

		BCnPermissionLevel potentialVolumePlanningSectionModificationPermissionLevel = potentialVolumePlanningSecurityResolver.resolvePotentialVolumePlanningSectionModificationPermissionLevel(
				sessionUser,
				aPotentialVolumePlanningSectionId);
		BCnPermissionLevel potentialVolumePlanningSectionDeletionPermissionLevel = potentialVolumePlanningSecurityResolver.resolvePotentialVolumePlanningSectionDeletionPermissionLevel(
				sessionUser,
				aPotentialVolumePlanningSectionId);

		BCiPotentialVolumePlanningSectionDataOTO potentialVolumePlanningSectionDataOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanningSectionDataOTO(
				new BCcgdPotentialVolumePlanningSectionDataOTO(),
				potentialVolumePlanningSectionEO,
				availableSectionTypeList,
				potentialVolumePlanCarModelDataOTO,
				potentialVolumePlanningSectionConditionsOTO,
				potentialVolumePlanningSectionModificationPermissionLevel,
				potentialVolumePlanningSectionDeletionPermissionLevel);

		return potentialVolumePlanningSectionDataOTO;
	}

	private BCiPotentialVolumePlanningSectionDateConditionOTO resolveDateCondition(
			Date aDate,
			BCnComparisonOperator aComparisonOperator,
			BCcDateRange aValidRange) {

		BCiPotentialVolumePlanningSectionDateConditionOTO importerArrivalDateConditionOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanningSectionDateConditionOTO(
				new BCcgdPotentialVolumePlanningSectionDateConditionOTO(),
				aDate,
				aComparisonOperator,
				aValidRange,
				false,
				List.of(BCnComparisonOperator.LESS_THAN_OR_EQUALS, BCnComparisonOperator.GREATER_THAN_OR_EQUALS), BCnPermissionLevel.ENABLED);
		return importerArrivalDateConditionOTO;
	}

	private <T> BCiPotentialVolumePlanningSectionConditionOTO<T> resolveCondition(
			BCnConditionAssignmentType aConditionAssignmentType,
			List<T> aConditionItemList) {

		BCiPotentialVolumePlanningSectionConditionOTO<T> customerCategoryConditionOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanningSectionConditionOTO(
				new BCcgdPotentialVolumePlanningSectionConditionOTO<>(),
				aConditionAssignmentType,
				aConditionItemList,
				BCnPermissionLevel.ENABLED);
		return customerCategoryConditionOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.POTENTIAL_VOLUME_PLANNING_SECURITY_ACTION.CREATE_POTENTIAL_VOLUME_PLAN_SECTION, paramName = POTENTIAL_VOLUME_PLAN_ID_PARAM_NAME)
	public BCiPotentialVolumePlanningSectionDataOTO getPotentialVolumePlanningSectionDataForNew(BCcDataId aPotentialVolumePlanId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = planningDAO.getPotentialVolumePlanningSheet(
				aPotentialVolumePlanId,
				LockMode.NONE);

		List<BCnPotentialVolumePlanningSectionType> availablePotentialVolumePlanningSectionTypeList = resolveAvailablePotentialVolumePlanningSectionTypes(
				potentialVolumePlanningSheetEO);

		BCnPotentialVolumePlanningSectionType potentialVolumePlanningSectionType = DEFAULT_SECTION_TYPE_MAP.get(
				potentialVolumePlanningSheetEO.getDataSourceType());

		BCiPotentialVolumePlanningSectionConditionsOTO potentialVolumePlanningSectionConditionsOTO = resolveDefaultConditions(
				sessionUser,
				potentialVolumePlanningSheetEO,
				potentialVolumePlanningSectionType);

		boolean manualPlanningSupported = resolveIsManualPlanningSupported(potentialVolumePlanningSectionType);
		BCnPermissionLevel carListViewingPermissionLevel = carSecurityResolver.resolveCarListViewingPermissionLevel(sessionUser);

		List<BCiPotentialVolumePlanCarModelItemOTO> carModelList = potentialVolumePlanningSheetEO.getPotentialVolumePlanningSheetTotalItemCollection().stream()
				.sorted(createCarModelComparator(potentialVolumePlanningSheetEO, BCcPotentialVolumePlanningSheetTotalItemEO::getCarModel))
				.map(e -> potentialVolumePlanningTOHelper.fillPotentialVolumePlanCarModelItemOTO(
						new BCcgdPotentialVolumePlanCarModelItemOTO(),
						e.getCarModel(),
						null,
						null,
						null,
						null,
						manualPlanningSupported ? null : new BigDecimal(100),
						manualPlanningSupported ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED,
						manualPlanningSupported ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED,
						carListViewingPermissionLevel))
				.collect(Collectors.toList());

		BCiPotentialVolumePlanCarModelDataOTO carModelItemList = potentialVolumePlanningTOHelper.fillPotentialVolumePlanCarModelDataOTO(
				new BCcgdPotentialVolumePlanCarModelDataOTO(),
				carModelList,
				resolveIsActualVolumePortionSupportedForSection(potentialVolumePlanningSectionType),
				true,
				true,
				false,
				false,
				carListViewingPermissionLevel);

		BCiPotentialVolumePlanningSectionDataOTO potentialVolumePlanningSectionDataOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanningSectionDataOTOForNew(
				new BCcgdPotentialVolumePlanningSectionDataOTO(),
				potentialVolumePlanningSectionType,
				availablePotentialVolumePlanningSectionTypeList,
				carModelItemList,
				potentialVolumePlanningSectionConditionsOTO);

		return potentialVolumePlanningSectionDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiChangedPotentialVolumePlanningSectionDataOTO getChangedPotentialVolumePlanningSectionData(
			BCcDataId aPotentialVolumePlanningSectionId,
			BCcDataId aPotentialVolumePlanId,
			BCnPotentialVolumePlanningSectionType aPlanningSectionType,
			List<BCiPotentialVolumePlanCarModelItemITO> aCarModelItemList) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		if (aPotentialVolumePlanningSectionId == null) {
			if (aPotentialVolumePlanId == null) {
				throw new IllegalArgumentException("Both planning section and plan id can not be null!");
			}

			BCnPermissionLevel potentialVolumePlanningSectionCreationPermissionLevel = potentialVolumePlanningSecurityResolver.resolvePotentialVolumePlanningSectionCreationPermissionLevel(
					sessionUser,
					aPotentialVolumePlanId);

			if (!BCnPermissionLevel.ENABLED.equals(potentialVolumePlanningSectionCreationPermissionLevel)) {
				throw new AccessDeniedException("User can not create a new planning section!");
			}
		}
		else {
			BCnPermissionLevel potentialVolumePlanningSectionModificationPermissionLevel = potentialVolumePlanningSecurityResolver.resolvePotentialVolumePlanningSectionModificationPermissionLevel(
					sessionUser,
					aPotentialVolumePlanningSectionId);
			if (!BCnPermissionLevel.ENABLED.equals(potentialVolumePlanningSectionModificationPermissionLevel)) {
				throw new AccessDeniedException("User can not modify the section!");
			}
		}

		BCiPotentialVolumePlanningSectionConditionsOTO potentialVolumePlanningSectionConditionsOTO;
		Map<BCcDataId, BCcPotentialVolumePlanningSectionItemEO> potentialVolumePlanningSectionItemMap;
		if (aPotentialVolumePlanningSectionId == null) {
			BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = planningDAO.getPotentialVolumePlanningSheet(
					aPotentialVolumePlanId,
					LockMode.NONE);

			potentialVolumePlanningSectionConditionsOTO = resolveDefaultConditions(
					sessionUser,
					potentialVolumePlanningSheetEO,
					aPlanningSectionType);
			potentialVolumePlanningSectionItemMap = Collections.emptyMap();
		}
		else {
			BCcPotentialVolumePlanningSectionEO potentialVolumePlanningSectionEO = planningDAO.getPotentialVolumePlanningSection(
					aPotentialVolumePlanningSectionId,
					LockMode.NONE);
			potentialVolumePlanningSectionConditionsOTO = resolveConditions(
					sessionUser,
					aPlanningSectionType,
					potentialVolumePlanningSectionEO);

			potentialVolumePlanningSectionItemMap = potentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionItemCollection().stream().collect(
					Collectors.toMap(e -> e.getCarModel().getCarModelId(), e -> e));
		}

		boolean manualPlanningSupported = resolveIsManualPlanningSupported(aPlanningSectionType);
		BCnPermissionLevel carListViewingPermissionLevel = carSecurityResolver.resolveCarListViewingPermissionLevel(sessionUser);

		List<BCiPotentialVolumePlanCarModelItemOTO> potentialVolumePlanCarModelItemList = aCarModelItemList.stream()
				.map(cmi -> {

					BCcPotentialVolumePlanningSectionItemEO potentialVolumePlanningSectionItemEO = potentialVolumePlanningSectionItemMap.get(cmi.getItemId());

					Integer plannedVolumeValue;
					BigDecimal plannedVolumeRate;
					if (manualPlanningSupported) {

						plannedVolumeValue = cmi.getPlannedVolumeValue();
						if (potentialVolumePlanningSectionItemEO != null) {
							plannedVolumeRate = BCsCommonUtils.divideIntegersAsPercentage(
									cmi.getPlannedVolumeValue(),
									potentialVolumePlanningSectionItemEO.getPotentialVolumeValue());
						}
						else {
							plannedVolumeRate = null;
						}
					}
					else {
						plannedVolumeRate = new BigDecimal(100);
						if (potentialVolumePlanningSectionItemEO != null) {
							plannedVolumeValue = potentialVolumePlanningSectionItemEO.getPotentialVolumeValue();
						}
						else {
							plannedVolumeValue = 0;
						}
					}

					BCiPotentialVolumePlanCarModelItemOTO potentialVolumePlanCarModelItemOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanCarModelItemOTO(
							new BCcgdPotentialVolumePlanCarModelItemOTO(),
							carDAO.getCarModel(cmi.getItemId(), LockMode.NONE),
							potentialVolumePlanningSectionItemEO != null ? potentialVolumePlanningSectionItemEO.getPotentialVolumeValue() : null,
							potentialVolumePlanningSectionItemEO != null ? potentialVolumePlanningSectionItemEO.getActualVolumePortion() : null,
							null,
							plannedVolumeValue,
							plannedVolumeRate,
							manualPlanningSupported ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED,
							manualPlanningSupported ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED,
							carListViewingPermissionLevel);
					return potentialVolumePlanCarModelItemOTO;
				})
				.collect(Collectors.toList());

		BCiPotentialVolumePlanCarModelDataOTO potentialVolumePlanCarModelDataOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanCarModelDataOTO(
				new BCcgdPotentialVolumePlanCarModelDataOTO(),
				potentialVolumePlanCarModelItemList,
				resolveIsActualVolumePortionSupportedForSection(aPlanningSectionType),
				true,
				true,
				false,
				false,
				carListViewingPermissionLevel);

		BCiChangedPotentialVolumePlanningSectionDataOTO changedPotentialVolumePlanningSectionDataOTO = potentialVolumePlanningTOHelper.fillChangedPotentialVolumeSectionDataOTO(
				new BCcgdChangedPotentialVolumePlanningSectionDataOTO(),
				potentialVolumePlanningSectionConditionsOTO,
				potentialVolumePlanCarModelDataOTO);

		return changedPotentialVolumePlanningSectionDataOTO;
	}

	private boolean resolveIsActualVolumePortionSupportedForSection(BCnPotentialVolumePlanningSectionType aPlanningSectionType) {
		switch (aPlanningSectionType) {
		case CUSTOMER_DELIVERY:
		case DEALER_DELIVERY:
			return true;
		case STOCK_ARRIVAL:
		case IMPORTER_ARRIVAL:
			return false;
		default:
			throw new IllegalStateException(
					"Unknown potential volume planning section type: " + aPlanningSectionType.getName());
		}
	}

	private BCiPotentialVolumePlanningSectionConditionsOTO resolveDefaultConditions(
			BCiSessionUser aSessionUser,
			BCcPotentialVolumePlanningSheetEO aPotentialVolumePlanningSheetEO,
			BCnPotentialVolumePlanningSectionType aPlanningSectionType) {

		return resolveConditions(
				aSessionUser,
				aPotentialVolumePlanningSheetEO,
				aPlanningSectionType,
				BCnConditionAssignmentType.IGNORE,
				Collections.emptyList(),
				BCnConditionAssignmentType.IGNORE,
				Collections.emptyList(),
				BCnConditionAssignmentType.IGNORE,
				Collections.emptyList(),
				BCnConditionAssignmentType.IGNORE,
				Collections.emptyList(),
				BCnComparisonOperator.LESS_THAN_OR_EQUALS,
				null,
				BCnComparisonOperator.LESS_THAN_OR_EQUALS,
				null);
	}

	private BCiPotentialVolumePlanningSectionConditionsOTO resolveConditions(
			BCiSessionUser aSessionUser,
			BCnPotentialVolumePlanningSectionType aPotentialVolumePlanningSectionType,
			BCcPotentialVolumePlanningSectionEO aPotentialVolumePlanningSectionEO) {

		List<String> nadinActionConditionItemList = aPotentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionNadinActionCollection()
				.stream()
				.map(BCcPotentialVolumePlanningSectionNadinActionEO::getNadinActionCode)
				.collect(Collectors.toList());
		List<BCiKeyValueOTO<BCcDataId, String>> customerCategoryConditionItemList = customerCategoryTOResolver.getCustomerCategoryKeyValueList(
				aPotentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionCustomerCategoryCollection(),
				BCcPotentialVolumePlanningSectionCustomerCategoryEO::getCustomerCategory);
		List<BCiKeyValueOTO<BCcDataId, String>> sellingDealerConditionItemList = aPotentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionDealerCollection()
				.stream()
				.filter(dealer -> BCnPotentialVolumePlanningSectionDealerType.SELLING_DEALER.equals(dealer.getDealerType()))
				.map(BCcPotentialVolumePlanningSectionDealerEO::getDealer)
				.map(dealerEO -> systemTOHelper.fillDealerKeyValueOTO(new BCcgdKeyValueOTO<>(), dealerEO))
				.collect(Collectors.toList());
		List<BCiKeyValueOTO<BCcDataId, String>> supplierDealerConditionItemList = aPotentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionDealerCollection()
				.stream()
				.filter(dealer -> BCnPotentialVolumePlanningSectionDealerType.SUPPLIER_DEALER.equals(dealer.getDealerType()))
				.map(BCcPotentialVolumePlanningSectionDealerEO::getDealer)
				.map(dealerEO -> systemTOHelper.fillDealerKeyValueOTO(new BCcgdKeyValueOTO<>(), dealerEO))
				.collect(Collectors.toList());

		BCiPotentialVolumePlanningSectionConditionsOTO potentialVolumePlanningSectionConditionsOTO = resolveConditions(
				aSessionUser,
				aPotentialVolumePlanningSectionEO.getPotentialVolumePlanningSheet(),
				aPotentialVolumePlanningSectionType,
				aPotentialVolumePlanningSectionEO.getNadinActionAssignmentType(),
				nadinActionConditionItemList,
				aPotentialVolumePlanningSectionEO.getCustomerCategoryAssignmentType(),
				customerCategoryConditionItemList,
				aPotentialVolumePlanningSectionEO.getSellingDealerAssignmentType(),
				sellingDealerConditionItemList,
				aPotentialVolumePlanningSectionEO.getSupplierDealerAssignmentType(),
				supplierDealerConditionItemList,
				aPotentialVolumePlanningSectionEO.getStockArrivalDateOperator(),
				aPotentialVolumePlanningSectionEO.getStockArrivalDate(),
				aPotentialVolumePlanningSectionEO.getImporterArrivalDateOperator(),
				aPotentialVolumePlanningSectionEO.getImporterArrivalDate());

		return potentialVolumePlanningSectionConditionsOTO;
	}

	private BCiPotentialVolumePlanningSectionConditionsOTO resolveConditions(
			BCiSessionUser aSessionUser,
			BCcPotentialVolumePlanningSheetEO aPotentialVolumePlanningSheetEO,
			BCnPotentialVolumePlanningSectionType aPotentialVolumePlanningSectionType,
			BCnConditionAssignmentType aNadinActionAssignmentType,
			List<String> aNadinActionConditionItemList,
			BCnConditionAssignmentType aCustomerCategoryAssignmentType,
			List<BCiKeyValueOTO<BCcDataId, String>> aCustomerCategoryConditionItemList,
			BCnConditionAssignmentType aSellingDealerAssignmentType,
			List<BCiKeyValueOTO<BCcDataId, String>> aSellingDealerConditionItemList,
			BCnConditionAssignmentType aSupplierDealerAssignmentType,
			List<BCiKeyValueOTO<BCcDataId, String>> aSupplierDealerConditionItemList,
			BCnComparisonOperator aStockArrivalDateComparisonOperator,
			Date aStockArrivalDate,
			BCnComparisonOperator aImporterArrivalDateComparisonOperator,
			Date aImporterArrivalDate) {

		BCiPotentialVolumePlanningSectionDateConditionOTO importerArrivalDateCondition = null;
		BCiPotentialVolumePlanningSectionDateConditionOTO stockArrivalDateCondition = null;
		BCiPotentialVolumePlanningSectionConditionOTO<BCiKeyValueOTO<BCcDataId, String>> customerCategoryCondition = null;

		BCiPotentialVolumePlanningSectionConditionOTO<String> nadinActionCondition = resolveCondition(
				aNadinActionAssignmentType,
				aNadinActionConditionItemList);
		BCiPotentialVolumePlanningSectionConditionOTO<BCiKeyValueOTO<BCcDataId, String>> sellingDealerCondition = null;
		BCiPotentialVolumePlanningSectionConditionOTO<BCiKeyValueOTO<BCcDataId, String>> supplierDealerCondition = null;

		BCcDateRange dateRange = resolveDateConditionRange(aSessionUser, aPotentialVolumePlanningSheetEO);

		switch (aPotentialVolumePlanningSectionType) {
		case CUSTOMER_DELIVERY:
			sellingDealerCondition = resolveCondition(
					aSellingDealerAssignmentType,
					aSellingDealerConditionItemList);

			supplierDealerCondition = resolveCondition(
					aSupplierDealerAssignmentType,
					aSupplierDealerConditionItemList);
		case DEALER_DELIVERY:
			customerCategoryCondition = resolveCondition(
					aCustomerCategoryAssignmentType,
					aCustomerCategoryConditionItemList);
			break;
		case STOCK_ARRIVAL:
			stockArrivalDateCondition = resolveDateCondition(
					aStockArrivalDate,
					aStockArrivalDateComparisonOperator,
					dateRange);
			break;
		case IMPORTER_ARRIVAL:
			importerArrivalDateCondition = resolveDateCondition(
					aImporterArrivalDate,
					aImporterArrivalDateComparisonOperator,
					dateRange);
			break;
		default:
			throw new IllegalStateException(
					"Unknown potential volume planning section type: " + aPotentialVolumePlanningSectionType.getName());
		}

		BCiPotentialVolumePlanningSectionConditionsOTO potentialVolumePlanningSectionConditionsOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanningSectionConditionsOTO(
				new BCcgdPotentialVolumePlanningSectionConditionsOTO(),
				importerArrivalDateCondition,
				stockArrivalDateCondition,
				customerCategoryCondition,
				nadinActionCondition,
				sellingDealerCondition,
				supplierDealerCondition);

		return potentialVolumePlanningSectionConditionsOTO;
	}

	private BCcDateRange resolveDateConditionRange(
			BCiSessionUser aSessionUser,
			BCcPotentialVolumePlanningSheetEO aPotentialVolumePlanningSheetEO) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();
		BCcPlanningInstrumentInputEO planningInstrumentInputEO = aPotentialVolumePlanningSheetEO.getPlanningInstrumentInput();

		BCcMonthlyPlanningInstrumentInputEO monthlyPlanningInstrumentInputEO = planningDAO.getMonthlyPlanningInstrumentInput(
				planningInstrumentInputEO.getPlanningInstrumentInputId(),
				LockMode.NONE);
		BCcPlanningInstrumentEO planningInstrumentEO = monthlyPlanningInstrumentInputEO.getPlanningInstrument();
		BCcPlanningYearEO planningYearEO = planningInstrumentEO.getPlanningYear();

		BCnPlanningMonth month = monthlyPlanningInstrumentInputEO.getMonthlyPlanningInstrument().getMonth();

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		BCsDateTimeUtils.resolveStartOfMonth(calendar);

		calendar.set(Calendar.YEAR, planningYearEO.getYear());
		calendar.set(Calendar.MONTH, month.getMonth().getMonthCalendarNumber());

		BCsDateTimeUtils.resolveStartOfMonth(calendar);
		Date startOfMonth = calendar.getTime();
		BCsDateTimeUtils.resolveEndOfMonth(calendar);
		Date endOfMonth = calendar.getTime();

		return BCcDateRange.of(startOfMonth, endOfMonth);
	}

	private boolean resolveIsManualPlanningSupported(BCnPotentialVolumePlanningSectionType aPotentialVolumePlanningSectionType) {

		switch (aPotentialVolumePlanningSectionType) {
		case CUSTOMER_DELIVERY:
		case DEALER_DELIVERY:
			return false;
		case STOCK_ARRIVAL:
		case IMPORTER_ARRIVAL:
			return true;
		default:
			throw new IllegalStateException(
					"Unknown potential volume planning section type: " + aPotentialVolumePlanningSectionType);
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.POTENTIAL_VOLUME_PLANNING_SECURITY_ACTION.CREATE_POTENTIAL_VOLUME_PLAN_SECTION, paramName = "aNewPotentialVolumePlanningSectionITO.potentialVolumePlanId")
	public BCiPotentialVolumePlanningSectionViewDescriptorOTO createPotentialVolumePlanningSection(BCiNewPotentialVolumePlanningSectionITO aNewPotentialVolumePlanningSectionITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = planningDAO.getPotentialVolumePlanningSheet(
				aNewPotentialVolumePlanningSectionITO.getPotentialVolumePlanId(),
				LockMode.NONE);

		BCcPotentialVolumePlanningSectionEO potentialVolumePlanningSectionEO = new BCcPotentialVolumePlanningSectionEO();
		potentialVolumePlanningSectionEO.setPotentialVolumePlanningSheet(potentialVolumePlanningSheetEO);
		potentialVolumePlanningSectionEO.setSelected(true);

		/* HPTASK roman.kunovsky 18.10.2023 9:04 Remove and implement in the updatePotentialVolumePlanningSectionData */
		potentialVolumePlanningSectionEO.setSellingDealerAssignmentType(BCnConditionAssignmentType.IGNORE);
		potentialVolumePlanningSectionEO.setSupplierDealerAssignmentType(BCnConditionAssignmentType.IGNORE);

		int sortOrder = BCsCommonDaoUtils.resolveMaxSortOrder(potentialVolumePlanningSheetEO.getPotentialVolumePlanningSectionCollection());
		potentialVolumePlanningSectionEO.setSortOrder(sortOrder + 1);

		updatePotentialVolumePlanningSectionData(
				sessionUser,
				potentialVolumePlanningSectionEO,
				aNewPotentialVolumePlanningSectionITO, potentialVolumePlanningSheetEO);

		BCiPotentialVolumePlanningSectionViewDescriptorOTO potentialVolumePlanningSectionViewDescriptorOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanningSectionViewDescriptorOTO(
				new BCcgdPotentialVolumePlanningSectionViewDescriptorOTO(),
				potentialVolumePlanningSectionEO);

		return potentialVolumePlanningSectionViewDescriptorOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.POTENTIAL_VOLUME_PLANNING_SECURITY_ACTION.MODIFY_POTENTIAL_VOLUME_PLAN_SECTION_DATA, paramName = "aChangedPotentialVolumePlanningSectionITO.potentialVolumePlanningSectionId")
	public BCiPotentialVolumePlanningSectionViewDescriptorOTO modifyPotentialVolumePlanningSection(BCiChangedPotentialVolumePlanningSectionITO aChangedPotentialVolumePlanningSectionITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		BCcPotentialVolumePlanningSectionEO potentialVolumePlanningSectionEO = planningDAO.getPotentialVolumePlanningSection(
				aChangedPotentialVolumePlanningSectionITO.getPotentialVolumePlanningSectionId(),
				LockMode.PESSIMISTIC_WRITE);

		potentialVolumePlanningSectionEO.setChangeTimestamp(aChangedPotentialVolumePlanningSectionITO.getChangeTimestamp());
		updatePotentialVolumePlanningSectionData(
				sessionUser,
				potentialVolumePlanningSectionEO,
				aChangedPotentialVolumePlanningSectionITO, potentialVolumePlanningSectionEO.getPotentialVolumePlanningSheet());

		BCiPotentialVolumePlanningSectionViewDescriptorOTO potentialVolumePlanningSectionViewDescriptorOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanningSectionViewDescriptorOTO(
				new BCcgdPotentialVolumePlanningSectionViewDescriptorOTO(),
				potentialVolumePlanningSectionEO);

		return potentialVolumePlanningSectionViewDescriptorOTO;
	}

	private void updatePotentialVolumePlanningSectionData(
			BCiSessionUser aSessionUser,
			BCcPotentialVolumePlanningSectionEO aPotentialVolumePlanningSectionEO,
			BCiPotentialVolumePlanningSectionITO aPotentialVolumePlanningSectionITO,
			BCcPotentialVolumePlanningSheetEO aPotentialVolumePlanningSheetEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		validatePotentialVolumePlanningSectionType(
				aPotentialVolumePlanningSectionITO.getPlanningSectionType(),
				aPotentialVolumePlanningSectionEO);
		validatePotentialVolumeSectionConditions(aPotentialVolumePlanningSectionITO);
		validatePotentialVolumeSectionCarModels(aPotentialVolumePlanningSectionITO, aPotentialVolumePlanningSheetEO);

		/* Data update */

		boolean updated = validateAndUpdateValue(
				aPotentialVolumePlanningSectionITO.getPlanningSectionName(),
				aPotentialVolumePlanningSectionEO.getPlanningSectionName(),
				!BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PLANNING_SECTION_NAME_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.PLANNING_VOLUME_POTENTIAL_POTENTIAL_VOLUME_PLANNING_SECTION_ITO.PLANNING_SECTION_NAME,
				aPotentialVolumePlanningSectionEO::setPlanningSectionName,
				false);
		updated = validateAndUpdateValue(
				aPotentialVolumePlanningSectionITO.getPlanningSectionType(),
				aPotentialVolumePlanningSectionEO.getPlanningSectionType(),
				!BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PLANNING_SECTION_TYPE_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.PLANNING_VOLUME_POTENTIAL_POTENTIAL_VOLUME_PLANNING_SECTION_ITO.PLANNING_SECTION_TYPE,
				aPotentialVolumePlanningSectionEO::setPlanningSectionType,
				updated);

		BCcDateRange validDateRange = resolveDateConditionRange(aSessionUser, aPotentialVolumePlanningSheetEO);

		BCiPotentialVolumePlanningSectionDateConditionITO stockArrivalDateConditionITO = aPotentialVolumePlanningSectionITO.getStockArrivalDateCondition();
		Date stockArrivalDate = null;
		BCnComparisonOperator stockArrivalDateOperator = null;
		if (stockArrivalDateConditionITO != null) {
			stockArrivalDate = normalizeAndValidateConditionDate(
					aSessionUser,
					stockArrivalDateConditionITO,
					validDateRange,
					BCcgFacadeTOMetadata.PLANNING_VOLUME_POTENTIAL_POTENTIAL_VOLUME_PLANNING_SECTION_ITO.STOCK_ARRIVAL_DATE_CONDITION);
			stockArrivalDateOperator = stockArrivalDateConditionITO.getComparisonOperator();
		}
		updated = validateAndUpdateValue(
				stockArrivalDate,
				aPotentialVolumePlanningSectionEO.getStockArrivalDate(),
				!BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.STOCK_ARRIVAL_DATE_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.PLANNING_VOLUME_POTENTIAL_POTENTIAL_VOLUME_PLANNING_SECTION_DATE_CONDITION_ITO.DATE,
				aPotentialVolumePlanningSectionEO::setStockArrivalDate,
				updated);
		updated = validateAndUpdateValue(
				stockArrivalDateOperator,
				aPotentialVolumePlanningSectionEO.getStockArrivalDateOperator(),
				!BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.STOCK_ARRIVAL_DATE_OPERATOR_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.PLANNING_VOLUME_POTENTIAL_POTENTIAL_VOLUME_PLANNING_SECTION_DATE_CONDITION_ITO.COMPARISON_OPERATOR,
				aPotentialVolumePlanningSectionEO::setStockArrivalDateOperator,
				updated);

		BCiPotentialVolumePlanningSectionDateConditionITO importerArrivalDateConditionITO = aPotentialVolumePlanningSectionITO.getImporterArrivalDateCondition();
		Date importerArrivalDate = null;
		BCnComparisonOperator importerArrivalDateOperator = null;
		if (importerArrivalDateConditionITO != null) {
			importerArrivalDate = normalizeAndValidateConditionDate(
					aSessionUser,
					importerArrivalDateConditionITO,
					validDateRange,
					BCcgFacadeTOMetadata.PLANNING_VOLUME_POTENTIAL_POTENTIAL_VOLUME_PLANNING_SECTION_ITO.IMPORTER_ARRIVAL_DATE_CONDITION);
			importerArrivalDateOperator = importerArrivalDateConditionITO.getComparisonOperator();
		}
		updated = validateAndUpdateValue(
				importerArrivalDate,
				aPotentialVolumePlanningSectionEO.getImporterArrivalDate(),
				!BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.IMPORTER_ARRIVAL_DATE_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.PLANNING_VOLUME_POTENTIAL_POTENTIAL_VOLUME_PLANNING_SECTION_DATE_CONDITION_ITO.DATE,
				aPotentialVolumePlanningSectionEO::setImporterArrivalDate,
				updated);
		updated = validateAndUpdateValue(
				importerArrivalDateOperator,
				aPotentialVolumePlanningSectionEO.getImporterArrivalDateOperator(),
				!BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.IMPORTER_ARRIVAL_DATE_OPERATOR_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.PLANNING_VOLUME_POTENTIAL_POTENTIAL_VOLUME_PLANNING_SECTION_DATE_CONDITION_ITO.COMPARISON_OPERATOR,
				aPotentialVolumePlanningSectionEO::setImporterArrivalDateOperator,
				updated);

		BCiPotentialVolumePlanningSectionConditionITO<BCcDataId> customerCategoryConditionITO = aPotentialVolumePlanningSectionITO.getCustomerCategoryCondition();
		if (customerCategoryConditionITO != null) {
			updated = updateValue(
					customerCategoryConditionITO.getAssignmentType(),
					aPotentialVolumePlanningSectionEO.getCustomerCategoryAssignmentType(),
					aPotentialVolumePlanningSectionEO::setCustomerCategoryAssignmentType,
					updated);
		}
		else {
			updated = updateValue(
					BCnConditionAssignmentType.IGNORE,
					aPotentialVolumePlanningSectionEO.getCustomerCategoryAssignmentType(),
					aPotentialVolumePlanningSectionEO::setCustomerCategoryAssignmentType,
					updated);
		}

		BCiPotentialVolumePlanningSectionConditionITO<String> nadinActionConditionITO = aPotentialVolumePlanningSectionITO.getNadinActionCondition();
		if (nadinActionConditionITO != null) {
			updated = updateValue(
					nadinActionConditionITO.getAssignmentType(),
					aPotentialVolumePlanningSectionEO.getNadinActionAssignmentType(),
					aPotentialVolumePlanningSectionEO::setNadinActionAssignmentType,
					updated);
		}
		else {
			updated = updateValue(
					BCnConditionAssignmentType.IGNORE,
					aPotentialVolumePlanningSectionEO.getNadinActionAssignmentType(),
					aPotentialVolumePlanningSectionEO::setNadinActionAssignmentType,
					updated);
			updated = updateNadinActions(aPotentialVolumePlanningSectionEO, Collections.emptyList()) || updated;
		}

		BCiPotentialVolumePlanningSectionConditionITO<BCcDataId> sellingDealerConditionITO = aPotentialVolumePlanningSectionITO.getSellingDealerCondition();
		if (sellingDealerConditionITO != null) {
			updated = updateValue(
					sellingDealerConditionITO.getAssignmentType(),
					aPotentialVolumePlanningSectionEO.getSellingDealerAssignmentType(),
					aPotentialVolumePlanningSectionEO::setSellingDealerAssignmentType,
					updated);
		}
		else {
			updated = updateValue(
					BCnConditionAssignmentType.IGNORE,
					aPotentialVolumePlanningSectionEO.getSellingDealerAssignmentType(),
					aPotentialVolumePlanningSectionEO::setSellingDealerAssignmentType,
					updated);
		}

		BCiPotentialVolumePlanningSectionConditionITO<BCcDataId> supplierDealerConditionITO = aPotentialVolumePlanningSectionITO.getSupplierDealerCondition();
		if (supplierDealerConditionITO != null) {
			updated = updateValue(
					supplierDealerConditionITO.getAssignmentType(),
					aPotentialVolumePlanningSectionEO.getSupplierDealerAssignmentType(),
					aPotentialVolumePlanningSectionEO::setSupplierDealerAssignmentType,
					updated);
		}
		else {
			updated = updateValue(
					BCnConditionAssignmentType.IGNORE,
					aPotentialVolumePlanningSectionEO.getSupplierDealerAssignmentType(),
					aPotentialVolumePlanningSectionEO::setSupplierDealerAssignmentType,
					updated);
		}

		if (aPotentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionId() == null) {
			planningDAO.insertPotentialVolumePlanningSection(aPotentialVolumePlanningSectionEO);
		}

		updated = updateNadinActions(
				aPotentialVolumePlanningSectionEO,
				nadinActionConditionITO != null ? nadinActionConditionITO.getConditionItemList() : Collections.emptyList()) || updated;
		updated = updateCustomerCategories(
				aPotentialVolumePlanningSectionEO,
				customerCategoryConditionITO != null ? customerCategoryConditionITO.getConditionItemList() : Collections.emptyList()) || updated;
		updated = updateDealers(
				aPotentialVolumePlanningSectionEO,
				BCnPotentialVolumePlanningSectionDealerType.SELLING_DEALER,
				sellingDealerConditionITO != null ? sellingDealerConditionITO.getConditionItemList() : Collections.emptyList()) || updated;
		updated = updateDealers(
				aPotentialVolumePlanningSectionEO,
				BCnPotentialVolumePlanningSectionDealerType.SUPPLIER_DEALER,
				supplierDealerConditionITO != null ? supplierDealerConditionITO.getConditionItemList() : Collections.emptyList()) || updated;

		updated = updateCarModels(aPotentialVolumePlanningSectionEO, aPotentialVolumePlanningSectionITO.getCarModelList()) || updated;
		if (updated) {
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
			BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = aPotentialVolumePlanningSectionEO.getPotentialVolumePlanningSheet();
			potentialVolumePlanningSheetEO.setChangedBy(userEO);
			potentialVolumePlanningSheetEO.setChangedAt(BCsDateTimeUtils.createCurrentDate());
		}
	}

	private Date normalizeAndValidateConditionDate(
			BCiSessionUser aSessionUser,
			BCiPotentialVolumePlanningSectionDateConditionITO aDateConditionITO,
			BCcDateRange aValidDateRange,
			String aFieldName) {

		if (aDateConditionITO == null || aDateConditionITO.getDate() == null) {
			return null;
		}

		Date date;
		if (BCnComparisonOperator.GREATER_THAN_OR_EQUALS.equals(aDateConditionITO.getComparisonOperator())) {
			date = normalizeValidSince(aSessionUser, aDateConditionITO.getDate(), false);
		}
		else if (BCnComparisonOperator.LESS_THAN_OR_EQUALS.equals(aDateConditionITO.getComparisonOperator())) {
			date = normalizeValidUntil(aSessionUser, aDateConditionITO.getDate(), false);
		}
		else {
			date = aDateConditionITO.getDate();
		}

		validateDateRangeRange(date, aValidDateRange, aFieldName);
		return date;
	}

	private boolean updateCustomerCategories(
			BCcPotentialVolumePlanningSectionEO aPotentialVolumePlanningSectionEO,
			List<BCcDataId> aCustomerCategoryIdList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		boolean updated = false;

		Map<BCcDataId, BCcPotentialVolumePlanningSectionCustomerCategoryEO> customerCategoryMap = aPotentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionCustomerCategoryCollection().stream()
				.collect(Collectors.toMap(
						i -> i.getCustomerCategory().getCustomerCategoryId(),
						Function.identity()));

		for (BCcDataId customerCategoryId : aCustomerCategoryIdList) {

			BCcPotentialVolumePlanningSectionCustomerCategoryEO potentialVolumePlanningSectionCustomerCategoryEO = customerCategoryMap.remove(
					customerCategoryId);

			if (potentialVolumePlanningSectionCustomerCategoryEO == null) {
				BCcCustomerCategoryEO customerCategoryEO = customerDAO.getCustomerCategory(customerCategoryId, LockMode.NONE);

				potentialVolumePlanningSectionCustomerCategoryEO = new BCcPotentialVolumePlanningSectionCustomerCategoryEO();
				potentialVolumePlanningSectionCustomerCategoryEO.setPotentialVolumePlanningSection(aPotentialVolumePlanningSectionEO);
				potentialVolumePlanningSectionCustomerCategoryEO.setCustomerCategory(customerCategoryEO);

				planningDAO.insertPotentialVolumePlanningSectionCustomerCategory(potentialVolumePlanningSectionCustomerCategoryEO);
				updated = true;
			}
		}

		for (BCcPotentialVolumePlanningSectionCustomerCategoryEO potentialVolumePlanningSectionCustomerCategoryEO : customerCategoryMap.values()) {
			planningDAO.deletePotentialVolumePlanningSectionCustomerCategory(potentialVolumePlanningSectionCustomerCategoryEO);
			updated = true;
		}

		return updated;
	}

	private boolean updateDealers(
			BCcPotentialVolumePlanningSectionEO aPotentialVolumePlanningSectionEO,
			BCnPotentialVolumePlanningSectionDealerType aPotentialVolumePlanningSectionDealerType,
			List<BCcDataId> aDealerIdList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		Map<BCcDataId, BCcPotentialVolumePlanningSectionDealerEO> dealerMap = aPotentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionDealerCollection().stream()
				.filter(dealer -> aPotentialVolumePlanningSectionDealerType.equals(dealer.getDealerType()))
				.collect(Collectors.toMap(
						i -> i.getDealer().getDealerId(),
						Function.identity()));

		boolean updated = false;
		for (BCcDataId dealerId : aDealerIdList) {
			BCcPotentialVolumePlanningSectionDealerEO potentialVolumePlanningSectionDealerEO = dealerMap.remove(
					dealerId);

			if (potentialVolumePlanningSectionDealerEO == null) {
				BCcDealerEO dealerEO = systemDAO.getDealer(dealerId, LockMode.NONE);

				potentialVolumePlanningSectionDealerEO = new BCcPotentialVolumePlanningSectionDealerEO();
				potentialVolumePlanningSectionDealerEO.setPotentialVolumePlanningSection(aPotentialVolumePlanningSectionEO);
				potentialVolumePlanningSectionDealerEO.setDealer(dealerEO);
				potentialVolumePlanningSectionDealerEO.setDealerType(aPotentialVolumePlanningSectionDealerType);

				planningDAO.insertPotentialVolumePlanningSectionDealer(potentialVolumePlanningSectionDealerEO);
				updated = true;
			}
		}

		for (BCcPotentialVolumePlanningSectionDealerEO potentialVolumePlanningSectionDealerEO : dealerMap.values()) {
			planningDAO.deletePotentialVolumePlanningSectionDealer(potentialVolumePlanningSectionDealerEO);
			updated = true;
		}

		return updated;
	}

	private boolean updateNadinActions(
			BCcPotentialVolumePlanningSectionEO aPotentialVolumePlanningSectionEO,
			List<String> aNadinActionCodeList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		boolean updated = false;

		Map<String, BCcPotentialVolumePlanningSectionNadinActionEO> nadinActionMap = aPotentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionNadinActionCollection().stream()
				.collect(Collectors.toMap(
						BCcPotentialVolumePlanningSectionNadinActionEO::getNadinActionCode,
						Function.identity()));

		for (String nadinActionCode : aNadinActionCodeList) {

			BCcPotentialVolumePlanningSectionNadinActionEO nadinActionEO = nadinActionMap.remove(nadinActionCode);

			if (nadinActionEO == null) {
				BCcPotentialVolumePlanningSectionNadinActionEO potentialVolumePlanningSectionNadinActionEO = new BCcPotentialVolumePlanningSectionNadinActionEO();
				potentialVolumePlanningSectionNadinActionEO.setPotentialVolumePlanningSection(aPotentialVolumePlanningSectionEO);
				potentialVolumePlanningSectionNadinActionEO.setNadinActionCode(nadinActionCode);

				planningDAO.insertPotentialVolumePlanningSectionNadinAction(potentialVolumePlanningSectionNadinActionEO);
				updated = true;
			}
		}

		for (BCcPotentialVolumePlanningSectionNadinActionEO nadinActionEO : nadinActionMap.values()) {
			planningDAO.deletePotentialVolumePlanningSectionNadinAction(nadinActionEO);
			updated = true;
		}

		return updated;
	}

	private boolean updateCarModels(
			BCcPotentialVolumePlanningSectionEO aPotentialVolumePlanningSectionEO,
			List<BCiPotentialVolumePlanCarModelItemITO> aCarModelList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		boolean updated = false;

		Map<BCcDataId, BCcPotentialVolumePlanningSectionItemEO> sectionItemMap = aPotentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionItemCollection().stream()
				.collect(Collectors.toMap(
						i -> i.getCarModel().getCarModelId(),
						Function.identity()));
		boolean isManualPlanningSupported = resolveIsManualPlanningSupported(aPotentialVolumePlanningSectionEO.getPlanningSectionType());
		for (BCiPotentialVolumePlanCarModelItemITO potentialVolumePlanCarModelItemITO : aCarModelList) {

			BCcPotentialVolumePlanningSectionItemEO potentialVolumePlanningSectionItemEO = sectionItemMap.remove(
					potentialVolumePlanCarModelItemITO.getItemId());

			if (potentialVolumePlanningSectionItemEO == null) {
				BCcCarModelEO carModelEO = carDAO.getCarModel(potentialVolumePlanCarModelItemITO.getItemId(), LockMode.NONE);

				potentialVolumePlanningSectionItemEO = new BCcPotentialVolumePlanningSectionItemEO();
				potentialVolumePlanningSectionItemEO.setPotentialVolumePlanningSection(aPotentialVolumePlanningSectionEO);
				potentialVolumePlanningSectionItemEO.setCarModel(carModelEO);
			}

			if (isManualPlanningSupported) {
				updated = updateValue(
						null,
						potentialVolumePlanningSectionItemEO.getPlannedVolumeRate(),
						potentialVolumePlanningSectionItemEO::setPlannedVolumeRate,
						updated);
				updated = updateValue(
						potentialVolumePlanCarModelItemITO.getPlannedVolumeValue(),
						potentialVolumePlanningSectionItemEO.getPlannedVolumeValue(),
						potentialVolumePlanningSectionItemEO::setPlannedVolumeValue,
						updated);
			}
			else {
				BigDecimal rate = new BigDecimal(100);
				if (!BCsCommonUtils.bigDecimalsEqual(rate, potentialVolumePlanCarModelItemITO.getPlannedVolumeRate())) {
					throw new IllegalArgumentException("Unexpected rate! [" + potentialVolumePlanCarModelItemITO.getPlannedVolumeRate() + "]!");
				}

				updated = updateValue(
						rate,
						potentialVolumePlanningSectionItemEO.getPlannedVolumeRate(),
						potentialVolumePlanningSectionItemEO::setPlannedVolumeRate,
						updated);
				updated = updateValue(
						null,
						potentialVolumePlanningSectionItemEO.getPlannedVolumeValue(),
						potentialVolumePlanningSectionItemEO::setPlannedVolumeValue,
						updated);
			}

			if (potentialVolumePlanningSectionItemEO.getPotentialVolumePlanningSectionItemId() == null) {
				planningDAO.insertPotentialVolumePlanningSectionItem(potentialVolumePlanningSectionItemEO);
			}

		}

		for (BCcPotentialVolumePlanningSectionItemEO potentialVolumePlanningSectionItemEO : sectionItemMap.values()) {
			planningDAO.deletePotentialVolumePlanningSectionItem(potentialVolumePlanningSectionItemEO);
			updated = true;
		}

		return updated;
	}

	private void validatePotentialVolumeSectionCarModels(
			BCiPotentialVolumePlanningSectionITO aPotentialVolumePlanningSectionITO,
			BCcPotentialVolumePlanningSheetEO aPotentialVolumePlanningSheetEO) {

		Set<BCcDataId> carModelIdSet = aPotentialVolumePlanningSheetEO.getPotentialVolumePlanningSheetTotalItemCollection().stream()
				.map(BCcPotentialVolumePlanningSheetTotalItemEO::getCarModel)
				.map(BCcCarModelEO::getCarModelId)
				.collect(Collectors.toSet());

		List<BCcDataId> unexpectedCarModelIdList = new ArrayList<>();
		for (BCiPotentialVolumePlanCarModelItemITO potentialVolumePlanCarModelItemITO : aPotentialVolumePlanningSectionITO.getCarModelList()) {
			boolean removed = carModelIdSet.remove(potentialVolumePlanCarModelItemITO.getItemId());
			if (!removed) {
				unexpectedCarModelIdList.add(potentialVolumePlanCarModelItemITO.getItemId());
			}
		}
		StringBuilder sb = new StringBuilder();
		if (!unexpectedCarModelIdList.isEmpty()) {
			sb.append("Unexpected car model IDs: ")
					.append(unexpectedCarModelIdList.stream().map(BCcDataId::getValue).collect(Collectors.joining(", ")))
					.append(". ");
		}
		if (!carModelIdSet.isEmpty()) {
			sb.append("Missing car model IDs: ")
					.append(carModelIdSet.stream().map(BCcDataId::getValue).collect(Collectors.joining(", ")));
		}
		String exceptionString = sb.toString();
		if (!exceptionString.isEmpty()) {
			throw new IllegalStateException(exceptionString);
		}

	}

	private void validatePotentialVolumeSectionConditions(BCiPotentialVolumePlanningSectionITO aPotentialVolumePlanningSectionITO) {
		switch (aPotentialVolumePlanningSectionITO.getPlanningSectionType()) {
		case CUSTOMER_DELIVERY:
			if (aPotentialVolumePlanningSectionITO.getStockArrivalDateCondition() != null) {
				throw new IllegalStateException("Stock Arrival Date Condition cannot be defined for planning section type: ["
						+ aPotentialVolumePlanningSectionITO.getPlanningSectionType().getName() + "]");
			}
			if (aPotentialVolumePlanningSectionITO.getImporterArrivalDateCondition() != null) {
				throw new IllegalStateException("Importer Arrival Date Condition cannot be defined for planning section type: ["
						+ aPotentialVolumePlanningSectionITO.getPlanningSectionType().getName() + "]");
			}
			break;
		case DEALER_DELIVERY:
			if (aPotentialVolumePlanningSectionITO.getStockArrivalDateCondition() != null) {
				throw new IllegalStateException("Stock Arrival Date Condition cannot be defined for planning section type: ["
						+ aPotentialVolumePlanningSectionITO.getPlanningSectionType().getName() + "]");
			}
			if (aPotentialVolumePlanningSectionITO.getImporterArrivalDateCondition() != null) {
				throw new IllegalStateException("Importer Arrival Date Condition cannot be defined for planning section type: ["
						+ aPotentialVolumePlanningSectionITO.getPlanningSectionType().getName() + "]");
			}
			if (aPotentialVolumePlanningSectionITO.getSellingDealerCondition() != null) {
				throw new IllegalStateException("Selling dealer Condition cannot be defined for planning section type: ["
						+ aPotentialVolumePlanningSectionITO.getPlanningSectionType().getName() + "]");
			}
			if (aPotentialVolumePlanningSectionITO.getSupplierDealerCondition() != null) {
				throw new IllegalStateException("Selling dealer Condition cannot be defined for planning section type: ["
						+ aPotentialVolumePlanningSectionITO.getPlanningSectionType().getName() + "]");
			}
			break;
		case STOCK_ARRIVAL:
			if (aPotentialVolumePlanningSectionITO.getCustomerCategoryCondition() != null) {
				throw new IllegalStateException("Customer Category Condition cannot be defined for planning section type: ["
						+ aPotentialVolumePlanningSectionITO.getPlanningSectionType().getName() + "]");
			}
			if (aPotentialVolumePlanningSectionITO.getImporterArrivalDateCondition() != null) {
				throw new IllegalStateException("Importer Arrival Date Condition cannot be defined for planning section type: ["
						+ aPotentialVolumePlanningSectionITO.getPlanningSectionType().getName() + "]");
			}
			if (aPotentialVolumePlanningSectionITO.getSellingDealerCondition() != null) {
				throw new IllegalStateException("Selling dealer Condition cannot be defined for planning section type: ["
						+ aPotentialVolumePlanningSectionITO.getPlanningSectionType().getName() + "]");
			}
			if (aPotentialVolumePlanningSectionITO.getSupplierDealerCondition() != null) {
				throw new IllegalStateException("Selling dealer Condition cannot be defined for planning section type: ["
						+ aPotentialVolumePlanningSectionITO.getPlanningSectionType().getName() + "]");
			}
			break;
		case IMPORTER_ARRIVAL:
			if (aPotentialVolumePlanningSectionITO.getCustomerCategoryCondition() != null) {
				throw new IllegalStateException("Customer Category Condition cannot be defined for planning section type: ["
						+ aPotentialVolumePlanningSectionITO.getPlanningSectionType().getName() + "]");
			}
			if (aPotentialVolumePlanningSectionITO.getStockArrivalDateCondition() != null) {
				throw new IllegalStateException("Stock Arrival Date Condition cannot be defined for planning section type: ["
						+ aPotentialVolumePlanningSectionITO.getPlanningSectionType().getName() + "]");
			}
			if (aPotentialVolumePlanningSectionITO.getSellingDealerCondition() != null) {
				throw new IllegalStateException("Selling dealer Condition cannot be defined for planning section type: ["
						+ aPotentialVolumePlanningSectionITO.getPlanningSectionType().getName() + "]");
			}
			if (aPotentialVolumePlanningSectionITO.getSupplierDealerCondition() != null) {
				throw new IllegalStateException("Selling dealer Condition cannot be defined for planning section type: ["
						+ aPotentialVolumePlanningSectionITO.getPlanningSectionType().getName() + "]");
			}
			break;
		default:
			throw new IllegalStateException(
					"Unknown potential volume planning section type: " + aPotentialVolumePlanningSectionITO.getPlanningSectionType().getName());
		}
	}

	private void validatePotentialVolumePlanningSectionType(
			BCnPotentialVolumePlanningSectionType aPlanningSectionType,
			BCcPotentialVolumePlanningSectionEO aPotentialVolumePlanningSectionEO) {

		List<BCnPotentialVolumePlanningSectionType> potentialVolumePlanningSectionTypeList = resolveAvailablePotentialVolumePlanningSectionTypes(
				aPotentialVolumePlanningSectionEO.getPotentialVolumePlanningSheet());

		if (!potentialVolumePlanningSectionTypeList.contains(aPlanningSectionType)) {
			throw new IllegalStateException("Invalid planning section type ["
					+ aPlanningSectionType.getName());
		}
	}

	private List<BCnPotentialVolumePlanningSectionType> resolveAvailablePotentialVolumePlanningSectionTypes(BCcPotentialVolumePlanningSheetEO aPotentialVolumePlanningSheetEO) {
		BCnDataSourceType dataSourceType = aPotentialVolumePlanningSheetEO.getDataSourceType();

		if (BCnDataSourceType.DELIVERY_TO_CUSTOMER.equals(dataSourceType)) {
			return List.of(
					BCnPotentialVolumePlanningSectionType.CUSTOMER_DELIVERY,
					BCnPotentialVolumePlanningSectionType.STOCK_ARRIVAL,
					BCnPotentialVolumePlanningSectionType.IMPORTER_ARRIVAL);
		}
		else if (BCnDataSourceType.WHOLESALE.equals(dataSourceType)) {
			return List.of(
					BCnPotentialVolumePlanningSectionType.DEALER_DELIVERY,
					BCnPotentialVolumePlanningSectionType.IMPORTER_ARRIVAL);
		}
		else {
			throw new IllegalStateException("Unsupported data source: " + dataSourceType.getName());
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.POTENTIAL_VOLUME_PLANNING_SECURITY_ACTION.DELETE_POTENTIAL_VOLUME_PLAN_SECTION, paramName = POTENTIAL_VOLUME_PLANNING_SECTION_ID_PARAM_NAME)
	public void deletePotentialVolumePlanningSection(BCcDataId aPotentialVolumePlanningSectionId, Long aChangeTimestamp) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();
		BCcPotentialVolumePlanningSectionEO potentialVolumePlanningSectionEO = planningDAO.getPotentialVolumePlanningSection(
				aPotentialVolumePlanningSectionId,
				LockMode.PESSIMISTIC_WRITE);
		BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = potentialVolumePlanningSectionEO.getPotentialVolumePlanningSheet();

		potentialVolumePlanningSectionEO.setChangeTimestamp(aChangeTimestamp);
		planningDAO.deletePotentialVolumePlanningSection(potentialVolumePlanningSectionEO);

		volumePlanningCoreService.updatePotentialVolumePlanningTotalSheetData(
				getSessionUser(),
				potentialVolumePlanningSheetEO.getPlanningSheetId());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.POTENTIAL_VOLUME_PLANNING_SECURITY_ACTION.CALCULATE_POTENTIAL_VOLUME_PLAN_DATA, paramName = POTENTIAL_VOLUME_PLAN_ID_PARAM_NAME)
	public void calculatePotentialVolumePlanData(BCcDataId aPotentialVolumePlanId) {
		volumePlanningCoreService.updatePotentialVolumePlanningSheetData(getSessionUser(), aPotentialVolumePlanId);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.POTENTIAL_VOLUME_PLANNING_SECURITY_ACTION.CALCULATE_POTENTIAL_VOLUME_PLAN_DATA, paramName = POTENTIAL_VOLUME_PLAN_ID_PARAM_NAME)
	public String getCalculatePotentialVolumePlanDataAsyncProcess(BCcDataId aPotentialVolumePlanId) {
		BCiSessionUser sessionUser = getSessionUser();
		String pId = getAsyncProcessExecutor().createAsyncProcessTask(aProcessTask -> volumePlanningCoreService.updatePotentialVolumePlanningSheetData(
				sessionUser,
				aPotentialVolumePlanId));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.POTENTIAL_VOLUME_PLANNING_SECURITY_ACTION.MODIFY_POTENTIAL_VOLUME_PLAN_SECTION_DATA, paramName = POTENTIAL_VOLUME_PLANNING_SECTION_ID_PARAM_NAME)
	public void calculatePotentialVolumePlanningSectionData(BCcDataId aPotentialVolumePlanningSectionId) {
		volumePlanningCoreService.updatePotentialVolumePlanningSectionData(
				getSessionUser(),
				aPotentialVolumePlanningSectionId);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.POTENTIAL_VOLUME_PLANNING_SECURITY_ACTION.MODIFY_POTENTIAL_VOLUME_PLAN_SECTION_DATA, paramName = POTENTIAL_VOLUME_PLANNING_SECTION_ID_PARAM_NAME)
	public String getCalculatePotentialVolumePlanningSectionDataAsyncProcess(BCcDataId aPotentialVolumePlanningSectionId) {
		BCiSessionUser sessionUser = getSessionUser();
		String pId = getAsyncProcessExecutor().createAsyncProcessTask(aProcessTask -> volumePlanningCoreService.updatePotentialVolumePlanningSectionData(
				sessionUser,
				aPotentialVolumePlanningSectionId));
		return pId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.POTENTIAL_VOLUME_PLANNING_SECURITY_ACTION.VALIDATE_POTENTIAL_VOLUME_PLAN, paramName = POTENTIAL_VOLUME_PLAN_ID_PARAM_NAME)
	public BCiPotentialVolumePlanValidationResultOTO validatePotentialVolumePlan(BCcDataId aPotentialVolumePlanId) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();
		BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = planningDAO.getPotentialVolumePlanningSheet(
				aPotentialVolumePlanId,
				LockMode.NONE);

		BCiPotentialVolumePlanValidationResultOTO potentialVolumePlanValidationResultOTO = validatePotentialVolumePlan(
				getSessionUser(),
				potentialVolumePlanningSheetEO);
		return potentialVolumePlanValidationResultOTO;
	}

	private BCiPotentialVolumePlanValidationResultOTO validatePotentialVolumePlan(
			BCiSessionUser aSessionUser,
			BCcPotentialVolumePlanningSheetEO aPotentialVolumePlanningSheetEO) {

		BCiPotentialVolumePlanCondition overlappingCarCondition = volumePlanningCoreService.createPotentialVolumePlanCondition(
				aSessionUser,
				BCnCarFilterType.POTENTIAL_VOLUME_PLAN_OVERLAPPING_CARS,
				aPotentialVolumePlanningSheetEO.getPlanningSheetId(),
				null,
				null,
				null);

		BCiPotentialVolumePlanCondition missingCarCondition = volumePlanningCoreService.createPotentialVolumePlanCondition(
				aSessionUser,
				BCnCarFilterType.POTENTIAL_VOLUME_PLAN_NOT_FITTING_CARS,
				aPotentialVolumePlanningSheetEO.getPlanningSheetId(),
				null,
				null,
				null);

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		Long overlappingCarCount = carDAO.getCarCount(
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
				overlappingCarCondition);
		Long missingCarCount = carDAO.getCarCount(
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
				missingCarCondition);

		BCiPotentialVolumePlanValidationResultOTO potentialVolumePlanValidationResultOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanValidationResultOTO(
				new BCcgdPotentialVolumePlanValidationResultOTO(),
				overlappingCarCount,
				missingCarCount);

		return potentialVolumePlanValidationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.POTENTIAL_VOLUME_PLANNING_SECURITY_ACTION.PUBLISH_POTENTIAL_VOLUME_PLAN, paramName = POTENTIAL_VOLUME_PLAN_ID_PARAM_NAME)
	public BCiPotentialVolumePlanValidationResultOTO publishPotentialVolumePlan(BCcDataId aPotentialVolumePlanId, boolean aForceUpdate) {

		BCiPotentialVolumePlanValidationResultOTO potentialVolumePlanValidationResultOTO = updatePotentialVolumePlanState(
				getSessionUser(),
				aPotentialVolumePlanId,
				BCnPotentialVolumePlanningSheetState.PUBLISHED,
				aForceUpdate);

		return potentialVolumePlanValidationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.POTENTIAL_VOLUME_PLANNING_SECURITY_ACTION.FREEZE_POTENTIAL_VOLUME_PLAN, paramName = POTENTIAL_VOLUME_PLAN_ID_PARAM_NAME)
	public BCiPotentialVolumePlanValidationResultOTO freezePotentialVolumePlan(BCcDataId aPotentialVolumePlanId, boolean aForceUpdate) {

		BCiPotentialVolumePlanValidationResultOTO potentialVolumePlanValidationResultOTO = updatePotentialVolumePlanState(
				getSessionUser(),
				aPotentialVolumePlanId,
				BCnPotentialVolumePlanningSheetState.FROZEN,
				aForceUpdate);

		return potentialVolumePlanValidationResultOTO;
	}

	private BCiPotentialVolumePlanValidationResultOTO updatePotentialVolumePlanState(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanId,
			BCnPotentialVolumePlanningSheetState aPotentialVolumePlanningSheetState,
			boolean aForceUpdate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = planningDAO.getPotentialVolumePlanningSheet(
				aPotentialVolumePlanId,
				LockMode.NONE);

		if (!aForceUpdate) {
			BCiPotentialVolumePlanValidationResultOTO potentialVolumePlanValidationResultOTO = validatePotentialVolumePlan(
					aSessionUser,
					potentialVolumePlanningSheetEO);
			if (!potentialVolumePlanValidationResultOTO.isValid()) {
				return potentialVolumePlanValidationResultOTO;
			}
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

		updatePotentialVolumePlanState(potentialVolumePlanningSheetEO, aPotentialVolumePlanningSheetState, currentDate, userEO);
		if (BCnPotentialVolumePlanningSheetState.PUBLISHED.equals(aPotentialVolumePlanningSheetState)) {
			BCcPlanningInstrumentEO planningInstrumentEO = potentialVolumePlanningSheetEO.getPlanningInstrumentInput().getPlanningInstrument();

			List<BCcPotentialVolumePlanningSheetEO> potentialVolumePlanningSheetList = planningDAO.getPotentialVolumePlanningSheetList(
					potentialVolumePlanningSheetEO.getDataSourceType(),
					planningInstrumentEO.getPlanningInstrumentId(),
					BCnPotentialVolumePlanningSheetState.PUBLISHED,
					null,
					null);

			potentialVolumePlanningSheetList.stream()
					.filter(e -> !BCsObjectUtils.objectsEqual(e, potentialVolumePlanningSheetEO))
					.forEach(e -> updatePotentialVolumePlanState(
							e,
							BCnPotentialVolumePlanningSheetState.PREVIOUSLY_PUBLISHED,
							currentDate,
							userEO));
		}

		BCiPotentialVolumePlanValidationResultOTO potentialVolumePlanValidationResultOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanValidationResultOTO(
				new BCcgdPotentialVolumePlanValidationResultOTO(),
				null,
				null);
		return potentialVolumePlanValidationResultOTO;
	}

	private void updatePotentialVolumePlanState(
			BCcPotentialVolumePlanningSheetEO aPotentialVolumePlanningSheetEO,
			BCnPotentialVolumePlanningSheetState aPotentialVolumePlanningSheetState,
			Date aCurrentDate,
			BCcUserEO aCurrentUserEO) {

		boolean stateChanged = updateValue(
				aPotentialVolumePlanningSheetState,
				aPotentialVolumePlanningSheetEO.getPotentialVolumePlanningSheetState(),
				aPotentialVolumePlanningSheetEO::setPotentialVolumePlanningSheetState,
				false);
		stateChanged = updateValue(
				aPotentialVolumePlanningSheetState.getPlanningSheetState(),
				aPotentialVolumePlanningSheetEO.getState(),
				aPotentialVolumePlanningSheetEO::setState,
				stateChanged);

		if (stateChanged) {
			aPotentialVolumePlanningSheetEO.setChangedAt(aCurrentDate);
			aPotentialVolumePlanningSheetEO.setChangedBy(aCurrentUserEO);

			aPotentialVolumePlanningSheetEO.setPotentialVolumePlanningSheetStateChangedAt(aCurrentDate);
			aPotentialVolumePlanningSheetEO.setPotentialVolumePlanningSheetStateChangedBy(aCurrentUserEO);
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.POTENTIAL_VOLUME_PLANNING_SECURITY_ACTION.GENERATE_POTENTIAL_VOLUME_PLAN_REPORT, paramName = POTENTIAL_VOLUME_PLAN_ID_PARAM_NAME)
	public String getPotentialVolumePlanReportAsyncProcess(BCcDataId aPotentialVolumePlanId) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask ->
				createPotentialVolumePlanReport(
						getSessionUser(),
						aPotentialVolumePlanId,
						aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.POTENTIAL_VOLUME_PLANNING_SECURITY_ACTION.GENERATE_POTENTIAL_VOLUME_PLAN_REPORT, paramName = POTENTIAL_VOLUME_PLAN_ID_PARAM_NAME)
	public BCcDataId getPotentialVolumePlanReport(BCcDataId aPotentialVolumePlanId) {
		return createPotentialVolumePlanReport(
				getSessionUser(),
				aPotentialVolumePlanId,
				null);
	}

	private BCcDataId createPotentialVolumePlanReport(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanId,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId dataId = getDataReportExecutor().generateReport(
				potentialVolumePlanReportService,
				aProcessTask,
				() -> resolvePotentialVolumePlanningReportData(aSessionUser, aPotentialVolumePlanId));

		return dataId;
	}

	private BCiPotentialVolumePlanningReportDataOTO resolvePotentialVolumePlanningReportData(
			BCiSessionUser aSessionUser,
			BCcDataId aPotentialVolumePlanId) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = planningDAO.getPotentialVolumePlanningSheet(
				aPotentialVolumePlanId,
				LockMode.NONE);

		List<BCcPotentialVolumePlanningSectionEO> selectedPotentialVolumePlanningSectionList = potentialVolumePlanningSheetEO.getPotentialVolumePlanningSectionCollection().stream()
				.sorted(Comparator.comparing(BCcPotentialVolumePlanningSectionEO::getSortOrder))
				.collect(Collectors.toList());

		List<BCcDataId> potentialVolumePlanningSectionIdList = selectedPotentialVolumePlanningSectionList.stream().map(
						BCcPotentialVolumePlanningSectionEO::getPotentialVolumePlanningSectionId)
				.collect(Collectors.toList());

		Map<BCcDataId, BCiVolumePlanningCoreService.BCiPotentialVolumePlanCarModelStatistic> potentialVolumePlanCarModelStatisticMap = volumePlanningCoreService.getPotentialVolumePlanCarModelStatisticMap(
				aSessionUser,
				potentialVolumePlanningSheetEO.getPlanningSheetId(),
				potentialVolumePlanningSectionIdList);

		List<BCiPotentialVolumePlanCarModelItemOTO> potentialVolumePlanCarModelTotalItemList = potentialVolumePlanningSheetEO.getPotentialVolumePlanningSheetTotalItemCollection().stream()
				.sorted(createCarModelComparator(potentialVolumePlanningSheetEO, BCcPotentialVolumePlanningSheetTotalItemEO::getCarModel))
				.map(e -> {
					Integer potentialVolumeValue = null;
					Integer actualVolumePortionValue = null;
					Integer actualVolumeValue = null;
					Integer plannedVolumeValue = null;

					BCcCarModelEO carModelEO = e.getCarModel();
					BCiVolumePlanningCoreService.BCiPotentialVolumePlanCarModelStatistic potentialVolumePlanCarModelStatistic = potentialVolumePlanCarModelStatisticMap.get(
							carModelEO.getCarModelId());

					if (potentialVolumePlanCarModelStatistic != null) {
						potentialVolumeValue = potentialVolumePlanCarModelStatistic.getPotentialVolumeValue();
						actualVolumePortionValue = potentialVolumePlanCarModelStatistic.getActualVolumePortionValue();
						actualVolumeValue = potentialVolumePlanCarModelStatistic.getActualVolumeValue();
						plannedVolumeValue = potentialVolumePlanCarModelStatistic.getPlannedVolumeValue();
					}

					BCiPotentialVolumePlanCarModelItemOTO potentialVolumePlanCarModelItemOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanCarModelItemOTO(
							new BCcgdPotentialVolumePlanCarModelItemOTO(),
							carModelEO,
							potentialVolumeValue,
							actualVolumePortionValue,
							actualVolumeValue,
							plannedVolumeValue,
							BCsCommonUtils.divideIntegersAsPercentage(plannedVolumeValue, potentialVolumeValue),
							BCnPermissionLevel.DISABLED,
							BCnPermissionLevel.DISABLED,
							BCnPermissionLevel.DISABLED);
					return potentialVolumePlanCarModelItemOTO;
				})
				.collect(Collectors.toList());

		BCiPotentialVolumePlanCarModelDataOTO carModelTotalData = potentialVolumePlanningTOHelper.fillPotentialVolumePlanCarModelDataOTO(
				new BCcgdPotentialVolumePlanCarModelDataOTO(),
				potentialVolumePlanCarModelTotalItemList,
				true,
				true,
				true,
				true,
				true,
				BCnPermissionLevel.DISABLED);

		String planningSheetName = volumePlanningCoreService.resolvePotentialVolumePlanningSheetName(aPotentialVolumePlanId);

		List<BCiPotentialVolumePlanningSectionReportDataOTO> potentialVolumePlanningReportSheetDataList = new ArrayList<>();
		for (BCcPotentialVolumePlanningSectionEO potentialVolumePlanningSectionEO : potentialVolumePlanningSheetEO.getPotentialVolumePlanningSectionCollection()) {
			List<String> nadinActionCodeList = potentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionNadinActionCollection().stream()
					.map(BCcPotentialVolumePlanningSectionNadinActionEO::getNadinActionCode)
					.collect(Collectors.toList());
			List<String> customerCategoryCodeList = potentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionCustomerCategoryCollection().stream()
					.map(BCcPotentialVolumePlanningSectionCustomerCategoryEO::getCustomerCategory)
					.map(BCcCustomerCategoryEO::getCustomerCategoryCode)
					.collect(Collectors.toList());
			List<String> sellingDealerNumberList = potentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionDealerCollection().stream()
					.filter(dealer -> BCnPotentialVolumePlanningSectionDealerType.SELLING_DEALER.equals(dealer.getDealerType()))
					.map(BCcPotentialVolumePlanningSectionDealerEO::getDealer)
					.map(BCcDealerEO::getDealerNumber)
					.collect(Collectors.toList());
			List<String> supplierDealerNumberList = potentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionDealerCollection().stream()
					.filter(dealer -> BCnPotentialVolumePlanningSectionDealerType.SUPPLIER_DEALER.equals(dealer.getDealerType()))
					.map(BCcPotentialVolumePlanningSectionDealerEO::getDealer)
					.map(BCcDealerEO::getDealerNumber)
					.collect(Collectors.toList());

			List<BCiPotentialVolumePlanCarModelItemOTO> potentialVolumePlanCarModelItemList = potentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionItemCollection().stream()
					.map(pvpsi -> {

						BCiPotentialVolumePlanCarModelItemOTO potentialVolumePlanCarModelItemOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanCarModelItemOTO(
								new BCcgdPotentialVolumePlanCarModelItemOTO(),
								pvpsi.getCarModel(),
								pvpsi.getPotentialVolumeValue(),
								pvpsi.getActualVolumePortion(),
								null,
								pvpsi.getPlannedVolumeValue(),
								pvpsi.getEffectivePlannedVolumeRate(),
								BCnPermissionLevel.DISABLED,
								BCnPermissionLevel.DISABLED,
								BCnPermissionLevel.DISABLED);
						return potentialVolumePlanCarModelItemOTO;
					})
					.collect(Collectors.toList());

			BCiPotentialVolumePlanCarModelDataOTO carModelDataOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanCarModelDataOTO(
					new BCcgdPotentialVolumePlanCarModelDataOTO(),
					potentialVolumePlanCarModelItemList,
					resolveIsActualVolumePortionSupportedForSection(potentialVolumePlanningSectionEO.getPlanningSectionType()),
					true,
					true,
					false,
					false,
					BCnPermissionLevel.DISABLED);

			BCigdPotentialVolumePlanningSectionReportDataOTO potentialVolumePlanningReportSheetDataOTO = potentialVolumePlanningTOHelper.fillPotentialVolumePlanReportSheetDataOTO(
					new BCcgdPotentialVolumePlanningSectionReportDataOTO(),
					potentialVolumePlanningSectionEO,
					nadinActionCodeList,
					customerCategoryCodeList,
					sellingDealerNumberList,
					supplierDealerNumberList,
					carModelDataOTO);
			potentialVolumePlanningReportSheetDataList.add(potentialVolumePlanningReportSheetDataOTO);
		}

		return potentialVolumePlanningTOHelper.fillPotentialVolumePlanReportDataOTO(
				new BCcgdPotentialVolumePlanningReportDataOTO(),
				planningSheetName,
				carModelTotalData,
				potentialVolumePlanningReportSheetDataList);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePotentialVolumePlanList(BCnDataSourceType aDataSourceType) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();
		List<BCcPotentialVolumePlanningSheetEO> potentialVolumePlanningSheetList = planningDAO.getPotentialVolumePlanningSheetList(
				aDataSourceType, null, null, null, null);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = potentialVolumePlanningSheetList.stream()
				.map(e -> {
					String potentialVolumePlanningSheetName = volumePlanningCoreService.resolvePotentialVolumePlanningSheetName(e.getPlanningSheetId());
					return potentialVolumePlanningTOHelper.fillKeyValueOTO(
							new BCcgdKeyValueOTO<>(),
							e.getPlanningSheetId(),
							potentialVolumePlanningSheetName);
				})
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCustomerCategorySelectableTreeItemOTO> getAvailableCustomerCategoryList(BCcDataId aPotentialVolumePlanId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerCategoryStructureEO customerCategoryStructure = customerDAO.getActiveCustomerCategoryStructure();

		List<BCiCustomerCategorySelectableTreeItemOTO> customerCategoryTree = customerCategoryTOResolver.getAvailableCustomerCategoryTree(
				customerCategoryStructure,
				null,
				true,
				true,
				true,
				null);

		return customerCategoryTree;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<String> getAvailableNadinActionList(BCcDataId aPotentialVolumePlanId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		List<String> externalVkfNadinCodeList = carDAO.getExternalVkfNadinCodeList(
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null);

		return externalVkfNadinCodeList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableDealerList(BCcDataId aPotentialVolumePlanId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcDealerEO> dealerList = systemDAO.getDealerList();

		List<BCiKeyValueOTO<BCcDataId, String>> dealerKeyValueList = dealerList.stream()
				.map(dealerEO -> systemTOHelper.fillDealerKeyValueOTO(new BCcgdKeyValueOTO<>(), dealerEO))
				.collect(Collectors.toList());

		return dealerKeyValueList;
	}
}
