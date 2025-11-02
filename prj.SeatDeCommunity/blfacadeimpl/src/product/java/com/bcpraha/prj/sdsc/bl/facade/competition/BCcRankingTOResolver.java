package com.bcpraha.prj.sdsc.bl.facade.competition;

import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiSalesmanRankingReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.competition.ranking.BCiRankingTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCcgdSalesmanRankingListReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiSalesmanRankingListReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCigdSalesmanRankingListReportDataOTO;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.BCiSalesCompetitionDAO;

/**
 * <p>
 * Title: {@link BCcRankingTOResolver}
 * </p>
 * <p>
 * Description: Ranking TO Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/6/2019 8:13 AM
 */
@Service
public class BCcRankingTOResolver extends BCcCommonTOResolver implements BCiRankingTOResolver {

	@Override
	public BCiSalesmanRankingListReportDataOTO resolveSalesmanRankingListReportData(BCcDataId aCompetitionId) {

		BCiSalesCompetitionDAO salesCompetitionDAO = getDaoManager().getSalesCompetitionDAO();

		BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();

		List<BCiSalesmanRankingReportItemOTO> salesmanRankingReportItemList = salesCompetitionDAO.getSalesmanRankingReportItemList(
				aCompetitionId);

		String competitionName = competitionDAO.getCompetition(aCompetitionId, LockMode.NONE).getCompetitionName();

		BCiSalesmanRankingListReportDataOTO salesmanRankingListReportDataOTO = fillSalesmanRankingListReportDataOTO(
				new BCcgdSalesmanRankingListReportDataOTO(),
				competitionName,
				salesmanRankingReportItemList);

		return salesmanRankingListReportDataOTO;
	}

	private BCiSalesmanRankingListReportDataOTO fillSalesmanRankingListReportDataOTO(
			BCigdSalesmanRankingListReportDataOTO aSalesmanRankingListReportDataOTO,
			String aCompetitionName,
			List<BCiSalesmanRankingReportItemOTO> aSalesmanRankingReportItemList) {
		aSalesmanRankingListReportDataOTO.setCompetitionName(aCompetitionName);
		aSalesmanRankingListReportDataOTO.setSalesmanRankingReportItemList(aSalesmanRankingReportItemList);
		return aSalesmanRankingListReportDataOTO;
	}

}
