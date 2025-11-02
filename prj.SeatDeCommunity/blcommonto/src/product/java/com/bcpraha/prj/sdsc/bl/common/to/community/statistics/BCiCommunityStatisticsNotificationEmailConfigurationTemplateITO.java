package com.bcpraha.prj.sdsc.bl.common.to.community.statistics;

import com.bcpraha.common.common.datamng.annotation.DisableValidation;
import com.bcpraha.common.common.mail.BCiEmailConfigurationTemplateITO;

/**
 * <p>
 * Title: {@link BCiCommunityStatisticsNotificationEmailConfigurationTemplateITO}
 * </p>
 * <p>
 * Description: Community statistics notification email configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27. 1. 2017 14:02:05
 * @version $Rev$
 */
@DisableValidation
public interface BCiCommunityStatisticsNotificationEmailConfigurationTemplateITO extends BCiEmailConfigurationTemplateITO {

	/**
	 * @return html template path
	 */
	String getHtmlTemplatePath();
}
