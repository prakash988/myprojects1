package com.bcpraha.prj.sdsc.bl.common.to.community.activity;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCommunityActivityMailDataOTO}
 * </p>
 * <p>
 * Description: Community activity mail data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19. 12. 2016 13:29:38
 * @version $Rev$
 */
public interface BCiCommunityActivityMailDataOTO extends BCiOutputDataObject {

	/**
	 * @return the date/time of the activity
	 */
	Date getActivityAt();

	/**
	 * @return activity text
	 */
	String getText();

}
