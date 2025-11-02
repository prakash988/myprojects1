package com.bcpraha.prj.sdsc.bl.facade.competition.ranking;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiSalesmanRankingListReportDataOTO;

/**
 * <p>
 * Title: {@link BCiRankingTOResolver}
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
 * @date 2/6/2019 8:02 AM
 */
public interface BCiRankingTOResolver {

	/**
	 * Resolve the salesman ranking list report data
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @return the salesman ranking list report data
	 */
	BCiSalesmanRankingListReportDataOTO resolveSalesmanRankingListReportData(BCcDataId aCompetitionId);
}
