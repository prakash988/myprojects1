package com.bcpraha.prj.hdsm.bl.common;


/**
 * <p>
 * Title: {@link BCxBusinessException}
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
 * @version $Rev: 66 $
 */

public abstract class BCxBusinessException extends BCxException {

	/**
	 * Constructs {@link BCxBusinessException}
	 */
	public BCxBusinessException() {}

	/**
	 * Constructs {@link BCxBusinessException}
	 * 
	 * @param aMessage Exception message
	 */
	public BCxBusinessException(String aMessage) {
		super(aMessage);
	}

	/**
	 * Constructs {@link BCxBusinessException}
	 * 
	 * @param aCause Previous exception
	 */
	public BCxBusinessException(Throwable aCause) {
		super(aCause);
	}

	/**
	 * Constructs {@link BCxBusinessException}
	 * 
	 * @param aMessage Exception message
	 * @param aCause Previous exception
	 */
	public BCxBusinessException(String aMessage, Throwable aCause) {
		super(aMessage, aCause);
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	public static final long serialVersionUID = 1L;

}
