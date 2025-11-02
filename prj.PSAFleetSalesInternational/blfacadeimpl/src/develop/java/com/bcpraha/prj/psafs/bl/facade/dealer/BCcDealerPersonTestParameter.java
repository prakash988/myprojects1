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
 * @version $Rev$
 * @date 27. 11. 2013 9:53:25
 */
public class BCcDealerPersonTestParameter implements BCiDealerPersonTestParameter {

	private final BCcDataId dealerPersonId;
	private final BCcDataId dealerId;
	private final Integer expectedDealerPersonCount;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcDealerTestParameter}
	 *
	 * @param aDealerPersonId Identifier of the dealer's person
	 * @param aDealerId Identifier of the dealer
	 * @param aExpectedDealerPersonCount Expected number of found dealer persons
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcDealerPersonTestParameter(
			BCcDataId aDealerPersonId,
			BCcDataId aDealerId, Integer aExpectedDealerPersonCount,
			BCiExpectedExceptions aExpectedExceptions) {

		super();
		this.dealerPersonId = aDealerPersonId;
		this.dealerId = aDealerId;
		this.expectedDealerPersonCount = aExpectedDealerPersonCount;
		this.expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getDealerPersonId() {
		return this.dealerPersonId;
	}

	@Override
	public BCcDataId getDealerId() {
		return this.dealerId;
	}

	@Override
	public Integer getExpectedDealerPersonCount() {
		return this.expectedDealerPersonCount;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return this.expectedExceptions;
	}
}
