package com.bcpraha.prj.sdbp.bl.facade.planning.monetary;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.common.BCnTrafficLight;
import com.bcpraha.prj.sdbp.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnPromoteActionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.BCiPromoteActionSecurityCondition;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.BCiPromoteActionSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.extsys.BCiExternalActionSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.report.BCiPromoteActionStatisticsReportService;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.statistics.BCcPromoteActionStatisticsTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.statistics.BCiPromoteActionStatisticsTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCcgdPromoteActionStatisticsDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCcgdPromoteActionStatisticsOverviewGroupItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCcgdPromoteActionStatisticsOverviewItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCcgdPromoteActionStatisticsOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCiPromoteActionStatisticsDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCiPromoteActionStatisticsItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCiPromoteActionStatisticsOverviewGroupItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCiPromoteActionStatisticsOverviewItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCiPromoteActionStatisticsOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCigdPromoteActionStatisticsOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCnPromoteActionStatisticsGroupingType;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiPromoteActionDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;

/**
 * <p>
 * Title: {@link BCcPromoteActionStatisticsFacade}
 * </p>
 * <p>
 * Description: Promote action statistics facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/10/2020 9:40 AM
 */
@Service
public class BCcPromoteActionStatisticsFacade extends BCcCommonFacade implements BCiPromoteActionStatisticsFacade {

	private static final String PROMOTE_ACTION_VERSION_ID_PARAM_NAME = "aPromoteActionVersionId";

	@Autowired
	private BCcPromoteActionStatisticsTOHelper promoteActionStatisticsTOHelper;

	@Autowired
	private BCiPromoteActionSecurityResolver promoteActionSecurityResolver;

	@Autowired
	private BCiExternalActionSecurityResolver externalSystemSecurityResolver;

	@Autowired
	private BCiPromoteActionStatisticsTOResolver promoteActionStatisticsTOResolver;

	@Autowired
	private BCiPromoteActionStatisticsReportService promoteActionStatisticsReportService;

	/* Promote action statistics */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.VIEW_PROMOTE_ACTION_STATISTICS_OVERVIEW)
	public BCiPromoteActionStatisticsOverviewOTO getPromoteActionStatisticsOverview() {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel promoteActionListViewingPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionListViewingPermissionLevel(
				sessionUser);
		BCiPromoteActionSecurityCondition promoteActionSecurityCondition = promoteActionSecurityResolver.resolvePromoteActionSecurityCondition(
				sessionUser,
				false);

		Integer currentYear = BCsDateTimeUtils.createYearOfDate(
				BCsDateTimeUtils.createCurrentDate(),
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		BCiPromoteActionStatisticsOverviewGroupItemOTO overdraftAmountOTO = resolvePromoteActionStatisticsOverviewItemOTO(
				promoteActionSecurityCondition,
				currentYear,
				true,
				true,
				promoteActionListViewingPermissionLevel);
		BCiPromoteActionStatisticsOverviewGroupItemOTO underdraftAmountOTO = resolvePromoteActionStatisticsOverviewItemOTO(
				promoteActionSecurityCondition,
				currentYear,
				false,
				true,
				promoteActionListViewingPermissionLevel);

		BCiPromoteActionStatisticsOverviewGroupItemOTO overdraftVolumeOTO = resolvePromoteActionStatisticsOverviewItemOTO(
				promoteActionSecurityCondition,
				currentYear,
				true,
				false,
				promoteActionListViewingPermissionLevel);
		BCiPromoteActionStatisticsOverviewGroupItemOTO underdraftVolumeOTO = resolvePromoteActionStatisticsOverviewItemOTO(
				promoteActionSecurityCondition,
				currentYear,
				false,
				false,
				promoteActionListViewingPermissionLevel);

		BCigdPromoteActionStatisticsOverviewOTO promoteActionStatisticsOverviewOTO = promoteActionStatisticsTOHelper.fillPromoteActionStatisticsOverviewOTO(
				new BCcgdPromoteActionStatisticsOverviewOTO(),
				overdraftAmountOTO,
				underdraftAmountOTO,
				overdraftVolumeOTO,
				underdraftVolumeOTO);

		return promoteActionStatisticsOverviewOTO;
	}

	private BCiPromoteActionStatisticsOverviewGroupItemOTO resolvePromoteActionStatisticsOverviewItemOTO(
			BCiPromoteActionSecurityCondition aPromoteActionSecurityCondition,
			Integer aYear,
			boolean aIsOverDraft,
			boolean aIsAmount,
			BCnPermissionLevel aPromoteActionListViewingPermissionLevel) {

		Integer maximalDelta;
		Integer minimalDelta;

		if (aIsOverDraft) {
			minimalDelta = aIsAmount ? 0 : 100;
			maximalDelta = null;
		}
		else {
			minimalDelta = null;
			maximalDelta = aIsAmount ? 0 : 100;
		}

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		Map<BCnTrafficLight, Integer> trafficLightMap;
		if (aIsAmount) {
			trafficLightMap = promoteActionDAO.getPromoteActionForecastWithPrognosisAmountTrafficLightMap(
					aPromoteActionSecurityCondition.getPromoteActionTypeIds(),
					aYear,
					minimalDelta,
					maximalDelta);
		}
		else {
			trafficLightMap = promoteActionDAO.getPromoteActionForecastWithPrognosisCarTrafficLightMap(
					aPromoteActionSecurityCondition.getPromoteActionTypeIds(),
					aYear,
					minimalDelta,
					maximalDelta);
		}

		BCnPromoteActionGridViewType redPromoteActionGridViewType;
		BCnPromoteActionGridViewType yellowPromoteActionGridViewType;
		if (aIsOverDraft) {
			if (aIsAmount) {
				redPromoteActionGridViewType = BCnPromoteActionGridViewType.OVERDRAFT_AMOUNT_RED_WARNING;
				yellowPromoteActionGridViewType = BCnPromoteActionGridViewType.OVERDRAFT_AMOUNT_YELLOW_WARNING;
			}
			else {
				redPromoteActionGridViewType = BCnPromoteActionGridViewType.OVERDRAFT_VOLUME_RED_WARNING;
				yellowPromoteActionGridViewType = BCnPromoteActionGridViewType.OVERDRAFT_VOLUME_YELLOW_WARNING;
			}
		}
		else {
			if (aIsAmount) {
				redPromoteActionGridViewType = BCnPromoteActionGridViewType.UNDERDRAFT_AMOUNT_RED_WARNING;
				yellowPromoteActionGridViewType = BCnPromoteActionGridViewType.UNDERDRAFT_AMOUNT_YELLOW_WARNING;
			}
			else {
				redPromoteActionGridViewType = BCnPromoteActionGridViewType.UNDERDRAFT_VOLUME_RED_WARNING;
				yellowPromoteActionGridViewType = BCnPromoteActionGridViewType.UNDERDRAFT_VOLUME_YELLOW_WARNING;
			}
		}

		Integer redPromoteActionCount = BCsCommonUtils.coalesce(trafficLightMap.get(BCnTrafficLight.RED), 0);
		Integer yellowPromoteActionCount = BCsCommonUtils.coalesce(trafficLightMap.get(BCnTrafficLight.YELLOW), 0);

		BCiPromoteActionStatisticsOverviewItemOTO redWarningItemOTO = promoteActionStatisticsTOHelper.fillPromoteActionStatisticsOverviewItemOTO(
				new BCcgdPromoteActionStatisticsOverviewItemOTO(),
				redPromoteActionCount,
				redPromoteActionGridViewType,
				aPromoteActionListViewingPermissionLevel);
		BCiPromoteActionStatisticsOverviewItemOTO yellowWarningItemOTO = promoteActionStatisticsTOHelper.fillPromoteActionStatisticsOverviewItemOTO(
				new BCcgdPromoteActionStatisticsOverviewItemOTO(),
				yellowPromoteActionCount,
				yellowPromoteActionGridViewType,
				aPromoteActionListViewingPermissionLevel);

		BCiPromoteActionStatisticsOverviewGroupItemOTO promoteActionStatisticsOverviewGroupItemOTO = promoteActionStatisticsTOHelper.fillPromoteActionStatisticsOverviewGroupItemOTO(
				new BCcgdPromoteActionStatisticsOverviewGroupItemOTO(),
				yellowWarningItemOTO,
				redWarningItemOTO);
		return promoteActionStatisticsOverviewGroupItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.VIEW_PROMOTE_ACTION_STATISTICS_DATA, paramName = PROMOTE_ACTION_VERSION_ID_PARAM_NAME)
	public BCiPromoteActionStatisticsDataOTO getPromoteActionStatisticsData(
			BCcDataId aPromoteActionVersionId,
			BCnPromoteActionCarBrand aPromoteActionCarBrandFilter,
			BCnPromoteActionStatisticsGroupingType aPrimaryGroupingType,
			BCnPromoteActionStatisticsGroupingType aSecondaryGroupingType,
			Boolean aIncludeForecast) {

		BCiSessionUser sessionUser = getSessionUser();

		if (aPrimaryGroupingType == null && aSecondaryGroupingType != null) {
			throw new IllegalArgumentException(
					"Invalid secondary grouping type. It should be null in case of Primary grouping type is equal to null.");
		}
		else if (aPrimaryGroupingType == null && aPromoteActionCarBrandFilter != null) {
			throw new IllegalArgumentException("Filter type cannot be null if both primary and secodary grouping are null.");
		}
		else if (aPrimaryGroupingType != null && aPrimaryGroupingType.equals(aSecondaryGroupingType)) {
			throw new IllegalArgumentException("The grouping types cannot be the same.");
		}

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();
		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(aPromoteActionVersionId, LockMode.NONE);
		BCnPromoteActionCarBrand promoteActionCarBrand = resolvePromoteActionCarBrand(promoteActionVersionEO);

		BCnPromoteActionStatisticsGroupingType primaryGroupingType =
				aPrimaryGroupingType != null ? aPrimaryGroupingType : BCnPromoteActionStatisticsGroupingType.CUSTOMER_CATEGORY;

		BCnPromoteActionCarBrand promoteActionCarBrandFilter = aPromoteActionCarBrandFilter;
		if (aPromoteActionCarBrandFilter == null || !BCnPromoteActionCarBrand.SEAT_CUPRA.equals(promoteActionCarBrand)) {
			promoteActionCarBrandFilter = promoteActionCarBrand;
		}

		boolean includeForecast = aIncludeForecast == null || aIncludeForecast;

		List<BCiPromoteActionStatisticsItemOTO> promoteActionStatisticsItemList = promoteActionStatisticsTOResolver.resolvePromoteActionStatisticsItemList(
				promoteActionVersionEO,
				promoteActionCarBrandFilter,
				primaryGroupingType,
				aSecondaryGroupingType,
				includeForecast);

		BCnPermissionLevel promoteActionCarBrandFilterModificationPermissionLevel = BCnPromoteActionCarBrand.SEAT_CUPRA.equals(
				promoteActionCarBrand)
				? BCnPermissionLevel.ENABLED
				: BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel promoteActionStatisticsGenerationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionStatisticsReportGenerationPermissionLevel(
				sessionUser,
				promoteActionVersionEO.getPromoteActionVersionId());
		BCnPermissionLevel externalActionDataUpdatingPermissionLevel = externalSystemSecurityResolver.resolveExternalActionDataUpdatingPermissionLevel(
				sessionUser,
				promoteActionVersionEO.getPromoteActionId());

		BCiPromoteActionStatisticsDataOTO promoteActionStatisticsDataOTO = promoteActionStatisticsTOHelper.fillPromoteActionStatisticsDataOTO(
				new BCcgdPromoteActionStatisticsDataOTO(),
				promoteActionVersionEO,
				promoteActionCarBrandFilter,
				primaryGroupingType,
				aSecondaryGroupingType,
				includeForecast,
				promoteActionStatisticsItemList,
				promoteActionCarBrandFilterModificationPermissionLevel,
				promoteActionStatisticsGenerationPermissionLevel,
				externalActionDataUpdatingPermissionLevel);

		return promoteActionStatisticsDataOTO;
	}

	private BCnPromoteActionCarBrand resolvePromoteActionCarBrand(BCcPromoteActionVersionEO aPromoteActionVersionEO) {

		BCcPromoteActionEO promoteActionEO = aPromoteActionVersionEO.getPromoteAction();

		if (!BCnPromoteActionCarBrand.SEAT_CUPRA.equals(promoteActionEO.getPromoteActionCarBrand())) {
			return promoteActionEO.getPromoteActionCarBrand();
		}

		List<BCnCarBrand> carBrandList = aPromoteActionVersionEO.getPromoteActionCarModelCollection().stream()
				.map(BCcPromoteActionCarModelEO::getCarModel)
				.map(BCcCarModelEO::getCarBrand)
				.distinct().limit(2)
				.collect(Collectors.toList());

		if (carBrandList.size() == 1) {
			BCnCarBrand carBrand = carBrandList.get(0);
			BCnPromoteActionCarBrand promoteActionCarBrand = Stream.of(BCnPromoteActionCarBrand.values())
					.filter(e -> BCsObjectUtils.objectsEqual(carBrand, e.getCarBrand()))
					.findAny()
					.orElseThrow(() -> new IllegalStateException("Invalid car mode brand [" + carBrand + "]"));

			return promoteActionCarBrand;
		}

		return BCnPromoteActionCarBrand.SEAT_CUPRA;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.GENERATE_PROMOTE_ACTION_STATISTICS_REPORT, paramName = PROMOTE_ACTION_VERSION_ID_PARAM_NAME)
	public String getPromoteActionStatisticsReportAsyncProcess(
			BCcDataId aPromoteActionVersionId,
			BCnPromoteActionCarBrand aPromoteActionCarBrand,
			BCnPromoteActionStatisticsGroupingType aPrimaryGroupingType,
			BCnPromoteActionStatisticsGroupingType aSecondaryGroupingType,
			Boolean aIncludeForecast,
			Boolean aIncludeForecastWithPrognosis) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask ->
				createPromoteActionStatisticsReport(
						aPromoteActionVersionId,
						aPromoteActionCarBrand,
						aPrimaryGroupingType,
						aSecondaryGroupingType,
						aIncludeForecast,
						aIncludeForecastWithPrognosis,
						aProcessTask));
		return pId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.GENERATE_PROMOTE_ACTION_STATISTICS_REPORT, paramName = PROMOTE_ACTION_VERSION_ID_PARAM_NAME)
	public BCcDataId getPromoteActionStatisticsReport(
			BCcDataId aPromoteActionVersionId,
			BCnPromoteActionCarBrand aPromoteActionCarBrand,
			BCnPromoteActionStatisticsGroupingType aPrimaryGroupingType,
			BCnPromoteActionStatisticsGroupingType aSecondaryGroupingType,
			Boolean aIncludeForecast,
			Boolean aIncludeForecastWithPrognosis) {

		return createPromoteActionStatisticsReport(
				aPromoteActionVersionId,
				aPromoteActionCarBrand,
				aPrimaryGroupingType,
				aSecondaryGroupingType,
				aIncludeForecast,
				aIncludeForecastWithPrognosis,
				null);
	}

	private BCcDataId createPromoteActionStatisticsReport(
			BCcDataId aPromoteActionVersionId,
			BCnPromoteActionCarBrand aPromoteActionCarBrand,
			BCnPromoteActionStatisticsGroupingType aPrimaryGroupingType,
			BCnPromoteActionStatisticsGroupingType aSecondaryGroupingType,
			Boolean aIncludeForecast,
			Boolean aIncludeForecastWithPrognosis,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId dataId = getDataReportExecutor().generateReport(
				promoteActionStatisticsReportService,
				aProcessTask,
				() -> promoteActionStatisticsTOResolver.resolvePromoteActionStatisticsReportData(
						aPromoteActionVersionId,
						aPromoteActionCarBrand,
						aPrimaryGroupingType,
						aSecondaryGroupingType,
						aIncludeForecast,
						aIncludeForecastWithPrognosis));

		return dataId;
	}

}

