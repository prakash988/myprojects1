package com.bcpraha.prj.sdsc.dal.dao.community.forum;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicArticleSearchIndexEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicSettingEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicVisitEO;

/**
 * <p>
 * Title: {@link BCiForumDAO}
 * </p>
 * <p>
 * Description: Forum DAO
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
 * @date 18.10.2016 11:34:21
 */
public interface BCiForumDAO extends BCiCommonDAO {

	/* Forum */

	/**
	 * Gets the forum
	 *
	 * @param aForumId the identifier of the forum
	 * @param aLockMode the lock mode
	 * @return the forum
	 */
	BCcForumEO getForum(BCcDataId aForumId, LockMode aLockMode);

	/**
	 * Finds the forum according to the name
	 *
	 * @param aDepartmentId Identifier of the department
	 * @param aForumName the name of the forum
	 * @return the forum or <code>null</code>
	 */
	BCcForumEO findForumByName(BCcDataId aDepartmentId, String aForumName);

	/**
	 * Inserts the forum
	 *
	 * @param aForumEO Forum EO
	 * @return reloaded forum
	 */
	BCcForumEO insertForum(BCcForumEO aForumEO);

	/**
	 * Deletes the forum
	 *
	 * @param aForumEO Forum EO
	 */
	void deleteForum(BCcForumEO aForumEO);

	/**
	 * Gets the maximal forum sort order
	 *
	 * @return the maximal forum sort order
	 */
	Integer getMaximalForumSortOrder();

	/**
	 * Gets the list of forums
	 *
	 * @param aDepartmentId the department id
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aForumCategoryExist the "existence"  of a category
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @return the list of forums
	 */
	List<BCcForumEO> getForumList(
			BCcDataId aDepartmentId,
			Boolean aActive,
			Boolean aVisible,
			Boolean aForumCategoryExist,
			Integer aStartIndex,
			Integer aRecordCount);

	/**
	 * Gets the number of forums
	 *
	 * @param aDepartmentId the department id
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aForumCategoryExist the "existence"  of a category
	 * @return the number of forums
	 */
	Long getForumCount(
			BCcDataId aDepartmentId,
			Boolean aActive,
			Boolean aVisible,
			Boolean aForumCategoryExist);

	/* Forum category */

	/**
	 * Gets the forum
	 *
	 * @param aForumCategoryId the identifier of the forum category
	 * @param aLockMode the lock mode
	 * @return the forum category
	 */
	BCcForumCategoryEO getForumCategory(BCcDataId aForumCategoryId, LockMode aLockMode);

	/**
	 * Finds the forum category according to the name
	 *
	 * @param aForumId the identifier of the forum
	 * @param aForumCategoryName the name of the forum category
	 * @return the forum category or <code>null</code>
	 */
	BCcForumCategoryEO findForumCategoryByName(BCcDataId aForumId, String aForumCategoryName);

	/**
	 * Inserts the forum category
	 *
	 * @param aForumCategoryEO Forum category EO
	 * @return reloaded forum category
	 */
	BCcForumCategoryEO insertForumCategory(BCcForumCategoryEO aForumCategoryEO);

	/**
	 * Deletes the forum category
	 *
	 * @param aForumCategoryEO Forum category EO
	 */
	void deleteForumCategory(BCcForumCategoryEO aForumCategoryEO);

	/**
	 * Gets the list of forums categories
	 *
	 * @param aForumId the identifier of the forum
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aApplyLastArticleSortOrder sorted by last article
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @return the list of forum categories
	 */
	List<BCcForumCategoryEO> getForumCategoryList(
			BCcDataId aForumId,
			Boolean aActive,
			Boolean aVisible,
			boolean aApplyLastArticleSortOrder,
			Integer aStartIndex,
			Integer aRecordCount);

	/**
	 * Gets forum category count
	 *
	 * @param aForumId the identifier of the forum
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @return count
	 */
	Long getForumCategoryCount(
			BCcDataId aForumId,
			Boolean aActive,
			Boolean aVisible);

	/**
	 * Gets the map with the number of topics for the forum categories
	 *
	 * @param aDepartmentId department id
	 * @param aForumIds the list of identifiers of the forum
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aVisibleSince the "visible since" filter (visibleSince &lt;= aVisibleSince)
	 * @return the map with the number of topics for the forum categories
	 */
	Map<BCcDataId, Long> getForumCategoryTopicCountMap(
			BCcDataId aDepartmentId,
			BCcDataId[] aForumIds,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince);

	/**
	 * Gets the map with the number of articles for the forum list categories
	 *
	 * @param aDepartmentId department id
	 * @param aForumIds the list of identifiers of the forum
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aVisibleSince the "visible since" filter (visibleSince &lt;= aVisibleSince)
	 * @return the map with the number of articles for the forum categories
	 */
	Map<BCcDataId, Long> getForumCategoryArticleCountMap(
			BCcDataId aDepartmentId,
			BCcDataId[] aForumIds,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince);

	/**
	 * Gets the map with the last forum topic articles for the forum categories
	 *
	 * @param aDepartmentId department id
	 * @param aForumIds the list of identifiers of the forum
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aVisibleSince the "visible since" filter (visibleSince &lt;= aVisibleSince)
	 * @return the map with the last forum topic articles for the forum categories (forumCategoryId,
	 * 		forumTopicArticleId)
	 */
	Map<BCcDataId, BCcDataId> getForumCategoryLastForumTopicArticleMap(
			BCcDataId aDepartmentId,
			BCcDataId[] aForumIds,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince);

	/* Forum topic */

	/**
	 * Gets the forum
	 *
	 * @param aForumTopicId the identifier of the forum topic
	 * @param aLockMode the lock mode
	 * @return the forum topic
	 */
	BCcForumTopicEO getForumTopic(BCcDataId aForumTopicId, LockMode aLockMode);

	/**
	 * Finds the forum topic according to the name
	 *
	 * @param aForumCategoryId the identifier of the forum category
	 * @param aForumTopicName the name of the forum topic
	 * @return the forum topic or <code>null</code>
	 */
	BCcForumTopicEO findForumTopicByName(BCcDataId aForumCategoryId, String aForumTopicName);

	/**
	 * Inserts the forum topic
	 *
	 * @param aForumTopicEO Forum topic EO
	 * @return reloaded forum topic
	 */
	BCcForumTopicEO insertForumTopic(BCcForumTopicEO aForumTopicEO);

	/**
	 * Deletes the forum topic
	 *
	 * @param aForumTopicEO Forum topic EO
	 */
	void deleteForumTopic(BCcForumTopicEO aForumTopicEO);

	/**
	 * List of forum topics
	 *
	 * @param aDepartmentId department id
	 * @param aForumCategoryId the identifier of the forum category
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aVisibleSince the "visible since" filter (visibleSince &lt;= aVisibleSince)
	 * @param aVisibleForUserId visible for mandant id
	 * @param aArticleChangeStartDate article change start date
	 * @param aArticleChangeEndDate article change end date
	 * @param aApplyLastArticleSortOrder sorted by last article
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @return list of forum topic
	 */
	List<BCcForumTopicEO> getForumTopicList(
			BCcDataId aDepartmentId, BCcDataId aForumCategoryId,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince,
			BCcDataId aVisibleForUserId,
			Date aArticleChangeStartDate,
			Date aArticleChangeEndDate,
			boolean aApplyLastArticleSortOrder,
			Integer aStartIndex,
			Integer aRecordCount);

	/**
	 * List of forum topic count
	 *
	 * @param aForumCategoryId the identifier of the forum category
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aVisibleSince the "visible since" filter (visibleSince &lt;= aVisibleSince)
	 * @param aVisibleForUserId visible for mandant id
	 * @return count of forum topic
	 */
	Long getForumTopicCount(
			BCcDataId aForumCategoryId,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince,
			BCcDataId aVisibleForUserId);

	/**
	 * Gets the map with the number of articles for the forum topics
	 *
	 * @param aForumCategoryId the identifier of the forum category
	 * @param aForumTopicIds the array of forum topics
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aVisibleSince the "visible since" filter (visibleSince &lt;= aVisibleSince)
	 * @return the map with the number of articles for the forum topics
	 */
	Map<BCcDataId, Long> getForumTopicArticleCountMap(
			BCcDataId aForumCategoryId,
			BCcDataId[] aForumTopicIds,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince);

	/**
	 * Gets the map with the number of visits for the forum topics
	 *
	 * @param aDepartmentId department id
	 * @param aForumCategoryId the identifier of the forum category
	 * @param aForumTopicIds the array of forum topics
	 * @param aVisitedAtStartDate visited at start date
	 * @param aVisitedAtEndDate visited at end date
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aVisibleSince the "visible since" filter (visibleSince &lt;= aVisibleSince)
	 * @return the map with the number of visits for the forum topics
	 */
	Map<BCcDataId, Long> getForumTopicVisitCountMap(
			BCcDataId aDepartmentId,
			BCcDataId aForumCategoryId,
			BCcDataId[] aForumTopicIds,
			Date aVisitedAtStartDate,
			Date aVisitedAtEndDate,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince);

	/**
	 * Gets the map with the number of likes for the forum topics
	 *
	 * @param aForumTopicIds the array of forum topics
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aVisibleSince the "visible since" filter (visibleSince &lt;= aVisibleSince)
	 * @return the map with the number of visits for the forum topics
	 */
	Map<BCcDataId, Long> getForumTopicLikeCountMap(
			BCcDataId[] aForumTopicIds,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince);

	/**
	 * Gets forum topic visit count
	 *
	 *
	 * @param aDepartmentId department id
	 * @param aVisitedAtStartDate visited at start date
	 * @param aVisitedAtEndDate visited at end date
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aVisibleSince the "visible since" filter (visibleSince &lt;= aVisibleSince)
	 * @return forum topic visit count
	 */
	Long getForumTopicVisitCount(
			BCcDataId aDepartmentId, Date aVisitedAtStartDate,
			Date aVisitedAtEndDate,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince);

	/**
	 * Gets the map with the authors (members) for the forum topics
	 *
	 * @param aForumCategoryId the identifier of the forum category
	 * @param aForumTopicIds the array of forum topics
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aVisibleSince the "visible since" filter (visibleSince &lt;= aVisibleSince)
	 * @return the map with the authors (members) for the forum topics
	 */
	Map<BCcDataId, BCcDataId> getForumTopicAuthorMap(
			BCcDataId aForumCategoryId,
			BCcDataId[] aForumTopicIds,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince);

	/**
	 * Gets the map with the last forum topic articles for the forum topics
	 *
	 * @param aForumCategoryId the identifier of the forum category
	 * @param aForumTopicIds the array of forum topics
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aVisibleSince the "visible since" filter (visibleSince &lt;= aVisibleSince)
	 * @return the map with the last forum topic articles for the forum topics
	 */
	Map<BCcDataId, BCcDataId> getForumTopicLastForumTopicArticleMap(
			BCcDataId aForumCategoryId,
			BCcDataId[] aForumTopicIds,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince);

	/**
	 * Gets the list of favourite forum topics for the member
	 *
	 * @param aMemberId the identifier of the member
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aVisibleSince the "visible since" filter (visibleSince &lt;= aVisibleSince)
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @return the list of favourite forum topics
	 */
	List<BCcForumTopicEO> getFavouriteForumTopicList(
			BCcDataId aMemberId,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince,
			Integer aStartIndex,
			Integer aRecordCount);

	/**
	 * Gets the count of favourite forum topics for the member
	 *
	 * @param aMemberId the identifier of the member
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aVisibleSince the "visible since" filter (visibleSince &lt;= aVisibleSince)
	 * @return the list of favourite forum topics
	 */
	Long getFavouriteForumTopicCount(
			BCcDataId aMemberId,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince);

	/* Forum topic article */

	/**
	 * Gets the forum topic article
	 *
	 * @param aForumTopicArticleId the identifier of the forum topic article
	 * @param aLockMode the lock mode
	 * @return the forum topic article
	 */
	BCcForumTopicArticleEO getForumTopicArticle(BCcDataId aForumTopicArticleId, LockMode aLockMode);

	/**
	 * Gets the forum topic article
	 *
	 * @param aArticleId the identifier of the forum topic article
	 * @return the forum topic article
	 */
	BCcForumTopicArticleEO findForumTopicArticle(BCcDataId aArticleId);

	/**
	 * Inserts the forum topic article
	 *
	 * @param aForumTopicArticleEO Forum topic article EO
	 * @return reloaded forum topic article
	 */
	BCcForumTopicArticleEO insertForumTopicArticle(BCcForumTopicArticleEO aForumTopicArticleEO);

	/**
	 * Deletes the forum topic article
	 *
	 * @param aForumTopicArticleEO Forum topic article EO
	 */
	void deleteForumTopicArticle(BCcForumTopicArticleEO aForumTopicArticleEO);

	/**
	 * Gets the number of forum topic articles
	 *
	 * @param aForumTopicId the identifier of the forum topic
	 * @return the number of forum topic articles
	 */
	Long getForumTopicArticleCount(BCcDataId aForumTopicId);

	/**
	 * Gets the number of forum topic articles for given member
	 *
	 *
	 * @param aDepartmentId department id
	 * @param aMemberId the identifier of the member
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aVisibleSince the "visible since" filter (visibleSince &lt;= aVisibleSince) @return the
	 * 		number of forum topic articles
	 * @param aArticleCreatedAtStartDate the article create date filter
	 * @param aArticleCreatedAtEndDate the article create date filter
	 * @param aUserRoles the list of user roles
	 * @return the number of forum topic articles
	 */
	Long getForumTopicArticleCount(
			BCcDataId aDepartmentId, BCcDataId aMemberId,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince,
			Date aArticleCreatedAtStartDate,
			Date aArticleCreatedAtEndDate,
			BCnUserRole... aUserRoles);

	/**
	 * Gets the position of the forum topic article in the result set
	 *
	 * @param aForumTopicId Identifier of the forum topic
	 * @param aArticleId Identifier of the article
	 * @param aRecordCount the maximal number of records to be returned (optional)
	 * @return position of the article in the result set
	 */
	BCiRecordPositionInResultSetOTO getForumTopicArticlePositionByFilter(
			BCcDataId aForumTopicId,
			BCcDataId aArticleId,
			Integer aRecordCount);

	/**
	 * Gets the list of forum topic articles
	 *
	 * @param aForumTopicId the identifier of the forum topic
	 * @param aStartIndex the index of a first list's record (optional)
	 * @param aRecordCount the maximal number of records to be returned (optional)
	 * @return the list of forum topic articles
	 */
	List<BCcForumTopicArticleEO> getForumTopicArticleList(BCcDataId aForumTopicId, Integer aStartIndex, Integer aRecordCount);

	/**
	 * Gets the list of forum topic articles
	 *
	 * @param aDepartmentId
	 * @param aForumTopicId the identifier of the forum topic
	 * @param aArticleChangeStartDate start date of the article change filter
	 * @param aArticleChangeEndDate end date of the article change filter
	 * @return the list of forum topic articles
	 */
	List<BCcForumTopicArticleEO> getForumTopicArticleList(
			BCcDataId aDepartmentId, BCcDataId aForumTopicId,
			Date aArticleChangeStartDate,
			Date aArticleChangeEndDate);

	/**
	 * Gets the list of forum topic articles
	 *
	 * @param aDepartmentId department id
	 * @param aForumCategoryId the identifier of the forum category
	 * @param aForumTopicIds the array of forum topics
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aVisibleSince the "visible since" filter (visibleSince &lt;= aVisibleSince) @return the
	 * 		number of forum topic articles
	 * @param aSearchPattern search pattern
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @return the list of forum topic articles
	 */
	List<BCcForumTopicArticleEO> getForumTopicArticleList(
			BCcDataId aDepartmentId,
			BCcDataId aForumCategoryId,
			BCcDataId[] aForumTopicIds,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince,
			String aSearchPattern,
			Integer aStartIndex,
			Integer aRecordCount);

	/**
	 * Gets the count of forum topic articles
	 *
	 * @param aDepartmentId department id
	 * @param aForumCategoryId the identifier of the forum category
	 * @param aForumTopicIds the array of forum topics
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aVisibleSince the "visible since" filter (visibleSince &lt;= aVisibleSince)
	 * @param aSearchPattern search pattern
	 * @return the number of forum topic articles
	 */
	Long getForumTopicArticleCount(
			BCcDataId aDepartmentId,
			BCcDataId aForumCategoryId,
			BCcDataId[] aForumTopicIds,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince,
			String aSearchPattern);

	/**
	 * Gets map of highlighted article texts
	 *
	 * @param aSearchPattern search pattern
	 * @param aArticleTextModificationFunction modification function applied on article text before
	 * 		highlighting
	 * @param aForumTopicArticleList the article list
	 * @return map of highlighted article texts
	 */
	Map<BCcDataId, String> getArticleTextHighlightedMap(
			String aSearchPattern,
			Function<String, String> aArticleTextModificationFunction,
			List<BCcForumTopicArticleEO> aForumTopicArticleList);

	/**
	 * Inserted forum topic article search index
	 *
	 * @param aForumTopicArticleSearchIndexEO forum topic article search index
	 * @return inserted forum topic article search index
	 */
	BCcForumTopicArticleSearchIndexEO insertForumTopicArticleSearchIndex(BCcForumTopicArticleSearchIndexEO aForumTopicArticleSearchIndexEO);

	/* Forum topic setting */

	/**
	 * Gets the forum topic setting
	 *
	 * @param aForumTopicSettingId the identifier of the forum topic setting
	 * @param aLockMode the lock mode
	 * @return the forum topic setting
	 */
	BCcForumTopicSettingEO getForumTopicSetting(BCcDataId aForumTopicSettingId, LockMode aLockMode);

	/**
	 * Finds the forum topic setting for the topic and the member
	 *
	 * @param aForumTopicId the identifier of the forum topic
	 * @param aMemberId the identifier of the member
	 * @return the forum topic setting or <code>null</code>
	 */
	BCcForumTopicSettingEO findForumTopicSetting(BCcDataId aForumTopicId, BCcDataId aMemberId);

	/**
	 * Inserts the forum topic setting
	 *
	 * @param aForumTopicSettingEO Forum topic setting EO
	 * @return reloaded forum topic setting
	 */
	BCcForumTopicSettingEO insertForumTopicSetting(BCcForumTopicSettingEO aForumTopicSettingEO);

	/**
	 * Deletes the forum topic setting
	 *
	 * @param aForumTopicSettingEO Forum topic setting EO
	 */
	void deleteForumTopicSetting(BCcForumTopicSettingEO aForumTopicSettingEO);

	/**
	 * Gets the list of the forum topic settings
	 *
	 * @param aForumCategoryId the identifier of the forum category
	 * @param aForumTopicIds the array of forum topics
	 * @param aMemberId the identifier of the member
	 * @param aActive the "activity" filter
	 * @param aVisible the "visibility" filter
	 * @param aVisibleSince the "visible since" filter (visibleSince &lt;= aVisibleSince)
	 * @return the list of the forum topic settings
	 */
	List<BCcForumTopicSettingEO> getForumTopicSettingList(
			BCcDataId aForumCategoryId,
			BCcDataId[] aForumTopicIds,
			BCcDataId aMemberId,
			Boolean aActive,
			Boolean aVisible,
			Date aVisibleSince);

	/**
	 * Inserts the forum topic visit
	 *
	 * @param aForumTopicVisitEO Forum topic visit EO
	 * @return reloaded forum topic visit
	 */
	BCcForumTopicVisitEO insertForumTopicVisit(BCcForumTopicVisitEO aForumTopicVisitEO);

}
