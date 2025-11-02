package com.bcpraha.prj.psafs.bl.facade.dealer;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcDealerTestParameter}
 * </p>
 * <p>
 * Description: Dealer test parameter implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 6.2.2013 23:34:22
 * @version $Rev$
 */
public class BCcDealerTestParameter implements BCiDealerTestParameter {

	private final BCcDataId dealerId;
	private final String dealerSearchPattern;
	private final Integer expectedDealerCount;
	private final BCiDealerExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcDealerTestParameter}
	 *  @param aDealerId Identifier of the user
	 * @param aDealerSearchPattern Dealer search pattern
	 * @param aExpectedDealerCount Expected number of found dealers
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcDealerTestParameter(
			BCcDataId aDealerId,
			String aDealerSearchPattern,
			Integer aExpectedDealerCount,
			BCiDealerExpectedExceptions aExpectedExceptions) {

		super();
		this.dealerId = aDealerId;
		this.dealerSearchPattern = aDealerSearchPattern;
		this.expectedDealerCount = aExpectedDealerCount;
		this.expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getDealerId() {
		return this.dealerId;
	}

	@Override
	public String getDealerSearchPattern() {
		return this.dealerSearchPattern;
	}

	@Override
	public Integer getExpectedDealerCount() {
		return this.expectedDealerCount;
	}

	@Override
	public BCiDealerExpectedExceptions getExpectedExceptions() {
		return this.expectedExceptions;
	}

}
