package com.bcpraha.prj.hdsm.common.to.common;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.DisableValidation;
import com.bcpraha.common.common.mail.BCiEmailConfigurationTemplateITO;

/**
 * <p>
 * Title: {@link BCiSdpEmailConfigurationTemplateITO}
 * </p>
 * <p>
 * Description:DP email configuration template. It serves for initialization of default fields
 *  initialized in declarative configuration (e.g. Spring configuration in XML).
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 22-08-2023 11:05
 */
@DisableValidation
public interface BCiSdpEmailConfigurationTemplateITO extends BCiInputDataObject, BCiEmailConfigurationTemplateITO {

	/**
	 * @return email addresses of developers (determined by a semicolon)
	 */
	String getDevelopAddress();

}
