package com.bcpraha.prj.psafs.bl.facade.dealer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiDealerPersonTestParameter}
 * </p>
 * <p>
 * Description: Dealer person test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @date 27. 11. 2013 9:49:45
 * @version $Rev$
 *
 */
public interface BCiDealerPersonTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * Gets identifier of the dealer's person
	 * 
	 * @return identifier of the dealer's person
	 */
	BCcDataId getDealerPersonId();

	/**
	 * Gets identifier of the dealer to test
	 *
	 * @return identifier of the dealer to test
	 */
	BCcDataId getDealerId();

	/**
	 * Gets expected number of found dealer persons
	 *
	 * @return expected number of found dealers
	 */
	Integer getExpectedDealerPersonCount();

}
