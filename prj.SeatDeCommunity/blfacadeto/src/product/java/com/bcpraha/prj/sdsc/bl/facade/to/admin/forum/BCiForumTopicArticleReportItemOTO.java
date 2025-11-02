package com.bcpraha.prj.sdsc.bl.facade.to.admin.forum;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCiForumTopicArticleReportItemOTO}
 * </p>
 * <p>
 * Description: The forum topic article report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 31. 07. 2017 22:38:56
 * @version $Rev$
 */
@PlTO
public interface BCiForumTopicArticleReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return Identifier of the article
	 */
	BCcDataId getArticleId();

	/**
	 * @return Identifier of the topic
	 */
	BCcDataId getForumTopicId();

	/**
	 * @return article create/change date
	 */
	Date getArticleChangedAt();

	/**
	 * @return author name
	 */
	String getAuthorName();

	/**
	 * @return article text
	 */
	String getArticleText();

}
