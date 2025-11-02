package com.bcpraha.prj.sdsc.bl.common.to.community.member;

import com.bcpraha.common.common.datamng.annotation.DisableValidation;
import com.bcpraha.common.common.mail.BCiEmailConfigurationTemplateITO;

/**
 * <p>
 * Title: {@link BCiMemberNotificationEmailConfigurationTemplateITO}
 * </p>
 * <p>
 * Description: Member notification email configuration template ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 8. 12. 2016 10:50:24
 * @version $Rev$
 */
@DisableValidation
public interface BCiMemberNotificationEmailConfigurationTemplateITO extends BCiEmailConfigurationTemplateITO {

	/**
	 * @return html template path
	 */
	String getHtmlTemplatePath();

	/**
	 * @return activity header
	 */
	String getActivityHeader();

	/**
	 * 
	 * @return activity template
	 */
	String getActivityTemplate();

	/**
	 * @return contact header
	 */
	String getContactHeader();

	/**
	 * @return template
	 */
	String getOutgoingRequestTemplate();

	/**
	 * @return template
	 */
	String getIncomingRequestTemplate();

	/**
	 * @return template
	 */
	String getAcceptedOutgoingRequestTemplate();

	/**
	 * @return template
	 */
	String getAcceptedIncomingRequestTemplate();

	/**
	 * @return template
	 */
	String getDeclinedOutgoingRequestTemplate();

	/**
	 * @return template
	 */
	String getDeclinedIncomingRequestTemplate();
}
