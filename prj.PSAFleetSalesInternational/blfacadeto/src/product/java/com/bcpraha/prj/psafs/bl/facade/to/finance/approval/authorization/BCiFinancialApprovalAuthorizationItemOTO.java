package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationType;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationItemOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.06.2022 13:10
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationItemOTO extends BCiOutputDataObject {

	/**
	 * @return financial approval authorization id
	 */
	BCcDataId getFinancialApprovalAuthorizationId();

	/**
	 * @return ranking
	 */
	Integer getRanking();

	/**
	 * @return authorization group ID
	 */
	BCcDataId getAuthorizationGroupId();

	/**
	 * @return the authorization group name
	 */
	String getAuthorizationGroupName();

	/**
	 * @return the authorization level
	 */
	BCnFinancialApprovalAuthorizationLevel getAuthorizationLevel();

	/**
	 * @return the authorization type
	 */
	BCnFinancialApprovalAuthorizationType getAuthorizationType();

	/**
	 * @return the authorization state
	 */
	BCnFinancialApprovalAuthorizationState getAuthorizationState();

	/**
	 * @return the changed by user name
	 */
	String getChangedByUserName();

	/**
	 * @return the changed at
	 */
	Date getChangedAt();

	/**
	 * @return the comment
	 */
	String getComment();


	/**
	 * @return permission level for modification of the financial
	 */
	BCnPermissionLevel getFinancialApprovalAuthorizationStateModificationPermissionLevel();

}
