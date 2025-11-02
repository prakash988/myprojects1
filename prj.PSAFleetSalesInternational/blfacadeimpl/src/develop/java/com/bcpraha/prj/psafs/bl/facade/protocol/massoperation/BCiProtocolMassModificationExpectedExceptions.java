package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationExpectedExceptions}
 * </p>
 * <p>
 * Description: Protocol mass modification expected exceptions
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
public interface BCiProtocolMassModificationExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected available protocol mass modification leaser list exception
	 */
	Class<?> getExpectedAvailableProtocolMassModificationLeaserListException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedProtocolMassModificationDataConsistencyStateCalculationException();

	/**
	 * @return expected protocol mass viewing internal comment exception
	 */
	Class<?> getExpectedProtocolMassViewingInternalCommentDataException();

	/**
	 * @return expected protocol mass modification internal comment exception
	 */
	Class<?> getExpectedProtocolMassModificationInternalCommentDataException();
}
