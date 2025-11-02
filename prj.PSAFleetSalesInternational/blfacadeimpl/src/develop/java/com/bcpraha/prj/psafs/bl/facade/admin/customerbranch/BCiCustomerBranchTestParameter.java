package com.bcpraha.prj.psafs.bl.facade.admin.customerbranch;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiCustomerBranchTestParameter}
 * </p>
 * <p>
 * Description: Customer branch test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 18/04/2021 12:58
 */
public interface BCiCustomerBranchTestParameter
		extends BCiCommonTestParameter, BCiExpectedExceptionsProvider<BCiCustomerBranchExpectedExceptions> {

	/**
	 * @return Customer branch id
	 */
	BCcDataId getCustomerBranchId();

	/**
	 * @return Customer branch name
	 */
	String getNewCustomerBranchName();

	/**
	 * @return Customer branch code
	 */
	String getNewCustomerBranchCode();

	/**
	 * @return Customer branch external code
	 */
	String getNewCustomerBranchExternalCode();

	/**
	 * @return Customer branch "is active" flag
	 */
	boolean getNewActive();

	/**
	 * @return Customer branch name
	 */
	String getCustomerBranchName();

	/**
	 * @return Customer branch code
	 */
	String getCustomerBranchCode();

	/**
	 * @return Customer branch external code
	 */
	String getCustomerBranchExternalCode();

	/**
	 * @return Customer branch "is active" flag
	 */
	boolean getActive();

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return expected number of found Customer branches
	 */
	int getExpectedCustomerBranchCount();
}
