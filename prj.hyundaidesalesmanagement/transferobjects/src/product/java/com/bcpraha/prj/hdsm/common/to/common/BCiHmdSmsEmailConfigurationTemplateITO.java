package com.bcpraha.prj.hdsm.common.to.common;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.DisableValidation;
import com.bcpraha.common.common.mail.BCiEmailConfigurationTemplateITO;

/**
 * <p>
 * Title: {@link BCiHmdSmsEmailConfigurationTemplateITO}
 * </p>
 * <p>
 * Description: Email configuration template. It contains developAddress for sending of hidden BCC and in case of test environments for the only TO address.
 * It serves for initialization of default fields initialized in declarative configuration (e.g. Spring configuration in XML).
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 11.08.2020 20:09
 */
@DisableValidation
public interface BCiHmdSmsEmailConfigurationTemplateITO extends BCiInputDataObject, BCiEmailConfigurationTemplateITO {

	/**
	 * @return email addresses of developers (determined by a semicolon)
	 */
	String getDevelopAddress();
}
