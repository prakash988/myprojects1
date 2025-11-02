package com.bcpraha.prj.psafs.bl.common;

/**
 * <p>
 * Title: {@link BCxException}
 * </p>
 * <p>
 * Description:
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

public abstract class BCxException extends RuntimeException {

	/**
	 * Constructs {@link BCxException}
	 */
	public BCxException() {}

	/**
	 * Constructs {@link BCxException}
	 * 
	 * @param aMessage Exception message
	 */
	public BCxException(String aMessage) {
		super(aMessage);
	}

	/**
	 * Constructs {@link BCxException}
	 * 
	 * @param aCause Previous exception
	 */
	public BCxException(Throwable aCause) {
		super(aCause);
	}

	/**
	 * Constructs {@link BCxException}
	 * 
	 * @param aMessage Exception message
	 * @param aCause Previous exception
	 */
	public BCxException(String aMessage, Throwable aCause) {
		super(aMessage, aCause);
	}
	
	/**
	 * Serial version UID for serialization interoperability.
	 */
	public static final long serialVersionUID = 1L;

}
