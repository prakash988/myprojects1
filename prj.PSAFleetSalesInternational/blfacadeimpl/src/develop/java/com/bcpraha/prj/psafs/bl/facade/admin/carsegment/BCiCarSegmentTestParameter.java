package com.bcpraha.prj.psafs.bl.facade.admin.carsegment;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiCarSegmentTestParameter}
 * </p>
 * <p>
 * Description: Car segment test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 03/02/2021 10:33
 */
public interface BCiCarSegmentTestParameter extends BCiExpectedExceptionsProvider<BCiCarSegmentExpectedExceptions> {
	/**
	 * @return Car segment id
	 */
	BCcDataId getCarSegmentId();

	/**
	 * @return Market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return Car segment name
	 */
	String getCarSegmentName();

	/**
	 * @return Car segment name
	 */
	String getCarSegmentNewName();

	/**
	 * @return Car segment code
	 */
	String getCarSegmentCode();

	/**
	 * @return Car segment code
	 */
	String getCarSegmentNewCode();

	/**
	 * @return Expected number of found available car segments
	 */
	int getExpectedAvailableCarSegmentCount();
}
