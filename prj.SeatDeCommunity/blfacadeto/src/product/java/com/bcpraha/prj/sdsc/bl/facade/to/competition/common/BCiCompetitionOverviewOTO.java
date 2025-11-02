package com.bcpraha.prj.sdsc.bl.facade.to.competition.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionOverviewType;

/**
 * <p>
 * Title: {@link BCiCompetitionOverviewOTO}
 * </p>
 * <p>
 * Description: Competition overview OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.02.2019 12:32
 */
@PlTO
public interface BCiCompetitionOverviewOTO extends BCiOutputDataObject {

	/**
	 * @return competition overview id (competitionShortcutId)
	 */
	BCcDataId getCompetitionOverviewId();

	/**
	 * Gets the name of the overview
	 *
	 * @return the name of the overview
	 */
	String getCompetitionOverviewName();

	/**
	 * @return overview type
	 */
	BCnCompetitionOverviewType getOverviewType();

	/**
	 * Gets identifier of the competition
	 *
	 * @return identifier of the competition
	 */
	BCcDataId getCompetitionId();

	/**
	 * Gets name of the competition
	 *
	 * @return name of the competition
	 */
	String getCompetitionName();

	/**
	 * Gets code of the competition
	 *
	 * @return code of the competition
	 */
	String getCompetitionCode();

	/**
	 * @return show dealer agreement warning
	 */
	boolean isDealerAgreementWarning();

	/* Salesman status data */

	/**
	 * Gets position of the salesman in the competition
	 *
	 * @return position of the salesman in the competition
	 */
	Integer getPosition();

	/**
	 * @return <code>true</code> if the salesman is among the winners
	 */
	boolean isWinner();

	/**
	 * Gets number of sales which are registered with the competition
	 *
	 * @return number of sales which are registered with the competition
	 */
	Integer getSalesCount();

	/**
	 * Gets number of points
	 *
	 * @return number of points
	 */
	Integer getPoints();

	/**
	 * Gets number of coins
	 *
	 * @return number of coins
	 */
	Integer getCoins();

	/**
	 * Gets number of remaining coins
	 *
	 * @return number of remaining coins
	 */
	Integer getRemainingCoins();

	/**
	 * Gets number of remaining points to reach the last winner position
	 *
	 * @return number of remaining points to reach the last winner position
	 */
	Integer getRemainingPointsToWin();

	/**
	 * Gets the label for the {@link #getRemainingPointsToWin()} field
	 *
	 * @return the label
	 */
	String getRemainingPointsToWinLabel();

	/* Permissions */

	/**
	 * @return competition viewing permission level
	 */
	BCnPermissionLevel getCompetitionViewingPermissionLevel();

	/**
	 * @return competition viewing permission level
	 */
	BCnPermissionLevel getSalesmanStatusViewingPermissionLevel();

}
