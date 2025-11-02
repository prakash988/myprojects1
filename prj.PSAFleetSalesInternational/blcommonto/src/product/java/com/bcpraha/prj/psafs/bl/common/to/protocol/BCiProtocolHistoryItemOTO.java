package com.bcpraha.prj.psafs.bl.common.to.protocol;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalCancellationReason;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolHistoryChangeType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestTransformType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;

/**
 * <p>
 * Title: {@link BCiProtocolHistoryItemOTO}
 * </p>
 * <p>
 * Description: protocol history item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/18/2021 9:14 AM
 */
@BlTO
@PlTO(idProperty = "protocolHistoryIdent")
public interface BCiProtocolHistoryItemOTO extends BCiOutputDataObject {

	/**
	 * @return protocol history ident
	 */
	String getProtocolHistoryIdent();

	/**
	 * @return protocol identifier
	 */
	BCcDataId getProtocolId();

	/**
	 * @return change type
	 */
	BCnProtocolHistoryChangeType getChangeType();

	/**
	 * @return changed bu user name
	 */
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	Date getChangedAt();

	/**
	 * @return protocol owner user name
	 */
	String getProtocolOwnerUserName();

	/**
	 * @return protocol valid since
	 */
	Date getProtocolValidSince();

	/**
	 * @return protocol valid until
	 */
	Date getProtocolValidUntil();

	/**
	 * @return promo codes
	 */
	String getPromoCodes();

	/**
	 * @return protocol state
	 */
	BCnProtocolState getProtocolState();

	/**
	 * @return the protocol financing type
	 */
	BCnProtocolFinancingType getProtocolFinancingType();

	/**
	 * @return sent to customer
	 */
	Boolean getSentToCustomer();

	/**
	 * @return signed
	 */
	Boolean getSigned();

	/**
	 * @return comment
	 */
	String getComment();

	/**
	 * @return is confidential
	 */
	Boolean getConfidential();

	/**
	 * @return protocol request identifier
	 */
	BCcDataId getProtocolRequestId();

	/**
	 * @return protocol request code
	 */
	String getProtocolRequestCode();

	/**
	 * @return the protocolRequestType
	 */
	BCnProtocolRequestType getProtocolRequestType();

	/**
	 * @return the protocolRequestState
	 */
	BCnProtocolRequestState getProtocolRequestState();

	/**
	 * @return the financialApprovalId
	 */
	BCcDataId getFinancialApprovalId();

	/**
	 * @return the financialApprovalCode
	 */
	String getFinancialApprovalCode();

	/**
	 * @return the financialApprovalState
	 */
	BCnFinancialApprovalState getFinancialApprovalState();

	/**
	 * @return the financialApprovalCancellationReason
	 */
	BCnFinancialApprovalCancellationReason getFinancialApprovalCancellationReason();

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return protocol car model valid since
	 */
	Date getProtocolCarModelValidSince();

	/**
	 * @return protocol car model valid until
	 */
	Date getProtocolCarModelValidUntil();

	/**
	 * @return transform type
	 */
	BCnProtocolRequestTransformType getTransformType();

	/**
	 * @return car count
	 */
	Integer getCarCount();

	/**
	 * @return discount
	 */
	BigDecimal getDiscount();

	/**
	 * @return the dealer rest margin
	 */
	BigDecimal getDealerRestMargin();

	/**
	 * @return the dealer rest margin amount
	 */
	BigDecimal getDealerRestMarginAmount();

	/**
	 * @return dealer access type
	 */
	BCnProtocolDealerAccessType getDealerAccessType();

	/**
	 * @return dealer identifier
	 */
	BCcDataId getDealerId();

	/**
	 * @return dealer number
	 */
	String getDealerNumber();

	/**
	 * @return dealer name
	 */
	String getDealerName();

	/**
	 * @return protocol dealer valid since
	 */
	Date getProtocolDealerValidSince();

	/**
	 * @return protocol dealer valid until
	 */
	Date getProtocolDealerValidUntil();

	/**
	 * @return customer identifier
	 */
	BCcDataId getCustomerId();

	/**
	 * @return customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * @return customer legal name
	 */
	String getCustomerLegalName();

	/**
	 * @return protocol leaser valid since
	 */
	Date getProtocolLeaserValidSince();

	/**
	 * @return protocol leaser valid until
	 */
	Date getProtocolLeaserValidUntil();

	/**
	 * @return benefit name
	 */
	String getBenefitName();

	/**
	 * @return benefit description
	 */
	String getBenefitDescription();

	/**
	 * @return deleted
	 */
	boolean isDeleted();
}
