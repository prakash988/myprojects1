package com.bcpraha.prj.sdsc.bl.common.to.prize;

import com.bcpraha.common.common.datamng.annotation.DisableValidation;
import com.bcpraha.common.common.mail.BCiEmailConfigurationTemplateITO;

/**
 * <p>
 * Title: {@link BCiPrizeRefusalDeadlineNotificationEmailConfigurationTemplateITO}
 * </p>
 * <p>
 * Description: Prize Refusal Deadline Notification Email Configuration Template ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vojtech Foret
 * @date 27.05.2019 9:29
 */
@DisableValidation
public interface BCiPrizeRefusalDeadlineNotificationEmailConfigurationTemplateITO extends BCiEmailConfigurationTemplateITO {

	/**
	 * @return html template path
	 */
	String getHtmlTemplatePath();
}
