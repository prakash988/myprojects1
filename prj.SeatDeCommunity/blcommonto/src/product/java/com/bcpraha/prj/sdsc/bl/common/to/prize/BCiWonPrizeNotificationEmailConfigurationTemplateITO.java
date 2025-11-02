package com.bcpraha.prj.sdsc.bl.common.to.prize;

import com.bcpraha.common.common.datamng.annotation.DisableValidation;
import com.bcpraha.common.common.mail.BCiEmailConfigurationTemplateITO;

/**
 * <p>
 * Title: {@link BCiWonPrizeNotificationEmailConfigurationTemplateITO}
 * </p>
 * <p>
 * Description: Won Prize Notification Email Configuration Template ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vojtech Foret
 * @date 24.05.2019 10:43
 */
@DisableValidation
public interface BCiWonPrizeNotificationEmailConfigurationTemplateITO extends BCiEmailConfigurationTemplateITO {

	/**
	 * @return html template path
	 */
	String getHtmlTemplatePath();
}
