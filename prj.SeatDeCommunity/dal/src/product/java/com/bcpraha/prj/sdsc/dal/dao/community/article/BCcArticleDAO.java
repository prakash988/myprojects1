package com.bcpraha.prj.sdsc.dal.dao.community.article;

import java.util.Collection;
import java.util.Map;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleImageEO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleLikeEO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcgArticleLikeEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcArticleDAO}
 * </p>
 * <p>
 * Description: Article DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 16.09.2021 11:19
 */
@Repository
public class BCcArticleDAO extends BCcCommonDAO implements BCiArticleDAO {

	@Override
	public BCcArticleEO getArticle(BCcDataId aArticleId, LockMode aLockMode) {
		BCcArticleEO articleEO = resolveData(BCcArticleEO.class, aArticleId, aLockMode);
		return articleEO;
	}

	@Override
	public BCcArticleEO insertArticle(BCcArticleEO aArticleEO) {
		BCcArticleEO articleEO = insertData(aArticleEO, true);
		return articleEO;
	}

	@Override
	public void deleteArticle(BCcArticleEO aArticleEO) {
		deleteData(aArticleEO);
	}

	@Override
	public BCcArticleLikeEO getArticleLike(BCcDataId aArticleLikeId, LockMode aLockMode) {
		BCcArticleLikeEO articleLikeEO = resolveData(BCcArticleLikeEO.class, aArticleLikeId, aLockMode);
		return articleLikeEO;
	}

	@Override
	public BCcArticleLikeEO findArticleLike(BCcDataId aArticleId, BCcDataId aUserId) {
		BCcgArticleLikeEOMetadata metadata = BCcgArticleLikeEOMetadata.articleLike;
		HibernateQuery<BCcArticleLikeEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.article.articleId.eq(aArticleId));
		query.where(metadata.member.user.userId.eq(aUserId));

		BCcArticleLikeEO articleLikeEO = findUniqueByQuery(query, false);
		return articleLikeEO;
	}

	@Override
	public BCcArticleLikeEO insertArticleLike(BCcArticleLikeEO aArticleLikeEO) {
		BCcArticleLikeEO articleLikeEO = insertData(aArticleLikeEO, true);

		BCcArticleEO articleEO = articleLikeEO.getArticle();
		articleEO.getArticleLikeCollection().add(articleLikeEO);

		return articleLikeEO;
	}

	@Override
	public void deleteArticleLike(BCcArticleLikeEO aArticleLikeEO) {
		BCcArticleEO articleEO = aArticleLikeEO.getArticle();
		articleEO.getArticleLikeCollection().remove(aArticleLikeEO);

		deleteData(aArticleLikeEO);
	}

	@Override
	public Map<BCcDataId, Long> getArticleLikeCountMap(Collection<BCcDataId> aArticleIdSet) {
		BCcgArticleLikeEOMetadata metadata = BCcgArticleLikeEOMetadata.articleLike;
		HibernateQuery<BCcArticleLikeEO> query = createDetachedQueryFrom(metadata);

		if (aArticleIdSet != null) {
			query.where(metadata.article.articleId.in(aArticleIdSet, true));
		}

		Map<BCcDataId, Long> articleLikeCountMap = getAsKeyValueProjection(query, metadata.article.articleId, metadata.articleLikeId.count());

		return articleLikeCountMap;
	}

	@Override
	public BCcArticleImageEO insertArticleImage(BCcArticleImageEO aArticleImageEO) {
		BCcArticleImageEO articleImageEO = insertData(aArticleImageEO, true);

		BCcArticleEO articleEO = articleImageEO.getArticle();
		articleEO.getArticleImageCollection().add(articleImageEO);

		return articleImageEO;
	}

	@Override
	public void deleteArticleImage(BCcArticleImageEO aArticleImageEO) {
		BCcArticleEO articleEO = aArticleImageEO.getArticle();
		articleEO.getArticleImageCollection().remove(aArticleImageEO);

		deleteData(aArticleImageEO);
	}
}
