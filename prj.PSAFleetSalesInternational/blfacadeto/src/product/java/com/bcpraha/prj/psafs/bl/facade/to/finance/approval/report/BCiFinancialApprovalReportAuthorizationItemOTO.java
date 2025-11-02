package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.report;

import java.time.Duration;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationType;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalReportAuthorizationItemOTO}
 * </p>
 * <p>
 * Description: Financial Approval Report Authorization Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.08.2022 15:03
 */
public interface BCiFinancialApprovalReportAuthorizationItemOTO extends BCiOutputDataObject {

	/**
	 * Gets authorization group name.
	 *
	 * @return the authorization group name
	 */
	String getAuthorizationGroupName();

	/**
	 * Gets first name.
	 *
	 * @return the first name
	 */
	String getFirstName();

	/**
	 * Gets last name.
	 *
	 * @return the last name
	 */
	String getLastName();

	/**
	 * Gets user code.
	 *
	 * @return the user code
	 */
	String getUserCode();

	/**
	 * Gets authorization level.
	 *
	 * @return the authorization level
	 */
	BCnFinancialApprovalAuthorizationLevel getAuthorizationLevel();

	/**
	 * Gets authorization type.
	 *
	 * @return the authorization type
	 */
	BCnFinancialApprovalAuthorizationType getAuthorizationType();

	/**
	 * Gets validation start date.
	 *
	 * @return the validation start date
	 */
	Date getValidationStartDate();

	/**
	 * Gets time to confirm.
	 *
	 * @return the time to confirm
	 */
	Duration getTimeToConfirm();

	/**
	 * Gets authorization state.
	 *
	 * @return the authorization state
	 */
	BCnFinancialApprovalAuthorizationState getAuthorizationState();

	/**
	 * Gets comment.
	 *
	 * @return the comment
	 */
	String getComment();

}
