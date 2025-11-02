package com.bcpraha.prj.sdsc.bl.common.to.community.forum;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;

/**
 * <p>
 * Title: {@link BCiForumArticleComplaintMailDataOTO}
 * </p>
 * <p>
 * Description: Forum article complaint mail data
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
 * @date 16. 12. 2016 14:43:41
 */
public interface BCiForumArticleComplaintMailDataOTO extends BCiOutputDataObject {

	/**
	 * @return department
	 */
	BCnDepartment getDepartment();

	/**
	 * @return Identifier of the article
	 */
	BCcDataId getArticleId();

	/**
	 * @return Identifier of the topic
	 */
	BCcDataId getForumTopicId();

	/**
	 * @return forum name
	 */
	String getForumName();

	/**
	 * @return forum topic name
	 */
	String getForumTopicName();

	/**
	 * @return author name
	 */
	String getAuthorName();

	/**
	 * @return article create date
	 */
	Date getArticleCreatedAt();

	/**
	 * @return article text
	 */
	String getArticleText();

}
