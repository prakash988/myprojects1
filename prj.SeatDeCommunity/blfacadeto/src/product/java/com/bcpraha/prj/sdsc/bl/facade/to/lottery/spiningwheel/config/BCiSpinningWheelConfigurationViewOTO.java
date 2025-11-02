package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config;

import java.util.Date;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiSpinningWheelConfigurationViewOTO}
 * </p>
 * <p>
 * Description: Spinning wheel configuration view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.07.2024 13:53
 */
@PlTO
public interface BCiSpinningWheelConfigurationViewOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the competition
	 */
	@NotNull
	BCcDataId getCompetitionId();

	/**
	 * @return competition name
	 */
	@NotNull
	String getCompetitionName();

	/**
	 * @return display since
	 */
	@NotNull
	Date getDisplaySince();

	/**
	 * @return display until
	 */
	@NotNull
	Date getDisplayUntil();

	/* Action permissions */

	/**
	 * @return view spinning wheel period list permission level
	 */
	@NotNull
	BCnPermissionLevel getViewSpinningWheelPeriodListPermissionLevel();

	/**
	 * @return view lottery restriction list permission level
	 */
	@NotNull
	BCnPermissionLevel getViewLotteryRestrictionListPermissionLevel();
}
