package com.bcpraha.prj.psafs.bl.facade.to.customer.performance;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerSalesTargetITO}
 * </p>
 * <p>
 * Description: Customer target ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21. 11. 2016 17:24:08
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerSalesTargetITO extends BCiInputDataObject {

	/**
	 * @return Identifier of the customer
	 */
	@NotNull
	BCcDataId getCustomerId();

	/**
	 * @return current year
	 */
	@NotNull
	Integer getSelectedYear();

	/**
	 * @return sales target list
	 */
	@Valid
	@NotNull
	List<BCiCustomerSalesTargetItemITO> getSalesTargetList();

}
