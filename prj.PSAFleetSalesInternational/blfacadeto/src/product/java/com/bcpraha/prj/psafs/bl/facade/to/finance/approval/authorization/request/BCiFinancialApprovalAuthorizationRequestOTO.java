package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.request.BCiFinancialApprovalRequestItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiFinancialApprovalCommonBaseDataOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRequestOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization request OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.08.2022 16:31
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRequestOTO extends BCiFinancialApprovalCommonBaseDataOTO, BCiOutputDataObject {

	/**
	 * @return financial approval authorization id
	 */
	BCcDataId getFinancialApprovalAuthorizationId();

	/**
	 * @return is corporate customer
	 */
	/* HPTASK simon.kohout 30.09.2022 11:11 must be removed from mobile app first */
	@Deprecated
	boolean getIsCorporateCustomer();

	/**
	 * @return the expected gross profit
	 */
	/* HPTASK simon.kohout 30.09.2022 11:11 must be removed from mobile app first */
	@Deprecated
	BigDecimal getExpectedGrossProfit();

	/**
	 * Gets financial approval car utilization type
	 *
	 * @return financial approval car utilization type
	 */
	BCnFinancialApprovalTypeCarUtilizationType getCarUtilizationType();

	/**
	 * @return the payment term lead time type name
	 */
	String getEffectivePaymentTermLeadTimeTypeName();

	/**
	 * @return the payment terms in days
	 */
	Integer getEffectivePaymentTermLeadTimeInDays();

	/* Customer */

	/**
	 * @return the customer code
	 */
	String getCustomerCode();

	/**
	 * @return the customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * @return the customer legal name
	 */
	String getCustomerLegalName();

	/**
	 * @return the street and number
	 */
	String getStreetAndNumber();

	/**
	 * @return the zip and city
	 */
	String getZipAndCity();

	/* Protocol */

	/**
	 * @return protocol code
	 */
	String getProtocolCode();

	/* Profitability study */

	/**
	 * Gets profitability study code.
	 *
	 * @return the profitability study code
	 */
	String getProfitabilityStudyCode();

	/**
	 * @return profitability study created at
	 */
	Date getProfitabilityStudyCreatedAt();

	/* Financial approval authorization */

	/**
	 * @return authorization code
	 */
	String getAuthorizationCode();

	/**
	 * @return ranking
	 */
	Integer getAuthorizationRanking();

	/**
	 * @return the authorization group name
	 */
	String getAuthorizationGroupName();

	/**
	 * @return the authorization type
	 */
	BCnFinancialApprovalAuthorizationType getAuthorizationType();

	/**
	 * @return the authorization state
	 */
	BCnFinancialApprovalAuthorizationState getAuthorizationState();

	/**
	 * @return authorization comment
	 */
	String getAuthorizationComment();

	/**
	 * @return financial approval type name
	 */
	String getFinancialApprovalTypeName();

	/**
	 * @return responsible user name
	 */
	String getResponsibleUserName();

	/**
	 * @return authorization ranking group list
	 */
	List<BCiFinancialApprovalAuthorizationRankingGroupItemOTO> getAuthorizationRankingGroupList();

	/**
	 * @return financial request list (used in grid)
	 */
	List<BCiFinancialApprovalRequestItemOTO> getFinancialApprovalRequestList();

	/**
	 * @return permission level for modification of the financial
	 */
	BCnPermissionLevel getFinancialApprovalAuthorizationStateModificationPermissionLevel();

}
