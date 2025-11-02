package com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm;

import java.util.List;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermBrowseViewOTO}
 * </p>
 * <p>
 * Description: Customer payment term browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.03.2023 11:44
 */
@PlTO
public interface BCiCustomerPaymentTermBrowseViewOTO extends BCiBaseDataListOTO<BCiCustomerPaymentTermItemOTO> {

	/**
	 * @return customer VAT ident
	 */
	String getCustomerVatIdent();

	/**
	 * @return is vat ident warning
	 */
	boolean isCustomerVatIdentWarning();

	/**
	 * @return problems that prevent to protocol creation
	 */
	List<String> getCustomerPaymentTermCreationProblemList();

	/**
	 * @return warning message
	 */
	String getWarningMessage();

	/* Action securities */

	/**
	 * Indicates whether a new customer payment term can be created or not
	 *
	 * @return permission level for the new customer payment term creation
	 */
	BCnPermissionLevel getCustomerPaymentTermCreationPermissionLevel();

	/**
	 * @return the permission level for the customer payment term list exporting
	 */
	BCnPermissionLevel getCustomerPaymentTermListExportPermissionLevel();

}
