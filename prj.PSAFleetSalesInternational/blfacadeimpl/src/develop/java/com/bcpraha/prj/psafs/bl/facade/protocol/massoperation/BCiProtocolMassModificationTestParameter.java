package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationTestParameter}
 * </p>
 * <p>
 * Description: Protocol mass modification test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author dagmar.kalabova
 * @date 26.04.2024 9:58
 */
public interface BCiProtocolMassModificationTestParameter
		extends BCiExpectedExceptionsProvider<BCiProtocolMassModificationExpectedExceptions> {

	/**
	 * @return protocol base condition id
	 */
	BCcDataId getProtocolBaseConditionId();

	/**
	 * @return protocol mass operation id
	 */
	BCcDataId getProtocolMassOperationId();

	/**
	 * @return operation name
	 */
	String getOperationName();

	/**
	 * @return internal comment
	 */
	String getInternalComment();

	/**
	 * @return protocol update valid since
	 */
	Date getProtocolUpdateValidSince();

	/**
	 * @return add leasers valid since
	 */
	Date getAddLeasersValidSince();

	/**
	 * @return add leasers valid until
	 */
	Date getAddLeasersValidUntil();

	/**
	 * @return add leasers - leasers id list
	 */
	List<BCcDataId> getLeasersIdList();

	/**
	 * @return protocol validity update valid until
	 */
	Date getProtocolValidityUpdateValidUntil();

	/**
	 * @return protocol mass operation type
	 */
	BCnProtocolMassOperationType getProtocolMassOperationType();

	/**
	 * @return list of protocol mass operation types
	 */
	List<BCnProtocolMassOperationType> getExpectedProtocolMassOperationTypeList();

	/**
	 * @return list of mass operation descriptors
	 */
	List<BCcDataId> getProtocolMassModificationDescriptorIdList();

}
