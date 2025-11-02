package com.bcpraha.prj.sdsc.bl.facade.community.forum;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.community.member.BCiMemberTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumArticleInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberInfoOTO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;

/**
 * <p>
 * Title: {@link BCcForumTOResolver}
 * </p>
 * <p>
 * Description: Forum TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1665 $
 * @date 6.12.2016 23:35:30
 */
@Service
public class BCcForumTOResolver extends BCcCommonTOResolver implements BCiForumTOResolver {

	@Autowired
	private BCcForumTOHelper forumTOHelper;

	@Autowired
	private BCiMemberTOResolver memberTOResolver;

	@Override
	public BCiForumArticleInfoOTO resolveForumArticleInfo(
			BCiSessionUser aSessionUser,
			BCcForumTopicArticleEO aForumTopicArticleEO,
			Map<BCcMemberEO, BCiMemberInfoOTO> aMemberMap) {

		BCcArticleEO articleEO = aForumTopicArticleEO.getArticle();
		BCcMemberEO memberEO = articleEO.getMember();

		BCiMemberInfoOTO authorOTO = resolveOTOMap(memberEO, aMemberMap, e -> memberTOResolver.getMemberInfo(aSessionUser, memberEO));

		BCiForumArticleInfoOTO forumArticleInfoOTO = forumTOHelper.fillForumArticleInfoOTO(
				new BCcgdForumArticleInfoOTO(),
				aForumTopicArticleEO,
				authorOTO);
		return forumArticleInfoOTO;
	}
}
