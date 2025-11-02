package com.bcpraha.prj.sdsc.dal.dao.competition;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryType;
import com.bcpraha.prj.sdsc.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionOverviewEO;

/**
 * <p>
 * Title: {@link BCiCompetitionDAO}
 * </p>
 * <p>
 * Description: The competition DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.08.2017 15:52
 */
public interface BCiCompetitionDAO extends BCiCommonDAO {

	/**
	 * Gets the competition
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @param aLockMode the lock mode
	 * @return the competition
	 */
	BCcCompetitionEO getCompetition(BCcDataId aCompetitionId, LockMode aLockMode);

	/**
	 * Gets the competition
	 *
	 * @param <T> the competition type
	 * @param aCompetitionClass the competition class
	 * @param aCompetitionId the identifier of the competition
	 * @param aLockMode the lock mode
	 * @return the competition
	 */
	<T extends BCcCompetitionEO> T getCompetition(Class<T> aCompetitionClass, BCcDataId aCompetitionId, LockMode aLockMode);

	/**
	 * Finds the competition according to the competition code
	 *
	 * @param aCompetitionCode the code of the competition
	 * @return the competition or <code>null</code>
	 */
	BCcCompetitionEO findCompetition(String aCompetitionCode);

	/**
	 * Finds the competition according to the competition code
	 *
	 * @param <T> the competition type
	 * @param aCompetitionClass the competition class
	 * @param aCompetitionCode the code of the competition
	 * @return the competition or <code>null</code>
	 */
	<T extends BCcCompetitionEO> T findCompetition(Class<T> aCompetitionClass, String aCompetitionCode);

	/**
	 * Gets list of competitions
	 *
	 * @param aDepartmentId the department id
	 * @param aEvaluationSinceStartDate evaluation since start date
	 * @param aEvaluationSinceEndDate evaluation since end date
	 * @param aEvaluationUntilStartDate evaluation until start date
	 * @param aEvaluationUntilEndDate evaluation until end date
	 * @param aDisplaySinceStartDate display since start date
	 * @param aDisplaySinceEndDate display since end date
	 * @param aDisplayUntilStartDate display until start date
	 * @param aDisplayUntilEndDate display until end date
	 * @param aCompetitionGroupType competition group type
	 * @param aCompetitionType competition type
	 * @param aLotteryType lottery type
	 * @param aExcludedCompetitionIdCollection excluded competition id list
	 * @return competition list
	 */
	List<BCcCompetitionEO> getCompetitionList(
			BCcDataId aDepartmentId,
			Date aEvaluationSinceStartDate,
			Date aEvaluationSinceEndDate,
			Date aEvaluationUntilStartDate,
			Date aEvaluationUntilEndDate,
			Date aDisplaySinceStartDate,
			Date aDisplaySinceEndDate,
			Date aDisplayUntilStartDate,
			Date aDisplayUntilEndDate,
			BCnCompetitionGroupType aCompetitionGroupType,
			BCnCompetitionType aCompetitionType,
			BCnLotteryType aLotteryType,
			Collection<BCcDataId> aExcludedCompetitionIdCollection);

	/**
	 * Gets competition overview list
	 *
	 * @param aDepartmentId department id
	 * @param aDisplaySinceStartDate display since start date
	 * @param aDisplaySinceEndDate display since end date
	 * @param aDisplayUntilStartDate display until start date
	 * @param aDisplayUntilEndDate display until end date
	 * @param aCompetitionGroupType competition group type
	 * @param aCompetitionType competition type
	 * @return competition overview list
	 */
	List<BCcCompetitionOverviewEO> getCompetitionOverviewList(
			BCcDataId aDepartmentId, Date aDisplaySinceStartDate,
			Date aDisplaySinceEndDate,
			Date aDisplayUntilStartDate,
			Date aDisplayUntilEndDate,
			BCnCompetitionGroupType aCompetitionGroupType,
			BCnCompetitionType aCompetitionType);

	/**
	 * Gets the competition overview
	 *
	 * @param aCompetitionOverviewId the identifier of the competition overview
	 * @param aLockMode the lock mode
	 * @return the competition overview
	 */
	BCcCompetitionOverviewEO getCompetitionOverview(BCcDataId aCompetitionOverviewId, LockMode aLockMode);
}
