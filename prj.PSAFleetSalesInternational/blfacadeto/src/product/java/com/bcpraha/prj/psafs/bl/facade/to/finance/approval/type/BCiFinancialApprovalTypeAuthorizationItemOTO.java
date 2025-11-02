package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationType;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTypeAuthorizationItemOTO}
 * </p>
 * <p>
 * Description: Financial approval type authorization item OTO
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
@PlTO(idProperty = "financialApprovalTypeAuthorizationId")
@BlTO
public interface BCiFinancialApprovalTypeAuthorizationItemOTO extends BCiOutputDataObject {

	/**
	 * @return financial approval type authorization id
	 */
	BCcDataId getFinancialApprovalTypeAuthorizationId();

	/**
	 * @return the authorization group name
	 */
	String getAuthorizationGroupName();

	/**
	 * @return ranking
	 */
	Integer getRanking();

	/**
	 * @return the authorization level
	 */
	BCnFinancialApprovalAuthorizationLevel getAuthorizationLevel();

	/**
	 * @return the authorization type
	 */
	BCnFinancialApprovalAuthorizationType getAuthorizationType();

	/**
	 * @return is buyback
	 */
	boolean getIsBuyback();

	/**
	 * @return is F2M
	 */
	boolean getIsF2M();

	/**
	 * @return is mandatory
	 */
	boolean getIsMandatory();

	/**
	 * @return is volume restriction
	 */
	boolean getIsVolumeRestriction();

	/**
	 * @return is volume restriction
	 */
	boolean getIsMarginRestriction();

	/**
	 * @return included market codes
	 */
	String getIncludedMarketCodes();

	/**
	 * @return excluded market codes
	 */
	String getExcludedMarketCodes();

	/* Permission Levels */

	/**
	 * @return financial approval type authorization modification permission level
	 */
	BCnPermissionLevel getFinancialApprovalTypeAuthorizationModificationPermissionLevel();

	/**
	 * @return financial approval type authorization deletion permission level
	 */
	BCnPermissionLevel getFinancialApprovalTypeAuthorizationDeletionPermissionLevel();

	/**
	 * @return financial approval type authorization user list viewing permission level
	 */
	BCnPermissionLevel getFinancialApprovalTypeAuthorizationUserListViewingPermissionLevel();

}
