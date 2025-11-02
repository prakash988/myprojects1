package com.bcpraha.prj.psafs.bl.facade.to.customer.performance;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerPerformanceChartValueOTO}
 * </p>
 * <p>
 * Description: Customer performance chart value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 16. 11. 2016 11:29:58
 */
@PlTO
public interface BCiCustomerPerformanceChartValueOTO extends BCiOutputDataObject {

	/**
	 * @return target
	 */
	Integer getTarget();

	/**
	 * @return actual
	 */
	Integer getActual();

	/**
	 * @return label
	 */
	String getLabel();

}
