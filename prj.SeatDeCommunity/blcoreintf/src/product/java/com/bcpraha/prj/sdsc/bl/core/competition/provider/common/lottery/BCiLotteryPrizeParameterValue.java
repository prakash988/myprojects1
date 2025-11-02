package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiLotteryPrizeParameterValue}
 * </p>
 * <p>
 * Description: Lottery prize parameter value
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.01.2018 10:39
 */
public interface BCiLotteryPrizeParameterValue {

	/**
	 * @return identifier of the slot machine prize parameter
	 */
	BCcDataId getLotteryPrizeParameterDefinitionId();

	/**
	 * @return identifier of the prize parameter definition option id
	 */
	BCcDataId getLotteryPrizeParameterDefinitionOptionId();

	/**
	 * @return value
	 */
	String getValue();

}
