package com.bcpraha.prj.sdsc.bl.common.to.lottery.spinningwheel.config;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSpinningWheelPeriodState;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPeriodItemOTO}
 * </p>
 * <p>
 * Description: Spinning wheel period item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.07.2024 14:11
 */
@PlTO(idProperty = "spinningWheelPeriodId")
@BlTO
public interface BCiSpinningWheelPeriodItemOTO extends BCiOutputDataObject {

	/**
	 * @return Identifier of the spinning wheel period
	 */
	BCcDataId getSpinningWheelPeriodId();

	/**
	 * @return is spinning wheel state
	 */
	BCnSpinningWheelPeriodState getState();

	/**
	 * @return period name
	 */
	String getPeriodName();

	/**
	 * @return title
	 */
	String getTitle();

	/**
	 * @return subtitle
	 */
	String getSubtitle();

	/**
	 * @return description
	 */
	String getDescription();

	/**
	 * @return the start date of the lottery period
	 */
	Date getValidSince();

	/**
	 * @return the end date of the lottery period
	 */
	Date getValidUntil();
}
