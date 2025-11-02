package com.bcpraha.prj.psafs.bl.facade.to.customer;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiCustomerSalesAreaMandantOTO}
 * </p>
 * <p>
 * Description: Customer sales area mandant OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.12.2020 15:49
 */
@PlTO
public interface BCiCustomerSalesAreaMandantOTO extends BCiMandantKeyValueOTO {

	/**
	 * Gets customer sales area item.
	 *
	 * @return the customer sales area item
	 */
	@Valid
	@NotNull
	BCiCustomerSalesAreaItemOTO getCustomerSalesAreaItem();

}
