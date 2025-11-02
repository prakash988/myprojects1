package com.bcpraha.prj.hdsm.bl.core.common.mail;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.mail.BCiEmailConfigurationITO;
import com.bcpraha.common.util.mail.BCiMailService;
import com.bcpraha.common.util.mail.exception.BCxBadEmailConfigurationException;
import com.bcpraha.common.util.mail.exception.BCxEmailTransferException;

/**
 * <p>
 * Title: {@link BCcAbstractEmailCore}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 14.08.2020 19:23
 */
public class BCcAbstractEmailCore {

	@Autowired
	private BCiMailService mailService;

	protected void sendEmail(final BCiEmailConfigurationITO aEmailConfiguration) throws BCxBadEmailConfigurationException,
			BCxEmailTransferException {
		mailService.sendEmail(aEmailConfiguration);
	}

}
