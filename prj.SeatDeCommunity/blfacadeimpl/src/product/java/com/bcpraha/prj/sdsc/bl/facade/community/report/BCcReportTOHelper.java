package com.bcpraha.prj.sdsc.bl.facade.community.report;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCiCommunityForumTopicArticleDetailStatisticsReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCiCommunityForumTopicArticleStatisticsReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCiCommunityForumTopicStatisticsReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCiCommunitySaleRegistrationCompetitionStatisticsReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCiCommunitySalesmanStatisticsReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCiCommunityStatisticsReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCigdCommunityForumTopicArticleDetailStatisticsReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCigdCommunitySaleRegistrationCompetitionStatisticsReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCigdCommunitySalesmanStatisticsReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCigdCommunityStatisticsReportDataOTO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;

/**
 * <p>
 * Title: {@link BCcReportTOHelper}
 * </p>
 * <p>
 * Description: Report TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.10.2017 8:57
 */
@Service
public class BCcReportTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiCommunityStatisticsReportDataOTO}
	 *
	 * @param aCommunityStatisticsReportDataOTO TO to fill
	 * @param aStartDate start date
	 * @param aEndDate end date
	 * @param aCommunityStatisticsForumTopicReport report data
	 * @param aCommunityForumTopicArticleStatisticsReportList report data
	 * @param aSalesmanStatisticsReportDataOTO report data
	 * @param aSaleRegistrationCompetitionStatisticsReport report data
	 * @return Filled TO
	 */
	public BCigdCommunityStatisticsReportDataOTO fillCommunityStatisticsReportDataOTO(
			BCigdCommunityStatisticsReportDataOTO aCommunityStatisticsReportDataOTO,
			Date aStartDate,
			Date aEndDate,
			List<BCiCommunityForumTopicStatisticsReportItemOTO> aCommunityStatisticsForumTopicReport,
			List<BCiCommunityForumTopicArticleStatisticsReportItemOTO> aCommunityForumTopicArticleStatisticsReportList,
			BCiCommunitySalesmanStatisticsReportDataOTO aSalesmanStatisticsReportDataOTO,
			List<BCiCommunitySaleRegistrationCompetitionStatisticsReportItemOTO> aSaleRegistrationCompetitionStatisticsReport) {

		aCommunityStatisticsReportDataOTO.setStartDate(aStartDate);
		aCommunityStatisticsReportDataOTO.setEndDate(aEndDate);
		aCommunityStatisticsReportDataOTO.setForumTopicReportItemList(aCommunityStatisticsForumTopicReport);
		aCommunityStatisticsReportDataOTO.setForumTopicArticleItemList(aCommunityForumTopicArticleStatisticsReportList);
		aCommunityStatisticsReportDataOTO.setSalesmanStatisticsReportData(aSalesmanStatisticsReportDataOTO);
		aCommunityStatisticsReportDataOTO.setSaleRegistrationCompetitionReportItemList(aSaleRegistrationCompetitionStatisticsReport);

		return aCommunityStatisticsReportDataOTO;
	}

	/**
	 * Fills {@link BCiCommunityForumTopicArticleDetailStatisticsReportItemOTO}
	 *
	 * @param aCommunityForumTopicArticleDetailStatisticsReportItemOTO TO to fill
	 * @param aArticleEO article EO
	 * @return Filled TO
	 */
	public BCigdCommunityForumTopicArticleDetailStatisticsReportItemOTO fillCommunityForumTopicArticleDetailStatisticsReportItemOTO(
			BCigdCommunityForumTopicArticleDetailStatisticsReportItemOTO aCommunityForumTopicArticleDetailStatisticsReportItemOTO,
			BCcArticleEO aArticleEO) {

		aCommunityForumTopicArticleDetailStatisticsReportItemOTO.setArticleTitle(aArticleEO.getArticleTitle());
		aCommunityForumTopicArticleDetailStatisticsReportItemOTO.setArticleLikeCount(aArticleEO.getArticleLikeCollection().size());

		return aCommunityForumTopicArticleDetailStatisticsReportItemOTO;
	}

	/**
	 * Fills {@link BCiCommunitySalesmanStatisticsReportDataOTO}
	 *
	 * @param aCommunitySalesmanStatisticsReportDataOTO TO to fill
	 * @param aAvailableSalesmanCount report data value
	 * @param aSalesmanCount report data value
	 * @param aPrivateSalesmanCount report data value
	 * @param aBusinessSalesmanCount report data value
	 * @param aNewSalesmanCount report data value
	 * @param aMemberDailyLoginCountList report data value
	 * @param aForumTopicVisitCount report data value
	 * @param aMemberForumTopicArticleCount report data value
	 * @param aInternalForumTopicArticleCount report data value
	 * @return Filled TO
	 */
	public BCigdCommunitySalesmanStatisticsReportDataOTO fillCommunitySalesmanStatisticsReportDataOTO(
			BCigdCommunitySalesmanStatisticsReportDataOTO aCommunitySalesmanStatisticsReportDataOTO,
			Long aAvailableSalesmanCount,
			Long aSalesmanCount,
			Long aPrivateSalesmanCount,
			Long aBusinessSalesmanCount,
			Long aNewSalesmanCount,
			List<Long> aMemberDailyLoginCountList,
			Long aForumTopicVisitCount,
			Integer aMemberForumTopicArticleCount,
			Integer aInternalForumTopicArticleCount) {

		aCommunitySalesmanStatisticsReportDataOTO.setAvailableSalesmanCount(aAvailableSalesmanCount);
		aCommunitySalesmanStatisticsReportDataOTO.setSalesmanCount(aSalesmanCount);
		aCommunitySalesmanStatisticsReportDataOTO.setPrivateSalesmanCount(aPrivateSalesmanCount);
		aCommunitySalesmanStatisticsReportDataOTO.setBusinessSalesmanCount(aBusinessSalesmanCount);
		aCommunitySalesmanStatisticsReportDataOTO.setNewSalesmanCount(aNewSalesmanCount);
		aCommunitySalesmanStatisticsReportDataOTO.setMemberDailyLoginCount(aMemberDailyLoginCountList);
		aCommunitySalesmanStatisticsReportDataOTO.setForumTopicVisitCount(aForumTopicVisitCount);
		aCommunitySalesmanStatisticsReportDataOTO.setMemberArticleCount(aMemberForumTopicArticleCount);
		aCommunitySalesmanStatisticsReportDataOTO.setInternalUserArticleCount(aInternalForumTopicArticleCount);

		return aCommunitySalesmanStatisticsReportDataOTO;
	}

	/**
	 * Fills {@link BCiCommunitySaleRegistrationCompetitionStatisticsReportItemOTO}
	 *
	 * @param aCommunitySaleRegistrationCompetitionStatisticsReportItemOTO TO to fill
	 * @param aCompetitionEO competition EO
	 * @param aAvailableSaleRegistrationCount report data value
	 * @param aSalesmanCount report data value
	 * @param aSaleRegistrationCount report data value
	 * @param aCarLineCountSaleRegistrationCountMap report data value
	 * @param aCustomerCategoryCodeSaleRegistrationCountMap report data value
	 * @return Filled TO
	 */
	public BCigdCommunitySaleRegistrationCompetitionStatisticsReportItemOTO fillCommunitySaleRegistrationCompetitionStatisticsReportItemOTO(
			BCigdCommunitySaleRegistrationCompetitionStatisticsReportItemOTO aCommunitySaleRegistrationCompetitionStatisticsReportItemOTO,
			BCcCompetitionEO aCompetitionEO,
			Integer aAvailableSaleRegistrationCount,
			Long aSalesmanCount,
			Long aSaleRegistrationCount,
			Map<String, Long> aCarLineCountSaleRegistrationCountMap,
			Map<String, Long> aCustomerCategoryCodeSaleRegistrationCountMap) {

		BigDecimal saleRegistrationPercentage = BCsCommonUtils.divideIntegersAsPercentage(
				BCsCommonUtils.coalesce(aSaleRegistrationCount, 0).intValue(),
				aAvailableSaleRegistrationCount);

		aCommunitySaleRegistrationCompetitionStatisticsReportItemOTO.setCompetitionName(aCompetitionEO.getCompetitionName());
		aCommunitySaleRegistrationCompetitionStatisticsReportItemOTO.setCustomerCategoryCodeCountMap(
				aCustomerCategoryCodeSaleRegistrationCountMap);
		aCommunitySaleRegistrationCompetitionStatisticsReportItemOTO.setSaleRegistrationCount(aSaleRegistrationCount);
		aCommunitySaleRegistrationCompetitionStatisticsReportItemOTO.setSalesmanCount(aSalesmanCount);
		aCommunitySaleRegistrationCompetitionStatisticsReportItemOTO.setAvailableSaleRegistrationCount(aAvailableSaleRegistrationCount);
		aCommunitySaleRegistrationCompetitionStatisticsReportItemOTO.setSaleRegistrationPercentage(saleRegistrationPercentage);
		aCommunitySaleRegistrationCompetitionStatisticsReportItemOTO.setCarLineCodeCountMap(aCarLineCountSaleRegistrationCountMap);

		return aCommunitySaleRegistrationCompetitionStatisticsReportItemOTO;
	}
}
