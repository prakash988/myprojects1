package com.bcpraha.prj.psafs.bl.facade.admin.email;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiEmailTemplateConfigurationTestParameter}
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
 * @date 20.09.2022 10:10
 */
public interface BCiEmailTemplateConfigurationTestParameter extends BCiCommonTestParameter,
		BCiExpectedExceptionsProvider<BCiEmailTemplateConfigurationExpectedExceptions> {

	/**
	 * @return email template configuration id
	 */
	BCcDataId getEmailTemplateConfigurationId();

	/**
	 * @return financial approval email type
	 */
	BCnEmailTemplateType getEmailTemplateType();

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return language id
	 */
	BCcDataId getLanguageId();

	/**
	 * @return subject
	 */
	String getSubject();

	/**
	 * @return body
	 */
	String getBody();

	/**
	 * @return expected number of found email template configuration
	 */
	int getExpectedEmailTemplateConfigurationCount();
}
