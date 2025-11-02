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
public class BCxFatalException extends BCxException {

	/**
	 * Constructs {@link BCxFatalException}
	 * 
	 * @see Exception#Exception()
	 */
	public BCxFatalException() {
		super();
	}

	/**
	 * Constructs {@link BCxFatalException}
	 * 
	 * @param aMessage Exception message
	 * @param aCause Previous exception
	 */
	public BCxFatalException(String aMessage, Throwable aCause) {
		super(aMessage, aCause);
	}

	/**
	 * Constructs {@link BCxFatalException}
	 * 
	 * @param aMessage Exception message
	 */
	public BCxFatalException(String aMessage) {
		super(aMessage);
	}

	/**
	 * Constructs {@link BCxFatalException}
	 * 
	 * @param aCause Previous exception
	 */
	public BCxFatalException(Throwable aCause) {
		super(aCause);
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	private static final long serialVersionUID = 1L;

}
