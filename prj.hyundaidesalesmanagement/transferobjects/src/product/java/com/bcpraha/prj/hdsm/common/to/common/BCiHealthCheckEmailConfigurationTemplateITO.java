package com.bcpraha.prj.hdsm.common.to.common;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.DisableValidation;
import com.bcpraha.common.common.mail.BCiEmailConfigurationTemplateITO;

/**
 * <p>
 * Title: {@link BCiHealthCheckEmailConfigurationTemplateITO}
 * </p>
 * <p>
 * Description: BCiHealthCheckEmailConfigurationTemplateITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 09.09.2020 14:10
 */
@DisableValidation
public interface BCiHealthCheckEmailConfigurationTemplateITO extends BCiInputDataObject, BCiEmailConfigurationTemplateITO {
	/**
	 * @return email addresses of developers (determined by a semicolon)
	 */
	String getDevelopAddress();
}
