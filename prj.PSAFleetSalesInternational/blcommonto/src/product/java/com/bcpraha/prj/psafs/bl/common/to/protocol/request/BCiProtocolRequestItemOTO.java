package com.bcpraha.prj.psafs.bl.common.to.protocol.request;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnOwnerAreaType;

/**
 * <p>
 * Title: {@link BCiProtocolRequestItemOTO}
 * </p>
 * <p>
 * Description: protocol request item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/17/2020 12:03 AM
 */
@BlTO
@PlTO(idProperty = "protocolRequestId")
public interface BCiProtocolRequestItemOTO extends BCiOutputDataObject {

	/**
	 * @return protocol request id
	 */
	BCcDataId getProtocolRequestId();

	/**
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return the protocol request code
	 */
	String getProtocolRequestCode();

	/**
	 * @return the protocol request type
	 */
	BCnProtocolRequestType getProtocolRequestType();

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/***
	 * @return the protocol code
	 */
	String getProtocolCode();

	/**
	 * @return the protocol type name
	 */
	String getProtocolTypeName();

	/**
	 * @return the protocol level
	 */
	BCnProtocolLevel getProtocolLevel();

	/**
	 * @return the protocol sales type
	 */
	BCnProtocolSalesType getProtocolSalesType();

	/**
	 * @return is confidential
	 */
	boolean isConfidential();

	/**
	 * @return the promo codes
	 */
	String getPromoCodes();

	/**
	 * @return the promo code names
	 */
	String getPromoCodeNames();

	/**
	 * @return the ownerUserName
	 */
	String getOwnerUserName();

	/**
	 * @return the ownerAreaName
	 */
	String getOwnerAreaName();

	/**
	 * @return owner area type
	 */
	BCnOwnerAreaType getOwnerAreaType();

	/**
	 * @return customer id
	 */
	BCcDataId getCustomerId();

	/**
	 * @return customer code
	 */
	String getCustomerCode();

	/**
	 * @return customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * @return customer legal name
	 */
	String getCustomerLegalName();

	/**
	 * @return payment term lead type name
	 */
	String getPaymentTermLeadTypeName();

	/**
	 * @return payment term lead time in days
	 */
	Integer getPaymentTermLeadTimeInDays();

	/**
	 * @return the dealer identifier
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
	 * @return the car model count
	 */
	Integer getCarModelCount();

	/**
	 * @return total annual demand
	 */
	Integer getTotalAnnualDemand();

	/**
	 * @return comment
	 */
	String getComment();

	/**
	 * @return protocol request state
	 */
	BCnProtocolRequestState getProtocolRequestState();

	/**
	 * @return indicates whether the protocol request was processed or not
	 */
	boolean isProcessed();

	/**
	 * @return financing type
	 */
	BCnProtocolFinancingType getProtocolFinancingType();

	/**
	 * @return contrib state
	 */
	BCnProtocolProfitabilityStudyState getCurrentProfitabilityStudyState();

	/**
	 * @return created by
	 */
	String getCreatedByUserName();

	/**
	 * @return the created at
	 */
	Date getCreatedAt();

	/**
	 * @return responsible user name
	 */
	String getResponsibleUserName();

	/**
	 * @return responsible user group
	 */
	BCnProtocolRequestResponsibleUserGroup getResponsibleUserGroup();

}
