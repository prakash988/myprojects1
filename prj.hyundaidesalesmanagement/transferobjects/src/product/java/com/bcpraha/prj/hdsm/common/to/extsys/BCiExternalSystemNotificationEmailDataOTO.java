package com.bcpraha.prj.hdsm.common.to.extsys;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiExternalSystemNotificationEmailDataOTO}
 * </p>
 * <p>
 * Description: Extsys notification email data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date May 22, 2014 11:37:23 AM
 */
public interface BCiExternalSystemNotificationEmailDataOTO extends BCiOutputDataObject {

	/**
	 * @return user ID
	 */
	String getUserName();

	/**
	 * @return operation name
	 */
	String getOperationName();

	/**
	 * @return stack trace if the operation happened to fail entirely
	 */
	String getStackTrace();

	/**
	 * @return number of successfully imported entries
	 */
	String getSuccessfulEntryCount();

	/**
	 * @return numbers of lines that could not have been processed
	 */
	String[] getFailedLineNumbers();

	/**
	 * @return additional information
	 */
	String getAdditionalInformation();
}
