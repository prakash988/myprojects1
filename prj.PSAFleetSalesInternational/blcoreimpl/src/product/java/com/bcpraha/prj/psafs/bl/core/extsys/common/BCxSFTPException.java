package com.bcpraha.prj.psafs.bl.core.extsys.common;

import com.bcpraha.prj.psafs.bl.common.BCxException;

/**
 * <p>
 * Title: {@link BCxSFTPException}
 * </p>
 * <p>
 * Description: SFTP exception
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.09.2019 9:00
 */
public class BCxSFTPException extends BCxException {

	/**
	 * @param aMessage message
	 */
	public BCxSFTPException(String aMessage) {
		super(aMessage);
	}

	/**
	 * @param aMessage message
	 * @param aException exception
	 */
	public BCxSFTPException(String aMessage, Throwable aException) {
		super(aMessage, aException);
	}

}