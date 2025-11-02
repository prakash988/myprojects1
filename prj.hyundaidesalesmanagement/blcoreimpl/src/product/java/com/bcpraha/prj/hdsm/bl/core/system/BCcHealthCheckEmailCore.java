package com.bcpraha.prj.hdsm.bl.core.system;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.common.BCsBeanUtils;
import com.bcpraha.prj.hdsm.bl.core.common.mail.BCcAbstractEmailCore;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdHealthCheckEmailConfigurationTemplateITO;
import com.bcpraha.prj.hdsm.common.to.common.BCiHealthCheckEmailConfigurationTemplateITO;

/**
 * <p>
 * Title: {@link BCcHealthCheckEmailCore}
 * </p>
 * <p>
 * Description: BCcHealthCheckEmailCore
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 09.09.2020 14:20
 */
@Service
public class BCcHealthCheckEmailCore extends BCcAbstractEmailCore implements BCiHealthCheckEmailCore {
	@Autowired
	@Qualifier(value = "emailHealthCheckEmailConfigurationTemplate")
	BCiHealthCheckEmailConfigurationTemplateITO emailConfigTemplate;

	public void sendEmails(String message)
			throws Exception {

		if (message == null || message == "") {
			return;
		}

		BCcgdHealthCheckEmailConfigurationTemplateITO emailConfig = BCsBeanUtils.copyObjectProperties(
				BCcgdHealthCheckEmailConfigurationTemplateITO.class,
				this.emailConfigTemplate);
		emailConfig.setBody(message);

		this.sendEmail(emailConfig);
	}
}
