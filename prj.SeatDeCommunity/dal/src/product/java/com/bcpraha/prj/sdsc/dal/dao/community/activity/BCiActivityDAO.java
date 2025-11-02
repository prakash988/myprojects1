package com.bcpraha.prj.sdsc.dal.dao.community.activity;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.community.BCnCommunityActivityType;
import com.bcpraha.prj.sdsc.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcForumTopicArticleActivityEO;

/**
 * <p>
 * Title: {@link BCiActivityDAO}
 * </p>
 * <p>
 * Description: Activity DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 05.12.2016 23:09:21
 * @version $Rev: 1527 $
 */
public interface BCiActivityDAO extends BCiCommonDAO {

	/**
	 * Gets the activity
	 * 
	 * @param aActivityId the identifier of the activity
	 * @param aLockMode the lock mode
	 * @return the activity
	 */
	BCcActivityEO getActivity(BCcDataId aActivityId, LockMode aLockMode);

	/**
	 * Gets the activity
	 * 
	 * @param <T> The activity class parameter
	 * @param aActivityClass the activity class
	 * @param aActivityId the identifier of the activity
	 * @param aLockMode the lock mode
	 * @return the activity
	 */
	<T extends BCcActivityEO> T getActivity(Class<T> aActivityClass, BCcDataId aActivityId, LockMode aLockMode);

	/**
	 * Inserts activity
	 * 
	 * @param aActivityEO Activity EO
	 * @return reloaded activity
	 */
	BCcActivityEO insertActivity(BCcActivityEO aActivityEO);

	/**
	 * Deletes activity
	 * 
	 * @param aActivityEO Activity EO
	 */
	void deleteActivity(BCcActivityEO aActivityEO);

	/**
	 * Gets the number of activities
	 *
	 * @param aDepartmentId department id
	 * @param aMemberId the identifier of the member
	 * @param aForumItemActive the "activity" filter for any forum item
	 * @param aForumItemVisible the "visibility" filter for any forum item
	 * @param aForumTopicVisibleSince the "visible since" filter (visibleSince &lt;= aVisibleSince) for
	 * 		the forum topic
	 * @param aGalleryItemActive the "activity" filter for any gallery item
	 * @param aGalleryItemVisible the "visibility" filter for any gallery item
	 * @param aActivityTypeCollection the collection of activity types
	 * @return the number of activities
	 */
	Long getActivityCount(
			BCcDataId aDepartmentId,
			BCcDataId aMemberId,
			Boolean aForumItemActive,
			Boolean aForumItemVisible,
			Date aForumTopicVisibleSince,
			Boolean aGalleryItemActive,
			Boolean aGalleryItemVisible,
			Collection<BCnCommunityActivityType> aActivityTypeCollection);

	/**
	 * Gets the list of activities
	 *
	 * @param aDepartmentId department id
	 * @param aMemberId the identifier of the member
	 * @param aForumItemActive the "activity" filter for any forum item
	 * @param aForumItemVisible the "visibility" filter for any forum item
	 * @param aForumTopicVisibleSince the "visible since" filter (visibleSince &lt;= aVisibleSince) for
	 *        the forum topic
	 * @param aGalleryItemActive the "activity" filter for any gallery item
	 * @param aGalleryItemVisible the "visibility" filter for any gallery item
	 * @param aActivityTypeCollection the collection of activity types
	 * @param aStartIndex the index of a first list's record (optional)
	 * @param aRecordCount the maximal number of records to be returned (optional)
	 * @return the list of activities
	 */
	List<BCcActivityEO> getActivityList(
			BCcDataId aDepartmentId, BCcDataId aMemberId,
			Boolean aForumItemActive,
			Boolean aForumItemVisible,
			Date aForumTopicVisibleSince,
			Boolean aGalleryItemActive,
			Boolean aGalleryItemVisible,
			Collection<BCnCommunityActivityType> aActivityTypeCollection,
			Integer aStartIndex,
			Integer aRecordCount);

	/**
	 * Gets the list of activities
	 * 
	 * @param aMemberIdCollection member ids
	 * @param aActivityStartDate activity start date
	 * @param aActivityEndDate activity end date
	 * @param aForumItemActive the "activity" filter for any forum item
	 * @param aForumItemVisible the "visibility" filter for any forum item
	 * @param aForumTopicVisibleSince the "visible since" filter (visibleSince &lt;= aVisibleSince) for
	 *        the forum topic
	 * @param aGalleryItemActive the "activity" filter for any gallery item
	 * @param aGalleryItemVisible the "visibility" filter for any gallery item
	 * @param aActivityTypeCollection the collection of activity types
	 * @return the list of activities
	 */
	List<BCcActivityEO> getActivityList(
			Collection<BCcDataId> aMemberIdCollection,
			Date aActivityStartDate,
			Date aActivityEndDate,
			Boolean aForumItemActive,
			Boolean aForumItemVisible,
			Date aForumTopicVisibleSince,
			Boolean aGalleryItemActive,
			Boolean aGalleryItemVisible,
			Collection<BCnCommunityActivityType> aActivityTypeCollection);

	/**
	 * Gets the list of forum topic article activity list
	 * 
	 * @param aMemberId the identifier of the member
	 * @param aActivityStartDate activity start date
	 * @param aActivityEndDate activity end date
	 * @param aForumItemActive the "activity" filter for any forum item
	 * @param aForumItemVisible the "visibility" filter for any forum item
	 * @param aForumTopicVisibleSince the "visible since" filter (visibleSince &lt;= aVisibleSince) for
	 *        the forum topic
	 * @return list forum topic article activities
	 */
	List<BCcForumTopicArticleActivityEO> getForumTopicArticleActivityList(
			BCcDataId aMemberId,
			Date aActivityStartDate,
			Date aActivityEndDate,
			Boolean aForumItemActive,
			Boolean aForumItemVisible,
			Date aForumTopicVisibleSince);

}
