package com.bcpraha.prj.psafs.bl.facade.customer;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiCustomerFacadeTestParameter}
 * </p>
 * <p>
 * Description: Customer test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.stepan
 * @version $Rev$
 * @date 17.9.2013 8:46:50
 */
public interface BCiCustomerFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return customer test parameter
	 */
	BCiCustomerTestParameter getCustomerTestParameter();

	/**
	 * @return customer report rest parameter
	 */
	BCiCustomerReportTestParameter getCustomerReportTestParameter();

	/**
	 * @return customer person test parameter
	 */
	BCiCustomerPersonTestParameter getCustomerPersonTestParameter();

	/**
	 * @return customer document test parameter
	 */
	BCiCustomerDocumentTestParameter getCustomerDocumentTestParameter();

	/**
	 * @return custome rrdi number test parameter
	 */
	BCiCustomerRrdiNumberTestParameter getCustomerRrdiNumberTestParameter();

}
