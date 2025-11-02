package com.bcpraha.prj.sdsc.bl.facade.sales;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationFilterType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationState;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.core.competition.BCiCompetitionSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProviders;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiSaleRegistrationStatus;
import com.bcpraha.prj.sdsc.bl.core.sales.BCiSalesSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.core.system.BCiApplicationLinkProvider;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCcgdSaleRegistrationStatisticsItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCcgdSaleRegistrationStatisticsOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCcgdSalesRatingOverviewItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCcgdSalesRatingOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationStatisticsItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationStatisticsOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSalesRatingOverviewItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSalesRatingOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSaleRatingCarBrandFilter;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSaleRegistrationEvaluationState;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingFilterType;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingType;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCcgdSystemNotificationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSystemNotificationOTO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.BCiSalesCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.sale.BCiSaleRegistrationDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanGroupDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDistrictEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcRegionEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserSessionEO;

/**
 * <p>
 * Title: {@link BCcSalesTOResolver}
 * </p>
 * <p>
 * Description: Sales TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.01.2019 11:37
 */
@Service
public class BCcSalesTOResolver extends BCcCommonTOResolver implements BCiSalesTOResolver {

	@Autowired
	private BCiCompetitionSecurityResolver competitionSecurityResolver;

	@Autowired
	private BCiCompetitionProviders competitionProviders;

	@Autowired
	private BCcSalesTOHelper salesTOHelper;

	@Autowired
	private BCiApplicationLinkProvider linkProvider;

	@Autowired
	private BCiSalesSecurityResolver salesSecurityResolver;

	@Override
	public BCiSalesRatingOverviewOTO getSalesRatingOverview(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesmanGroupDefinitionId,
			BCcDataId aDistrictId,
			BCcDataId aRegionId,
			BCnSalesRatingType aSalesRatingType,
			BCnSalesRatingFilterType aSalesRatingFilterType,
			BCnSaleRatingCarBrandFilter aSaleRatingCarBrandFilter,
			Date aStartDate,
			Date aEndDate,
			BCiSalesRatingOverviewSaleCountResolver aCurrentSaleCountResolver,
			BCiSalesRatingOverviewSaleCountResolver aComparableSaleCountResolver) {

		BCnPermissionLevel viewSalesRatingFilterTypeFilterPermissionLevel = aSessionUser.getCurrentUserRole().isSalesmanUserRole()
				? BCnPermissionLevel.HIDDEN
				: BCnPermissionLevel.ENABLED;

		validateSalesRatingOverviewParameters(
				aSessionUser,
				aSalesRatingFilterType,
				aDistrictId,
				aRegionId,
				aSalesmanGroupDefinitionId,
				viewSalesRatingFilterTypeFilterPermissionLevel);

		List<BCiSalesRatingOverviewItemOTO> overviewItemList = new ArrayList<>();

		Date startDate = aStartDate;
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(startDate);

		long summarizedCurrentSaleCount = 0L;
		long summarizedComparedSaleCount = 0L;

		while (startDate.before(aEndDate)) {

			Long currentSaleCount, comparedSaleCount;

			// Last day of the evaluation period within the month.
			Date sellingEndEvaluationPeriodDate = BCsDateTimeUtils.resolveEndOfMonth(
					startDate,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			sellingEndEvaluationPeriodDate = sellingEndEvaluationPeriodDate.after(aEndDate) ? aEndDate : sellingEndEvaluationPeriodDate;
			currentSaleCount = aCurrentSaleCountResolver.calculateSaleCount(startDate, sellingEndEvaluationPeriodDate);

			// Compared sales count calculation of the previous year.
			calendar.add(Calendar.YEAR, -1);
			Date sellingCompareStartDate = calendar.getTime();
			sellingEndEvaluationPeriodDate = BCsDateTimeUtils.resolveEndOfMonth(
					sellingCompareStartDate,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			comparedSaleCount = aComparableSaleCountResolver.calculateSaleCount(sellingCompareStartDate, sellingEndEvaluationPeriodDate);

			summarizedCurrentSaleCount = (aSalesRatingType == BCnSalesRatingType.CUMULATIVE)
					? summarizedCurrentSaleCount + currentSaleCount
					: currentSaleCount;
			summarizedComparedSaleCount = (aSalesRatingType == BCnSalesRatingType.CUMULATIVE)
					? summarizedComparedSaleCount + comparedSaleCount
					: comparedSaleCount;

			overviewItemList.add(
					salesTOHelper.fillSalesRatingOverviewItemOTO(
							new BCcgdSalesRatingOverviewItemOTO(),
							getDateFieldAsString(aSessionUser, startDate, Calendar.MONTH),
							(int) summarizedCurrentSaleCount,
							(int) summarizedComparedSaleCount)
			);

			// Increment month by one.
			calendar.setTime(startDate);
			calendar.set(Calendar.DAY_OF_MONTH, 1);
			calendar.add(Calendar.MONTH, 1);
			startDate = calendar.getTime();
		}

		BCiDaoManager daoManager = getDaoManager();

		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();
		BCcSalesmanGroupDefinitionEO salesmanGroupDefinitionEO = aSalesmanGroupDefinitionId != null
				? salesCompetitionDAO.getSalesmanGroupDefinition(aSalesmanGroupDefinitionId, LockMode.NONE)
				: null;

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcRegionEO regionEO = aRegionId != null ? systemDAO.getRegion(aRegionId, LockMode.NONE) : null;
		BCcDistrictEO districtEO = aDistrictId != null ? systemDAO.getDistrict(aDistrictId, LockMode.NONE) : null;

		// Compared evaluation year period.
		calendar.setTime(aStartDate);
		calendar.add(Calendar.YEAR, -1);
		Date comparedEvaluationPeriodDate = calendar.getTime();

		BCiSalesRatingOverviewOTO salesRatingOverviewOTO = salesTOHelper.fillSalesRatingOverviewOTO(
				new BCcgdSalesRatingOverviewOTO(),
				salesmanGroupDefinitionEO,
				districtEO,
				regionEO,
				aSalesRatingType,
				aSalesRatingFilterType,
				aSaleRatingCarBrandFilter,
				getDateFieldAsString(aSessionUser, aStartDate, Calendar.YEAR),
				getDateFieldAsString(aSessionUser, comparedEvaluationPeriodDate, Calendar.YEAR),
				overviewItemList, viewSalesRatingFilterTypeFilterPermissionLevel);

		return salesRatingOverviewOTO;
	}

	private void validateSalesRatingOverviewParameters(
			BCiSessionUser aSessionUser,
			BCnSalesRatingFilterType aSalesRatingFilterType,
			BCcDataId aDistrictId,
			BCcDataId aRegionId,
			BCcDataId aSalesmanGroupDefinitionId,
			BCnPermissionLevel aViewSalesRatingFilterTypeFilterPermissionLevel) {

		boolean validInput = true;

		if (BCnPermissionLevel.HIDDEN.equals(aViewSalesRatingFilterTypeFilterPermissionLevel)
				|| aSessionUser.getCurrentUserRole().isSalesmanUserRole()) {
			validInput = aDistrictId == null & aRegionId == null & (aSalesRatingFilterType == null || aSalesRatingFilterType.equals(
					BCnSalesRatingFilterType.SALESMAN));
		}

		if (!validInput) {

			StringBuilder exceptionMessage = new StringBuilder(
					"Illegal argument(s) either for the BCnPermissionLevel.HIDDEN level or for the Salesman User Role:");

			if (aDistrictId != null) {
				exceptionMessage.append(String.format("DistrictId [%s] should be null.", aDistrictId.getValue()));
			}
			if (aRegionId != null) {
				exceptionMessage.append(String.format("RegionId [%s] should be null.", aRegionId.getValue()));
			}
			if (aSalesRatingFilterType != null && !aSalesRatingFilterType.equals(BCnSalesRatingFilterType.SALESMAN)) {
				exceptionMessage.append("SalesRatingFilterType should be either null or equal to BCnSalesRatingFilterType.SALESMAN.");
			}

			throw new IllegalArgumentException(exceptionMessage.toString());
		}

		if (BCnSalesRatingFilterType.SALESMAN.equals(aSalesRatingFilterType)) {

			validInput = aDistrictId == null & aRegionId == null & aSalesmanGroupDefinitionId == null;

			if (!validInput) {

				String exceptionMessage = "Illegal argument(s) for BCnSalesRatingFilterType.SALESMAN. All the following parameters should be null:";
				exceptionMessage += String.format("DistrictId [%s].", aDistrictId == null ? "is null, so it's ok." : aDistrictId.getValue());
				exceptionMessage += String.format("RegionId [%s].", aRegionId == null ? "is null, so it's ok." : aRegionId.getValue());
				exceptionMessage += String.format(
						"SalesmanGroupDefinitionId [%s].",
						aSalesmanGroupDefinitionId == null ? "is null, so it's ok." : aSalesmanGroupDefinitionId.getValue());

				throw new IllegalArgumentException(exceptionMessage);
			}
		}
		else if (BCnSalesRatingFilterType.DISTRICT.equals(aSalesRatingFilterType)) {
			validInput = aSalesmanGroupDefinitionId != null & aDistrictId != null & aRegionId == null;

			if (!validInput) {

				String exceptionMessage = "Illegal argument(s) for BCnSalesRatingFilterType.DISTRICT.";
				exceptionMessage += String.format(
						"SalesmanGroupDefinitionId [%s].",
						aSalesmanGroupDefinitionId == null ? "it shouldn't be null" : "it's ok.");
				exceptionMessage += String.format("DistrictId [%s].", aDistrictId != null ? "it should be null." : "it's ok.");
				exceptionMessage += String.format("RegionId [%s].", aRegionId != null ? "it should be null." : "it's ok.");

				throw new IllegalArgumentException(exceptionMessage);
			}
		}
		else if (BCnSalesRatingFilterType.REGION.equals(aSalesRatingFilterType)) {
			validInput = aSalesmanGroupDefinitionId != null & aDistrictId == null & aRegionId != null;

			if (!validInput) {
				String exceptionMessage = "Illegal argument(s) for BCnSalesRatingFilterType.REGION.";
				exceptionMessage += String.format(
						"SalesmanGroupDefinitionId [%s].",
						aSalesmanGroupDefinitionId == null ? "it shouldn't be null" : "it's ok.");
				exceptionMessage += String.format("DistrictId [%s].", aDistrictId == null ? "it should be null." : "it's ok.");
				exceptionMessage += String.format("RegionId [%s].", aRegionId != null ? "it shouldn't be null." : "it's ok.");

				throw new IllegalArgumentException(exceptionMessage);
			}
		}
	}

	private String getDateFieldAsString(BCiSessionUser aSessionUser, Date aDate, int aDateField) {

		Calendar calendar;
		calendar = Calendar.getInstance();
		calendar.setTime(aDate);
		String field;

		if (aDateField == Calendar.MONTH) {
			field = calendar.getDisplayName(Calendar.MONTH, Calendar.SHORT, aSessionUser.getCurrentLocale());
		}
		else {
			field = String.valueOf(calendar.get(aDateField));
		}

		return field;
	}

	@Override
	public BCiSaleRegistrationStatisticsOTO getSaleRegistrationStatistics(
			BCiSessionUser aSessionUser,
			List<BCcCompetitionEO> aCompetitionList,
			BCcDataId aSaleRegistrationId) {

		BCiDaoManager daoManager = getDaoManager();

		List<BCiSaleRegistrationStatisticsItemOTO> saleRegistrationStatisticsItemList;
		if (!aCompetitionList.isEmpty()) {
			BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();

			BCcDataId[] competitionIds = aCompetitionList.stream().map(BCcCompetitionEO::getCompetitionId).toArray(BCcDataId[]::new);

			List<BCcSaleEvaluationEO> saleEvaluationList = salesCompetitionDAO.getSaleEvaluationList(aSaleRegistrationId, competitionIds);
			Map<BCcDataId, BCcSaleEvaluationEO> saleEvaluationMap = saleEvaluationList.stream().collect(Collectors.toMap(
					e -> e.getSaleEvaluationGroup().getSalesCompetitionId(),
					e -> e));

			saleRegistrationStatisticsItemList = aCompetitionList.stream()
					.filter(e -> e.getSlaveCompetitionCollection().isEmpty())
					.filter(e -> !BCnCompetitionType.SALESMAN_TIP.equals(e.getCompetitionType()))
					.filter(e -> BCnPermissionLevel.ENABLED.equals(competitionSecurityResolver.resolveCompetitionViewingPermissionLevel(
							aSessionUser,
							e.getCompetitionId())))
					.sorted(Comparator.comparing(BCcCompetitionEO::getSortOrder))
					.map(e -> {

						BCcSaleEvaluationEO saleEvaluationEO = saleEvaluationMap.get(e.getCompetitionId());

						Integer points;
						BCnSaleRegistrationEvaluationState saleRegistrationEvaluationState;
						String[] reasons;

						if (saleEvaluationEO != null) {
							points = saleEvaluationEO.getPoints();
							if ((points != null) && (points > 0)) {
								saleRegistrationEvaluationState = BCnSaleRegistrationEvaluationState.VALID_WITH_ASSIGNED_POINTS;
							}
							else {
								saleRegistrationEvaluationState = BCnSaleRegistrationEvaluationState.VALID_WITHOUT_ASSIGNED_POINTS;
							}
						}
						else {
							points = null;
							saleRegistrationEvaluationState = BCnSaleRegistrationEvaluationState.INVALID;
						}

						if (BCnSaleRegistrationEvaluationState.VALID_WITH_ASSIGNED_POINTS.equals(saleRegistrationEvaluationState)) {
							reasons = null;
						}
						else {
							BCiSalesCompetitionProvider provider = competitionProviders.getProvider(e.getCompetitionId());
							BCiSaleRegistrationStatus saleRegistrationStatus;
							if (aSaleRegistrationId != null) {
								saleRegistrationStatus = provider.resolveSaleRegistrationStatus(aSaleRegistrationId);
							}
							else {
								throw new IllegalStateException("Invalid sale evaluation!");
							}

							if (!saleRegistrationStatus.isRelevantSaleRegistration()) {
								saleRegistrationEvaluationState = BCnSaleRegistrationEvaluationState.NOT_RELEVANT;
							}
							reasons = saleRegistrationStatus.getStatus();

							if (BCnSaleRegistrationEvaluationState.VALID_WITHOUT_ASSIGNED_POINTS.equals(saleRegistrationEvaluationState)
									&& (reasons == null || reasons.length == 0)) {
								saleRegistrationEvaluationState = BCnSaleRegistrationEvaluationState.VALID_WITH_ASSIGNED_POINTS;
								reasons = null;
							}
						}

						BCiSaleRegistrationStatisticsItemOTO saleRegistrationStatisticsItemOTO = salesTOHelper.fillSaleRegistrationStatisticsItemOTO(
								new BCcgdSaleRegistrationStatisticsItemOTO(),
								e,
								saleRegistrationEvaluationState,
								points,
								reasons);

						return saleRegistrationStatisticsItemOTO;
					})
					.collect(Collectors.toList());

		}
		else {
			saleRegistrationStatisticsItemList = Collections.emptyList();
		}

		BCnPermissionLevel saleRegistrationForceValidationViewingPermissionLevel =
				salesSecurityResolver.resolveSaleRegistrationForceValidationDataViewingPermissionLevel(aSessionUser, aSaleRegistrationId);

		BCiSaleRegistrationStatisticsOTO saleRegistrationStatisticsOTO = salesTOHelper.fillSaleRegistrationStatisticsTO(
				new BCcgdSaleRegistrationStatisticsOTO(),
				saleRegistrationStatisticsItemList,
				saleRegistrationForceValidationViewingPermissionLevel);

		return saleRegistrationStatisticsOTO;
	}

	@Override
	public void appendInvalidSaleRegistrationNotification(
			BCiSessionUser aSessionUser,
			List<BCiSystemNotificationOTO> aSystemNotificationList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCiSaleRegistrationDAO saleRegistrationDAO = daoManager.getSaleRegistrationDAO();

		BCcDataId salesmanId = aSessionUser.getCurrentSalesmanId();

		if (salesmanId == null) {
			return;
		}

		List<BCcUserSessionEO> userSessionList = systemDAO.getUserSessionList(
				aSessionUser.getCurrentDepartmentId(),
				aSessionUser.getUserId(),
				BCnApplicationModule.COMMUNITY,
				1,
				1,
				false);

		BCcUserSessionEO userSessionEO = userSessionList.isEmpty() ? null : userSessionList.get(0);
		Date loginDate = userSessionEO != null ? userSessionEO.getLoginDate() : null;

		BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(salesmanId, LockMode.NONE);

		List<BCcSaleRegistrationEO> saleRegistrationList = saleRegistrationDAO.getSaleRegistrationList(
				aSessionUser.getCurrentDepartmentId(),
				null,
				null,
				salesmanId,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				BCnSaleRegistrationState.INVALID,
				loginDate,
				null);

		if (saleRegistrationList.isEmpty()) {
			return;
		}

		Map<String, String> ulrParams = linkProvider.prepareSaleRegistrationListUlrParams(BCnSaleRegistrationFilterType.INVALID_SALES);

		BCiSystemNotificationOTO systemNotificationOTO =
				salesTOHelper.fillSystemNotificationOTO(
						new BCcgdSystemNotificationOTO(),
						salesmanEO,
						ulrParams,
						saleRegistrationList);

		aSystemNotificationList.add(systemNotificationOTO);

	}
}
