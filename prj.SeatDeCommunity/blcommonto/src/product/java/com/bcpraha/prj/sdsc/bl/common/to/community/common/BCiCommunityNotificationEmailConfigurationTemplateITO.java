package com.bcpraha.prj.sdsc.bl.common.to.community.common;

import com.bcpraha.common.common.datamng.annotation.DisableValidation;
import com.bcpraha.common.common.mail.BCiEmailConfigurationTemplateITO;

/**
 * <p>
 * Title: {@link BCiCommunityNotificationEmailConfigurationTemplateITO}
 * </p>
 * <p>
 * Description: The community notification email configuration template ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 19. 12. 2016 9:32:41
 */
@DisableValidation
public interface BCiCommunityNotificationEmailConfigurationTemplateITO extends BCiEmailConfigurationTemplateITO {

	/**
	 * @return no article html template path
	 */
	String getNoArticleHtmlTemplatePath();

	/**
	 * @return html template path
	 */
	String getHtmlTemplatePath();

	/**
	 * @return html template path
	 */
	String getTopicHtmlTemplatePath();

}
