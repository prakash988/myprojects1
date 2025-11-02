package com.bcpraha.prj.sdsc.bl.core.community.forum;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.community.forum.BCiForumDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicArticleSearchIndexEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicEO;

/**
 * <p>
 * Title: {@link BCcForumCoreService}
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
 * @date 19. 12. 2016 12:07:05
 */
@Service
public class BCcForumCoreService extends BCcCommonCoreService implements BCiForumCoreService {

	@Override
	public void updateForumTopicArticleSearchIndex(BCcDataId aForumTopicArticleId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumTopicArticleEO forumTopicArticleEO = forumDAO.getForumTopicArticle(aForumTopicArticleId, LockMode.NONE);
		BCcArticleEO articleEO = forumTopicArticleEO.getArticle();
		BCcForumTopicArticleSearchIndexEO forumTopicArticleSearchIndexEO = forumTopicArticleEO.getForumTopicArticleSearchIndex();

		boolean insertIndex = false;
		if (forumTopicArticleSearchIndexEO == null) {
			forumTopicArticleSearchIndexEO = new BCcForumTopicArticleSearchIndexEO();
			forumTopicArticleSearchIndexEO.setForumTopicArticle(forumTopicArticleEO);
			insertIndex = true;
		}

		String forumTopicName = null;
		if (forumTopicArticleEO.isMainArticle()) {
			BCcForumTopicEO forumTopicEO = forumTopicArticleEO.getForumTopic();
			forumTopicName = forumTopicEO.getForumTopicName();
		}
		forumTopicArticleSearchIndexEO.setForumTopicName(forumTopicName);
		forumTopicArticleSearchIndexEO.setArticleText(articleEO.getArticleText());

		if (insertIndex) {
			forumDAO.insertForumTopicArticleSearchIndex(forumTopicArticleSearchIndexEO);
		}
	}
}
