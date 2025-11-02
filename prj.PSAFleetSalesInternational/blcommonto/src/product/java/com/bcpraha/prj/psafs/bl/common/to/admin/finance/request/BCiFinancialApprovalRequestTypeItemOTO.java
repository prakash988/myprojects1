package com.bcpraha.prj.psafs.bl.common.to.admin.finance.request;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalRequestTypeItemOTO}
 * </p>
 * <p>
 * Description: Financial Approval Request Type Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 05.08.2022 17:12
 */
@PlTO(idProperty = "financialApprovalRequestTypeId")
@BlTO
public interface BCiFinancialApprovalRequestTypeItemOTO extends BCiOutputDataObject {

	/**
	 * Gets financial approval request type id.
	 *
	 * @return the financial approval request type id
	 */
	BCcDataId getFinancialApprovalRequestTypeId();

	/**
	 * Gets financial approval request type name.
	 *
	 * @return financial approval request type name
	 */
	String getFinancialApprovalRequestTypeName();
}
