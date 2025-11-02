package com.bcpraha.prj.psafs.bl.common.to.finance.approval.type.authorization;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationType;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTypeAuthorizationFlatItemOTO}
 * </p>
 * <p>
 * Description: Financial Approval Type Authorization Flat Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 29.06.2022 12:17
 */
@BlTO
public interface BCiFinancialApprovalTypeAuthorizationFlatItemOTO extends BCiOutputDataObject {

	/**
	 * @return financial approval type authorization id
	 */
	BCcDataId getFinancialApprovalTypeAuthorizationId();

	/**
	 * @return financial approval type authorization transaction id
	 */
	BCcDataId getFinancialApprovalTypeAuthorizationTransactionId();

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
}
