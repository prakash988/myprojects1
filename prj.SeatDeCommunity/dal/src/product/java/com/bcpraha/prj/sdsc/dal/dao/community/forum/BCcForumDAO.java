package com.bcpraha.prj.sdsc.dal.dao.community.forum;

import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.lucene.analysis.Analyzer;
import org.apache.lucene.search.Query;
import org.hibernate.LockMode;
import org.hibernate.search.FullTextSession;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.hibernate.search.BCcFullTextHighlighter;
import com.bcpraha.common.hibernate.search.BCcFullTextQueryBuilder;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcFullTextSearchExecutor;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcgArticleEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcgArticleLikeEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicArticleSearchIndexEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicSettingEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicVisitEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcgForumCategoryEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcgForumEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcgForumTopicArticleEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcgForumTopicEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcgForumTopicSettingEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcgForumTopicVisitEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcgMemberEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserRoleEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgUserRoleEOMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcForumDAO}
 * </p>
 * <p>
 * Description: Forum DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 16.09.2021 11:58
 */
@Repository
public class BCcForumDAO extends BCcCommonDAO implements BCiForumDAO {

	@Override
	public BCcForumEO getForum(BCcDataId aForumId, LockMode aLockMode) {
		BCcForumEO forumEO = resolveData(BCcForumEO.class, aForumId, aLockMode);
		return forumEO;
	}

	@Override
	public BCcForumEO findForumByName(BCcDataId aDepartmentId, String aForumName) {
		BCcgForumEOMetadata metadata = BCcgForumEOMetadata.forum;
		HibernateQuery<BCcForumEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.department.departmentId.eq(aDepartmentId));
		query.where(metadata.forumName.eq(aForumName));

		BCcForumEO forumEO = findUniqueByQuery(query, false);
		return forumEO;
	}

	@Override
	public BCcForumEO insertForum(BCcForumEO aForumEO) {
		BCcForumEO forumEO = insertData(aForumEO, true);
		return forumEO;
	}

	@Override
	public void deleteForum(BCcForumEO aForumEO) {
		deleteData(aForumEO);
	}

	@Override
	public Integer getMaximalForumSortOrder() {
		BCcgForumEOMetadata metadata = BCcgForumEOMetadata.forum;
		HibernateQuery<BCcForumEO> query = createDetachedQueryFrom(metadata);

		Integer maxSortOrderForum = findUniqueByQuery(query.select(metadata.sortOrder.max()), false);
		return maxSortOrderForum == null ? 0 : maxSortOrderForum;
	}

	@Override
	public List<BCcForumEO> getForumList(
			BCcDataId aDepartmentId, Boolean aActive, Boolean aVisible, Boolean aForumCategoryExist, Integer aStartIndex, Integer aRecordCount) {

		BCcgForumEOMetadata metadata = BCcgForumEOMetadata.forum;
		HibernateQuery<BCcForumEO> query = createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendForumConditions(query, metadata, aDepartmentId, aActive, aVisible, aForumCategoryExist);

		query.orderBy(metadata.sortOrder.asc());

		List<BCcForumEO> forumList = findAll(query, aStartIndex, aRecordCount);
		return forumList;
	}

	@Override
	public Long getForumCount(BCcDataId aDepartmentId, Boolean aActive, Boolean aVisible, Boolean aForumCategoryExist) {

		BCcgForumEOMetadata metadata = BCcgForumEOMetadata.forum;
		HibernateQuery<BCcForumEO> query = createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendForumConditions(query, metadata, aDepartmentId, aActive, aVisible, aForumCategoryExist);

		Long count = getCount(query);
		return count;
	}

	@Override
	public BCcForumCategoryEO getForumCategory(BCcDataId aForumCategoryId, LockMode aLockMode) {
		BCcForumCategoryEO forumCategoryEO = resolveData(BCcForumCategoryEO.class, aForumCategoryId, aLockMode);
		return forumCategoryEO;
	}

	@Override
	public BCcForumCategoryEO findForumCategoryByName(BCcDataId aForumId, String aForumCategoryName) {
		BCcgForumCategoryEOMetadata metadata = BCcgForumCategoryEOMetadata.forumCategory;
		HibernateQuery<BCcForumCategoryEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.forum.forumId.eq(aForumId));
		query.where(metadata.forumCategoryName.eq(aForumCategoryName));

		BCcForumCategoryEO forumCategoryEO = findUniqueByQuery(query, false);
		return forumCategoryEO;
	}

	@Override
	public BCcForumCategoryEO insertForumCategory(BCcForumCategoryEO aForumCategoryEO) {
		BCcForumCategoryEO forumCategoryEO = insertData(aForumCategoryEO, true);

		BCcForumEO forumEO = forumCategoryEO.getForum();
		forumEO.getForumCategoryCollection().add(forumCategoryEO);

		return forumCategoryEO;
	}

	@Override
	public void deleteForumCategory(BCcForumCategoryEO aForumCategoryEO) {
		BCcForumEO forumEO = aForumCategoryEO.getForum();

		forumEO.getForumCategoryCollection().remove(aForumCategoryEO);

		deleteData(aForumCategoryEO);
	}

	@Override
	public List<BCcForumCategoryEO> getForumCategoryList(
			BCcDataId aForumId,
			Boolean aActive,
			Boolean aVisible,
			boolean aApplyLastArticleSortOrder,
			Integer aStartIndex,
			Integer aRecordCount) {

		BCcgForumCategoryEOMetadata metadata = BCcgForumCategoryEOMetadata.forumCategory;
		HibernateQuery<BCcForumCategoryEO> query = createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendForumCategoryConditions(query, metadata, aForumId, aActive, aVisible);

		if (aApplyLastArticleSortOrder) {
			query.orderBy(metadata.isPinned.desc(), metadata.lastArticleCreatedAt.desc().nullsLast(), metadata.forumCategoryId.desc());
		}

		List<BCcForumCategoryEO> list = findAll(query, aStartIndex, aRecordCount);
		return list;
	}

	@Override
	public Long getForumCategoryCount(BCcDataId aForumId, Boolean aActive, Boolean aVisible) {
		BCcgForumCategoryEOMetadata metadata = BCcgForumCategoryEOMetadata.forumCategory;
		HibernateQuery<BCcForumCategoryEO> query = createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendForumCategoryConditions(query, metadata, aForumId, aActive, aVisible);

		Long count = getCount(query);
		return count;
	}

	@Override
	public Map<BCcDataId, Long> getForumCategoryTopicCountMap(
			BCcDataId aDepartmentId, BCcDataId[] aForumIds, Boolean aActive, Boolean aVisible, Date aVisibleSince) {

		BCcgForumTopicEOMetadata metadata = BCcgForumTopicEOMetadata.forumTopic;
		HibernateQuery<BCcForumTopicEO> query = createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendForumTopicConditions(
				query,
				metadata,
				aDepartmentId,
				aForumIds,
				null,
				null,
				aActive,
				aVisible,
				aVisibleSince,
				null);

		Map<BCcDataId, Long> forumCategoryTopicCountMap = getAsKeyValueProjection(
				query, metadata.forumCategory.forumCategoryId, metadata.forumTopicId.count());
		return forumCategoryTopicCountMap;
	}

	@Override
	public Map<BCcDataId, Long> getForumCategoryArticleCountMap(
			BCcDataId aDepartmentId, BCcDataId[] aForumIds, Boolean aActive, Boolean aVisible, Date aVisibleSince) {

		BCcgForumTopicArticleEOMetadata forumTopicArticleMetadata = BCcgForumTopicArticleEOMetadata.forumTopicArticle;
		HibernateQuery<BCcForumTopicArticleEO> query = createDetachedQueryFrom(forumTopicArticleMetadata);

		BCsCommonDaoUtils.appendForumTopicConditions(
				query,
				forumTopicArticleMetadata.forumTopic,
				aDepartmentId,
				aForumIds,
				null,
				null,
				aActive,
				aVisible,
				aVisibleSince,
				null);

		Map<BCcDataId, Long> forumCategoryArticleCountMap = getAsKeyValueProjection(
				query, forumTopicArticleMetadata.forumTopic.forumCategory.forumCategoryId, forumTopicArticleMetadata.forumTopicArticleId.count());

		return forumCategoryArticleCountMap;
	}

	@Override
	public Map<BCcDataId, BCcDataId> getForumCategoryLastForumTopicArticleMap(
			BCcDataId aDepartmentId, BCcDataId[] aForumIds, Boolean aActive, Boolean aVisible, Date aVisibleSince) {

		BCcgForumTopicArticleEOMetadata forumTopicArticleMetadata1 = new BCcgForumTopicArticleEOMetadata("fta1");
		HibernateQuery<BCcForumTopicArticleEO> query = createDetachedQueryFrom(forumTopicArticleMetadata1);

		BCsCommonDaoUtils.appendForumTopicConditions(
				query,
				forumTopicArticleMetadata1.forumTopic,
				aDepartmentId,
				aForumIds,
				null,
				null,
				aActive,
				aVisible,
				aVisibleSince,
				null);

		Map<BCcDataId, Date> forumCategoryMaxArticleCreateDateMap = getAsKeyValueProjection(
				query, forumTopicArticleMetadata1.forumTopic.forumCategory.forumCategoryId, forumTopicArticleMetadata1.article.createdAt.max());

		if (forumCategoryMaxArticleCreateDateMap.isEmpty()) {
			return Collections.emptyMap();
		}

		BCcgForumTopicArticleEOMetadata forumTopicArticleMetadata2 = new BCcgForumTopicArticleEOMetadata("fta2");
		HibernateQuery<BCcForumTopicArticleEO> query2 = createDetachedQueryFrom(forumTopicArticleMetadata2);

		BCsCommonDaoUtils.appendForumTopicConditions(
				query2,
				forumTopicArticleMetadata2.forumTopic,
				aDepartmentId,
				aForumIds,
				null,
				null,
				aActive,
				aVisible,
				aVisibleSince,
				null);

		BooleanBuilder disjunction = new BooleanBuilder();

		for (Map.Entry<BCcDataId, Date> entry : forumCategoryMaxArticleCreateDateMap.entrySet()) {
			BooleanBuilder conjunction = new BooleanBuilder();

			conjunction.and(forumTopicArticleMetadata2.forumTopic.forumCategory.forumCategoryId.eq(entry.getKey()));
			conjunction.and(forumTopicArticleMetadata2.article.createdAt.eq(entry.getValue()));

			disjunction.or(conjunction);
		}
		query2.where(disjunction);

		Map<BCcDataId, BCcDataId> forumCategoryLastArticleMap = getAsKeyValueProjection(
				query2, forumTopicArticleMetadata2.forumTopic.forumCategory.forumCategoryId, forumTopicArticleMetadata2.forumTopicArticleId.max());

		return forumCategoryLastArticleMap;
	}

	@Override
	public BCcForumTopicEO getForumTopic(BCcDataId aForumTopicId, LockMode aLockMode) {
		BCcForumTopicEO forumTopicEO = resolveData(BCcForumTopicEO.class, aForumTopicId, aLockMode);
		return forumTopicEO;
	}

	@Override
	public BCcForumTopicEO findForumTopicByName(BCcDataId aForumCategoryId, String aForumTopicName) {
		BCcgForumTopicEOMetadata forumTopicMetadata = BCcgForumTopicEOMetadata.forumTopic;
		HibernateQuery<BCcForumTopicEO> query = createDetachedQueryFrom(forumTopicMetadata);

		query.where(forumTopicMetadata.forumCategory.forumCategoryId.eq(aForumCategoryId));
		query.where(forumTopicMetadata.forumTopicName.eq(aForumTopicName));

		BCcForumTopicEO forumTopicEO = findUniqueByQuery(query, false);

		return forumTopicEO;
	}

	@Override
	public BCcForumTopicEO insertForumTopic(BCcForumTopicEO aForumTopicEO) {
		BCcForumTopicEO forumTopicEO = insertData(aForumTopicEO, true);

		BCcForumCategoryEO forumCategoryEO = forumTopicEO.getForumCategory();
		forumCategoryEO.getForumTopicCollection().add(forumTopicEO);

		return forumTopicEO;
	}

	@Override
	public void deleteForumTopic(BCcForumTopicEO aForumTopicEO) {
		BCcForumCategoryEO forumCategoryEO = aForumTopicEO.getForumCategory();

		forumCategoryEO.getForumTopicCollection().remove(aForumTopicEO);

		deleteData(aForumTopicEO);
	}

	@Override
	public List<BCcForumTopicEO> getForumTopicList(
			BCcDataId aDepartmentId,
			BCcDataId aForumCategoryId,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince,
			BCcDataId aVisibleForUserId,
			Date aArticleChangeStartDate,
			Date aArticleChangeEndDate,
			boolean aApplyLastArticleSortOrder,
			Integer aStartIndex,
			Integer aRecordCount) {

		BCcgForumTopicEOMetadata forumTopicMetadata = BCcgForumTopicEOMetadata.forumTopic;
		HibernateQuery<BCcForumTopicEO> query = createDetachedQueryFrom(forumTopicMetadata);

		BCsCommonDaoUtils.appendForumTopicConditions(
				query,
				forumTopicMetadata,
				aDepartmentId,
				null,
				aForumCategoryId,
				null,
				aActive,
				aVisible,
				aVisibleSince,
				aVisibleForUserId);

		if (aArticleChangeStartDate != null || aArticleChangeEndDate != null) {
			BCcgForumTopicArticleEOMetadata forumTopicArticleMetadata = BCcgForumTopicArticleEOMetadata.forumTopicArticle;
			HibernateQuery<BCcForumTopicArticleEO> subQuery = createDetachedQueryFrom(forumTopicArticleMetadata);

			subQuery.select(forumTopicArticleMetadata.forumTopicArticleId);

			appendArticleChangeAtQuery(subQuery, forumTopicArticleMetadata.article, aArticleChangeStartDate, aArticleChangeEndDate);

			subQuery.where(forumTopicArticleMetadata.forumTopic.forumTopicId.eq(forumTopicMetadata.forumTopicId));

			query.where(subQuery.exists());
		}

		if (aApplyLastArticleSortOrder) {
			query.orderBy(
					forumTopicMetadata.isPinned.desc(), forumTopicMetadata.lastArticleCreatedAt.desc(), forumTopicMetadata.forumTopicId.asc());
		}

		List<BCcForumTopicEO> list = findAll(query, aStartIndex, aRecordCount);

		return list;
	}

	@Override
	public Long getForumTopicCount(
			BCcDataId aForumCategoryId, Boolean aActive, Boolean aVisible, Date aVisibleSince, BCcDataId aVisibleForUserId) {

		BCcgForumTopicEOMetadata forumTopicMetadata = BCcgForumTopicEOMetadata.forumTopic;
		HibernateQuery<BCcForumTopicEO> query = createDetachedQueryFrom(forumTopicMetadata);

		BCsCommonDaoUtils.appendForumTopicConditions(
				query,
				forumTopicMetadata,
				null,
				null,
				aForumCategoryId,
				null,
				aActive,
				aVisible,
				aVisibleSince,
				aVisibleForUserId);

		Long count = getCount(query);

		return count;
	}

	@Override
	public Map<BCcDataId, Long> getForumTopicArticleCountMap(
			BCcDataId aForumCategoryId, BCcDataId[] aForumTopicIds, Boolean aActive, Boolean aVisible, Date aVisibleSince) {

		BCcgForumTopicArticleEOMetadata forumTopicArticleMetadata = BCcgForumTopicArticleEOMetadata.forumTopicArticle;
		HibernateQuery<BCcForumTopicArticleEO> query = createDetachedQueryFrom(forumTopicArticleMetadata);

		BCsCommonDaoUtils.appendForumTopicConditions(
				query,
				forumTopicArticleMetadata.forumTopic,
				null,
				null,
				aForumCategoryId,
				aForumTopicIds,
				aActive,
				aVisible,
				aVisibleSince,
				null);

		Map<BCcDataId, Long> forumTopicArticleCountMap = getAsKeyValueProjection(
				query, forumTopicArticleMetadata.forumTopic.forumTopicId, forumTopicArticleMetadata.forumTopicArticleId.count());

		return forumTopicArticleCountMap;
	}

	@Override
	public Map<BCcDataId, Long> getForumTopicVisitCountMap(
			BCcDataId aDepartmentId,
			BCcDataId aForumCategoryId,
			BCcDataId[] aForumTopicIds,
			Date aVisitedAtStartDate,
			Date aVisitedAtEndDate,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince) {

		BCcgForumTopicVisitEOMetadata forumTopicVisitMetadata = BCcgForumTopicVisitEOMetadata.forumTopicVisit;
		HibernateQuery<BCcgForumTopicVisitEOMetadata> query = createDetachedQueryFrom(forumTopicVisitMetadata);

		BCsCommonDaoUtils.appendForumTopicConditions(
				query,
				forumTopicVisitMetadata.forumTopic,
				aDepartmentId,
				null,
				aForumCategoryId,
				aForumTopicIds,
				aActive,
				aVisible,
				aVisibleSince,
				null);

		if (aVisitedAtStartDate != null) {
			query.where(forumTopicVisitMetadata.visitedAt.goe(aVisitedAtStartDate));
		}
		if (aVisitedAtEndDate != null) {
			query.where(forumTopicVisitMetadata.visitedAt.loe(aVisitedAtEndDate));
		}

		Map<BCcDataId, Long> forumTopicVisitCountMap = getAsKeyValueProjection(
				query, forumTopicVisitMetadata.forumTopic.forumTopicId, forumTopicVisitMetadata.forumTopicVisitId.count());

		return forumTopicVisitCountMap;
	}

	@Override
	public Map<BCcDataId, Long> getForumTopicLikeCountMap(BCcDataId[] aForumTopicIds, Boolean aActive, Boolean aVisible, Date aVisibleSince) {
		BCcgForumTopicArticleEOMetadata forumTopicArticleMetadata = BCcgForumTopicArticleEOMetadata.forumTopicArticle;
		HibernateQuery<BCcForumTopicArticleEO> query = createDetachedQueryFrom(forumTopicArticleMetadata);

		BCsCommonDaoUtils.appendForumTopicConditions(
				query,
				forumTopicArticleMetadata.forumTopic,
				null,
				null,
				null,
				null,
				aActive,
				aVisible,
				aVisibleSince,
				null);

		BCcgArticleLikeEOMetadata articleLikeEOMetadata = BCcgArticleLikeEOMetadata.articleLike;
		query.innerJoin(forumTopicArticleMetadata.article.articleLikeCollection, articleLikeEOMetadata);

		Map<BCcDataId, Long> forumTopicLikeCountMap = getAsKeyValueProjection(
				query, forumTopicArticleMetadata.forumTopic.forumTopicId, articleLikeEOMetadata.articleLikeId.count());

		return forumTopicLikeCountMap;
	}

	@Override
	public Long getForumTopicVisitCount(
			BCcDataId aDepartmentId, Date aVisitedAtStartDate, Date aVisitedAtEndDate, Boolean aActive, Boolean aVisible, Date aVisibleSince) {

		BCcgForumTopicVisitEOMetadata forumTopicVisitMetadata = BCcgForumTopicVisitEOMetadata.forumTopicVisit;
		HibernateQuery<BCcgForumTopicVisitEOMetadata> query = createDetachedQueryFrom(forumTopicVisitMetadata);

		BCsCommonDaoUtils.appendForumTopicConditions(
				query,
				forumTopicVisitMetadata.forumTopic,
				aDepartmentId,
				null,
				null,
				null,
				aActive,
				aVisible,
				aVisibleSince,
				null);

		if (aVisitedAtStartDate != null) {
			query.where(forumTopicVisitMetadata.visitedAt.goe(aVisitedAtStartDate));
		}
		if (aVisitedAtEndDate != null) {
			query.where(forumTopicVisitMetadata.visitedAt.loe(aVisitedAtEndDate));
		}

		Long count = this.getCount(query);
		return count;
	}

	@Override
	public Map<BCcDataId, BCcDataId> getForumTopicAuthorMap(
			BCcDataId aForumCategoryId, BCcDataId[] aForumTopicIds, Boolean aActive, Boolean aVisible, Date aVisibleSince) {

		BCcgForumTopicArticleEOMetadata forumTopicArticleMetadata = BCcgForumTopicArticleEOMetadata.forumTopicArticle;
		HibernateQuery<BCcForumTopicArticleEO> query = createDetachedQueryFrom(forumTopicArticleMetadata);

		BCsCommonDaoUtils.appendForumTopicConditions(
				query,
				forumTopicArticleMetadata.forumTopic,
				null,
				null,
				aForumCategoryId,
				aForumTopicIds,
				aActive,
				aVisible,
				aVisibleSince,
				null);
		query.where(forumTopicArticleMetadata.isMainArticle.isTrue());

		List<BCcForumTopicArticleEO> forumTopicArticleList = findAll(query);

		Map<BCcDataId, BCcDataId> forumTopicAuthorMap = forumTopicArticleList.stream()
				.collect(Collectors.toMap(
						forumTopicAuthor -> forumTopicAuthor.getForumTopic().getForumTopicId(),
						forumTopicAuthor -> forumTopicAuthor.getArticle().getMember().getMemberId()));
		return forumTopicAuthorMap;
	}

	@Override
	public Map<BCcDataId, BCcDataId> getForumTopicLastForumTopicArticleMap(
			BCcDataId aForumCategoryId, BCcDataId[] aForumTopicIds, Boolean aActive, Boolean aVisible, Date aVisibleSince) {

		BCcgForumTopicArticleEOMetadata forumTopicArticleMetadata1 = new BCcgForumTopicArticleEOMetadata("forumTopicArticle1");
		HibernateQuery<BCcForumTopicArticleEO> query = createDetachedQueryFrom(forumTopicArticleMetadata1);

		BCsCommonDaoUtils.appendForumTopicConditions(
				query,
				forumTopicArticleMetadata1.forumTopic,
				null,
				null,
				aForumCategoryId,
				aForumTopicIds,
				aActive,
				aVisible,
				aVisibleSince,
				null);

		Map<BCcDataId, Date> forumTopicMaxArticleCreateDateMap = getAsKeyValueProjection(
				query, forumTopicArticleMetadata1.forumTopic.forumTopicId, forumTopicArticleMetadata1.article.createdAt.max());

		if (forumTopicMaxArticleCreateDateMap.isEmpty()) {
			return Collections.emptyMap();
		}

		BCcgForumTopicArticleEOMetadata forumTopicArticleMetadata2 = new BCcgForumTopicArticleEOMetadata("forumTopicArticle2");
		HibernateQuery<BCcForumTopicArticleEO> query2 = createDetachedQueryFrom(forumTopicArticleMetadata2);

		BCsCommonDaoUtils.appendForumTopicConditions(
				query2,
				forumTopicArticleMetadata2.forumTopic,
				null,
				null,
				aForumCategoryId,
				aForumTopicIds,
				aActive,
				aVisible,
				aVisibleSince,
				null);

		BooleanBuilder disjunction = new BooleanBuilder();

		for (Map.Entry<BCcDataId, Date> entry : forumTopicMaxArticleCreateDateMap.entrySet()) {
			BooleanBuilder conjunction = new BooleanBuilder();

			conjunction.and(forumTopicArticleMetadata2.forumTopic.forumTopicId.eq(entry.getKey()));
			conjunction.and(forumTopicArticleMetadata2.article.createdAt.eq(entry.getValue()));

			disjunction.or(conjunction);
		}
		query2.where(disjunction);

		Map<BCcDataId, BCcDataId> forumTopicLastArticleMap = getAsKeyValueProjection(
				query2, forumTopicArticleMetadata2.forumTopic.forumTopicId, forumTopicArticleMetadata2.forumTopicArticleId.max());

		return forumTopicLastArticleMap;
	}

	@Override
	public List<BCcForumTopicEO> getFavouriteForumTopicList(
			BCcDataId aMemberId,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince,
			Integer aStartIndex,
			Integer aRecordCount) {

		BCcgForumTopicEOMetadata forumTopicMetadata = BCcgForumTopicEOMetadata.forumTopic;
		HibernateQuery<BCcForumTopicEO> query = createDetachedQueryFrom(forumTopicMetadata);

		appendFavouriteForumTopicQuery(query, forumTopicMetadata, aMemberId, aActive, aVisible, aVisibleSince, true);

		List<BCcForumTopicEO> recordList = findAll(query, aStartIndex, aRecordCount);
		return recordList;
	}

	@Override
	public Long getFavouriteForumTopicCount(BCcDataId aMemberId, Boolean aActive, Boolean aVisible, Date aVisibleSince) {
		BCcgForumTopicEOMetadata forumTopicMetadata = BCcgForumTopicEOMetadata.forumTopic;
		HibernateQuery<BCcForumTopicEO> query = createDetachedQueryFrom(forumTopicMetadata);

		appendFavouriteForumTopicQuery(query, forumTopicMetadata, aMemberId, aActive, aVisible, aVisibleSince, false);

		Long count = getCount(query);
		return count;
	}

	private void appendFavouriteForumTopicQuery(
			HibernateQuery<?> aQuery,
			BCcgForumTopicEOMetadata aForumTopicMetadata,
			BCcDataId aMemberId,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince,
			boolean aApplyOrdering) {

		BCsCommonDaoUtils.appendForumTopicConditions(
				aQuery,
				aForumTopicMetadata,
				null,
				null,
				null,
				null,
				aActive,
				aVisible,
				aVisibleSince,
				null);

		BCcgForumTopicSettingEOMetadata forumTopicSettingMetadata = BCcgForumTopicSettingEOMetadata.forumTopicSetting;
		aQuery.innerJoin(aForumTopicMetadata.forumTopicSettingCollection, forumTopicSettingMetadata);

		aQuery.where(forumTopicSettingMetadata.isFavourite.isTrue());

		if (aMemberId != null) {
			aQuery.where(forumTopicSettingMetadata.member.memberId.eq(aMemberId));
		}

		if (aApplyOrdering) {
			aQuery.orderBy(forumTopicSettingMetadata.forumTopicSettingId.asc());
		}
	}

	@Override
	public BCcForumTopicArticleEO getForumTopicArticle(BCcDataId aForumTopicArticleId, LockMode aLockMode) {
		BCcForumTopicArticleEO forumTopicArticleEO = resolveData(BCcForumTopicArticleEO.class, aForumTopicArticleId, aLockMode);
		return forumTopicArticleEO;
	}

	@Override
	public BCcForumTopicArticleEO findForumTopicArticle(BCcDataId aArticleId) {
		BCcgForumTopicArticleEOMetadata forumTopicArticleMetadata = BCcgForumTopicArticleEOMetadata.forumTopicArticle;
		HibernateQuery<BCcForumTopicArticleEO> query = createDetachedQueryFrom(forumTopicArticleMetadata);
		query.where(forumTopicArticleMetadata.article.articleId.eq(aArticleId));
		BCcForumTopicArticleEO forumTopicArticleEO = findUniqueByQuery(query, false);

		return forumTopicArticleEO;
	}

	@Override
	public BCcForumTopicArticleEO insertForumTopicArticle(BCcForumTopicArticleEO aForumTopicArticleEO) {
		BCcForumTopicArticleEO forumTopicArticleEO = insertData(aForumTopicArticleEO, true);

		BCcForumTopicEO forumTopicEO = forumTopicArticleEO.getForumTopic();
		forumTopicEO.getForumTopicArticleCollection().add(forumTopicArticleEO);

		return forumTopicArticleEO;
	}

	@Override
	public void deleteForumTopicArticle(BCcForumTopicArticleEO aForumTopicArticleEO) {
		BCcForumTopicEO forumTopicEO = aForumTopicArticleEO.getForumTopic();

		forumTopicEO.getForumTopicArticleCollection().remove(aForumTopicArticleEO);

		deleteData(aForumTopicArticleEO);
	}

	@Override
	public Long getForumTopicArticleCount(BCcDataId aForumTopicId) {
		BCcgForumTopicArticleEOMetadata forumTopicArticleMetadata = BCcgForumTopicArticleEOMetadata.forumTopicArticle;
		HibernateQuery<BCcForumTopicArticleEO> query = createDetachedQueryFrom(forumTopicArticleMetadata);
		query.where(forumTopicArticleMetadata.forumTopic.forumTopicId.eq(aForumTopicId));

		Long count = getCount(query);
		return count;
	}

	@Override
	public Long getForumTopicArticleCount(
			BCcDataId aDepartmentId,
			BCcDataId aMemberId,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince,
			Date aArticleCreatedAtStartDate,
			Date aArticleCreatedAtEndDate,
			BCnUserRole... aUserRoles) {

		BCcgForumTopicArticleEOMetadata forumTopicArticleMetadata = BCcgForumTopicArticleEOMetadata.forumTopicArticle;
		HibernateQuery<BCcForumTopicArticleEO> query = createDetachedQueryFrom(forumTopicArticleMetadata);

		if (aMemberId != null) {
			query.where(forumTopicArticleMetadata.article.member.memberId.eq(aMemberId));
		}

		if (aUserRoles != null && aUserRoles.length > 0) {
			BCcgMemberEOMetadata memberMetadata = BCcgMemberEOMetadata.member;
			query.innerJoin(forumTopicArticleMetadata.article.member, memberMetadata);

			BCcgUserRoleEOMetadata userRoleMetadata = BCcgUserRoleEOMetadata.userRole;
			HibernateQuery<BCcUserRoleEO> subQuery = createDetachedQueryFrom(userRoleMetadata);

			subQuery.where(userRoleMetadata.user.userId.eq(memberMetadata.user.userId));

			subQuery.where(BCsQueryPredicateUtils.createInPredicate(userRoleMetadata.userRoleDefinition.userRole, aUserRoles, true));

			query.where(subQuery.exists());
		}

		if (aArticleCreatedAtStartDate != null || aArticleCreatedAtEndDate != null) {
			query.where(forumTopicArticleMetadata.article.createdAt.between(aArticleCreatedAtStartDate, aArticleCreatedAtEndDate));
		}

		BCsCommonDaoUtils.appendForumTopicConditions(
				query,
				forumTopicArticleMetadata.forumTopic,
				aDepartmentId,
				null,
				null,
				null,
				aActive,
				aVisible,
				aVisibleSince,
				null);

		Long count = getCount(query);
		return count;
	}

	@Override
	public BCiRecordPositionInResultSetOTO getForumTopicArticlePositionByFilter(
			BCcDataId aForumTopicId, BCcDataId aArticleId, Integer aRecordCount) {

		BCcgForumTopicArticleEOMetadata forumTopicArticleMetadata = BCcgForumTopicArticleEOMetadata.forumTopicArticle;
		HibernateQuery<BCcForumTopicArticleEO> query = createDetachedQueryFrom(forumTopicArticleMetadata);

		query.where(forumTopicArticleMetadata.forumTopic.forumTopicId.eq(aForumTopicId));

		query.orderBy(forumTopicArticleMetadata.article.createdAt.desc());

		BCiRecordPositionInResultSetOTO recordPositionInResultSetOTO = resolveRecordPositionInResultSet(
				query.select(forumTopicArticleMetadata.forumTopicArticleId), forumTopicArticleMetadata.article.articleId, aArticleId, aRecordCount);

		return recordPositionInResultSetOTO;
	}

	@Override
	public List<BCcForumTopicArticleEO> getForumTopicArticleList(BCcDataId aForumTopicId, Integer aStartIndex, Integer aRecordCount) {
		BCcgForumTopicArticleEOMetadata forumTopicArticleMetadata = BCcgForumTopicArticleEOMetadata.forumTopicArticle;
		HibernateQuery<BCcForumTopicArticleEO> query = createDetachedQueryFrom(forumTopicArticleMetadata);

		if (aForumTopicId != null) {
			query.where(forumTopicArticleMetadata.forumTopic.forumTopicId.eq(aForumTopicId));
		}

		query.orderBy(forumTopicArticleMetadata.article.createdAt.desc());

		List<BCcForumTopicArticleEO> recordList = findAll(query, aStartIndex, aRecordCount);
		return recordList;
	}

	@Override
	public List<BCcForumTopicArticleEO> getForumTopicArticleList(
			BCcDataId aDepartmentId, BCcDataId aForumTopicId, Date aArticleChangeStartDate, Date aArticleChangeEndDate) {

		BCcgForumTopicArticleEOMetadata forumTopicArticleMetadata = BCcgForumTopicArticleEOMetadata.forumTopicArticle;
		HibernateQuery<BCcForumTopicArticleEO> query = createDetachedQueryFrom(forumTopicArticleMetadata);

		if (aDepartmentId != null) {
			BCcgForumCategoryEOMetadata forumCategoryMetadata = BCcgForumCategoryEOMetadata.forumCategory;
			query.innerJoin(forumTopicArticleMetadata.forumTopic.forumCategory, forumCategoryMetadata);

			query.where(forumCategoryMetadata.forum.department.departmentId.eq(aDepartmentId));
		}
		if (aForumTopicId != null) {
			query.where(forumTopicArticleMetadata.forumTopic.forumTopicId.eq(aForumTopicId));
		}

		appendArticleChangeAtQuery(query, forumTopicArticleMetadata.article, aArticleChangeStartDate, aArticleChangeEndDate);

		List<BCcForumTopicArticleEO> recordList = findAll(query);

		return recordList;
	}

	private void appendArticleChangeAtQuery(
			HibernateQuery<?> aQuery, BCcgArticleEOMetadata aArticleMetadata, Date aArticleChangeStartDate, Date aArticleChangeEndDate) {

		if (aArticleChangeStartDate != null) {
			BooleanBuilder disjunction = new BooleanBuilder();

			BooleanBuilder createdAtConjunction = new BooleanBuilder();
			createdAtConjunction.and(aArticleMetadata.createdAt.goe(aArticleChangeStartDate));
			createdAtConjunction.and(aArticleMetadata.changedAt.isNull());

			disjunction.or(createdAtConjunction);

			BooleanBuilder changedAtConjunction = new BooleanBuilder();
			changedAtConjunction.and(aArticleMetadata.changedAt.goe(aArticleChangeStartDate));
			changedAtConjunction.and(aArticleMetadata.changedAt.isNotNull());

			disjunction.or(changedAtConjunction);

			aQuery.where(disjunction.getValue());
		}

		if (aArticleChangeEndDate != null) {
			BooleanBuilder disjunction = new BooleanBuilder();

			BooleanBuilder createdAtConjunction = new BooleanBuilder();
			createdAtConjunction.and(aArticleMetadata.createdAt.loe(aArticleChangeEndDate));
			createdAtConjunction.and(aArticleMetadata.changedAt.isNull());

			disjunction.or(createdAtConjunction);

			BooleanBuilder changedAtConjunction = new BooleanBuilder();
			changedAtConjunction.and(aArticleMetadata.changedAt.loe(aArticleChangeEndDate));
			changedAtConjunction.and(aArticleMetadata.changedAt.isNotNull());

			disjunction.or(changedAtConjunction);

			aQuery.where(disjunction.getValue());
		}
	}

	@Override
	public List<BCcForumTopicArticleEO> getForumTopicArticleList(
			BCcDataId aDepartmentId,
			BCcDataId aForumCategoryId,
			BCcDataId[] aForumTopicIds,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince,
			String aSearchPattern,
			Integer aStartIndex,
			Integer aRecordCount) {
		BCcgForumTopicArticleEOMetadata forumTopicArticleMetadata = BCcgForumTopicArticleEOMetadata.forumTopicArticle;
		HibernateQuery<BCcForumTopicArticleEO> query = createDetachedQueryFrom(forumTopicArticleMetadata);
		BCsCommonDaoUtils.appendForumTopicConditions(
				query,
				forumTopicArticleMetadata.forumTopic,
				aDepartmentId,
				null,
				aForumCategoryId,
				aForumTopicIds,
				aActive,
				aVisible,
				aVisibleSince,
				null);

		List<BCcForumTopicArticleEO> list;
		if (StringUtils.isNotBlank(aSearchPattern)) {
			FullTextSession fullTextSession = getFullTextSession();
			BCcFullTextSearchExecutor fullTextSearchExecutor = getFullTextSearchExecutor();
			BCcFullTextQueryBuilder fullTextQueryBuilder = new BCcFullTextQueryBuilder(fullTextSession);

			Query fullTextQuery = fullTextQueryBuilder.buildQuery(
					BCcForumTopicArticleSearchIndexEO.class,
					aSearchPattern,
					BCcgEntityMetadata.FORUM_TOPIC_ARTICLE_SEARCH_INDEX_EO.ARTICLE_TEXT,
					BCcgEntityMetadata.FORUM_TOPIC_ARTICLE_SEARCH_INDEX_EO.FORUM_TOPIC_NAME);

			list = fullTextSearchExecutor.getSortedFullTextResultList(
					fullTextSession.createFullTextQuery(fullTextQuery, BCcForumTopicArticleSearchIndexEO.class),
					query,
					forumTopicArticleMetadata.forumTopicArticleSearchIndex.forumTopicArticleId,
					BCcForumTopicArticleEO::getForumTopicArticleSearchIndex,
					BCcForumTopicArticleSearchIndexEO::getForumTopicArticleId,
					aStartIndex,
					aRecordCount);
		}
		else {
			list = findAll(query, aStartIndex, aRecordCount);
		}

		return list;
	}

	@Override
	public Long getForumTopicArticleCount(
			BCcDataId aDepartmentId,
			BCcDataId aForumCategoryId,
			BCcDataId[] aForumTopicIds,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince,
			String aSearchPattern) {
		BCcgForumTopicArticleEOMetadata forumTopicArticleMetadata = BCcgForumTopicArticleEOMetadata.forumTopicArticle;
		HibernateQuery<BCcForumTopicArticleEO> query = createDetachedQueryFrom(forumTopicArticleMetadata);
		BCsCommonDaoUtils.appendForumTopicConditions(
				query,
				forumTopicArticleMetadata.forumTopic,
				aDepartmentId,
				null,
				aForumCategoryId,
				aForumTopicIds,
				aActive,
				aVisible,
				aVisibleSince,
				null);

		Long count;
		if (StringUtils.isNotBlank(aSearchPattern)) {
			FullTextSession fullTextSession = getFullTextSession();
			BCcFullTextSearchExecutor fullTextSearchExecutor = getFullTextSearchExecutor();
			BCcFullTextQueryBuilder fullTextQueryBuilder = new BCcFullTextQueryBuilder(fullTextSession);
			Query fullTextQuery = fullTextQueryBuilder.buildQuery(
					BCcForumTopicArticleSearchIndexEO.class,
					aSearchPattern,
					BCcgEntityMetadata.FORUM_TOPIC_ARTICLE_SEARCH_INDEX_EO.ARTICLE_TEXT,
					BCcgEntityMetadata.FORUM_TOPIC_ARTICLE_SEARCH_INDEX_EO.FORUM_TOPIC_NAME);

			count = fullTextSearchExecutor.getFullTextResultTotalCount(
					fullTextSession.createFullTextQuery(fullTextQuery, BCcForumTopicArticleSearchIndexEO.class),
					query,
					forumTopicArticleMetadata.forumTopicArticleSearchIndex.forumTopicArticleId);
		}
		else {
			count = this.getCount(query);
		}

		return count;
	}

	@Override
	public Map<BCcDataId, String> getArticleTextHighlightedMap(
			String aSearchPattern,
			Function<String, String> aArticleTextModificationFunction,
			List<BCcForumTopicArticleEO> aForumTopicArticleList) {

		FullTextSession fullTextSession = getFullTextSession();

		BCcFullTextQueryBuilder fullTextQueryBuilder = new BCcFullTextQueryBuilder(fullTextSession);
		Query query = fullTextQueryBuilder.buildQuery(
				BCcForumTopicArticleSearchIndexEO.class, aSearchPattern, BCcgEntityMetadata.FORUM_TOPIC_ARTICLE_SEARCH_INDEX_EO.ARTICLE_TEXT);

		BCcFullTextHighlighter highlighter = new BCcFullTextHighlighter(query);
		Analyzer analyzer = fullTextSession.getSearchFactory().getAnalyzer(BCsCommonDaoConsts.FULL_TEXT_SEARCH_HTML_ANALYZER_NAME);

		Map<BCcDataId, String> map = new HashMap<>();
		for (BCcForumTopicArticleEO forumTopicArticleEO : aForumTopicArticleList) {
			BCcDataId forumTopicArticleId = forumTopicArticleEO.getForumTopicArticleId();
			BCcArticleEO articleEO = forumTopicArticleEO.getArticle();

			String articleText = aArticleTextModificationFunction != null
					? aArticleTextModificationFunction.apply(articleEO.getArticleText())
					: articleEO.getArticleText();

			String highlightedFragment = highlighter.getHighlightedValue(
					articleText, BCcgEntityMetadata.FORUM_TOPIC_ARTICLE_SEARCH_INDEX_EO.ARTICLE_TEXT, analyzer, 1);

			if (highlightedFragment != null) {
				map.put(forumTopicArticleId, highlightedFragment);
			}
		}

		return map;
	}

	@Override
	public BCcForumTopicArticleSearchIndexEO insertForumTopicArticleSearchIndex(
			BCcForumTopicArticleSearchIndexEO aForumTopicArticleSearchIndexEO) {

		BCcForumTopicArticleEO forumTopicArticleEO = aForumTopicArticleSearchIndexEO.getForumTopicArticle();
		forumTopicArticleEO.setForumTopicArticleSearchIndex(aForumTopicArticleSearchIndexEO);

		BCcForumTopicArticleSearchIndexEO forumTopicArticleSearchIndexEO = insertData(aForumTopicArticleSearchIndexEO, true);
		return forumTopicArticleSearchIndexEO;

	}

	@Override
	public BCcForumTopicSettingEO getForumTopicSetting(BCcDataId aForumTopicSettingId, LockMode aLockMode) {
		BCcForumTopicSettingEO forumTopicSettingEO = resolveData(BCcForumTopicSettingEO.class, aForumTopicSettingId, aLockMode);
		return forumTopicSettingEO;
	}

	@Override
	public BCcForumTopicSettingEO findForumTopicSetting(BCcDataId aForumTopicId, BCcDataId aMemberId) {
		BCcgForumTopicSettingEOMetadata forumTopicSettingMetadata = BCcgForumTopicSettingEOMetadata.forumTopicSetting;
		HibernateQuery<BCcForumTopicSettingEO> query = createDetachedQueryFrom(forumTopicSettingMetadata);

		query.where(forumTopicSettingMetadata.forumTopic.forumTopicId.eq(aForumTopicId));
		query.where(forumTopicSettingMetadata.member.memberId.eq(aMemberId));

		BCcForumTopicSettingEO forumTopicSettingEO = findUniqueByQuery(query, false);
		return forumTopicSettingEO;
	}

	@Override
	public BCcForumTopicSettingEO insertForumTopicSetting(BCcForumTopicSettingEO aForumTopicSettingEO) {
		BCcForumTopicSettingEO forumTopicSettingEO = insertData(aForumTopicSettingEO, true);

		BCcForumTopicEO forumTopicEO = forumTopicSettingEO.getForumTopic();
		forumTopicEO.getForumTopicSettingCollection().add(forumTopicSettingEO);

		return forumTopicSettingEO;
	}

	@Override
	public void deleteForumTopicSetting(BCcForumTopicSettingEO aForumTopicSettingEO) {
		BCcForumTopicEO forumTopicEO = aForumTopicSettingEO.getForumTopic();

		forumTopicEO.getForumTopicSettingCollection().remove(aForumTopicSettingEO);

		deleteData(aForumTopicSettingEO);
	}

	@Override
	public List<BCcForumTopicSettingEO> getForumTopicSettingList(
			BCcDataId aForumCategoryId, BCcDataId[] aForumTopicIds, BCcDataId aMemberId, Boolean aActive, Boolean aVisible, Date aVisibleSince) {

		BCcgForumTopicSettingEOMetadata forumTopicSettingMetadata = BCcgForumTopicSettingEOMetadata.forumTopicSetting;
		HibernateQuery<BCcForumTopicSettingEO> query = createDetachedQueryFrom(forumTopicSettingMetadata);

		if (aMemberId != null) {
			query.where(forumTopicSettingMetadata.member.memberId.eq(aMemberId));
		}

		BCsCommonDaoUtils.appendForumTopicConditions(
				query,
				forumTopicSettingMetadata.forumTopic,
				null,
				null,
				aForumCategoryId,
				aForumTopicIds,
				aActive,
				aVisible,
				aVisibleSince,
				null);

		List<BCcForumTopicSettingEO> recordList = findAll(query);
		return recordList;
	}

	@Override
	public BCcForumTopicVisitEO insertForumTopicVisit(BCcForumTopicVisitEO aForumTopicVisitEO) {
		BCcForumTopicVisitEO forumTopicVisitEO = insertData(aForumTopicVisitEO, true);

		BCcForumTopicEO forumTopicEO = forumTopicVisitEO.getForumTopic();
		forumTopicEO.getForumTopicVisitCollection().add(forumTopicVisitEO);

		return forumTopicVisitEO;
	}

}
