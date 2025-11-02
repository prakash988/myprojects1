package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCiProtocolMassCreationTestParameter}
 * </p>
 * <p>
 * Description: Protocol mass creation test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.06.2023 12:30
 */
public interface BCiProtocolMassCreationTestParameter extends BCiExpectedExceptionsProvider<BCiProtocolMassCreationExpectedExceptions> {

	/**
	 * @return protocol base condition id
	 */
	BCcDataId getProtocolBaseConditionId();

	/**
	 * @return customer id
	 */
	BCcDataId getCustomerId();

	/**
	 * @return protocol mass operation id
	 */
	BCcDataId getProtocolMassOperationId();

	/**
	 * @return mandant id
	 */
	BCcDataId getMandantId();

	/**
	 * @return protocol type id
	 */
	BCcDataId getProtocolTypeId();

	/**
	 * @return ImportProtocolMassCreationDataDocumentName
	 */
	String getImportProtocolMassCreationDataDocumentName();

	/**
	 * @return protocol base condition filter condition
	 */
	BCcFilterBinaryCondition<?> getProtocolMassCreationDescriptorFilterCondition();

	/**
	 * @return expected protocol creation description count
	 */
	Integer getExpectedProtocolCreationDescriptionCount();

}
