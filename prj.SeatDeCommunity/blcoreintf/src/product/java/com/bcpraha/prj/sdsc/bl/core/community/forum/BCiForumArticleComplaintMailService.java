package com.bcpraha.prj.sdsc.bl.core.community.forum;

import com.bcpraha.common.common.mail.BCiEmailConfigurationOTO;
import com.bcpraha.common.util.mail.BCiCommonMailService;
import com.bcpraha.prj.sdsc.bl.common.to.community.forum.BCiForumArticleComplaintMailDataOTO;

/**
 * <p>
 * Title: {@link BCiForumArticleComplaintMailService}
 * </p>
 * <p>
 * Description: Forum article complaint mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16. 12. 2016 14:41:57
 * @version $Rev$
 */
public interface BCiForumArticleComplaintMailService extends BCiCommonMailService<BCiForumArticleComplaintMailDataOTO> {

	/**
	 * @param aForumArticleComplaintMailDataOTO forum article complaint mail data
	 * @return email configuration
	 */
	BCiEmailConfigurationOTO prepareEmailConfiguration(BCiForumArticleComplaintMailDataOTO aForumArticleComplaintMailDataOTO);

}
