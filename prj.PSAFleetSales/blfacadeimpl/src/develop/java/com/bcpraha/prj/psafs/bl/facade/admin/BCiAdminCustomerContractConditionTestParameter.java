package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiAdminCustomerContractConditionTestParameter}
 * </p>
 * <p>
 * Description: Admin customer contract condition test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/13/2019 5:21 PM
 */
public interface BCiAdminCustomerContractConditionTestParameter extends BCiExpectedExceptionsProvider<BCiAdminCustomerContractConditionExpectedExceptions> {

	/**
	 * @return customer contract condition id
	 */
	BCcDataId getCustomerContractConditionId();

	/**
	 * @return expected customer contract condition count
	 */
	Integer getExpectedCustomerContractConditionCount();

	/**
	 * @return expected count of found periods that have to be split.
	 */
	Integer getExpectedPeriodsToSplitCount();

	/**
	 * @return <code>true</code> to enable conditions import test
	 */
	boolean testImportConditions();

	/**
	 * @return condition source file name (without suffix)
	 */
	String getImportConditionFileName();
}
