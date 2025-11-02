package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;

/**
 * <p>
 * Title: {@link BCiAdminCustomerInterestTestParameter}
 * </p>
 * <p>
 * Description: Admin customer interest test parameter.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date Aug 25, 2014 1:08:57 PM
 * @version $Rev$
 */
public interface BCiAdminCustomerInterestTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * @return expected customer interest count
	 */
	Integer getExpectedCustomerInterestCount();

	/**
	 * @return customer interest ID
	 */
	BCcDataId getCustomerInterestId();

	/**
	 * @return customer interest ID for modification testing
	 */
	BCcDataId getCustomerInterestIdForModification();

	/**
	 * @return customer interest group ID
	 */
	BCcDataId getCustomerInterestGroupId();

	/**
	 * @return customer interest type
	 */
	BCnCustomerInterestType getCustomerInterestType();

	/**
	 * @return expected customer interest group count
	 */
	Integer getExpectedCustomerInterestGroupCount();
}
