package com.bcpraha.prj.sdsc.bl.core.competition.provider.common;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiCompetitionRanking}
 * </p>
 * <p>
 * Description: Competition ranking
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 21.2.2013 20:46:48
 * @version $Rev: 2035 $
 */
public interface BCiCompetitionRanking {

	/**
	 * Gets identifier of the data
	 * 
	 * @return identifier of the data
	 */
	BCcDataId getDataId();

	/**
	 * Gets position
	 * 
	 * @return position
	 */
	Integer getPosition();

	/**
	 * Gets number of points
	 * 
	 * @return number of points
	 */
	Integer getPoints();

}
