package com.bcpraha.prj.sdsc.bl.core.community.forum;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiForumCoreService}
 * </p>
 * <p>
 * Description: Forum core service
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
 * @date 19. 12. 2016 12:01:54
 */
public interface BCiForumCoreService {

	/**
	 * Updates forum topic article indexed data
	 *
	 * @param aForumTopicArticleId Identifier of the forum topic article
	 */
	void updateForumTopicArticleSearchIndex(BCcDataId aForumTopicArticleId);

}
