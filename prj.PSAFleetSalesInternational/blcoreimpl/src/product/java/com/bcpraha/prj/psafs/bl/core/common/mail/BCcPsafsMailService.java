package com.bcpraha.prj.psafs.bl.core.common.mail;

import java.util.Properties;

import com.bcpraha.common.util.mail.BCcMailService;

/**
 * <p>
 * Title: {@link BCcPsafsMailService}
 * </p>
 * <p>
 * Description: psafsi mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 06.08.2024 15:32
 */
public class BCcPsafsMailService extends BCcMailService {

	@Override
	protected void modifyMailServerConfigurationProperties(Properties aProperties) {
		aProperties.put("mail.smtp.starttls.enable", false);
		aProperties.put("mail.smtp.starttls.required", false);
	}
}
