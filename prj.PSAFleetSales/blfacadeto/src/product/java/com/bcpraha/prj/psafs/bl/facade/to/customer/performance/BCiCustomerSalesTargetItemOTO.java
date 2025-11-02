package com.bcpraha.prj.psafs.bl.facade.to.customer.performance;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerSalesTargetItemOTO}
 * </p>
 * <p>
 * Description: Customer performance item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21. 11. 2016 10:58:39
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerSalesTargetItemOTO extends BCiOutputDataObject {

	/**
	 * @return the indication of a summary row
	 */
	boolean getIsTotal();

	/**
	 * @return customer sales target id
	 */
	@Nullable(value = true)
	BCcDataId getCustomerSalesTargetId();

	/**
	 * @return change timestamp
	 */
	@Nullable(value = true)
	Long getChangeTimestamp();

	/**
	 * @return the month
	 */
	Integer getMonth();

	/**
	 * @return the month name
	 */
	String getMonthName();

	/**
	 * @return previous actual
	 */
	Integer getPreviousYearActual();

	/**
	 * @return previous target
	 */
	Integer getPreviousYearTarget();

	/**
	 * @return selected actual
	 */
	Integer getSelectedYearActual();

	/**
	 * @return selected target
	 */
	Integer getSelectedYearTarget();
}
