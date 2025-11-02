package com.bcpraha.prj.sdsc.bl.core.competition.provider.common;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcCompetitionRanking}
 * </p>
 * <p>
 * Description: Competition ranking data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 21.2.2013 21:23:54
 * @version $Rev: 2672 $
 */
public class BCcCompetitionRanking implements BCiCompetitionRanking {

	private final BCcDataId dataId;
	private final Integer position;
	private final Integer points;

	/**
	 * Constructs {@link BCcCompetitionRanking}
	 * 
	 * @param aDataId Identifier for the data
	 * @param aPosition Position
	 * @param aPoints Number of points
	 */
	public BCcCompetitionRanking(BCcDataId aDataId, Integer aPosition, Integer aPoints) {
		super();
		dataId = aDataId;
		position = aPosition;
		points = aPoints;
	}

	@Override
	public BCcDataId getDataId() {
		return dataId;
	}

	@Override
	public Integer getPosition() {
		return position;
	}

	@Override
	public Integer getPoints() {
		return points;
	}

}
