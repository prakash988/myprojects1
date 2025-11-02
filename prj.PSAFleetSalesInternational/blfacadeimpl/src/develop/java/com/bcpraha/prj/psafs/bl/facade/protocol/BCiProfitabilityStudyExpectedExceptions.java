package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiProfitabilityStudyExpectedExceptions}
 * </p>
 * <p>
 * Description: profitability study expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/1/2021 10:42 AM
 */
public interface BCiProfitabilityStudyExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected manual creation exception
	 */
	Class<?> getExpectedProfitabilityStudyManualCreationException();

	/**
	 * @return expected automatic creation exception
	 */
	Class<?> getExpectedProfitabilityStudyAutomaticCreationException();

	/**
	 * @return expected profitability study data update scheduling exception
	 */
	Class<?> getExpectedProfitabilityStudyDataUpdateSchedulingException();

	/**
	 * @return expected profitability study message list viewing exception
	 */
	Class<?> getExpectedProfitabilityStudyMessageListViewingException();
}
