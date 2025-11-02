package com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDataConsistencyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationExecutionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolValidityChangeType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiSelectableItemOTO;

/**
 * <p>
 * Title: {@link BCiProtocolModificationDescriptorItemOTO}
 * </p>
 * <p>
 * Description: Protocol modification descriptor item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.06.2023 16:23
 */
@PlTO(idProperty = "protocolModificationDescriptorId")
@BlTO
public interface BCiProtocolModificationDescriptorItemOTO extends BCiSelectableItemOTO {

	/**
	 * Gets protocol operation descriptor id.
	 *
	 * @return protocol operation descriptor id
	 */
	BCcDataId getProtocolModificationDescriptorId();

	/**
	 * Gets market name
	 *
	 * @return market name
	 */
	String getMarketName();

	/**
	 * Gets mandant
	 *
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * Gets customer id.
	 *
	 * @return the customer id
	 */
	BCcDataId getCustomerId();

	/**
	 * Gets customer code
	 *
	 * @return customer code
	 */
	String getCustomerCode();

	/**
	 * Gets customer national ident.
	 *
	 * @return the customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * Gets customer legal name.
	 *
	 * @return the customer legal name
	 */
	String getCustomerLegalName();

	/**
	 * Gets protocol id.
	 *
	 * @return the protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * Gets protocol code.
	 *
	 * @return the protocol code
	 */
	String getProtocolCode();

	/**
	 * Gets protocol type name
	 *
	 * @return protocol type name
	 */
	String getProtocolTypeName();

	/**
	 * Gets protocol level
	 *
	 * @return protocol level
	 */
	BCnProtocolLevel getProtocolLevel();

	/**
	 * Gets protocol sales type
	 *
	 * @return protocol sales type
	 */
	BCnProtocolSalesType getProtocolSalesType();

	/**
	 * Gets promo codes
	 *
	 * @return promo codes
	 */
	String getPromoCodes();

	/**
	 * Gets valid since
	 *
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * Gets valid until
	 *
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * Gets protocol state
	 *
	 * @return protocol state
	 */
	BCnProtocolState getProtocolState();

	/**
	 * Gets true/false about financial approval
	 *
	 * @return boolean of financial approval
	 */
	Boolean getIsFinancialApproval();

	/**
	 * Gets true/false about profitability study
	 *
	 * @return boolean of profitability study
	 */
	Boolean getIsProfitabilityStudy();

	/**
	 * Gets estimated Rbcv percentage
	 *
	 * @return estimated Rbcv percentage
	 */
	BigDecimal getEstimatedRbcvPercentage();

	/**
	 * Gets added by username
	 *
	 * @return added by username
	 */
	String getAddedByUserName();

	/**
	 * Gets added at
	 *
	 * @return added at
	 */
	Date getAddedAt();

	/**
	 * Gets protocol validity change type
	 *
	 * @return protocol validity change type
	 */
	BCnProtocolValidityChangeType getProtocolValidityChangeType();

	/**
	 * Gets true/false about carModel overlapping
	 *
	 * @return carModel overlapping
	 */
	Boolean getIsCarModelOverlapping();

	/**
	 * Gets data consistency state
	 *
	 * @return data consistency state
	 */
	BCnProtocolOperationDataConsistencyState getDataConsistencyState();

	/**
	 * Gets is protocol up to date
	 *
	 * @return is protocol up to date
	 */
	boolean isProtocolUpToDate();

	/**
	 * Is message boolean.
	 *
	 * @return the boolean
	 */
	boolean isMessage();

	/**
	 * @return execution state
	 */
	BCnProtocolOperationExecutionState getExecutionState();
}
