package com.bcpraha.prj.psafs.bl.facade.to.finance.approval;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalCustomerSelectionOTO}
 * </p>
 * <p>
 * Description: Financial approval customer selection OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.05.2022 11:52
 */
@PlTO
public interface BCiFinancialApprovalCustomerSelectionOTO extends BCiOutputDataObject {

	/**
	 * @return customer
	 */
	@Valid
	BCiCustomerKeyValueOTO getCustomer();


	/* Action permissions */

	/**
	 * Indicates whether a new "simplified customer" can be created or not
	 *
	 * @return permission level for the "customer" creation
	 */
	BCnPermissionLevel getSimplifiedCustomerCreationPermissionLevel();

}
