package com.bcpraha.prj.psafs.bl.facade.admin.kamdistrict;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiKamDistrictTestParameter}
 * </p>
 * <p>
 * Description: KAM district test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 23/12/2020 11:47
 */
public interface BCiKamDistrictTestParameter
		extends BCiCommonTestParameter, BCiExpectedExceptionsProvider<BCiKamDistrictExpectedExceptions> {

	/**
	 * @return KAM district id
	 */
	BCcDataId getKamDistrictId();

	/**
	 * @return KAM district name
	 */
	String getKamDistrictName();

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return responsible user id
	 */
	BCcDataId getResponsibleUserId();

	/**
	 * @return expected number of found KAM districts
	 */
	int getExpectedKamDistrictCount();

	/**
	 * @return expected number of found available responsible users (for the given market)
	 */
	int getExpectedAvailableResponsibleUserCount();

	/**
	 * @return a user pattern to search by
	 */
	String getUserSearchPattern();

}
