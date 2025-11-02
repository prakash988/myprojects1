package com.bcpraha.prj.sdsc.dal.dao.community.gallery;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.apache.lucene.analysis.Analyzer;
import org.apache.lucene.search.Query;
import org.hibernate.LockMode;
import org.hibernate.search.FullTextSession;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.search.BCcFullTextHighlighter;
import com.bcpraha.common.hibernate.search.BCcFullTextQueryBuilder;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcFullTextSearchExecutor;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryKeywordEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaLikeEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaSearchIndexEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGallerySettingEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcgGalleryEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcgGalleryKeywordEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcgGalleryMediaArticleEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcgGalleryMediaEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcgGalleryMediaLikeEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcgGallerySettingEOMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcGalleryDAO}
 * </p>
 * <p>
 * Description: Gallery DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/15/2019 2:49 PM
 */

@Repository
public class BCcGalleryDAO extends BCcCommonDAO implements BCiGalleryDAO {

	@Override
	public BCcGalleryEO getGallery(BCcDataId aGalleryId, LockMode aLockMode) {
		BCcGalleryEO galleryEO = resolveData(BCcGalleryEO.class, aGalleryId, aLockMode);
		return galleryEO;
	}

	@Override
	public BCcGalleryEO findGalleryByName(BCcDataId aDepartmentId, String aGalleryName) {
		BCcgGalleryEOMetadata galleryMetadata = BCcgGalleryEOMetadata.gallery;
		HibernateQuery<BCcGalleryEO> query = createDetachedQueryFrom(galleryMetadata);

		query.where(galleryMetadata.department.departmentId.eq(aDepartmentId));
		query.where(galleryMetadata.galleryName.eq(aGalleryName));

		BCcGalleryEO galleryEO = findUniqueByQuery(query, false);
		return galleryEO;
	}

	@Override
	public BCcGalleryEO insertGallery(BCcGalleryEO aGalleryEO) {
		BCcGalleryEO galleryEO = insertData(aGalleryEO, true);
		return galleryEO;
	}

	@Override
	public void deleteGallery(BCcGalleryEO aGalleryEO) {
		deleteData(aGalleryEO);
	}

	@Override
	public List<BCcGalleryEO> getGalleryList(
			BCcDataId aDepartmentId, String aSearchPattern, Boolean aActive, Boolean aVisible, Integer aStartIndex, Integer aRecordCount) {

		BCcgGalleryEOMetadata galleryMetadata = BCcgGalleryEOMetadata.gallery;
		HibernateQuery<BCcGalleryEO> query = createDetachedQueryFrom(galleryMetadata);

		BCsCommonDaoUtils.appendGalleryConditions(query, galleryMetadata, aDepartmentId, null, aActive, aVisible);

		List<BCcGalleryEO> galleryList;
		if (StringUtils.isNotBlank(aSearchPattern)) {
			FullTextSession fullTextSession = getFullTextSession();
			BCcFullTextSearchExecutor fullTextSearchExecutor = getFullTextSearchExecutor();
			BCcFullTextQueryBuilder fullTextQueryBuilder = new BCcFullTextQueryBuilder(fullTextSession);

			Query fullTextQuery = fullTextQueryBuilder.buildQuery(
					BCcGalleryEO.class,
					aSearchPattern,
					BCcgEntityMetadata.GALLERY_EO.GALLERY_NAME,
					BCcgEntityMetadata.GALLERY_EO.GALLERY_DESCRIPTION);

			galleryList = fullTextSearchExecutor.getSortedFullTextResultList(
					fullTextSession.createFullTextQuery(fullTextQuery, BCcGalleryEO.class),
					query,
					galleryMetadata.galleryId,
					e -> e,
					BCcGalleryEO::getGalleryId,
					aStartIndex,
					aRecordCount);
		}
		else {
			query.orderBy(galleryMetadata.sortOrder.desc());
			galleryList = findAll(query, aStartIndex, aRecordCount);
		}

		return galleryList;
	}

	@Override
	public Long getGalleryCount(BCcDataId aDepartmentId, String aSearchPattern, Boolean aActive, Boolean aVisible) {
		BCcgGalleryEOMetadata galleryMetadata = BCcgGalleryEOMetadata.gallery;
		HibernateQuery<BCcGalleryEO> query = createDetachedQueryFrom(galleryMetadata);

		BCsCommonDaoUtils.appendGalleryConditions(query, galleryMetadata, aDepartmentId, null, aActive, aVisible);

		Long count;
		if (StringUtils.isNotBlank(aSearchPattern)) {
			FullTextSession fullTextSession = getFullTextSession();
			BCcFullTextSearchExecutor fullTextSearchExecutor = getFullTextSearchExecutor();
			BCcFullTextQueryBuilder fullTextQueryBuilder = new BCcFullTextQueryBuilder(fullTextSession);

			Query fullTextQuery = fullTextQueryBuilder.buildQuery(
					BCcGalleryEO.class,
					aSearchPattern,
					BCcgEntityMetadata.GALLERY_EO.GALLERY_NAME,
					BCcgEntityMetadata.GALLERY_EO.GALLERY_DESCRIPTION);

			count = fullTextSearchExecutor.getFullTextResultTotalCount(
					fullTextSession.createFullTextQuery(fullTextQuery, BCcGalleryEO.class), query, galleryMetadata.galleryId);
		}
		else {
			count = getCount(query);
		}

		return count;
	}

	@Override
	public Integer getMaximalGallerySortOrder() {
		BCcgGalleryEOMetadata galleryMetadata = BCcgGalleryEOMetadata.gallery;
		HibernateQuery<BCcGalleryEO> query = createDetachedQueryFrom(galleryMetadata);

		Integer maxSortOrder = findUniqueByQuery(query.select(galleryMetadata.sortOrder.max()), false);
		return maxSortOrder == null ? 0 : maxSortOrder;
	}

	@Override
	public Map<BCcDataId, String> getGalleryDescriptionHighlightedMap(String aSearchPattern, List<BCcGalleryEO> aGalleryList) {
		FullTextSession fullTextSession = getFullTextSession();
		Analyzer analyzer = fullTextSession.getSearchFactory().getAnalyzer(BCsCommonDaoConsts.FULL_TEXT_SEARCH_HTML_ANALYZER_NAME);

		BCcFullTextQueryBuilder fullTextQueryBuilder = new BCcFullTextQueryBuilder(fullTextSession);
		Query query = fullTextQueryBuilder.buildQuery(BCcGalleryEO.class, aSearchPattern, BCcgEntityMetadata.GALLERY_EO.GALLERY_DESCRIPTION);
		BCcFullTextHighlighter highlighter = new BCcFullTextHighlighter(query);

		Map<BCcDataId, String> map = new HashMap<>();

		for (BCcGalleryEO galleryEO : aGalleryList) {
			BCcDataId galleryId = galleryEO.getGalleryId();

			String highlightedFragment = highlighter.getHighlightedValue(
					galleryEO.getGalleryDescription(), BCcgEntityMetadata.GALLERY_EO.GALLERY_DESCRIPTION, analyzer, 1);

			if (highlightedFragment != null) {
				map.put(galleryId, highlightedFragment);
			}
		}

		return map;
	}

	@Override
	public Map<BCcDataId, Long> getGalleryLikeCountMap(BCcDataId[] aGalleryIds, Boolean aActive, Boolean aVisible) {
		BCcgGalleryMediaLikeEOMetadata galleryMediaLikeMetadata = BCcgGalleryMediaLikeEOMetadata.galleryMediaLike;
		HibernateQuery<BCcGalleryMediaLikeEO> query = createDetachedQueryFrom(galleryMediaLikeMetadata);

		BCcgGalleryMediaEOMetadata galleryMediaMetadata = BCcgGalleryMediaEOMetadata.galleryMedia;
		query.innerJoin(galleryMediaLikeMetadata.galleryMedia, galleryMediaMetadata);

		BCsCommonDaoUtils.appendGalleryConditions(query, galleryMediaMetadata.gallery, null, aGalleryIds, aActive, aVisible);
		BCsCommonDaoUtils.appendGalleryMediaConditions(query, galleryMediaMetadata, null, aVisible);

		Map<BCcDataId, Long> galleryLikeCountMap = getAsKeyValueProjection(
				query, galleryMediaMetadata.gallery.galleryId, galleryMediaLikeMetadata.galleryMediaLikeId.count());

		return galleryLikeCountMap;
	}

	@Override
	public Map<BCcDataId, Long> getGalleryMediaCountMap(BCcDataId[] aGalleryIds, Boolean aActive, Boolean aVisible) {
		BCcgGalleryMediaEOMetadata galleryMediaMetadata = BCcgGalleryMediaEOMetadata.galleryMedia;
		HibernateQuery<BCcGalleryMediaEO> query = createDetachedQueryFrom(galleryMediaMetadata);

		BCsCommonDaoUtils.appendGalleryConditions(query, galleryMediaMetadata.gallery, null, aGalleryIds, aActive, aVisible);
		BCsCommonDaoUtils.appendGalleryMediaConditions(query, galleryMediaMetadata, null, aVisible);

		Map<BCcDataId, Long> galleryItemCountMap = getAsKeyValueProjection(
				query, galleryMediaMetadata.gallery.galleryId, galleryMediaMetadata.galleryMediaId.count());

		return galleryItemCountMap;
	}

	@Override
	public Map<BCcDataId, Long> getGalleryArticleCountMap(BCcDataId[] aGalleryIds, Boolean aActive, Boolean aVisible) {
		BCcgGalleryMediaArticleEOMetadata galleryMediaArticleMetadata = BCcgGalleryMediaArticleEOMetadata.galleryMediaArticle;
		HibernateQuery<BCcGalleryMediaArticleEO> query = createDetachedQueryFrom(galleryMediaArticleMetadata);

		BCcgGalleryMediaEOMetadata galleryMediaMetadata = BCcgGalleryMediaEOMetadata.galleryMedia;
		query.innerJoin(galleryMediaArticleMetadata.galleryMedia, galleryMediaMetadata);

		BCsCommonDaoUtils.appendGalleryConditions(query, galleryMediaMetadata.gallery, null, aGalleryIds, aActive, aVisible);
		BCsCommonDaoUtils.appendGalleryMediaConditions(query, galleryMediaMetadata, null, aVisible);

		Map<BCcDataId, Long> galleryArticleCountMap = getAsKeyValueProjection(
				query, galleryMediaMetadata.gallery.galleryId, galleryMediaArticleMetadata.galleryMediaArticleId.count());

		return galleryArticleCountMap;
	}

	/* Gallery setting */

	@Override
	public BCcGallerySettingEO findGallerySetting(BCcDataId aGalleryId, BCcDataId aMemberId) {
		BCcgGallerySettingEOMetadata gallerySettingMetadata = BCcgGallerySettingEOMetadata.gallerySetting;
		HibernateQuery<BCcGallerySettingEO> query = createDetachedQueryFrom(gallerySettingMetadata);

		query.where(gallerySettingMetadata.gallery.galleryId.eq(aGalleryId));
		query.where(gallerySettingMetadata.member.memberId.eq(aMemberId));

		BCcGallerySettingEO gallerySettingEO = findUniqueByQuery(query, false);
		return gallerySettingEO;
	}

	@Override
	public BCcGallerySettingEO insertGallerySetting(BCcGallerySettingEO aGallerySettingEO) {
		BCcGallerySettingEO gallerySettingEO = insertData(aGallerySettingEO, true);

		BCcGalleryEO galleryEO = gallerySettingEO.getGallery();
		galleryEO.getGallerySettingCollection().add(gallerySettingEO);

		return gallerySettingEO;
	}

	@Override
	public List<BCcGallerySettingEO> getGallerySettingList(BCcDataId aMemberId, Boolean aActive, Boolean aVisible) {
		BCcgGallerySettingEOMetadata gallerySettingMetadata = BCcgGallerySettingEOMetadata.gallerySetting;
		HibernateQuery<BCcGallerySettingEO> query = createDetachedQueryFrom(gallerySettingMetadata);

		if (aMemberId != null) {
			query.where(gallerySettingMetadata.member.memberId.eq(aMemberId));
		}
		if (aActive != null || aVisible != null) {
			BCsCommonDaoUtils.appendGalleryConditions(query, gallerySettingMetadata.gallery, null, null, aActive, aVisible);
		}

		List<BCcGallerySettingEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCcGallerySettingEO> getGallerySettingList(
			BCcDataId aMemberId, Boolean aIsFavourite, Boolean aActive, Boolean aVisible, Integer aStartIndex, Integer aRecordCount) {

		BCcgGallerySettingEOMetadata gallerySettingMetadata = BCcgGallerySettingEOMetadata.gallerySetting;
		HibernateQuery<BCcGallerySettingEO> query = createDetachedQueryFrom(gallerySettingMetadata);

		appendGallerySettingQuery(query, gallerySettingMetadata, aMemberId, aIsFavourite, aActive, aVisible);

		List<BCcGallerySettingEO> gallerySettingEOList = findAll(query, aStartIndex, aRecordCount);

		return gallerySettingEOList;
	}

	@Override
	public Long getGallerySettingCount(BCcDataId aMemberId, Boolean aIsFavourite, Boolean aActive, Boolean aVisible) {
		BCcgGallerySettingEOMetadata gallerySettingMetadata = BCcgGallerySettingEOMetadata.gallerySetting;
		HibernateQuery<BCcGallerySettingEO> query = createDetachedQueryFrom(gallerySettingMetadata);

		appendGallerySettingQuery(query, gallerySettingMetadata, aMemberId, aIsFavourite, aActive, aVisible);

		Long count = getCount(query);

		return count;
	}

	private void appendGallerySettingQuery(
			HibernateQuery<BCcGallerySettingEO> aQuery,
			BCcgGallerySettingEOMetadata aGallerySettingMetadata,
			BCcDataId aMemberId,
			Boolean aIsFavourite,
			Boolean aActive,
			Boolean aVisible) {

		if (aMemberId != null) {
			aQuery.where(aGallerySettingMetadata.member.memberId.eq(aMemberId));
		}

		if (aIsFavourite != null) {
			aQuery.where(aGallerySettingMetadata.isFavourite.eq(aIsFavourite));
		}

		if (aActive != null || aVisible != null) {
			BCsCommonDaoUtils.appendGalleryConditions(
					aQuery, aGallerySettingMetadata.gallery, null, null, aActive, aVisible);
		}
	}

	/* Gallery keyword */

	@Override
	public BCcGalleryKeywordEO findGalleryKeyword(BCcDataId aGalleryId, String aKeyword) {
		BCcgGalleryKeywordEOMetadata galleryKeywordMetadata = BCcgGalleryKeywordEOMetadata.galleryKeyword;
		HibernateQuery<BCcGalleryKeywordEO> query = createDetachedQueryFrom(galleryKeywordMetadata);

		query.where(galleryKeywordMetadata.gallery.galleryId.eq(aGalleryId));

		if (aKeyword != null) {
			query.where(galleryKeywordMetadata.keyword.keyword.likeIgnoreCase(aKeyword));
		}

		BCcGalleryKeywordEO galleryKeywordEO = findUniqueByQuery(query, false);

		return galleryKeywordEO;
	}

	@Override
	public BCcGalleryKeywordEO insertGalleryKeyword(BCcGalleryKeywordEO aGalleryKeywordEO) {
		BCcGalleryKeywordEO galleryKeywordEO = insertData(aGalleryKeywordEO, true);
		galleryKeywordEO.getGallery().getGalleryKeywordCollection().add(aGalleryKeywordEO);

		return galleryKeywordEO;
	}

	@Override
	public void deleteGalleryKeyword(BCcGalleryKeywordEO aGalleryKeywordEO) {
		aGalleryKeywordEO.getGallery().getGalleryKeywordCollection().remove(aGalleryKeywordEO);
		deleteData(aGalleryKeywordEO);
	}

	@Override
	public BCcGalleryMediaEO getGalleryMedia(BCcDataId aGalleryMediaId, LockMode aLockMode) {
		BCcGalleryMediaEO galleryMediaEO = resolveData(BCcGalleryMediaEO.class, aGalleryMediaId, aLockMode);

		return galleryMediaEO;
	}

	@Override
	public BCcGalleryMediaEO insertGalleryMedia(BCcGalleryMediaEO aGalleryMediaEO) {
		BCcGalleryMediaEO galleryMediaEO = insertData(aGalleryMediaEO, true);

		BCcGalleryEO galleryEO = aGalleryMediaEO.getGallery();
		galleryEO.getGalleryMediaCollection().add(aGalleryMediaEO);

		return galleryMediaEO;
	}

	@Override
	public void deleteGalleryMedia(BCcGalleryMediaEO aGalleryMediaEO) {
		aGalleryMediaEO.getGallery().getGalleryMediaCollection().remove(aGalleryMediaEO);
		deleteData(aGalleryMediaEO);
	}

	@Override
	public BCcDataId getGalleryMediaMainMedia(BCcDataId aGalleryId) {
		BCcgGalleryMediaEOMetadata galleryMediaMetadata = BCcgGalleryMediaEOMetadata.galleryMedia;
		HibernateQuery<BCcGalleryMediaEO> query = createDetachedQueryFrom(galleryMediaMetadata);

		query.where(galleryMediaMetadata.gallery.galleryId.eq(aGalleryId));
		query.where(galleryMediaMetadata.isMainMedia.isTrue());

		BCcGalleryMediaEO galleryMediaEO = findUniqueByQuery(query, true);

		return galleryMediaEO.getGalleryMediaId();
	}

	@Override
	public List<BCcGalleryMediaEO> getGalleryMediaList(BCcDataId aGalleryId, Boolean aVisible, Integer aStartIndex, Integer aRecordCount) {
		BCcgGalleryMediaEOMetadata galleryMediaMetadata = BCcgGalleryMediaEOMetadata.galleryMedia;
		HibernateQuery<BCcGalleryMediaEO> query = createDetachedQueryFrom(galleryMediaMetadata);

		appendGalleryMediaQuery(query, galleryMediaMetadata, aGalleryId, aVisible, true);

		List<BCcGalleryMediaEO> list = findAll(query, aStartIndex, aRecordCount);

		return list;
	}

	@Override
	public BCiRecordPositionInResultSetOTO findGalleryMediaPositionByFilter(
			BCcDataId aGalleryId, BCcDataId aGalleryMediaId, Boolean aVisible, Integer aRecordCount) {

		BCcgGalleryMediaEOMetadata galleryMediaMetadata = BCcgGalleryMediaEOMetadata.galleryMedia;
		HibernateQuery<BCcGalleryMediaEO> query = createDetachedQueryFrom(galleryMediaMetadata);

		appendGalleryMediaQuery(query, galleryMediaMetadata, aGalleryId, aVisible, true);

		BCiRecordPositionInResultSetOTO recordPositionInResultSetOTO = resolveRecordPositionInResultSet(
				query.select(galleryMediaMetadata.galleryMediaId), galleryMediaMetadata.galleryMediaId, aGalleryMediaId, aRecordCount
		);

		return recordPositionInResultSetOTO;
	}

	@Override
	public Long getGalleryMediaCount(BCcDataId aGalleryId, Boolean aVisible) {
		BCcgGalleryMediaEOMetadata galleryMediaMetadata = BCcgGalleryMediaEOMetadata.galleryMedia;
		HibernateQuery<BCcGalleryMediaEO> query = createDetachedQueryFrom(galleryMediaMetadata);

		appendGalleryMediaQuery(query, galleryMediaMetadata, aGalleryId, aVisible, false);

		Long count = getCount(query);

		return count;
	}

	private void appendGalleryMediaQuery(
			HibernateQuery<BCcGalleryMediaEO> aQuery,
			BCcgGalleryMediaEOMetadata aGalleryMediaMetadata,
			BCcDataId aGalleryId,
			Boolean aVisible,
			Boolean aApplySort) {

		if (aGalleryId != null) {
			aQuery.where(aGalleryMediaMetadata.gallery.galleryId.eq(aGalleryId));
		}

		if (aVisible != null) {
			aQuery.where(aGalleryMediaMetadata.visible.eq(aVisible));
		}

		if (aApplySort) {
			aQuery.orderBy(aGalleryMediaMetadata.isMainMedia.desc());
			aQuery.orderBy(aGalleryMediaMetadata.mediaName.asc());
			aQuery.orderBy(aGalleryMediaMetadata.galleryMediaId.asc());
		}
	}

	@Override
	public BCcGalleryMediaSearchIndexEO insertGalleryMediaSearchIndex(BCcGalleryMediaSearchIndexEO aGalleryMediaSearchIndexEO) {
		BCcGalleryMediaSearchIndexEO galleryMediaSearchIndexEO = insertData(aGalleryMediaSearchIndexEO, true);

		BCcGalleryMediaEO galleryMediaEO = galleryMediaSearchIndexEO.getGalleryMedia();
		galleryMediaEO.setGalleryMediaSearchIndex(galleryMediaSearchIndexEO);

		return galleryMediaSearchIndexEO;
	}

	/* Gallery media like */

	@Override
	public BCcGalleryMediaLikeEO findGalleryMediaLike(BCcDataId aGalleryMediaId, BCcDataId aMemberId) {
		BCcgGalleryMediaLikeEOMetadata galleryMediaLikeMetadata = BCcgGalleryMediaLikeEOMetadata.galleryMediaLike;
		HibernateQuery<BCcGalleryMediaLikeEO> query = createDetachedQueryFrom(galleryMediaLikeMetadata);

		query.where(galleryMediaLikeMetadata.galleryMedia.galleryMediaId.eq(aGalleryMediaId));
		query.where(galleryMediaLikeMetadata.member.memberId.eq(aMemberId));

		BCcGalleryMediaLikeEO galleryMediaLikeEO = findUniqueByQuery(query, false);

		return galleryMediaLikeEO;
	}

	@Override
	public BCcGalleryMediaLikeEO insertGalleryMediaLike(BCcGalleryMediaLikeEO aGalleryMediaLikeEO) {

		BCcGalleryMediaLikeEO galleryMediaLikeEO = insertData(aGalleryMediaLikeEO, true);
		galleryMediaLikeEO.getGalleryMedia().getGalleryMediaLikeCollection().add(galleryMediaLikeEO);

		return galleryMediaLikeEO;
	}

	@Override
	public void deleteGalleryMediaLike(BCcGalleryMediaLikeEO aGalleryMediaLikeEO) {
		aGalleryMediaLikeEO.getGalleryMedia().getGalleryMediaLikeCollection().remove(aGalleryMediaLikeEO);
		deleteData(aGalleryMediaLikeEO);
	}

	/* Gallery media article */

	@Override
	public BCcGalleryMediaArticleEO findGalleryMediaArticle(BCcDataId aArticleId) {
		BCcgGalleryMediaArticleEOMetadata galleryMediaArticleMetadata = BCcgGalleryMediaArticleEOMetadata.galleryMediaArticle;
		HibernateQuery<BCcGalleryMediaArticleEO> query = createDetachedQueryFrom(galleryMediaArticleMetadata);

		query.where(galleryMediaArticleMetadata.article.articleId.eq(aArticleId));

		BCcGalleryMediaArticleEO galleryMediaArticleEO = findUniqueByQuery(query, false);

		return galleryMediaArticleEO;
	}

	@Override
	public BCcGalleryMediaArticleEO gatGalleryMediaArticle(BCcDataId aGalleryMediaArticleId, LockMode aLockMode) {
		BCcGalleryMediaArticleEO galleryMediaArticleEO = resolveData(BCcGalleryMediaArticleEO.class, aGalleryMediaArticleId, aLockMode);
		return galleryMediaArticleEO;
	}

	@Override
	public BCcGalleryMediaArticleEO insertGalleryMediaArticle(BCcGalleryMediaArticleEO aGalleryMediaArticleEO) {
		BCcGalleryMediaArticleEO galleryMediaArticleEO = insertData(aGalleryMediaArticleEO, true);
		aGalleryMediaArticleEO.getGalleryMedia().getGalleryMediaArticleCollection().add(aGalleryMediaArticleEO);
		return galleryMediaArticleEO;
	}

	@Override
	public void deleteGalleryMediaArticle(BCcGalleryMediaArticleEO aGalleryMediaArticleEO) {
		aGalleryMediaArticleEO.getGalleryMedia().getGalleryMediaArticleCollection().remove(aGalleryMediaArticleEO);
		deleteData(aGalleryMediaArticleEO);
	}

	@Override
	public List<BCcGalleryMediaArticleEO> getGalleryMediaArticleList(BCcDataId aGalleryMediaId, Integer aStartIndex, Integer aRecordCount) {
		BCcgGalleryMediaArticleEOMetadata galleryMediaArticleMetadata = BCcgGalleryMediaArticleEOMetadata.galleryMediaArticle;
		HibernateQuery<BCcGalleryMediaArticleEO> query = createDetachedQueryFrom(galleryMediaArticleMetadata);

		appendGalleryMediaArticleQuery(query, galleryMediaArticleMetadata, aGalleryMediaId, true);

		List<BCcGalleryMediaArticleEO> list = findAll(query, aStartIndex, aRecordCount);
		return list;
	}

	@Override
	public BCiRecordPositionInResultSetOTO findGalleryMediaArticlePositionByFilter(
			BCcDataId aGalleryMediaId, BCcDataId aArticleId, Integer aRecordCount) {

		BCcgGalleryMediaArticleEOMetadata galleryMediaArticleMetadata = BCcgGalleryMediaArticleEOMetadata.galleryMediaArticle;
		HibernateQuery<BCcGalleryMediaArticleEO> query = createDetachedQueryFrom(galleryMediaArticleMetadata);

		appendGalleryMediaArticleQuery(query, galleryMediaArticleMetadata, aGalleryMediaId, true);

		BCiRecordPositionInResultSetOTO recordPositionInResultSetOTO = resolveRecordPositionInResultSet(query.select(
				galleryMediaArticleMetadata.article.articleId), galleryMediaArticleMetadata.article.articleId, aArticleId, aRecordCount);

		return recordPositionInResultSetOTO;
	}

	private void appendGalleryMediaArticleQuery(
			HibernateQuery<BCcGalleryMediaArticleEO> aQuery,
			BCcgGalleryMediaArticleEOMetadata aGalleryMediaArticleMetadata,
			BCcDataId aGalleryMediaId,
			Boolean aApplySort) {

		if (aGalleryMediaId != null) {
			aQuery.where(aGalleryMediaArticleMetadata.galleryMedia.galleryMediaId.eq(aGalleryMediaId));
		}
		if (aApplySort) {
			aQuery.orderBy(aGalleryMediaArticleMetadata.article.createdAt.desc());
		}
	}

	@Override
	public Long getGalleryMediaArticleCount(BCcDataId aGalleryMediaId, BCcDataId aMemberId, Boolean aActive, Boolean aVisible) {
		BCcgGalleryMediaArticleEOMetadata galleryMediaArticleMetadata = BCcgGalleryMediaArticleEOMetadata.galleryMediaArticle;
		HibernateQuery<BCcGalleryMediaArticleEO> query = createDetachedQueryFrom(galleryMediaArticleMetadata);

		if (aGalleryMediaId != null || aActive != null || aVisible != null) {
			BCcgGalleryMediaEOMetadata galleryMediaMetadata = BCcgGalleryMediaEOMetadata.galleryMedia;
			query.innerJoin(galleryMediaArticleMetadata.galleryMedia, galleryMediaMetadata);

			if (aGalleryMediaId != null) {
				query.where(galleryMediaArticleMetadata.galleryMedia.galleryMediaId.eq(aGalleryMediaId));
			}

			if (aActive != null || aVisible != null) {
				BCsCommonDaoUtils.appendGalleryConditions(query, galleryMediaMetadata.gallery, null, null, aActive, aVisible);
				BCsCommonDaoUtils.appendGalleryMediaConditions(query, galleryMediaMetadata, null, aVisible);
			}
		}

		if (aMemberId != null) {
			query.where(galleryMediaArticleMetadata.article.member.memberId.eq(aMemberId));
		}

		Long count = getCount(query);
		return count;
	}

}
