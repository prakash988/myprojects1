package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;

/**
 * <p>
 * Title: {@link BCiQueryProtocolChangesOfCustomerForDealerTestParameter}
 * </p>
 * <p>
 * Description: Query Protocol Changes Of Customer For Dealer Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 21.02.2022 15:15
 */
public interface BCiQueryProtocolChangesOfCustomerForDealerTestParameter {

	/**
	 * @return the user identification
	 */
	String getUserIdent();

	/**
	 * @return dealer RRDI7 code
	 */
	String getDealerRrdi7Code();

	/**
	 * @return Fleet Sales customer code
	 */
	String getCustomerCode();

	/**
	 * @return customer national ID
	 */
	String getCustomerNationalIdent();

	/**
	 * @return country code
	 */
	String getMarketCode();

	/**
	 * @return PSA brand
	 */
	BCnStellantisBrand getBrand();

	/**
	 * @return expected number of returned PMS protocol change data
	 */
	int getExpectedProtocolChangeDataCount();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedException();
}
