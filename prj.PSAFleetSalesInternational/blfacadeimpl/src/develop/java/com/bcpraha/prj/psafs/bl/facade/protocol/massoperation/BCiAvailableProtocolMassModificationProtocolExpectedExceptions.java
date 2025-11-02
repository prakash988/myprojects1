package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiAvailableProtocolMassModificationProtocolExpectedExceptions}
 * </p>
 * <p>
 * Description: Available protocol mass modification protocol expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 03.05.2024 12:54
 */
public interface BCiAvailableProtocolMassModificationProtocolExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return Expected Select Available Protocol Mass Modification Protocol Exception
	 */
	Class<?> getExpectedSelectAvailableProtocolMassModificationProtocolException();

	/**
	 * @return Expected Deselect Available Protocol Mass Modification Protocol Exception
	 */
	Class<?> getExpectedDeselectAvailableProtocolMassModificationProtocolException();

	/**
	 * @return Expected Get Select All Available Protocol Mass Modification Protocols Async Process
	 */
	Class<?> getExpectedGetSelectAllAvailableProtocolMassModificationProtocolsAsyncProcessException();

	/**
	 * @return Expected Get Deselect All Available Protocol Mass Modification Protocols Async Process
	 */
	Class<?> getExpectedGetDeselectAllAvailableProtocolMassModificationProtocolsAsyncProcessException();

	/**
	 * @return Expected Get Invert Available Protocol Mass Modification Protocol Selection Async Process Exception
	 */
	Class<?> getExpectedGetInvertAvailableProtocolMassModificationProtocolSelectionAsyncProcessException();

	/**
	 * @return Expected Protocol Modification Descriptor Creation Exception
	 */
	Class<?> getExpectedProtocolModificationDescriptorCreationException();

	/**
	 * @return Expected Rollback Available Protocol Mass Modification Protocol Transaction Exception
	 */
	Class<?> getExpectedRollbackAvailableProtocolMassModificationProtocolTransactionException();

}
