package com.bcpraha.prj.psafs.bl.facade.to.customer;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerSalesAreaItemITO}
 * </p>
 * <p>
 * Description: Customer sales area item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.12.2020 15:47
 */
@PlTO
public interface BCiCustomerSalesAreaItemITO extends BCiInputDataObject {

	/**
	 * @return customer sales area id
	 */
	@NotNull
	BCcDataId getMarketMandantId();

	/**
	 * @return preferred sales area id
	 */
	BCcDataId getPreferredSalesAreaId();

}
