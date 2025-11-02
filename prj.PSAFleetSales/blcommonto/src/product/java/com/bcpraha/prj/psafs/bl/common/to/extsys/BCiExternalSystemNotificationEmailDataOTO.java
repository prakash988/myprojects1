package com.bcpraha.prj.psafs.bl.common.to.extsys;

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
	 * @return get copy email address
	 */
	String getCcField();

	/**
	 * @return stack trace if the operation happened to fail entirely
	 */
	String getStackTrace();

	/**
	 * @return number of successfully imported entries for PEUGEOT
	 */
	String getPeugeotSuccessfulEntryCount();

	/**
	 * @return number of successfully imported entries for CITROEN
	 */
	String getCitroenSuccessfulEntryCount();

	/**
	 * @return number of successfully imported entries for DS
	 */
	String getDsSuccessfulEntryCount();

	/**
	 * @return numbers of lines that could not have been processed for PEUGEOT
	 */
	String[] getPeugeotFailedLineNumbers();

	/**
	 * @return numbers of lines that could not have been processed for CITROEN
	 */
	String[] getCitroenFailedLineNumbers();

	/**
	 * @return numbers of lines that could not have been processed for DS
	 */
	String[] getDsFailedLineNumbers();

	/**
	 * @return additional information
	 */
	String getAdditionalInformation();

	/**
	 * @return get operation duration
	 */
	String getOperationDuration();

	/**
	 * @return if email will be send with high priority
	 */
	boolean isHighPriority();
}
