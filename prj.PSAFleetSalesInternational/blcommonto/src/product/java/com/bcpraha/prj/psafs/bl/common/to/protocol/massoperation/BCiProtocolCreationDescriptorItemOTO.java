package com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDataConsistencyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationExecutionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiProtocolCreationDescriptorItemOTO}
 * </p>
 * <p>
 * Description: Protocol creation descriptor item OTO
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
@PlTO(idProperty = "protocolOperationDescriptorId")
@BlTO
public interface BCiProtocolCreationDescriptorItemOTO extends BCiOutputDataObject {

	/**
	 * Gets protocol operation descriptor id.
	 *
	 * @return protocol operation descriptor id
	 */
	BCcDataId getProtocolOperationDescriptorId();

	/**
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * Gets protocol mass operation id.
	 *
	 * @return the protocol mass operation id
	 */
	BCcDataId getProtocolMassOperationId();

	/**
	 * Gets operation type.
	 *
	 * @return the operation type
	 */
	BCnProtocolOperationType getOperationType();

	/**
	 * Gets data consistency state.
	 *
	 * @return the data consistency state
	 */
	BCnProtocolOperationDataConsistencyState getDataConsistencyState();

	/**
	 * Gets customer id.
	 *
	 * @return the customer id
	 */
	BCcDataId getCustomerId();

	/**
	 * Gets customer national ident.
	 *
	 * @return the customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * Gets customer name.
	 *
	 * @return the customer name
	 */
	String getCustomerName();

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
	 * Gets protocol valid since.
	 *
	 * @return the protocol valid since
	 */
	Date getProtocolValidSince();

	/**
	 * Gets protocol valid until.
	 *
	 * @return the protocol valid until
	 */
	Date getProtocolValidUntil();

	/**
	 * Gets protocol state.
	 *
	 * @return the protocol state
	 */
	BCnProtocolState getProtocolState();

	/**
	 * Gets protocol owner area name.
	 *
	 * @return the protocol owner area name
	 */
	String getProtocolOwnerAreaName();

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
	 * Gets tco code.
	 *
	 * @return the tco code
	 */
	String getTcoCode();

	/**
	 * Gets cash ccb code.
	 *
	 * @return the cash ccb code
	 */
	String getCashCcbCode();

	/**
	 * Gets leaser ccb code.
	 *
	 * @return the leaser ccb code
	 */
	String getLeaserCcbCode();

	/**
	 * Gets promo codes.
	 *
	 * @return the promo codes
	 */
	String getPromoCodes();

	/**
	 * Gets protocol dealer access type.
	 *
	 * @return the protocol dealer access type
	 */
	BCnProtocolDealerAccessType getProtocolDealerAccessType();

	/**
	 * Gets dealer numbers.
	 *
	 * @return the dealer numbers
	 */
	String getDealerNumbers();

	/**
	 * Gets leasers.
	 *
	 * @return the leasers
	 */
	String getLeasers();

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
