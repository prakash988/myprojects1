package com.bcpraha.prj.psafs.bl.facade.to.admin.email;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateContext;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiEmailTemplateConfigurationITO}
 * </p>
 * <p>
 * Description: Financial Approval Email Configuration ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.09.2022 11:41
 */
@PlTO
public interface BCiEmailTemplateConfigurationITO extends BCiInputDataObject {

	/**
	 *
	 * @return template context
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.EMAIL_TEMPLATE_TYPE_NULLABLE)
	BCnEmailTemplateContext getEmailTemplateContext();

	/**
	 * @return financial approval email type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.EMAIL_TEMPLATE_TYPE_NULLABLE)
	BCnEmailTemplateType getEmailTemplateType();

	/**
	 * @return market id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.MARKET_ID_NULLABLE)
	BCcDataId getMarketId();

	/**
	 * @return language id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.LANGUAGE_ID_NULLABLE)
	BCcDataId getLanguageId();

	/**
	 * @return subject
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.SUBJECT_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.SUBJECT_LENGTH)
	String getSubject();

	/**
	 * @return body
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.BODY_NULLABLE)
	String getBody();
}
