package com.bcpraha.prj.psafs.bl.facade.admin.salesarea;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;

/**
 * <p>
 * Title: {@link BCiSalesAreaTestParameter}
 * </p>
 * <p>
 * Description: Sales Area Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 25/06/2021 20:07
 */
public interface BCiSalesAreaTestParameter extends BCiCommonTestParameter, BCiExpectedExceptionsProvider<BCiSalesAreaExpectedExceptions> {

	/**
	 * @return sales area id
	 */
	BCcDataId getSalesAreaId();

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return mandant id
	 */
	BCcDataId getMandantId();

	/**
	 * @return sales area type
	 */
	BCnSalesAreaType getSalesAreaType();

	/**
	 * @return responsible user id
	 */
	BCcDataId getResponsibleUserId();

	/**
	 * @return is default
	 */
	Boolean getIsDefault();

	/**
	 * @return expected number of found sales areas
	 */
	int getExpectedSalesAreaCount();

	/**
	 * @return expected number of found available responsible users (for the given market)
	 */
	int getExpectedAvailableResponsibleUserCount();

	/**
	 * @return expected number of found available dealer (slave) sales areas
	 */
	int getExpectedAvailableDealerSalesAreaCount();

	/**
	 * @return a user pattern to search by
	 */
	String getUserSearchPattern();

	/**
	 * @return if the returned available mandant list is empty or not
	 */
	boolean isAvailableMandantListEmpty();
}
