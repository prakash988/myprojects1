package com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking;

import java.util.List;

import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiRankingListDataOTO}
 * </p>
 * <p>
 * Description: Ranking list data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.12.2018 15:54
 */
@PlTO
public interface BCiRankingListDataOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the competition
	 */
	BCcDataId getCompetitionId();

	/**
	 * @return the default ranking type
	 */
	BCnRankingType getRankingType();

	/**
	 * @return the identifier of the default salesman group definition
	 */
	BCcDataId getSalesmanGroupDefinitionId();

	/**
	 * @return the list of available ranking types
	 */
	List<BCiLocalizedEnumOTO> getAvailableRankingTypeList();

	/**
	 * @return indicates whether the user can use ranking type filter
	 */
	BCnPermissionLevel getViewRankingTypeFilterPermissionLevel();

	/**
	 * @return indicates whether the user can use salesman group filter
	 */
	BCnPermissionLevel getViewSalesmanGroupDefinitionFilterPermissionLevel();

	/**
	 * @return indicates whether the user can see salesman ranking
	 */
	BCnPermissionLevel getViewSalesmanRankingListPermissionLevel();

	/**
	 * @return indicates whether the user can see district ranking
	 */
	BCnPermissionLevel getViewDistrictRankingListPermissionLevel();

	/**
	 * @return indicates whether the user can see region ranking
	 */
	BCnPermissionLevel getViewRegionRankingListPermissionLevel();

}
