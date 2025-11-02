package com.bcpraha.prj.sdsc.bl.core.community.forum;

import java.util.Date;

import com.bcpraha.prj.sdsc.bl.core.common.BCiCommonSecurityCondition;

/**
 * <p>
 * Title: {@link BCiForumSecurityCondition}
 * </p>
 * <p>
 * Description: The forum security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 18. 10. 2016 9:06:31
 */
public interface BCiForumSecurityCondition extends BCiCommonSecurityCondition {

	/**
	 * @return the filter for the "activity" flag
	 */
	Boolean getIsActive();

	/**
	 * @return the filter for the "visibility" flag
	 */
	Boolean getIsVisible();

	/**
	 * @return the filter for the "visible since" date
	 */
	Date getVisibleSince();

	/**
	 * @return the filter for the "existence of the forum category" flag
	 */
	Boolean getForumCategoryExist();
}
