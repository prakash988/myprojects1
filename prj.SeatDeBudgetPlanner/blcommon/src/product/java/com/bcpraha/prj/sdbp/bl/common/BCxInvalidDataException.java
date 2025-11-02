package com.bcpraha.prj.sdbp.bl.common;

/**
 * <p>
 * Title: {@link BCxInvalidDataException}
 * </p>
 * <p>
 * Description: Invalid data exception
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @version $Rev:$
 */

public class BCxInvalidDataException extends BCxBusinessException {

	/**
	 * Constructs {@link BCxInvalidDataException}
	 */
	public BCxInvalidDataException() {}

	/**
	 * Constructs {@link BCxInvalidDataException}
	 * 
	 * @param aMessage Exception message
	 */
	public BCxInvalidDataException(String aMessage) {
		super(aMessage);
	}

	/**
	 * Constructs {@link BCxInvalidDataException}
	 * 
	 * @param aCause Previous exception
	 */
	public BCxInvalidDataException(Throwable aCause) {
		super(aCause);
	}

	/**
	 * Constructs {@link BCxInvalidDataException}
	 * 
	 * @param aMessage Exception message
	 * @param aCause Previous exception
	 */
	public BCxInvalidDataException(String aMessage, Throwable aCause) {
		super(aMessage, aCause);
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	public static final long serialVersionUID = 1L;

}
