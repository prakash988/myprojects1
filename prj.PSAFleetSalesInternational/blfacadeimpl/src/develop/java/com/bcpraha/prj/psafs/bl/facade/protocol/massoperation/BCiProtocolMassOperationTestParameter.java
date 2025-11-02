package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationContext;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationState;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCnProtocolMassOperationExecutionMode;

/**
 * <p>
 * Title: {@link BCiProtocolMassOperationTestParameter}
 * </p>
 * <p>
 * Description: Protocol mass operation test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.06.2023 12:33
 */
public interface BCiProtocolMassOperationTestParameter extends BCiExpectedExceptionsProvider<BCiProtocolMassOperationExpectedExceptions> {

	/**
	 * @return protocol mass operation filter condition
	 */
	BCiAbstractFilterNode getProtocolMassOperationFilterCondition();

	/**
	 * @return protocol mass operation context
	 */
	BCnProtocolMassOperationContext getProtocolMassOperationContext();

	/**
	 * @return protocol mass operation id
	 */
	BCcDataId getProtocolMassOperationId();

	/**
	 * @return protocol base condition id
	 */
	BCcDataId getProtocolBaseConditionId();

	/**
	 * @return protocol operation descriptor id
	 */
	BCcDataId getProtocolOperationDescriptorId();

	/**
	 * @return execution mode
	 */
	BCnProtocolMassOperationExecutionMode getExecutionMode();

	/**
	 * @return confirmed message code list
	 */
	List<String> getConfirmedMessageCodeList();

	/**
	 * @return expected protocol creation description count
	 */
	Integer getExpectedProtocolCreationDescriptorCount();

	/**
	 * @return expected protocol mass operation count
	 */
	Integer getExpectedProtocolMassOperationCount();

	/**
	 * @return expected protocol operation descriptor count
	 */
	Integer getExpectedProtocolOperationDescriptorCount();

	/**
	 * @return expected protocol mass operation state
	 */
	BCnProtocolMassOperationState getExpectedProtocolMassOperationState();

	/**
	 * @return expected protocol mass operation execution mode list
	 */
	List<BCnProtocolMassOperationExecutionMode> getExpectedProtocolMassOperationExecutionModeList();

	/**
	 * @return is expected execute protocol mass operation success
	 */
	Boolean getIsExpectedExecuteProtocolMassOperationSuccess();

	/**
	 * @return expected confirmed message code list
	 */
	List<String> getExpectedConfirmedMessageCodeList();
}
