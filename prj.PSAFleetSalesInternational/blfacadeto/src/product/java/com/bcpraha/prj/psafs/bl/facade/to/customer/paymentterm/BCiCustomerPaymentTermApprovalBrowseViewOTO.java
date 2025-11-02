package com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermApprovalBrowseViewOTO}
 * </p>
 * <p>
 * Description: Customer payment term approval browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.04.2023 13:54
 */
@PlTO
public interface BCiCustomerPaymentTermApprovalBrowseViewOTO extends BCiBaseDataListOTO<BCiCustomerPaymentTermApprovalItemOTO> {

	/**
	 * @return customer payment term approval code
	 */
	String getCustomerPaymentTermApprovalCode();

	/**
	 * @return customer legal name
	 */
	String getMasterCustomerLegalName();

	/**
	 * @return permission level for exporting
	 */
	BCnPermissionLevel getCustomerPaymentTermApprovalExportListPermissionLevel();

}
