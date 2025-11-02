package com.bcpraha.prj.psafs.bl.facade.protocol.request;

/**
 * <p>
 * Title: {@link BCiProtocolRequestAssignmentExpectedExceptions}
 * </p>
 * <p>
 * Description: Protocol request assignment expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.01.2021 13:01
 */
public interface BCiProtocolRequestAssignmentExpectedExceptions {

	/**
	 * @return expected protocol request assignment viewing exception
	 */
	Class<?> getExpectedProtocolRequestAssignmentViewingException();

	/**
	 * @return expected protocol request assignment modification exception
	 */
	Class<?> getExpectedProtocolRequestAssignmentModificationException();

}
