package com.bcpraha.prj.sdsc.bl.common.to.lottery.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionType;

/**
 * <p>
 * Title: {@link BCiLotteryRestrictionItemOTO}
 * </p>
 * <p>
 * Description: Lottery restriction id
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 11:44
 */
@PlTO(idProperty = "lotteryRestrictionId")
@BlTO
public interface BCiLotteryRestrictionItemOTO extends BCiOutputDataObject {

	/**
	 * @return lottery restriction id
	 */
	BCcDataId getLotteryRestrictionId();

	/**
	 * @return restriction type
	 */
	BCnLotteryRestrictionType getRestrictionType();

	/**
	 * @return restriction mode
	 */
	BCnLotteryRestrictionMode getRestrictionMode();

	/**
	 * @return first name
	 */
	String getFirstName();

	/**
	 * @return last name
	 */
	String getLastName();

	/**
	 * @return title
	 */
	String getLotteryPeriodTitle();

	/**
	 * @return prize category name
	 */
	String getPrizeCategoryName();
}
