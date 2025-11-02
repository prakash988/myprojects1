package com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiSalesmanRankingReportItemOTO;

/**
 * <p>
 * Title: {@link BCiSalesmanRankingListReportDataOTO}
 * </p>
 * <p>
 * Description: The salesman ranking list report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 01.02.2019 13:38
 */
public interface BCiSalesmanRankingListReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return the competition name
	 */
	String getCompetitionName();

	/**
	 * @return the list of salesman ranking report items
	 */
	List<BCiSalesmanRankingReportItemOTO> getSalesmanRankingReportItemList();
}
