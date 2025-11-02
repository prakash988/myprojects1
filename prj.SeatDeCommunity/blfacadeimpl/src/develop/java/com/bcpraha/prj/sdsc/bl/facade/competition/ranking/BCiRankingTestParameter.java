package com.bcpraha.prj.sdsc.bl.facade.competition.ranking;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

/**
 * <p>
 * Title: {@link BCiRankingTestParameter}
 * </p>
 * <p>
 * Description: Parameters for the test case.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 12/19/2018 11:33 AM
 */
public interface BCiRankingTestParameter extends BCiCommonTestParameter {

	/**
	 * @return Competition Id.
	 */
	BCcDataId getCompetitionId();

	/**
	 * @return Salesman Id.
	 */
	BCcDataId getSalesmanGroupDefinitionId();

	/**
	 * @return number of items returned from the browse view.
	 */
	Integer getExpectedSalesmanRankingItemCount();

	/**
	 * @return number of items expected.
	 */
	Integer getExpectedDistrictRankingBrowseViewCount();

	/**
	 * @return expected number of items.
	 */
	Integer getExpectedRegionRankingBrowseViewCount();

	/**
	 * @return expected widget list.
	 */
	List<BCnWidgetType> getExpectedRankingWidgetList();

	/**
	 * @return Expected exceptions.
	 */
	BCiRankingExpectedExceptions getExpectedExceptions();

}
