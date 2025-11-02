package com.bcpraha.prj.sdsc.bl.facade.to.community.forum;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiForumCategoryItemOTO}
 * </p>
 * <p>
 * Description: The forum category item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 9. 10. 2016 20:56:52
 * @version $Rev$
 */
@PlTO(idProperty = "forumCategoryId")
public interface BCiForumCategoryItemOTO extends BCiForumCategoryInfoOTO {

	/**
	 * @return the number of topics
	 */
	@NotNull
	Integer getTopicCount();

	/**
	 * @return the number of articles
	 */
	@NotNull
	Integer getArticleCount();

	/**
	 * @return the last article
	 */
	@Valid
	BCiForumArticleInfoOTO getLastArticle();
}
