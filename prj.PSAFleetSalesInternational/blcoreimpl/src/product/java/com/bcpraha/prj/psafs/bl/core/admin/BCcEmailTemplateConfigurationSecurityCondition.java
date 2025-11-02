package com.bcpraha.prj.psafs.bl.core.admin;

import java.util.Collection;

import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.bl.core.common.BCcGeneralMarketSecurityCondition;

/**
 * <p>
 * Title: {@link BCcEmailTemplateConfigurationSecurityCondition}
 * </p>
 * <p>
 * Description: Email template configuration security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.06.2023 16:23
 */
public class BCcEmailTemplateConfigurationSecurityCondition extends BCcGeneralMarketSecurityCondition
		implements BCiEmailTemplateConfigurationSecurityCondition {

	private final Collection<BCnEmailTemplateType> emailTemplateTypeCollection;

	public BCcEmailTemplateConfigurationSecurityCondition(
			BCiMarketCondition aMarketCondition,
			Collection<BCnEmailTemplateType> aEmailTemplateTypeCollection) {
		super(aMarketCondition);
		emailTemplateTypeCollection = aEmailTemplateTypeCollection;
	}

	@Override
	public Collection<BCnEmailTemplateType> getEmailTemplateTypeCollection() {
		return emailTemplateTypeCollection;
	}
}
