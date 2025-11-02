package com.bcpraha.prj.psafs.bl.facade.sales;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcSalesFacadeTestParameter}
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
 * @date 2/24/2021 11:44 PM
 */
public class BCcSalesFacadeTestParameter extends BCcCommonTestParameter implements BCiSalesFacadeTestParameter {

	private final BCiSalesTestParameter salesTestParameter;
	private final BCiSalesAnalysisTestParameter salesAnalysisTestParameter;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aSalesTestParameter sales test parameter
	 * @param aSalesAnalysisTestParameter sales analysis test parameter
	 */
	public BCcSalesFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiSalesTestParameter aSalesTestParameter,
			BCiSalesAnalysisTestParameter aSalesAnalysisTestParameter) {
		super(aUserTestParameter);
		salesTestParameter = aSalesTestParameter;
		salesAnalysisTestParameter = aSalesAnalysisTestParameter;
	}

	@Override
	public BCiSalesTestParameter getSalesTestParameter() {
		return salesTestParameter;
	}

	@Override
	public BCiSalesAnalysisTestParameter getSalesAnalysisTestParameter() {
		return salesAnalysisTestParameter;
	}
}
