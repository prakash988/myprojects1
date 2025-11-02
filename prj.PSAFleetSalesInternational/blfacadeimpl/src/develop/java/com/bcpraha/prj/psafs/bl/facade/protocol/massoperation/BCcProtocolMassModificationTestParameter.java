package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationTestParameter}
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
 * @date 26.04.2024 10:22
 */
public class BCcProtocolMassModificationTestParameter implements BCiProtocolMassModificationTestParameter {

	private final BCcDataId protocolBaseConditionId;
	private final BCcDataId protocolMassOperationId;
	private final String operationName;
	private final String internalComment;
	private final Date protocolUpdateValidSince;
	private final Date addLeasersValidSince;
	private final Date addLeasersValidUntil;
	private final List<BCcDataId> leasersIdList;
	private final Date protocolValidityUpdateValidUntil;
	private final BCnProtocolMassOperationType protocolMassOperationType;
	private final List<BCnProtocolMassOperationType> expectedProtocolMassOperationTypeList;
	private final BCiProtocolMassModificationExpectedExceptions expectedExceptions;
	private final List<BCcDataId> protocolMassModificationDescriptorIdList;

	/**
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aOperationName operation name
	 * @param aOperationName internal comment
	 * @param aProtocolUpdateValidSince protocol update data valid since
	 * @param aAddLeasersValidSince add leaser data valid since
	 * @param aAddLeasersValidUntil add leaser data valid until
	 * @param aLeasersIdList add leaser data leaser id list
	 * @param aProtocolValidityUpdateValidUntil protocol validity update valid until
	 * @param aProtocolMassOperationType protocol mass operation type
	 * @param aProtocolMassModificationDescriptorIdList descirptor ids
	 * @param aExpectedProtocolMassOperationTypeList list of expected protocol mass operation types
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolMassModificationTestParameter(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aProtocolMassOperationId,
			String aOperationName,
			String aInternalComment,
			Date aProtocolUpdateValidSince,
			Date aAddLeasersValidSince,
			Date aAddLeasersValidUntil,
			List<BCcDataId> aLeasersIdList,
			Date aProtocolValidityUpdateValidUntil,
			BCnProtocolMassOperationType aProtocolMassOperationType,
			List<BCnProtocolMassOperationType> aExpectedProtocolMassOperationTypeList,
			List<BCcDataId> aProtocolMassModificationDescriptorIdList,
			BCiProtocolMassModificationExpectedExceptions aExpectedExceptions) {

		protocolBaseConditionId = aProtocolBaseConditionId;
		protocolMassOperationId = aProtocolMassOperationId;
		operationName = aOperationName;
		internalComment = aInternalComment;
		protocolUpdateValidSince = aProtocolUpdateValidSince;
		addLeasersValidSince = aAddLeasersValidSince;
		addLeasersValidUntil = aAddLeasersValidUntil;
		leasersIdList = aLeasersIdList;
		protocolValidityUpdateValidUntil = aProtocolValidityUpdateValidUntil;
		protocolMassOperationType = aProtocolMassOperationType;
		expectedProtocolMassOperationTypeList = aExpectedProtocolMassOperationTypeList;
		expectedExceptions = aExpectedExceptions;
		protocolMassModificationDescriptorIdList = aProtocolMassModificationDescriptorIdList;
	}

	@Override
	public BCcDataId getProtocolBaseConditionId() {
		return protocolBaseConditionId;
	}

	@Override
	public BCcDataId getProtocolMassOperationId() {
		return protocolMassOperationId;
	}

	@Override
	public String getOperationName() {
		return operationName;
	}

	@Override
	public String getInternalComment() {
		return internalComment;
	}

	@Override
	public Date getProtocolUpdateValidSince() {
		return protocolUpdateValidSince;
	}

	@Override
	public Date getAddLeasersValidSince() {
		return addLeasersValidSince;
	}

	@Override
	public Date getAddLeasersValidUntil() {
		return addLeasersValidUntil;
	}

	@Override
	public List<BCcDataId> getLeasersIdList() {
		return leasersIdList;
	}

	@Override
	public Date getProtocolValidityUpdateValidUntil() {
		return protocolValidityUpdateValidUntil;
	}

	@Override
	public BCnProtocolMassOperationType getProtocolMassOperationType() {
		return protocolMassOperationType;
	}

	@Override
	public List<BCnProtocolMassOperationType> getExpectedProtocolMassOperationTypeList() {
		return expectedProtocolMassOperationTypeList;
	}

	@Override
	public BCiProtocolMassModificationExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public List<BCcDataId> getProtocolMassModificationDescriptorIdList() {
		return protocolMassModificationDescriptorIdList;
	}
}
