package com.bcpraha.prj.sdsc.dal.dao.community.activity;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.prj.sdsc.bl.common.community.BCnCommunityActivityGroupType;
import com.bcpraha.prj.sdsc.bl.common.community.BCnCommunityActivityType;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcForumTopicArticleActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcGalleryActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcGalleryMediaActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcGalleryMediaArticleActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcMemberActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcgActivityEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcgForumTopicArticleActivityEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcgGalleryActivityEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcgGalleryMediaActivityEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcgGalleryMediaArticleActivityEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcgMemberActivityEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcgArticleEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicSettingEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcgForumCategoryEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcgForumTopicEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcgForumTopicSettingEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcgGalleryEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcgGalleryMediaEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcActivityDAO}
 * </p>
 * <p>
 * Description: Activity DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 14.09.2021 12:10
 */
@Repository
public class BCcActivityDAO extends BCcCommonDAO implements BCiActivityDAO {

	@Override
	public BCcActivityEO getActivity(BCcDataId aActivityId, LockMode aLockMode) {
		BCcActivityEO activityEO = resolveData(BCcActivityEO.class, aActivityId, aLockMode);
		return activityEO;
	}

	@Override
	public <T extends BCcActivityEO> T getActivity(Class<T> aActivityClass, BCcDataId aActivityId, LockMode aLockMode) {
		T activityEO = resolveData(aActivityClass, aActivityId, aLockMode);
		return activityEO;
	}

	@Override
	public BCcActivityEO insertActivity(BCcActivityEO aActivityEO) {
		BCcActivityEO activityEO = insertData(aActivityEO, true);

		if (activityEO instanceof BCcMemberActivityEO) {
			BCcMemberActivityEO memberActivityEO = (BCcMemberActivityEO) activityEO;
			BCcMemberEO memberEO = memberActivityEO.getMember();

			memberEO.getMemberActivityCollection().add(memberActivityEO);
		}
		else if (activityEO instanceof BCcForumTopicArticleActivityEO) {
			BCcForumTopicArticleActivityEO forumTopicArticleActivityEO = (BCcForumTopicArticleActivityEO) activityEO;
			BCcForumTopicArticleEO forumTopicArticleEO = forumTopicArticleActivityEO.getForumTopicArticle();

			forumTopicArticleEO.getForumTopicArticleActivityCollection().add(forumTopicArticleActivityEO);
		}
		else if (activityEO instanceof BCcGalleryActivityEO) {
			BCcGalleryActivityEO galleryActivityEO = (BCcGalleryActivityEO) activityEO;
			BCcGalleryEO galleryEO = galleryActivityEO.getGallery();

			galleryEO.getGalleryActivityCollection().add(galleryActivityEO);
		}
		else if (activityEO instanceof BCcGalleryMediaActivityEO) {
			BCcGalleryMediaActivityEO galleryMediaActivityEO = (BCcGalleryMediaActivityEO) activityEO;
			BCcGalleryMediaEO galleryMediaEO = galleryMediaActivityEO.getGalleryMedia();

			galleryMediaEO.getGalleryMediaActivityCollection().add(galleryMediaActivityEO);
		}
		else if (activityEO instanceof BCcGalleryMediaArticleActivityEO) {
			BCcGalleryMediaArticleActivityEO galleryMediaArticleActivityEO = (BCcGalleryMediaArticleActivityEO) activityEO;
			BCcGalleryMediaArticleEO galleryMediaArticleEO = galleryMediaArticleActivityEO.getGalleryMediaArticle();

			galleryMediaArticleEO.getGalleryMediaArticleActivityCollection().add(galleryMediaArticleActivityEO);
		}
		else {
			throw new IllegalArgumentException("Unsupported activity [" + activityEO + "]!");
		}

		return activityEO;
	}

	@Override
	public void deleteActivity(BCcActivityEO aActivityEO) {
		if (aActivityEO instanceof BCcMemberActivityEO) {
			BCcMemberActivityEO memberActivityEO = (BCcMemberActivityEO) aActivityEO;
			BCcMemberEO memberEO = memberActivityEO.getMember();

			memberEO.getMemberActivityCollection().remove(memberActivityEO);
		}
		else if (aActivityEO instanceof BCcForumTopicArticleActivityEO) {
			BCcForumTopicArticleActivityEO forumTopicArticleActivityEO = (BCcForumTopicArticleActivityEO) aActivityEO;
			BCcForumTopicArticleEO forumTopicArticleEO = forumTopicArticleActivityEO.getForumTopicArticle();

			forumTopicArticleEO.getForumTopicArticleActivityCollection().remove(forumTopicArticleActivityEO);
		}
		else if (aActivityEO instanceof BCcGalleryActivityEO) {
			BCcGalleryActivityEO galleryActivityEO = (BCcGalleryActivityEO) aActivityEO;
			BCcGalleryEO galleryEO = galleryActivityEO.getGallery();

			galleryEO.getGalleryActivityCollection().remove(galleryActivityEO);
		}
		else if (aActivityEO instanceof BCcGalleryMediaActivityEO) {
			BCcGalleryMediaActivityEO galleryMediaActivityEO = (BCcGalleryMediaActivityEO) aActivityEO;
			BCcGalleryMediaEO galleryMediaEO = galleryMediaActivityEO.getGalleryMedia();

			galleryMediaEO.getGalleryMediaActivityCollection().remove(galleryMediaActivityEO);
		}
		else if (aActivityEO instanceof BCcGalleryMediaArticleActivityEO) {
			BCcGalleryMediaArticleActivityEO galleryMediaArticleActivityEO = (BCcGalleryMediaArticleActivityEO) aActivityEO;
			BCcGalleryMediaArticleEO galleryMediaArticleEO = galleryMediaArticleActivityEO.getGalleryMediaArticle();

			galleryMediaArticleEO.getGalleryMediaArticleActivityCollection().remove(galleryMediaArticleActivityEO);
		}
		else {
			throw new IllegalArgumentException("Unsupported activity [" + aActivityEO + "]!");
		}

		deleteData(aActivityEO);
	}

	@Override
	public Long getActivityCount(
			BCcDataId aDepartmentId,
			BCcDataId aMemberId,
			Boolean aForumItemActive,
			Boolean aForumItemVisible,
			Date aForumTopicVisibleSince,
			Boolean aGalleryItemActive,
			Boolean aGalleryItemVisible,
			Collection<BCnCommunityActivityType> aActivityTypeCollection) {

		BCcgActivityEOMetadata metadata = BCcgActivityEOMetadata.activity;
		HibernateQuery<BCcActivityEO> query = createActivityQuery(
				metadata,
				aDepartmentId,
				aMemberId,
				null,
				aForumItemActive,
				aForumItemVisible,
				aForumTopicVisibleSince,
				aGalleryItemActive,
				aGalleryItemVisible,
				aActivityTypeCollection);

		Long count = getCount(query);
		return count;
	}

	@Override
	public List<BCcActivityEO> getActivityList(
			BCcDataId aDepartmentId,
			BCcDataId aMemberId,
			Boolean aForumItemActive,
			Boolean aForumItemVisible,
			Date aForumTopicVisibleSince,
			Boolean aGalleryItemActive,
			Boolean aGalleryItemVisible,
			Collection<BCnCommunityActivityType> aActivityTypeCollection,
			Integer aStartIndex,
			Integer aRecordCount) {

		BCcgActivityEOMetadata metadata = BCcgActivityEOMetadata.activity;
		HibernateQuery<BCcActivityEO> query = createActivityQuery(
				metadata,
				aDepartmentId,
				aMemberId,
				null,
				aForumItemActive,
				aForumItemVisible,
				aForumTopicVisibleSince,
				aGalleryItemActive,
				aGalleryItemVisible,
				aActivityTypeCollection);

		query.orderBy(metadata.activityAt.desc(), metadata.activityId.desc());

		List<BCcActivityEO> recordList = findAll(query, aStartIndex, aRecordCount);
		return recordList;
	}

	@Override
	public List<BCcActivityEO> getActivityList(
			Collection<BCcDataId> aMemberIdCollection,
			Date aActivityStartDate,
			Date aActivityEndDate,
			Boolean aForumItemActive,
			Boolean aForumItemVisible,
			Date aForumTopicVisibleSince,
			Boolean aGalleryItemActive,
			Boolean aGalleryItemVisible,
			Collection<BCnCommunityActivityType> aActivityTypeCollection) {

		BCcgActivityEOMetadata metadata = BCcgActivityEOMetadata.activity;
		HibernateQuery<BCcActivityEO> query = createActivityQuery(
				metadata,
				null,
				null,
				aMemberIdCollection,
				aForumItemActive,
				aForumItemVisible,
				aForumTopicVisibleSince,
				aGalleryItemActive,
				aGalleryItemVisible,
				aActivityTypeCollection);

		if (aActivityStartDate != null) {
			query.where(metadata.activityAt.goe(aActivityStartDate));
		}
		if (aActivityEndDate != null) {
			query.where(metadata.activityAt.loe(aActivityEndDate));
		}

		query.orderBy(metadata.activityAt.asc());

		List<BCcActivityEO> recordList = findAll(query);
		return recordList;
	}

	private HibernateQuery<BCcActivityEO> createActivityQuery(
			BCcgActivityEOMetadata aMetadata,
			BCcDataId aDepartmentId,
			BCcDataId aMemberId,
			Collection<BCcDataId> aMemberIdCollection,
			Boolean aForumItemActive,
			Boolean aForumItemVisible,
			Date aForumTopicVisibleSince,
			Boolean aGalleryItemActive,
			Boolean aGalleryItemVisible,
			Collection<BCnCommunityActivityType> aActivityTypeCollection) {

		HibernateQuery<BCcActivityEO> query = createDetachedQueryFrom(aMetadata);

		Collection<BCcDataId> memberIdCollection = aMemberIdCollection == null
				? (aMemberId == null ? null : Stream.of(aMemberId).collect(Collectors.toSet()))
				: aMemberIdCollection;

		appendActivityConditions(
				query,
				aMetadata,
				aDepartmentId,
				aActivityTypeCollection,
				memberIdCollection,
				aForumItemActive,
				aForumItemVisible,
				aForumTopicVisibleSince,
				aGalleryItemActive,
				aGalleryItemVisible);

		return query;
	}

	@Override
	public List<BCcForumTopicArticleActivityEO> getForumTopicArticleActivityList(
			BCcDataId aMemberId,
			Date aActivityStartDate,
			Date aActivityEndDate,
			Boolean aForumItemActive,
			Boolean aForumItemVisible,
			Date aForumTopicVisibleSince) {

		BCcgForumTopicArticleActivityEOMetadata forumTopicArticleActivityMetadata = BCcgForumTopicArticleActivityEOMetadata.forumTopicArticleActivity;
		HibernateQuery<BCcForumTopicArticleActivityEO> query = createDetachedQueryFrom(forumTopicArticleActivityMetadata);

		BCcgForumTopicEOMetadata forumTopicMetadata = BCcgForumTopicEOMetadata.forumTopic;
		query.innerJoin(forumTopicArticleActivityMetadata.forumTopicArticle.forumTopic, forumTopicMetadata);

		BCcgForumTopicSettingEOMetadata forumTopicSettingMetadata = BCcgForumTopicSettingEOMetadata.forumTopicSetting;
		HibernateQuery<BCcForumTopicSettingEO> subQuery = createDetachedQueryFrom(forumTopicSettingMetadata);

		subQuery.where(forumTopicSettingMetadata.forumTopic.eq(forumTopicMetadata));
		subQuery.where(forumTopicSettingMetadata.member.memberId.eq(aMemberId));
		subQuery.where(forumTopicSettingMetadata.isNotified.isTrue());

		subQuery.select(forumTopicSettingMetadata.forumTopicSettingId);

		query.where(subQuery.exists());

		if (aForumItemActive != null || aForumItemVisible != null || aForumTopicVisibleSince != null) {
			BCcgForumCategoryEOMetadata forumCategoryMetadata = BCcgForumCategoryEOMetadata.forumCategory;
			query.innerJoin(forumTopicMetadata.forumCategory, forumCategoryMetadata);

			BCsCommonDaoUtils.appendForumConditions(
					query, forumCategoryMetadata.forum, null, aForumItemActive, aForumItemVisible, null);

			BCsCommonDaoUtils.appendForumCategoryConditions(query, forumCategoryMetadata, null, aForumItemActive, aForumItemVisible);

			BCsCommonDaoUtils.appendForumTopicConditions(
					query,
					forumTopicMetadata,
					null,
					null,
					null,
					null,
					aForumItemActive,
					aForumItemVisible,
					aForumTopicVisibleSince,
					null);
		}

		if (aActivityStartDate != null) {
			query.where(forumTopicArticleActivityMetadata.activityAt.goe(aActivityStartDate));
		}
		if (aActivityEndDate != null) {
			query.where(forumTopicArticleActivityMetadata.activityAt.loe(aActivityEndDate));
		}

		List<BCcForumTopicArticleActivityEO> recordList = findAll(query);
		return recordList;
	}

	/**
	 * Appends the activity conditions
	 *
	 * @param aQuery the query
	 * @param aActivityMetadata the activity EO metadata
	 * @param aDepartmentId department id
	 * @param aActivityTypeCollection the activity type collection
	 * @param aMemberIdCollection the collection of member's identifiers
	 * @param aForumItemActive the "activity" filter for any forum item
	 * @param aForumItemVisible the "visibility" filter for any forum item
	 * @param aForumTopicVisibleSince the "visible since" filter (visibleSince <= aVisibleSince) for the forum topic
	 * @param aGalleryItemActive the "active" filter for gallery
	 * @param aGalleryItemVisible the "visibility" filter for gallery
	 */
	private void appendActivityConditions(
			HibernateQuery<BCcActivityEO> aQuery,
			BCcgActivityEOMetadata aActivityMetadata,
			BCcDataId aDepartmentId,
			Collection<BCnCommunityActivityType> aActivityTypeCollection,
			Collection<BCcDataId> aMemberIdCollection,
			Boolean aForumItemActive,
			Boolean aForumItemVisible,
			Date aForumTopicVisibleSince,
			Boolean aGalleryItemActive,
			Boolean aGalleryItemVisible) {

		Set<BCnCommunityActivityGroupType> activityGroupTypeSet;
		if (aActivityTypeCollection != null && !aActivityTypeCollection.isEmpty()) {
			aQuery.where(BCsQueryPredicateUtils.createInPredicate(
					aActivityMetadata.activityType, aActivityTypeCollection, false));

			activityGroupTypeSet = aActivityTypeCollection.stream()
					.map(BCnCommunityActivityType::getActivityGroupType)
					.collect(Collectors.toSet());
		}
		else {
			activityGroupTypeSet = Stream.of(BCnCommunityActivityGroupType.values()).collect(Collectors.toSet());
		}

		BooleanBuilder booleanBuilder = new BooleanBuilder();

		if (activityGroupTypeSet.contains(BCnCommunityActivityGroupType.MEMBER)
				|| activityGroupTypeSet.contains(BCnCommunityActivityGroupType.MEMBER_IMAGE)) {

			BCcgMemberActivityEOMetadata memberActivityMetadata = BCcgMemberActivityEOMetadata.memberActivity;
			HibernateQuery<BCcMemberActivityEO> subQuery = createDetachedQueryFrom(memberActivityMetadata);

			subQuery.where(memberActivityMetadata.activityId.eq(aActivityMetadata.activityId));

			if (aDepartmentId != null) {
				subQuery.where(memberActivityMetadata.member.department.departmentId.eq(aDepartmentId));
			}
			if (aMemberIdCollection != null) {
				subQuery.where(memberActivityMetadata.member.memberId.in(aMemberIdCollection, true));
			}

			subQuery.select(memberActivityMetadata.activityId);

			booleanBuilder.or(subQuery.exists());
		}

		if (activityGroupTypeSet.contains(BCnCommunityActivityGroupType.FORUM_TOPIC_ARTICLE)) {
			BCcgForumTopicArticleActivityEOMetadata forumTopicArticleActivityMetadata =
					BCcgForumTopicArticleActivityEOMetadata.forumTopicArticleActivity;
			HibernateQuery<BCcForumTopicArticleActivityEO> subQuery = createDetachedQueryFrom(forumTopicArticleActivityMetadata);

			subQuery.where(forumTopicArticleActivityMetadata.activityId.eq(aActivityMetadata.activityId));

			if (aMemberIdCollection != null) {
				BCcgArticleEOMetadata articleMetadata = BCcgArticleEOMetadata.article;
				subQuery.innerJoin(forumTopicArticleActivityMetadata.forumTopicArticle.article, articleMetadata);

				subQuery.where(articleMetadata.member.memberId.in(aMemberIdCollection, true));
			}

			if (aDepartmentId != null || aForumItemActive != null || aForumItemVisible != null || aForumTopicVisibleSince != null) {
				BCcgForumTopicEOMetadata forumTopicMetadata = BCcgForumTopicEOMetadata.forumTopic;
				subQuery.innerJoin(forumTopicArticleActivityMetadata.forumTopicArticle.forumTopic, forumTopicMetadata);

				BCcgForumCategoryEOMetadata forumCategoryMetadata = BCcgForumCategoryEOMetadata.forumCategory;
				subQuery.innerJoin(forumTopicMetadata.forumCategory, forumCategoryMetadata);

				BCsCommonDaoUtils.appendForumConditions(
						subQuery, forumCategoryMetadata.forum, aDepartmentId, aForumItemActive, aForumItemVisible, null);

				BCsCommonDaoUtils.appendForumCategoryConditions(subQuery, forumCategoryMetadata, null, aForumItemActive, aForumItemVisible);

				BCsCommonDaoUtils.appendForumTopicConditions(
						subQuery,
						forumTopicMetadata,
						null,
						null,
						null,
						null,
						aForumItemActive,
						aForumItemVisible,
						aForumTopicVisibleSince,
						null);
			}

			subQuery.select(forumTopicArticleActivityMetadata.activityId);

			booleanBuilder.or(subQuery.exists());
		}

		if (activityGroupTypeSet.contains(BCnCommunityActivityGroupType.GALLERY)) {
			BCcgGalleryActivityEOMetadata galleryActivityMetadata = BCcgGalleryActivityEOMetadata.galleryActivity;
			HibernateQuery<BCcGalleryActivityEO> subQuery = createDetachedQueryFrom(galleryActivityMetadata);

			appendGalleryActivityConditions(
					subQuery,
					galleryActivityMetadata.gallery,
					null,
					galleryActivityMetadata.activityId,
					aActivityMetadata,
					aDepartmentId,
					aGalleryItemActive,
					aGalleryItemVisible,
					galleryActivityMetadata.gallery.member.memberId,
					aMemberIdCollection);

			booleanBuilder.or(subQuery.exists());
		}

		if (activityGroupTypeSet.contains(BCnCommunityActivityGroupType.GALLERY_MEDIA)) {
			BCcgGalleryMediaActivityEOMetadata galleryMediaActivityMetadata = BCcgGalleryMediaActivityEOMetadata.galleryMediaActivity;
			HibernateQuery<BCcGalleryMediaActivityEO> subQuery = createDetachedQueryFrom(galleryMediaActivityMetadata);

			BCcgGalleryMediaEOMetadata galleryMediaMetadata = new BCcgGalleryMediaEOMetadata("gm1");
			subQuery.innerJoin(galleryMediaActivityMetadata.galleryMedia, galleryMediaMetadata);

			appendGalleryActivityConditions(
					subQuery,
					galleryMediaMetadata.gallery,
					galleryMediaMetadata,
					galleryMediaActivityMetadata.activityId,
					aActivityMetadata,
					aDepartmentId,
					aGalleryItemActive,
					aGalleryItemVisible,
					galleryMediaActivityMetadata.galleryMedia.member.memberId,
					aMemberIdCollection);

			booleanBuilder.or(subQuery.exists());
		}

		if (activityGroupTypeSet.contains(BCnCommunityActivityGroupType.GALLERY_MEDIA_ARTICLE)) {
			BCcgGalleryMediaArticleActivityEOMetadata galleryMediaArticleActivityMetadata =
					BCcgGalleryMediaArticleActivityEOMetadata.galleryMediaArticleActivity;
			HibernateQuery<BCcGalleryMediaArticleActivityEO> subQuery = createDetachedQueryFrom(galleryMediaArticleActivityMetadata);

			BCcgGalleryMediaEOMetadata galleryMediaMetadata = new BCcgGalleryMediaEOMetadata("gm2");

			subQuery.innerJoin(galleryMediaArticleActivityMetadata.galleryMediaArticle.galleryMedia, galleryMediaMetadata);

			appendGalleryActivityConditions(
					subQuery,
					galleryMediaMetadata.gallery,
					galleryMediaMetadata,
					galleryMediaArticleActivityMetadata.activityId,
					aActivityMetadata,
					aDepartmentId,
					aGalleryItemActive,
					aGalleryItemVisible,
					galleryMediaMetadata.member.memberId,
					aMemberIdCollection);

			booleanBuilder.or(subQuery.exists());
		}

		aQuery.where(booleanBuilder.getValue());
	}

	private <T extends BCcActivityEO> void appendGalleryActivityConditions(
			HibernateQuery<T> aQuery,
			BCcgGalleryEOMetadata aGalleryMetadata,
			BCcgGalleryMediaEOMetadata aGalleryMediaMetadata,
			BCcgDataIdMetadata aActivityId,
			BCcgActivityEOMetadata aActivityMetadata,
			BCcDataId aDepartmentId,
			Boolean aGalleryItemActive,
			Boolean aGalleryItemVisible,
			BCcgDataIdMetadata aGalleryMemberId,
			Collection<BCcDataId> aGalleryMemberIdCollection) {

		aQuery.where(aActivityId.eq(aActivityMetadata.activityId));

		BCsCommonDaoUtils.appendGalleryConditions(
				aQuery, aGalleryMetadata, aDepartmentId, null, aGalleryItemActive, aGalleryItemVisible);

		if (aGalleryMediaMetadata != null) {
			BCsCommonDaoUtils.appendGalleryMediaConditions(aQuery, aGalleryMediaMetadata, null, aGalleryItemVisible);
		}

		if (aGalleryMemberIdCollection != null) {
			aQuery.where(aGalleryMemberId.in(aGalleryMemberIdCollection, true));
		}

		aQuery.select(aActivityId);
	}

}
