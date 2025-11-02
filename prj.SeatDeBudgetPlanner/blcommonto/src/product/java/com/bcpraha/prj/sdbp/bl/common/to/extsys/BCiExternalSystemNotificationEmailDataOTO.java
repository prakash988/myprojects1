package com.bcpraha.prj.sdbp.bl.common.to.extsys;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiExternalSystemNotificationEmailDataOTO}
 * </p>
 * <p>
 * Description: Extsys notification email data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 6/15/2020 2:29 PM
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
	 * @return get copy email address
	 */
	String getCcField();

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

	/**
	 * @return operation duration
	 */
	String getOperationDuration();

	/**
	 * @return if email will be send with high priority
	 */
	boolean isHighPriority();
}
