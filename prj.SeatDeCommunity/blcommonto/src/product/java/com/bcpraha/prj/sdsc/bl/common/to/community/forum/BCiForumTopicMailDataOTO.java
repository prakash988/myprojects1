package com.bcpraha.prj.sdsc.bl.common.to.community.forum;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiForumTopicMailDataOTO}
 * </p>
 * <p>
 * Description: Forum topic mail data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.11.2017 12:11
 */
public interface BCiForumTopicMailDataOTO extends BCiOutputDataObject {

	/**
	 * @return forum name
	 */
	String getForumName();

	/**
	 * @return forum name
	 */
	String getForumCategoryName();

	/**
	 * @return forum topic name
	 */
	String getForumTopicName();

}
