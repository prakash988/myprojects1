package com.bcpraha.prj.psafs.bl.facade.to.customer;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiCustomerSalesAreaItemOTO}
 * </p>
 * <p>
 * Description: Customer sales area assigment OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.09.2020 11:39
 */
@PlTO(idProperty = "marketMandantId")
public interface BCiCustomerSalesAreaItemOTO extends BCiCustomerSalesAreaAssigmentOTO, BCiMarketMandantContextAwareOTO {

	/**
	 * @return customer sales area id
	 */
	@NotNull
	BCcDataId getMarketMandantId();

	/**
	 * @return sales area
	 */
	@Valid
	BCiCustomerSalesAreaAssigmentOTO getSalesArea();

	/**
	 * @return preferred sales area
	 */
	@Valid
	BCiCustomerSalesAreaAssigmentOTO getPreferredSalesArea();

	/**
	 * @return permission level to select sales area
	 */
	BCnPermissionLevel getSalesAreaSelectionPermissionLevel();

	/**
	 * @return permission level to select preferred sales area
	 */
	BCnPermissionLevel getPreferredSalesAreaSelectionPermissionLevel();

	/**
	 * @return customer sales area modification permission level
	 */
	BCnPermissionLevel getCustomerSalesAreaModificationPermissionLevel();

	/**
	 * @return customer sales area deletion permission level
	 */
	BCnPermissionLevel getCustomerSalesAreaDeletionPermissionLevel();

}
