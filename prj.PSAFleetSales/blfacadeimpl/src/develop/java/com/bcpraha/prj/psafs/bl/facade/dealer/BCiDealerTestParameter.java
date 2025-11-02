package com.bcpraha.prj.psafs.bl.facade.dealer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiDealerTestParameter}
 * </p>
 * <p>
 * Description: Dealer test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 6.2.2013 23:32:26
 * @version $Rev$
 */
public interface BCiDealerTestParameter extends BCiExpectedExceptionsProvider<BCiDealerExpectedExceptions> {

	/**
	 * Gets identifier of the dealer to test
	 * 
	 * @return identifier of the dealer to test
	 */
	BCcDataId getDealerId();

	/**
	 * Gets dealer search pattern
	 * 
	 * @return dealer search pattern
	 */
	String getDealerSearchPattern();

	/**
	 * Gets expected number of found dealers
	 * 
	 * @return expected number of found dealers
	 */
	Integer getExpectedDealerCount();

	/**
	 * Gets expected number of found dealer persons
	 * 
	 * @return expected number of found dealers
	 */
	Integer getExpectedDealerPersonCount();

	/**
	 * Gets the list of identifiers of the expected linked dealer
	 * 
	 * @return the list of identifiers of the expected linked dealer
	 */
	BCcDataId[] getExpectedLinkedDealerIds();

}
