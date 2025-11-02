package com.bcpraha.prj.sdsc.bl.facade.community.report;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringEscapeUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProviders;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.prize.BCcPrizeTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCcgdCommunityForumTopicArticleDetailStatisticsReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCcgdCommunityForumTopicArticleStatisticsReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCcgdCommunityForumTopicStatisticsReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCcgdCommunitySaleRegistrationCompetitionStatisticsReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCcgdCommunitySalesmanStatisticsReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCcgdCommunityStatisticsReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCiCommunityForumTopicArticleDetailStatisticsReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCiCommunityForumTopicArticleStatisticsReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCiCommunityForumTopicStatisticsReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCiCommunitySaleRegistrationCompetitionStatisticsReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCiCommunitySalesmanStatisticsReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCiCommunityStatisticsReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCigdCommunityForumTopicStatisticsReportItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.community.forum.BCiForumDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.participation.BCiParticipationDAO;
import com.bcpraha.prj.sdsc.dal.dao.sale.BCiSaleRegistrationDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;

/**
 * <p>
 * Title: {@link BCcReportTOResolver}
 * </p>
 * <p>
 * Description: Report TO Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.10.2017 15:43
 */
@Service
public class BCcReportTOResolver extends BCcCommonTOResolver implements BCiReportTOResolver {

	@Autowired
	private BCiCompetitionProviders competitionProviders;

	@Autowired
	private BCcReportTOHelper reportTOHelper;

	@Autowired
	private BCcPrizeTOHelper prizeTOHelper;

	@Override
	public BCiCommunityStatisticsReportDataOTO resolveCommunityStatisticsReportData(BCcDataId aDepartmentId, Date aStartDate, Date aEndDate) {

		List<BCiCommunityForumTopicStatisticsReportItemOTO> communityStatisticsForumTopicReport = resolveCommunityStatisticsForumTopicReport(
				aDepartmentId,
				aStartDate,
				aEndDate,
				e -> new BCcgdCommunityForumTopicStatisticsReportItemOTO());
		List<BCiCommunityForumTopicArticleStatisticsReportItemOTO> communityForumTopicArticleStatisticsReportList = resolveCommunityStatisticsForumTopicArticleReport(
				aDepartmentId,
				aStartDate,
				aEndDate);
		BCiCommunitySalesmanStatisticsReportDataOTO salesmanStatisticsReportDataOTO = resolveSalesmanStatisticsReport(
				aDepartmentId,
				aStartDate,
				aEndDate);
		List<BCiCommunitySaleRegistrationCompetitionStatisticsReportItemOTO> saleRegistrationCompetitionStatisticsReport = resolveSaleRegistrationCompetitionReport(
				aDepartmentId,
				aStartDate,
				aEndDate);

		BCiCommunityStatisticsReportDataOTO communityNotificationReportDataOTO = reportTOHelper.fillCommunityStatisticsReportDataOTO(
				new BCcgdCommunityStatisticsReportDataOTO(),
				aStartDate,
				aEndDate,
				communityStatisticsForumTopicReport,
				communityForumTopicArticleStatisticsReportList,
				salesmanStatisticsReportDataOTO,
				saleRegistrationCompetitionStatisticsReport);

		return communityNotificationReportDataOTO;
	}

	private List<BCiCommunityForumTopicArticleStatisticsReportItemOTO> resolveCommunityStatisticsForumTopicArticleReport(
			BCcDataId aDepartmentId,
			Date aStartDate,
			Date aEndDate) {

		BCiForumDAO forumDAO = getDaoManager().getForumDAO();

		List<BCiCommunityForumTopicArticleStatisticsReportItemOTO> communityStatisticsForumTopicReport = resolveCommunityStatisticsForumTopicReport(
				aDepartmentId,
				aStartDate,
				aEndDate,
				e -> {
					forumDAO.getForumTopic(e, LockMode.NONE);
					List<BCcForumTopicArticleEO> forumTopicArticleList = forumDAO.getForumTopicArticleList(null, e, aStartDate, aEndDate);
					List<BCiCommunityForumTopicArticleDetailStatisticsReportItemOTO> articleList = forumTopicArticleList.stream()
							.sorted(Comparator.comparing(forumTopicArticleEO -> {
								BCcArticleEO articleEO = forumTopicArticleEO.getArticle();
								Date changeDate = BCsCommonUtils.resolveDataChangeDate(articleEO.getCreateDate(), articleEO.getChangeDate());
								return changeDate;
							}))
							.map(forumTopicArticleEO -> reportTOHelper.fillCommunityForumTopicArticleDetailStatisticsReportItemOTO(
									new BCcgdCommunityForumTopicArticleDetailStatisticsReportItemOTO(),
									forumTopicArticleEO.getArticle()))
							.collect(Collectors.toList());

					BCcgdCommunityForumTopicArticleStatisticsReportItemOTO communityForumTopicArticleStatisticsReportItemOTO = new BCcgdCommunityForumTopicArticleStatisticsReportItemOTO();
					communityForumTopicArticleStatisticsReportItemOTO.setArticleList(articleList);

					return communityForumTopicArticleStatisticsReportItemOTO;
				});

		return communityStatisticsForumTopicReport;
	}

	private <T extends BCiCommunityForumTopicStatisticsReportItemOTO> List<T> resolveCommunityStatisticsForumTopicReport(
			BCcDataId aDepartmentId,
			Date aStartDate,
			Date aEndDate,
			Function<BCcDataId, T> aFunction) {

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		Map<BCcDataId, Long> forumTopicWeeklyVisitCountMap = forumDAO.getForumTopicVisitCountMap(
				aDepartmentId,
				null,
				null,
				aStartDate,
				aEndDate,
				null,
				true,
				aStartDate);
		Set<BCcDataId> forumTopicIdSet = forumTopicWeeklyVisitCountMap.keySet();
		BCcDataId[] forumTopicIds = forumTopicIdSet.toArray(new BCcDataId[0]);

		Map<BCcDataId, Long> forumTopicTotalVisitCountMap = forumDAO.getForumTopicVisitCountMap(
				aDepartmentId,
				null,
				forumTopicIds,
				null,
				null,
				null,
				true,
				aStartDate);
		Map<BCcDataId, Long> forumTopicArticleCountMap = forumDAO.getForumTopicArticleCountMap(null, forumTopicIds, null, true, aStartDate);
		Map<BCcDataId, Long> forumTopicLikeCountMap = forumDAO.getForumTopicLikeCountMap(forumTopicIds, null, true, aStartDate);

		List<T> forumReportItemList = new ArrayList<>();
		forumTopicWeeklyVisitCountMap.entrySet().stream()
				.sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
				.forEach(
						entry -> {
							if (forumReportItemList.size() < 10) {
								BCcDataId forumTopicId = entry.getKey();
								BCcForumTopicEO forumTopicEO = forumDAO.getForumTopic(forumTopicId, LockMode.NONE);

								Integer visitCount = BCsCommonUtils.coalesce(entry.getValue(), 0).intValue();
								Integer totalVisitCount = BCsCommonUtils.coalesce(forumTopicTotalVisitCountMap.get(forumTopicId), 0).intValue();
								Integer articleCount = BCsCommonUtils.coalesce(forumTopicArticleCountMap.get(forumTopicId), 0).intValue();
								Integer likeCount = BCsCommonUtils.coalesce(forumTopicLikeCountMap.get(forumTopicId), 0).intValue();

								String forumTopicName = StringEscapeUtils.unescapeHtml4(forumTopicEO.getForumTopicName());

								T communityForumTopicStatisticsReportItemOTO = aFunction.apply(forumTopicId);
								((BCigdCommunityForumTopicStatisticsReportItemOTO) communityForumTopicStatisticsReportItemOTO).setForumTopicName(
										forumTopicName);
								((BCigdCommunityForumTopicStatisticsReportItemOTO) communityForumTopicStatisticsReportItemOTO).setVisitCount(visitCount);
								((BCigdCommunityForumTopicStatisticsReportItemOTO) communityForumTopicStatisticsReportItemOTO).setTotalVisitCount(
										totalVisitCount);
								((BCigdCommunityForumTopicStatisticsReportItemOTO) communityForumTopicStatisticsReportItemOTO).setArticleCount(articleCount);
								((BCigdCommunityForumTopicStatisticsReportItemOTO) communityForumTopicStatisticsReportItemOTO).setArticleLikeCount(likeCount);

								forumReportItemList.add(communityForumTopicStatisticsReportItemOTO);
							}
						});

		return forumReportItemList;
	}

	private BCiCommunitySalesmanStatisticsReportDataOTO resolveSalesmanStatisticsReport(
			BCcDataId aDepartmentId,
			Date aStartDate,
			Date aEndDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiParticipationDAO participationDAO = daoManager.getParticipationDAO();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		Long availableSalesmanCount = systemDAO.getExternalUserCount(true, BCnUserRole.PRIVATE_SALESMAN, BCnUserRole.BUSINESS_SALESMAN);
		Long salesmanCount = participationDAO.getLastAcceptedAgreementUserCount(
				aDepartmentId,
				true,
				null,
				null,
				null,
				null,
				BCnUserState.ACTIVE,
				BCnUserRole.PRIVATE_SALESMAN,
				BCnUserRole.BUSINESS_SALESMAN, BCnUserRole.USED_CARS_SALESMAN);
		Long privateSalesmanCount = participationDAO.getLastAcceptedAgreementUserCount(
				aDepartmentId,
				true,
				BCnSalesmanType.PRIVATE,
				null,
				null,
				null,
				BCnUserState.ACTIVE,
				BCnUserRole.PRIVATE_SALESMAN,
				BCnUserRole.BUSINESS_SALESMAN, BCnUserRole.USED_CARS_SALESMAN);
		Long businessSalesmanCount = participationDAO.getLastAcceptedAgreementUserCount(
				aDepartmentId,
				true,
				BCnSalesmanType.BUSINESS,
				null,
				null,
				null,
				BCnUserState.ACTIVE,
				BCnUserRole.PRIVATE_SALESMAN,
				BCnUserRole.BUSINESS_SALESMAN, BCnUserRole.USED_CARS_SALESMAN);

		Long newSalesmanCount = participationDAO.getLastAcceptedAgreementUserCount(
				aDepartmentId,
				true,
				null,
				aStartDate,
				aEndDate,
				null,
				BCnUserState.ACTIVE);

		Long forumTopicVisitCount = forumDAO.getForumTopicVisitCount(aDepartmentId, aStartDate, aEndDate, null, null, aStartDate);
		Integer forumTopicArticleCount = BCsCommonUtils.coalesce(forumDAO.getForumTopicArticleCount(
				aDepartmentId,
				null,
				null,
				null,
				null,
				aStartDate, aEndDate), 0L).intValue();
		Integer internalForumTopicArticleCount = BCsCommonUtils.coalesce(forumDAO.getForumTopicArticleCount(
				aDepartmentId,
				null,
				null,
				null,
				null,
				aStartDate,
				aEndDate,
				BCnUserRole.ADMINISTRATOR, BCnUserRole.SALES_COMPETITION_STAFF, BCnUserRole.AFTER_SALES_COMMUNITY_STAFF), 0L).intValue();
		Integer memberForumTopicArticleCount = BCsCommonUtils.subtractIntegers(forumTopicArticleCount, internalForumTopicArticleCount);

		List<Long> memberDailyLoginCountList = new ArrayList<>();

		resolveDailyLoginStatistics(memberDailyLoginCountList, aDepartmentId, aStartDate, aEndDate);

		BCiCommunitySalesmanStatisticsReportDataOTO communitySalesmanStatisticsReportDataOTO = reportTOHelper.fillCommunitySalesmanStatisticsReportDataOTO(
				new BCcgdCommunitySalesmanStatisticsReportDataOTO(),
				availableSalesmanCount,
				salesmanCount,
				privateSalesmanCount,
				businessSalesmanCount,
				newSalesmanCount,
				memberDailyLoginCountList,
				forumTopicVisitCount,
				memberForumTopicArticleCount,
				internalForumTopicArticleCount);

		return communitySalesmanStatisticsReportDataOTO;
	}

	private void resolveDailyLoginStatistics(
			List<Long> aMemberDailyLoginCountList,
			BCcDataId aDepartmentId,
			Date aStartDate,
			Date aEndDate) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale());
		calendar.setTime(aStartDate);

		while (calendar.getTime().before(aEndDate)) {
			Date startDate = BCsDateTimeUtils.getStartOfDay(calendar);
			Date endDate = BCsDateTimeUtils.getEndOfDay(calendar);

			Long memberLoginCount = systemDAO.getUserLoginCount(aDepartmentId, BCnApplicationModule.COMMUNITY, startDate, endDate);
			aMemberDailyLoginCountList.add(memberLoginCount);

			calendar.add(Calendar.DATE, 1);
		}

	}

	private List<BCiCommunitySaleRegistrationCompetitionStatisticsReportItemOTO> resolveSaleRegistrationCompetitionReport(
			BCcDataId aDepartmentId,
			Date aStartDate,
			Date aEndDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCompetitionDAO competitionDAO = daoManager.getCompetitionDAO();
		BCiSaleRegistrationDAO saleRegistrationDAO = daoManager.getSaleRegistrationDAO();

		List<BCcCompetitionEO> competitionList = competitionDAO.getCompetitionList(
				aDepartmentId,
				null,
				aEndDate,
				aStartDate,
				null,
				null,
				null,
				null,
				null,
				BCnCompetitionGroupType.SALESMAN_COMPETITION,
				null,
				null,
				null);

		List<BCiCommunitySaleRegistrationCompetitionStatisticsReportItemOTO> competitionStatisticsReportList = competitionList.stream().map(e -> {

			BCcDataId competitionId = e.getCompetitionId();
			BCiSalesCompetitionProvider competitionProvider = competitionProviders.getProvider(competitionId);
			Integer availableSaleRegistrationCount = competitionProvider.resolveAvailableSaleRegistrationCount();

			Long salesmanCount = saleRegistrationDAO.getSaleRegistrationSalesmanCount(
					aDepartmentId,
					competitionId,
					null,
					null,
					null,
					null,
					null,
					null);
			Long saleRegistrationCount = saleRegistrationDAO.getSaleRegistrationCount(
					aDepartmentId,
					competitionId,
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
			Map<String, Long> carLineCountSaleRegistrationCountMap = saleRegistrationDAO.getCarLineCodeSaleRegistrationCountMap(competitionId);
			Map<String, Long> customerCategoryCodeSaleRegistrationCountMap = saleRegistrationDAO.getCustomerCategoryCodeSaleRegistrationCountMap(
					competitionId);

			BCiCommunitySaleRegistrationCompetitionStatisticsReportItemOTO communitySaleRegistrationCompetitionStatisticsReportItemOTO = reportTOHelper.fillCommunitySaleRegistrationCompetitionStatisticsReportItemOTO(
					new BCcgdCommunitySaleRegistrationCompetitionStatisticsReportItemOTO(),
					e,
					availableSaleRegistrationCount,
					salesmanCount,
					saleRegistrationCount,
					carLineCountSaleRegistrationCountMap,
					customerCategoryCodeSaleRegistrationCountMap);

			return communitySaleRegistrationCompetitionStatisticsReportItemOTO;
		}).collect(Collectors.toList());

		return competitionStatisticsReportList;
	}
}
