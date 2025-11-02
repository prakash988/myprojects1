package com.bcpraha.prj.sdsc.bl.facade.community.forum;

import java.util.Map;

import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.common.BCiCommonTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberInfoOTO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;

/**
 * <p>
 * Title: {@link BCiForumTOResolver}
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
 * @date 6.12.2016 23:35:41
 * @version $Rev: 163 $
 */
public interface BCiForumTOResolver extends BCiCommonTOResolver {

	/**
	 * Resolves the forum article info
	 * 
	 *
	 * @param aSessionUser the session user
	 * @param aForumTopicArticleEO the forum topic article EO
	 * @param aMemberMap the map with the cached members
	 * @return the forum article item
	 */
	BCiForumArticleInfoOTO resolveForumArticleInfo(
			BCiSessionUser aSessionUser,
			BCcForumTopicArticleEO aForumTopicArticleEO,
			Map<BCcMemberEO, BCiMemberInfoOTO> aMemberMap);

}
