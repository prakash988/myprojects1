package com.bcpraha.prj.psafs.bl.common.to.finance.approval;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalCancellationReason;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalSalesType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalItemOTO}
 * </p>
 * <p>
 * Description: Financial Approval Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20.04.2022 17:33
 */
@BlTO
@PlTO(idProperty = "financialApprovalId")
public interface BCiFinancialApprovalItemOTO extends BCiOutputDataObject {

	/**
	 * @return financial approval id
	 */
	BCcDataId getFinancialApprovalId();

	/**
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return mandant
	 */
	String getMandant();

	/**
	 * @return origin type
	 */
	BCnDataOriginType getOriginType();

	/**
	 * @return is confidential
	 */
	boolean isConfidential();

	/**
	 * @return customer id
	 */
	BCcDataId getCustomerId();

	/**
	 * @return the customerCode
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
	 * @return the customer category name
	 */
	String getCustomerCategoryName();

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * @return protocol code
	 */
	String getProtocolCode();

	/**
	 * @return protocol request id
	 */
	BCcDataId getProtocolRequestId();

	/**
	 * @return protocol request code
	 */
	String getProtocolRequestCode();

	/**
	 * @return profitability study code
	 */
	String getProfitabilityStudyCode();

	/**
	 * @return profitability study created at
	 */
	Date getProfitabilityStudyCreatedAt();

	/**
	 * @return financial approval code
	 */
	String getFinancialApprovalCode();

	/**
	 * @return financial approval type name
	 */
	String getFinancialApprovalTypeName();

	/**
	 * @return financial approval state
	 */
	BCnFinancialApprovalState getFinancialApprovalState();

	/**
	 * @return the cancellation reason
	 */
	BCnFinancialApprovalCancellationReason getCancellationReason();

	/**
	 * @return responsible user name
	 */
	String getResponsibleUserName();

	/**
	 * @return financial approval sales type
	 */
	BCnFinancialApprovalSalesType getSalesType();

	/**
	 * @return protocol financing type
	 */
	BCnProtocolFinancingType getFinancingType();

	/**
	 * @return deal type name
	 */
	String getDealTypeName();

	/**
	 * @return financial approval buyback type
	 */
	BCnFinancialApprovalBuybackType getBuybackType();

	/**
	 * @return is international
	 */
	boolean isInternational();

	/**
	 * @return the createdByUserName
	 */
	String getCreatedByUserName();

	/**
	 * @return the createdAt
	 */
	Date getCreatedAt();

	/**
	 * @return the changedByUserName
	 */
	String getChangedByUserName();

	/**
	 * @return the changedAt
	 */
	Date getChangedAt();

	/**
	 * @return pending financial approval authorization group names
	 */
	String getPendingFinancialApprovalAuthorizationGroupNames();

	/* Historic properties */

	/**
	 * @return opportunity id property
	 */
	String getOpportunityIdProperty();

	/**
	 * @return reference property
	 */
	String getReferenceProperty();

	/**
	 * @return customer name property
	 */
	String getCustomerNameProperty();

}
