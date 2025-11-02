package com.bcpraha.prj.psafs.bl.facade.dealer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcDealerPersonTestParameter}
 * </p>
 * <p>
 * Description: Dealer person test parameter implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 27. 11. 2013 9:53:25
 * @version $Rev$
 */
public class BCcDealerPersonTestParameter implements BCiDealerPersonTestParameter {

	private final BCcDataId dealerPersonId;
	private final boolean expectedIsDealerPersonReferenced;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcDealerTestParameter}
	 * 
	 * @param aDealerPersonId Identifier of the dealer's person
	 * @param aExpectedIsDealerPersonReferenced Expected information whether the dealer person is
	 *        referenced or not
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcDealerPersonTestParameter(
			BCcDataId aDealerPersonId,
			boolean aExpectedIsDealerPersonReferenced,
			BCiExpectedExceptions aExpectedExceptions) {

		super();
		this.dealerPersonId = aDealerPersonId;
		this.expectedIsDealerPersonReferenced = aExpectedIsDealerPersonReferenced;
		this.expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getDealerPersonId() {
		return this.dealerPersonId;
	}

	@Override
	public boolean getExpectedIsDealerPersonReferenced() {
		return this.expectedIsDealerPersonReferenced;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return this.expectedExceptions;
	}
}
