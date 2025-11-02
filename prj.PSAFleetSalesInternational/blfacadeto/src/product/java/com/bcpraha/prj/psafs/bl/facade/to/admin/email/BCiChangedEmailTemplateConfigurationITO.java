package com.bcpraha.prj.psafs.bl.facade.to.admin.email;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedEmailTemplateConfigurationITO}
 * </p>
 * <p>
 * Description: Changed Financial Approval Email Configuration ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.09.2022 12:17
 */
@PlTO
public interface BCiChangedEmailTemplateConfigurationITO extends BCiEmailTemplateConfigurationITO, BCiVersionable {

	/**
	 * @return financial approval email configuration id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_EMAIL_TEMPLATE_CONFIGURATION_ENTITY.EMAIL_TEMPLATE_CONFIGURATION_ID_NULLABLE)
	BCcDataId getEmailTemplateConfigurationId();
}
