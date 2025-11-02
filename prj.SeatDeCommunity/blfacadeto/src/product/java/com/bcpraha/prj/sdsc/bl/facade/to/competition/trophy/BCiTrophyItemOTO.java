package com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy;

import java.math.BigDecimal;
import java.util.List;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyAwardType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyState;
import com.bcpraha.prj.sdsc.bl.common.to.competition.trophy.BCiTrophyFieldItemOTO;

/**
 * <p>
 * Title: {@link BCiTrophyItemOTO}
 * </p>
 * <p>
 * Description: Salesman trophy item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.05.2019 9:15
 */
@PlTO(idProperty = "trophyStepId")
public interface BCiTrophyItemOTO extends BCiTrophyInfoOTO {

	/**
	 * @return competition name
	 */
	String getCompetitionName();

	/**
	 * Gets trophy state
	 *
	 * @return trophy state
	 */
	BCnTrophyState getTrophyState();

	/**
	 * Gets trophy award type list
	 *
	 * @return trophy award type list
	 */
	List<BCnTrophyAwardType> getTrophyAwardTypeList();

	/**
	 * Gets count of points. Can be <code>null</code> if there is no exact specification of the points
	 *
	 * @return count of points
	 */
	Integer getPoints();

	/**
	 * Gets count of coins. Can be <code>null</code> if there is no exact specification of the coins
	 *
	 * @return count of coins
	 */
	Integer getCoins();

	/**
	 * Gets bonus in EUR. Can be <code>null</code> if the bonus is not specified
	 *
	 * @return bonus in EUR
	 */
	BigDecimal getBonus();

	/**
	 * Gets trophy caption
	 *
	 * @return trophy caption
	 */
	String getDescription();

	/**
	 * @return award field list
	 */
	List<BCiTrophyFieldItemOTO> getAwardFieldList();

	/**
	 * @return field list
	 */
	List<BCiTrophyFieldItemOTO> getFieldList();

	/* Permissions */

	/**
	 * @return competition viewing permission level
	 */
	BCnPermissionLevel getCompetitionInformationViewingPermissionLevel();

}
