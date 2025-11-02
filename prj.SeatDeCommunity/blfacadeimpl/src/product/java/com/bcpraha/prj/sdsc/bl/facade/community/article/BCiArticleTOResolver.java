package com.bcpraha.prj.sdsc.bl.facade.community.article;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.community.BCnArticleContext;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCiArticleInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCiChangedArticleITO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;

/**
 * <p>
 * Title: {@link BCiArticleTOResolver}
 * </p>
 * <p>
 * Description: Article TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 163 $
 * @date 19.10.2016 9:52:41
 */
public interface BCiArticleTOResolver {

	/**
	 * Gets the article info
	 *
	 * @param aSessionUser the session user
	 * @param aArticleId Identifier of the article
	 * @param aContext the article context
	 * @return the article info
	 */
	BCiArticleInfoOTO getArticleInfo(
			BCiSessionUser aSessionUser,
			BCcDataId aArticleId,
			BCnArticleContext aContext);

	/**
	 * Gets the article info
	 *
	 * @param aSessionUser the session user
	 * @param aArticleEO the article EO
	 * @param aContext the article context
	 * @return the article info
	 */
	BCiArticleInfoOTO getArticleInfo(
			BCiSessionUser aSessionUser,
			BCcArticleEO aArticleEO,
			BCnArticleContext aContext);

	/**
	 * Creates article
	 *
	 * @param aMemberEO the member EO
	 * @param aArticleTitle the article text if null default title will be generated
	 * @param aArticleText the article text
	 * @return created article
	 */
	BCcArticleEO createArticle(BCcMemberEO aMemberEO, String aArticleTitle, String aArticleText);

	/**
	 * Updates article data
	 *
	 * @param aArticleEO article EO
	 * @param aChangedArticleITO changed article data
	 */
	void updateArticle(BCcArticleEO aArticleEO, BCiChangedArticleITO aChangedArticleITO);

	/**
	 * Updates article
	 *
	 * @param aArticleEO article EO
	 * @param aArticleText article text
	 */
	void updateArticle(BCcArticleEO aArticleEO, String aArticleText);

	/**
	 * Like article
	 *
	 * @param aSessionUser the session user
	 * @param aArticleEO the article
	 * @return like count
	 */
	Integer likeArticle(BCiSessionUser aSessionUser, BCcArticleEO aArticleEO);
}
