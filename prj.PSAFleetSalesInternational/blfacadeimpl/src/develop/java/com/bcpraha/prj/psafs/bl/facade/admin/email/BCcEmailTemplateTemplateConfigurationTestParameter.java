package com.bcpraha.prj.psafs.bl.facade.admin.email;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcEmailTemplateTemplateConfigurationTestParameter}
 * </p>
 * <p>
 * Description: Email Template Configuration Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.09.2022 10:15
 */
public class BCcEmailTemplateTemplateConfigurationTestParameter extends BCcCommonTestParameter
		implements BCiEmailTemplateConfigurationTestParameter {

	private final BCcDataId emailTemplateConfigurationId;
	private final BCnEmailTemplateType emailTemplateType;
	private final BCcDataId marketId;
	private final BCcDataId languageId;
	private final String subject;
	private final String body;
	private final int expectedEmailTemplateConfigurationCount;
	private final BCiEmailTemplateConfigurationExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcEmailTemplateTemplateConfigurationTestParameter}.
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aEmailTemplateConfigurationId email template configuration id
	 * @param aEmailTemplateType financial approval email type
	 * @param aMarketId market id
	 * @param aLanguageId language id
	 * @param aSubject subject
	 * @param aBody body
	 * @param aExpectedEmailTemplateConfigurationCount expected email template configuration count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcEmailTemplateTemplateConfigurationTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aEmailTemplateConfigurationId,
			BCnEmailTemplateType aEmailTemplateType,
			BCcDataId aMarketId,
			BCcDataId aLanguageId,
			String aSubject,
			String aBody,
			int aExpectedEmailTemplateConfigurationCount,
			BCiEmailTemplateConfigurationExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		emailTemplateConfigurationId = aEmailTemplateConfigurationId;
		emailTemplateType = aEmailTemplateType;
		marketId = aMarketId;
		languageId = aLanguageId;
		subject = aSubject;
		body = aBody;
		expectedEmailTemplateConfigurationCount = aExpectedEmailTemplateConfigurationCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getEmailTemplateConfigurationId() {
		return emailTemplateConfigurationId;
	}

	@Override
	public BCnEmailTemplateType getEmailTemplateType() {
		return emailTemplateType;
	}

	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	@Override
	public BCcDataId getLanguageId() {
		return languageId;
	}

	@Override
	public String getSubject() {
		return subject;
	}

	@Override
	public String getBody() {
		return body;
	}

	@Override
	public int getExpectedEmailTemplateConfigurationCount() {
		return expectedEmailTemplateConfigurationCount;
	}

	@Override
	public BCiEmailTemplateConfigurationExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
