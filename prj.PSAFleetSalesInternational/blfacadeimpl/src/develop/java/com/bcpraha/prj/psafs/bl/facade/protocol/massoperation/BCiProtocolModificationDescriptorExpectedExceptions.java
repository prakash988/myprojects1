package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiProtocolModificationDescriptorExpectedExceptions}
 * </p>
 * <p>
 * Description: Protocol Modification Descriptor Expected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 22.04.2024 13:59
 */
public interface BCiProtocolModificationDescriptorExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected start transaction exception
	 */
	Class<?> getExpectedStartTransactionException();

	/**
	 * @return expected select protocol modification descriptor exception
	 */
	Class<?> getExpectedSelectProtocolModificationDescriptorException();

	/**
	 * @return expected deselect protocol modification descriptor exception
	 */
	Class<?> getExpectedDeselectProtocolModificationDescriptorException();

	/**
	 * @return expected select all protocol modification descriptors exception
	 */
	Class<?> getExpectedSelectAllProtocolModificationDescriptorsException();

	/**
	 * @return expected deselect all protocol modification descriptors exception
	 */
	Class<?> getExpectedDeselectAllProtocolModificationDescriptorsException();

	/**
	 * @return expected get Invert Protocol Modification Descriptor Selection Async Process exception
	 */
	Class<?> getExpectedGetInvertProtocolModificationDescriptorSelectionAsyncProcess();

	/**
	 * @return expected get Protocol Modification Descriptor Message List exception
	 */
	Class<?> getExpectedGetProtocolModificationDescriptorMessageListException();

	/**
	 * @return expected rollback protocol modification descriptor transaction exception
	 */
	Class<?> getExpectedRollbackProtocolModificationDescriptorTransactionException();

	/**
	 * @return expected protocol modification descriptor car model browse view exception
	 */
	Class<?> getExpectedProtocolModificationDescriptorCarModelBrowseViewException();

	/**
	 * @return Expected Protocol Modification Descriptor Car Model Export Exception
	 */
	Class<?> getExpectedProtocolModificationDescriptorCarModelExportException();
}
