package com.bcpraha.prj.sdsc.bl.core.competition.provider;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionType;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiCompetitionProperties;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCnCompetitionFeature;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiCompetitionProvider}
 * </p>
 * <p>
 * Description: Competition provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2864 $
 * @date 15.1.2011 22:36:48
 */
public interface BCiCompetitionProvider {

	/**
	 * Gets identifier of the competition
	 *
	 * @return identifier of the competition
	 */
	BCcDataId getCompetitionId();

	/**
	 * Gets type of the competition
	 *
	 * @return type of the competition
	 */
	BCnCompetitionType getCompetitionType();

	/**
	 * Gets the list of competition features
	 *
	 * @return the list of competition features
	 */
	List<BCnCompetitionFeature> getCompetitionFeatureList();

	/**
	 * Gets the competition properties
	 *
	 * @return the competition properties
	 */
	BCiCompetitionProperties getCompetitionProperties();

	/**
	 * Indicates whether the competition evaluation is active
	 *
	 * @return <code>true</code> if the competition evaluation is active
	 */
	boolean resolveIsEvaluationActive();

	/**
	 * Indicates whether the competition evaluation ended
	 *
	 * @return <code>true</code> if the competition evaluation is over
	 */
	boolean resolveIsEvaluationOver();

	/**
	 * Indicates whether the competition is accessible for the user
	 *
	 * @param aSessionUser Session
	 * @return <code>true</code> if the competition is accessible for the user
	 */
	boolean resolveIsCompetitionAccessible(BCiSessionUser aSessionUser);

}
