package com.bcpraha.prj.sdsc.dal.dao.community.article;

import java.util.Collection;
import java.util.Map;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleImageEO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleLikeEO;

/**
 * <p>
 * Title: {@link BCiArticleDAO}
 * </p>
 * <p>
 * Description: Article DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1527 $
 * @date 19.10.2016 10:07:21
 */
public interface BCiArticleDAO extends BCiCommonDAO {

	/**
	 * Gets the article
	 *
	 * @param aArticleId the identifier of the article
	 * @param aLockMode the lock mode
	 * @return the article
	 */
	BCcArticleEO getArticle(BCcDataId aArticleId, LockMode aLockMode);

	/**
	 * Inserts article
	 *
	 * @param aArticleEO Article EO
	 * @return reloaded article
	 */
	BCcArticleEO insertArticle(BCcArticleEO aArticleEO);

	/**
	 * Deletes article
	 *
	 * @param aArticleEO Article EO
	 */
	void deleteArticle(BCcArticleEO aArticleEO);

	/* Article "like" */

	/**
	 * Gets the article like
	 *
	 * @param aArticleLikeId the identifier of the article like
	 * @param aLockMode the lock mode
	 * @return the article like
	 */
	BCcArticleLikeEO getArticleLike(BCcDataId aArticleLikeId, LockMode aLockMode);

	/**
	 * Finds the article like for the given user
	 *
	 * @param aArticleId the identifier of the article
	 * @param aUserId the identifier of the user (member)
	 * @return the article like or <code>null</code>
	 */
	BCcArticleLikeEO findArticleLike(BCcDataId aArticleId, BCcDataId aUserId);

	/**
	 * Inserts article like
	 *
	 * @param aArticleLikeEO Article like EO
	 * @return reloaded article like
	 */
	BCcArticleLikeEO insertArticleLike(BCcArticleLikeEO aArticleLikeEO);

	/**
	 * Deletes article like
	 *
	 * @param aArticleLikeEO Article like EO
	 */
	void deleteArticleLike(BCcArticleLikeEO aArticleLikeEO);

	/**
	 * Gets the map with the number of likes for the articles
	 *
	 * @param aArticleIdSet the article id set
	 * @return article like count map
	 */
	Map<BCcDataId, Long> getArticleLikeCountMap(
			Collection<BCcDataId> aArticleIdSet);

	/**
	 * Inserts article image
	 *
	 * @param aArticleImageEO article image EO for insertion
	 * @return inserted article image EO
	 */
	BCcArticleImageEO insertArticleImage(BCcArticleImageEO aArticleImageEO);

	/**
	 * Deletes article image
	 *
	 * @param aArticleImageEO article image EO
	 */
	void deleteArticleImage(BCcArticleImageEO aArticleImageEO);

}
