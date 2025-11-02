package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;

/**
 * <p>
 * Title: {@link BCcQueryProtocolChangesOfCustomerForDealerTestParameter}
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
 * @date 23.02.2022 15:45
 */
public class BCcQueryProtocolChangesOfCustomerForDealerTestParameter implements BCiQueryProtocolChangesOfCustomerForDealerTestParameter {

	private final String userIdent;
	private final String dealerRrdi7Code;
	private final String customerCode;
	private final String customerNationalIdent;
	private final String marketCode;
	private final BCnStellantisBrand brand;
	private final int expectedProtocolChangeDataCount;
	private final Class<?> expectedException;

	/**
	 * @param aUserIdent the identification of the user
	 * @param aDealerRrdi7Code dealer RRDI7 code
	 * @param aCustomerCode FleetSales customer code
	 * @param aCustomerNationalIdent customer national ID
	 * @param aMarketCode country code
	 * @param aBrand PSA brand
	 * @param aExpectedProtocolChangeDataCount expected protocol change data count
	 * @param aExpectedException e
	 */
	public BCcQueryProtocolChangesOfCustomerForDealerTestParameter(
			String aUserIdent,
			String aDealerRrdi7Code,
			String aCustomerCode,
			String aCustomerNationalIdent,
			String aMarketCode,
			BCnStellantisBrand aBrand,
			int aExpectedProtocolChangeDataCount,
			Class<?> aExpectedException) {
		userIdent = aUserIdent;
		dealerRrdi7Code = aDealerRrdi7Code;
		customerCode = aCustomerCode;
		customerNationalIdent = aCustomerNationalIdent;
		marketCode = aMarketCode;
		brand = aBrand;
		expectedProtocolChangeDataCount = aExpectedProtocolChangeDataCount;
		expectedException = aExpectedException;
	}

	@Override
	public String getUserIdent() {
		return userIdent;
	}

	@Override
	public String getDealerRrdi7Code() {
		return dealerRrdi7Code;
	}

	@Override
	public String getCustomerCode() {
		return customerCode;
	}

	@Override
	public String getCustomerNationalIdent() {
		return customerNationalIdent;
	}

	@Override
	public String getMarketCode() {
		return marketCode;
	}

	@Override
	public BCnStellantisBrand getBrand() {
		return brand;
	}

	@Override
	public int getExpectedProtocolChangeDataCount() {
		return expectedProtocolChangeDataCount;
	}

	@Override
	public Class<?> getExpectedException() {
		return expectedException;
	}
}
