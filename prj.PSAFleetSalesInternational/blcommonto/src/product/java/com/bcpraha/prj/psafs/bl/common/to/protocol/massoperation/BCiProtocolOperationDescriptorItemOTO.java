package com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationType;

/**
 * <p>
 * Title: {@link BCiProtocolOperationDescriptorItemOTO}
 * </p>
 * <p>
 * Description: Protocol operation descriptor item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.06.2023 22:47
 */
@PlTO(idProperty = "protocolOperationDescriptorId")
@BlTO
public interface BCiProtocolOperationDescriptorItemOTO extends BCiOutputDataObject {

	/**
	 * Gets protocol operation descriptor id.
	 *
	 * @return protocol operation descriptor id
	 */
	BCcDataId getProtocolOperationDescriptorId();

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

}
