package com.bcpraha.prj.psafs.bl.facade.sales;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiSalesFacadeTestParameter}
 * </p>
 * <p>
 * Description: sales analysis facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/24/2021 11:34 PM
 */
public interface BCiSalesFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return sales test parameter
	 */
	BCiSalesTestParameter getSalesTestParameter();

	/**
	 * @return sales analysis test parameter
	 */
	BCiSalesAnalysisTestParameter getSalesAnalysisTestParameter();

}
