package com.bcpraha.prj.psafs.bl.facade.sales;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiSalesTestParameter}
 * </p>
 * <p>
 * Description: Test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.03.2021 12:50
 */
public interface BCiSalesTestParameter {

	/**
	 * Gets sale id
	 *
	 * @return sale id
	 */
	BCcDataId getSaleId();

	/**
	 * @return expected exceptions
	 */
	BCiSalesExpectedExceptions getExpectedExceptions();

}
