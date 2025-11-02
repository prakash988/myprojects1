package com.bcpraha.prj.psafs.bl.common.to.finance.approval.request;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalRequestItemOTO}
 * </p>
 * <p>
 * Description: Financial approval request item
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.05.2022 11:41
 */
@BlTO
@PlTO(idProperty = "financialApprovalRequestId")
public interface BCiFinancialApprovalRequestItemOTO extends BCiOutputDataObject {

	/**
	 * @return financial approval request id
	 */
	BCcDataId getFinancialApprovalRequestId();

	/**
	 * @return request type name
	 */
	String getRequestTypeName();

	/**
	 * @return financial approval authorization groups (participants)
	 */
	String getFinancialApprovalAuthorizationGroups();

	/**
	 * @return subject
	 */
	String getSubject();

	/**
	 * @return the created at
	 */
	Date getCreatedAt();

	/**
	 * @return the created by user name
	 */
	String getCreatedByUserName();

	/**
	 * @return changed by user name (author of last message)
	 */
	String getChangedByUserName();

	/**
	 * @return changed at (last message create date)
	 */
	Date getChangedAt();

}
