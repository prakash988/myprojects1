package com.bcpraha.prj.psafs.bl.facade.sales;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcSalesTestParameter}
 * </p>
 * <p>
 * Description: Sales test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.03.2021 12:52
 */
public class BCcSalesTestParameter implements BCiSalesTestParameter {

	private final BCcDataId saleId;
	private final BCiSalesExpectedExceptions expectedExceptions;

	/**
	 * @param aSaleId sale id
	 * @param aExpectedExceptions exceptions
	 */
	public BCcSalesTestParameter(
			BCcDataId aSaleId,
			BCiSalesExpectedExceptions aExpectedExceptions) {

		saleId = aSaleId;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getSaleId() {
		return saleId;
	}

	@Override
	public BCiSalesExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
