package com.bcpraha.prj.psafs.bl.facade.admin.email;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailNotificationEventType;

/**
 * <p>
 * Title: {@link BCiEmailNotificationConfigurationTestParameter}
 * </p>
 * <p>
 * Description: Email notification configuration test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 6/12/2023 12:39 PM
 */
public interface BCiEmailNotificationConfigurationTestParameter
		extends BCiCommonTestParameter, BCiExpectedExceptionsProvider<BCiEmailNotificationConfigurationExpectedExceptions> {

	/**
	 * @return email notification configuration id
	 */
	BCcDataId getEmailNotificationConfigurationId();

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return user id
	 */
	BCcDataId getUserId();

	/**
	 * @return email
	 */
	String getEmail();

	/**
	 * @return event type list
	 */
	List<BCnEmailNotificationEventType> getEventTypeList();

	/**
	 * @return expected number of found email notification configuration
	 */
	int getExpectedEmailNotificationConfigurationCount();
}
