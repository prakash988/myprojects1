package com.bcpraha.prj.psafs.bl.core.admin;

import java.util.Collection;

import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketSecurityCondition;

/**
 * <p>
 * Title: {@link BCiEmailTemplateConfigurationSecurityCondition}
 * </p>
 * <p>
 * Description: Email template type collection
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.06.2023 16:20
 */
public interface BCiEmailTemplateConfigurationSecurityCondition extends BCiGeneralMarketSecurityCondition {

	/**
	 * @return email template type collection
	 */
	Collection<BCnEmailTemplateType> getEmailTemplateTypeCollection();

}
