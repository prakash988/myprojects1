package com.bcpraha.prj.psafs.bl.facade.admin.email;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailNotificationEventType;

/**
 * <p>
 * Title: {@link BCcEmailNotificationConfigurationTestParameter}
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
 * @date 6/12/2023 12:56 PM
 */
public class BCcEmailNotificationConfigurationTestParameter extends BCcCommonTestParameter
		implements BCiEmailNotificationConfigurationTestParameter {

	private final BCcDataId emailNotificationConfigurationId;
	private final BCcDataId marketId;
	private final BCcDataId userId;
	private final String email;
	private final List<BCnEmailNotificationEventType> emailNotificationEventTypeList;
	private final int expectedEmailNotificationConfigurationCount;
	private final BCiEmailNotificationConfigurationExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcEmailNotificationConfigurationTestParameter}.
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aEmailNotificationConfigurationId identifier of the configuration
	 * @param aMarketId identifier of the market
	 * @param aUserId identifier of the user
	 * @param aEmail email
	 * @param aEmailNotificationEventTypeList type list
	 * @param aExpectedEmailNotificationConfigurationCount epxected configuration count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcEmailNotificationConfigurationTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aEmailNotificationConfigurationId,
			BCcDataId aMarketId,
			BCcDataId aUserId,
			String aEmail,
			List<BCnEmailNotificationEventType> aEmailNotificationEventTypeList,
			int aExpectedEmailNotificationConfigurationCount,
			BCiEmailNotificationConfigurationExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		emailNotificationConfigurationId = aEmailNotificationConfigurationId;
		marketId = aMarketId;
		userId = aUserId;
		email = aEmail;
		emailNotificationEventTypeList = aEmailNotificationEventTypeList;
		expectedEmailNotificationConfigurationCount = aExpectedEmailNotificationConfigurationCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiEmailNotificationConfigurationExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public BCcDataId getEmailNotificationConfigurationId() {
		return emailNotificationConfigurationId;
	}

	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	@Override
	public BCcDataId getUserId() {
		return userId;
	}

	@Override
	public String getEmail() {
		return email;
	}

	@Override
	public List<BCnEmailNotificationEventType> getEventTypeList() {
		return emailNotificationEventTypeList;
	}

	@Override
	public int getExpectedEmailNotificationConfigurationCount() {
		return expectedEmailNotificationConfigurationCount;
	}
}
