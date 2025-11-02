package com.bcpraha.prj.psafs.bl.core.extsys.common;

/**
 * <p>
 * Title: {@link BCxLoadDataException}
 * </p>
 * <p>
 * Description: Load Runtime Exception
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/13/2019 2:11 PM
 */
public class BCxLoadDataException extends RuntimeException {

	/**
	 * @param aMessage message
	 * @param aCause cause
	 */
	public BCxLoadDataException(String aMessage, Throwable aCause) {
		super(aMessage, aCause);
	}
}
