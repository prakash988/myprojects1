package com.bcpraha.prj.psafs.bl.common.to.protocol;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionTcoUsageType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnOwnerAreaType;

/**
 * <p>
 * Title: {@link BCiProtocolItemOTO}
 * </p>
 * <p>
 * Description: Protocol item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 23.9.2020 19:57
 */
@BlTO
@PlTO(idProperty = "protocolId")
public interface BCiProtocolItemOTO extends BCiOutputDataObject {

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return origin type
	 */
	BCnDataOriginType getOriginType();

	/**
	 * @return is confidential
	 */
	boolean isConfidential();

	/**
	 * @return the customerCode
	 */
	String getCustomerCode();

	/**
	 * @return the customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * @return the active RRDI number (for given mandant)
	 */
	String getCustomerRrdiNumber();

	/**
	 * @return the customer legal name
	 */
	String getCustomerLegalName();

	/**
	 * @return the parentCustomerName
	 */
	String getParentCustomerName();

	/**
	 * @return the protocolCode
	 */
	String getProtocolCode();

	/**
	 * @return the protocolTypeName
	 */
	String getProtocolTypeName();

	/**
	 * @return the protocolLevel
	 */
	BCnProtocolLevel getProtocolLevel();

	/**
	 * @return the protocolSalesType
	 */
	BCnProtocolSalesType getProtocolSalesType();

	/**
	 * @return protocol behavior
	 */
	BCnProtocolBehavior getProtocolBehavior();

	/**
	 * @return payment term lead type name
	 */
	String getPaymentTermLeadTypeName();

	/**
	 * @return payment term lead time in days
	 */
	Integer getPaymentTermLeadTimeInDays();

	/**
	 * @return the promoCodes
	 */
	String getPromoCodes();

	/**
	 * @return the promoCodeNames
	 */
	String getPromoCodeNames();

	/**
	 * @return the TCO code
	 */
	String getTcoCode();

	/**
	 * @return the TCO usage type
	 */
	BCnProtocolBaseConditionTcoUsageType getTcoUsageType();

	/**
	 * @return the cash CCB code
	 */
	String getCashCcbCode();

	/**
	 * @return the leaser CCB code
	 */
	String getLeaserCcbCode();

	/**
	 * @return the ownerUserName
	 */
	String getOwnerUserName();

	/**
	 * @return owner area name
	 */
	String getOwnerAreaName();

	/**
	 * @return owner area type
	 */
	BCnOwnerAreaType getOwnerAreaType();

	/**
	 * @return the validSince
	 */
	Date getValidSince();

	/**
	 * @return the "valid since" warning flag
	 */
	boolean isValidSinceWarning();

	/**
	 * @return the validUntil
	 */
	Date getValidUntil();

	/**
	 * @return the "valid until" warning flag
	 */
	boolean isValidUntilWarning();

	/**
	 * @return the original validSince
	 */
	Date getOriginalValidSince();

	/**
	 * @return the original validUntil
	 */
	Date getOriginalValidUntil();

	/**
	 * @return the protocolState
	 */
	BCnProtocolState getProtocolState();

	/**
	 * @return the protocolStateChangedByUserName
	 */
	String getProtocolStateChangedByUserName();

	/**
	 * @return the protocolStateChangedAt
	 */
	Date getProtocolStateChangedAt();

	/**
	 * @return is open protocol state
	 */
	boolean isOpenProtocolState();

	/**
	 * @return the responsibleUserGroup
	 */
	BCnProtocolResponsibleUserGroup getResponsibleUserGroup();

	/**
	 * @return the protocol financing type
	 */
	BCnProtocolFinancingType getProtocolFinancingType();

	/**
	 * @return contrib state
	 */
	BCnProtocolProfitabilityStudyState getCurrentProfitabilityStudyState();

	/**
	 * @return comment
	 */
	String getComment();

	/**
	 * @return protocol dealer access type
	 */
	BCnProtocolDealerAccessType getProtocolDealerAccessType();

	/**
	 * @return protocol dealers
	 */
	String getProtocolDealers();

	/**
	 * @return protocol leasers
	 */
	String getProtocolLeasers();

	/**
	 * @return the currentCarCount
	 */
	Integer getCurrentCarCount();

	/**
	 * @return the targetCarCount
	 */
	Integer getTargetCarCount();

	/**
	 * @return the created at
	 */
	Date getCreatedAt();

	/**
	 * @return the created by user name
	 */
	String getCreatedByUserName();

	/**
	 * @return changed by user name
	 */
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	Date getChangedAt();

	/**
	 * @return the protocol validity warning
	 */
	boolean isProtocolValidityWarning();

}
