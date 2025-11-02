package com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationGroupType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;

/**
 * <p>
 * Title: {@link BCiProtocolMassOperationItemOTO}
 * </p>
 * <p>
 * Description: Protocol mass operation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.06.2023 22:50
 */
@PlTO(idProperty = "protocolMassOperationId")
@BlTO
public interface BCiProtocolMassOperationItemOTO extends BCiOutputDataObject {

	/**
	 * Gets protocol mass operation id.
	 *
	 * @return the protocol mass operation id
	 */
	BCcDataId getProtocolMassOperationId();

	/**
	 * Gets the protocol market name.
	 *
	 * @return the protocol market name
	 */
	String getMarketName();

	/**
	 * Gets the protocol mandant list as a string.
	 *
	 * @return the protocol mandant list as a string
	 */
	String getMandants();

	/**
	 * Gets the protocol mass operation group type.
	 *
	 * @return the protocol mass operation group type
	 */
	BCnProtocolMassOperationGroupType getOperationGroupType();

	/**
	 * Gets operation type.
	 *
	 * @return the operation type
	 */
	BCnProtocolMassOperationType getOperationType();

	/**
	 * Gets the protocol promo code list as a string.
	 *
	 * @return the protocol promo code list as a string
	 */
	String getPromoCodes();

	/**
	 * Gets the protocol base condition id
	 *
	 * @return the protocol base condition id
	 */
	BCcDataId getProtocolBaseConditionId();

	/**
	 * Gets the protocol base condition name.
	 *
	 * @return the protocol base condition name
	 */
	String getProtocolBaseConditionName();

	/**
	 * Gets the operation name
	 *
	 * @return the operation name
	 */
	String getOperationName();

	/**
	 * Gets operation state.
	 *
	 * @return the operation state
	 */
	BCnProtocolMassOperationState getOperationState();

	/**
	 * Gets operation state changed by user name.
	 *
	 * @return the operation state changed by user name
	 */
	String getOperationStateChangedByUserName();

	/**
	 * Gets operation state change at.
	 *
	 * @return the operation state change at
	 */
	Date getOperationStateChangeAt();

	/**
	 * Gets the number of protocols.
	 *
	 * @return the number of protocols
	 */
	Integer getProtocolCount();

	/**
	 * Gets the number of protocols with errors.
	 *
	 * @return the number of protocols with errors
	 */
	Integer getProtocolWithErrorsCount();

	/**
	 * Gets the number of protocols with warnings.
	 *
	 * @return the number of protocols with warnings
	 */
	Integer getProtocolWithWarningsCount();

	/**
	 * Gets the number of protocols with execution errors.
	 *
	 * @return the number of protocols with execution errors
	 */
	Integer getProtocolWithExecutionErrorCount();

	/**
	 * Gets document id.
	 *
	 * @return the document id
	 */
	BCcDataId getDocumentId();

	/**
	 * Gets created at.
	 *
	 * @return the created at
	 */
	Date getCreatedAt();

	/**
	 * Gets created by user name.
	 *
	 * @return the created by user name
	 */
	String getCreatedByUserName();

	/**
	 * Gets changed by user name.
	 *
	 * @return changed by user name
	 */
	String getChangedByUserName();

	/**
	 * Gets changed at.
	 *
	 * @return changed at
	 */
	Date getChangedAt();

	/**
	 * Gets the executed by user name.
	 *
	 * @return the executed by user name
	 */
	String getExecutedByUserName();

	/**
	 * Gets the executed at.
	 *
	 * @return the executed at
	 */
	Date getExecutedAt();

}
