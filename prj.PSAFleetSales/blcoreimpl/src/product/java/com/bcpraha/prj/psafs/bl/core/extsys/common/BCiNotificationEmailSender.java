package com.bcpraha.prj.psafs.bl.core.extsys.common;

/**
 * <p>
 * Title: {@link BCiNotificationEmailSender}
 * </p>
 * <p>
 * Description: BCiNotificationEmailSender
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/13/2019 10:50 AM
 */
@FunctionalInterface
public interface BCiNotificationEmailSender {

	/**
	 * @param aThrowable throwable
	 * @param aEntryCount entry count
	 * @param aFailedLines failed lines
	 * @param aAdditionalInfo additional info
	 * @param aOperationDuration operation duration
	 */
	void send(Throwable aThrowable, Integer aEntryCount, String[] aFailedLines, String aAdditionalInfo, String aOperationDuration);
}
