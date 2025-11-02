package com.bcpraha.prj.sdsc.bl.core.community.activity;

import java.util.Date;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.community.BCnCommunityActivityGroupType;
import com.bcpraha.prj.sdsc.bl.common.community.BCnCommunityActivityType;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.community.activity.BCiActivityDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.forum.BCiForumDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.gallery.BCiGalleryDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.member.BCiMemberDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcForumTopicArticleActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcGalleryActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcGalleryMediaActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcGalleryMediaArticleActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcMemberActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcActivityCoreService}
 * </p>
 * <p>
 * Description: Activity core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 508 $
 * @date 5.12.2016 23:26:27
 */
@Service
public class BCcActivityCoreService extends BCcCommonCoreService implements BCiActivityCoreService {

	@Override
	public BCcDataId insertMemberActivity(BCiSessionUser aSessionUser, BCnCommunityActivityType aActivityType, BCcDataId aMemberId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();
		BCiActivityDAO activityDAO = daoManager.getActivityDAO();

		BCcMemberEO memberEO = memberDAO.getMember(aMemberId, LockMode.NONE);
		BCcImageEO imageEO;

		if (BCnCommunityActivityType.NEW_MEMBER.equals(aActivityType)) {
			imageEO = null;
		}
		else if (BCnCommunityActivityType.MEMBER_DATA_UPDATE.equals(aActivityType)) {
			imageEO = null;
		}
		else if (BCnCommunityActivityType.MEMBER_IMAGE_UPDATE.equals(aActivityType)) {
			imageEO = memberEO.getImage();
			if (imageEO == null) {
				throw new IllegalStateException("The member image doesn't exist!");
			}
		}
		else {
			throw new IllegalArgumentException("Unsupported member activity type [" + aActivityType + "]!");
		}

		BCcMemberActivityEO memberActivityEO = new BCcMemberActivityEO();

		fillActivity(aSessionUser, memberActivityEO, aActivityType, null);
		memberActivityEO.setMember(memberEO);
		memberActivityEO.setImage(imageEO);

		BCcActivityEO activityEO = activityDAO.insertActivity(memberActivityEO);
		return activityEO.getActivityId();
	}

	@Override
	public BCcDataId insertForumTopicArticleActivity(
			BCiSessionUser aSessionUser,
			BCnCommunityActivityType aActivityType,
			BCcDataId aForumTopicArticleId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();
		BCiActivityDAO activityDAO = daoManager.getActivityDAO();

		BCcForumTopicArticleEO forumTopicArticleEO = forumDAO.getForumTopicArticle(aForumTopicArticleId, LockMode.NONE);

		if (!BCnCommunityActivityType.NEW_FORUM_TOPIC_ARTICLE.equals(aActivityType)
				&& !BCnCommunityActivityType.NEW_FORUM_TOPIC_RESPONSE.equals(aActivityType)) {
			throw new IllegalArgumentException("Unsupported forum topic article activity type [" + aActivityType + "]!");
		}

		BCcForumTopicArticleActivityEO forumTopicArticleActivityEO = new BCcForumTopicArticleActivityEO();

		fillActivity(aSessionUser, forumTopicArticleActivityEO, aActivityType, null);
		forumTopicArticleActivityEO.setForumTopicArticle(forumTopicArticleEO);

		BCcActivityEO activityEO = activityDAO.insertActivity(forumTopicArticleActivityEO);
		return activityEO.getActivityId();
	}

	@Override
	public BCcDataId insertGalleryActivity(
			BCiSessionUser aSessionUser, BCnCommunityActivityType aActivityType, BCcDataId aGalleryId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();
		BCiActivityDAO activityDAO = daoManager.getActivityDAO();

		BCcGalleryEO galleryEO = galleryDAO.getGallery(aGalleryId, LockMode.NONE);

		if (!BCnCommunityActivityType.NEW_GALLERY.equals(aActivityType)) {
			throw new IllegalArgumentException("Unsupported forum gallery activity type [" + aActivityType + "]!");
		}

		BCcGalleryActivityEO galleryActivityEO = new BCcGalleryActivityEO();
		fillActivity(aSessionUser, galleryActivityEO, aActivityType, null);
		galleryActivityEO.setGallery(galleryEO);

		BCcActivityEO activityEO = activityDAO.insertActivity(galleryActivityEO);

		return activityEO.getActivityId();
	}

	@Override
	public BCcDataId insertGalleryMediaActivity(
			BCiSessionUser aSessionUser, BCnCommunityActivityType aActivityType, BCcDataId aGalleryMediaId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();
		BCiActivityDAO activityDAO = daoManager.getActivityDAO();

		BCcGalleryMediaEO galleryMediaEO = galleryDAO.getGalleryMedia(aGalleryMediaId, LockMode.NONE);

		if (aActivityType == null || !BCnCommunityActivityGroupType.GALLERY_MEDIA.equals(aActivityType.getActivityGroupType())) {
			throw new IllegalArgumentException("Unsupported forum topic article activity type [" + aActivityType + "]!");
		}

		BCcGalleryMediaActivityEO galleryMediaActivityEO = new BCcGalleryMediaActivityEO();
		fillActivity(aSessionUser, galleryMediaActivityEO, aActivityType, null);
		galleryMediaActivityEO.setGalleryMedia(galleryMediaEO);

		BCcActivityEO activityEO = activityDAO.insertActivity(galleryMediaActivityEO);
		return activityEO.getActivityId();
	}

	@Override
	public BCcDataId insertGalleryMediaArticleActivity(
			BCiSessionUser aSessionUser, BCnCommunityActivityType aActivityType, BCcDataId aGalleryMediaArticleId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();
		BCiActivityDAO activityDAO = daoManager.getActivityDAO();

		BCcGalleryMediaArticleEO galleryMediaArticleEO = galleryDAO.gatGalleryMediaArticle(aGalleryMediaArticleId, LockMode.NONE);

		if (aActivityType == null || !BCnCommunityActivityGroupType.GALLERY_MEDIA_ARTICLE.equals(aActivityType.getActivityGroupType())) {
			throw new IllegalArgumentException("Unsupported forum topic article activity type [" + aActivityType + "]!");
		}

		BCcGalleryMediaArticleActivityEO galleryMediaArticleActivityEO = new BCcGalleryMediaArticleActivityEO();
		fillActivity(aSessionUser, galleryMediaArticleActivityEO, aActivityType, null);
		galleryMediaArticleActivityEO.setGalleryMediaArticle(galleryMediaArticleEO);

		BCcActivityEO activityEO = activityDAO.insertActivity(galleryMediaArticleActivityEO);
		return activityEO.getActivityId();
	}

	/**
	 * Fills {@link BCcActivityEO}
	 *
	 * @param aSessionUser the session user
	 * @param aActivityEO the EO to fill
	 * @param aActivityType the activity type
	 * @param aDescription the activity description
	 */
	private void fillActivity(
			BCiSessionUser aSessionUser,
			BCcActivityEO aActivityEO,
			BCnCommunityActivityType aActivityType,
			String aDescription) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		aActivityEO.setActivityType(aActivityType);
		aActivityEO.setActivityBy(userEO);
		aActivityEO.setActivityAt(currentDate);
		aActivityEO.setActivityDescription(aDescription);
	}

	@Override
	public String resolveActivityText(BCcDataId aActivityId, BCcDataId aUserId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiActivityDAO activityDAO = daoManager.getActivityDAO();

		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);
		BCcActivityEO activityEO = activityDAO.getActivity(aActivityId, LockMode.NONE);

		BCnCommunityActivityType activityType = activityEO.getActivityType();

		String userDisplayName = BCsCommonUtils.resolveDisplayName(
				userEO.getFirstName(),
				userEO.getLastName(),
				BCnUserState.WITHDRAWN.equals(userEO.getState()),
				false);

		if (BCnCommunityActivityType.NEW_MEMBER.equals(activityType)) {
			return BCsLocalizator.getText(BCrgSDSCBundle.COMMUNITY_ACTIVITY_TYPE_NEWMEMBER, userDisplayName);
		}
		else if (BCnCommunityActivityType.MEMBER_DATA_UPDATE.equals(activityType)) {
			return BCsLocalizator.getText(BCrgSDSCBundle.COMMUNITY_ACTIVITY_TYPE_MEMBERDATAUPDATE, userDisplayName);
		}
		else if (BCnCommunityActivityType.MEMBER_IMAGE_UPDATE.equals(activityType)) {
			return BCsLocalizator.getText(BCrgSDSCBundle.COMMUNITY_ACTIVITY_TYPE_MEMBERIMAGEUPDATE, userDisplayName);
		}
		else if (BCnCommunityActivityType.NEW_FORUM_TOPIC_ARTICLE.equals(activityType)) {
			BCcForumTopicArticleActivityEO forumTopicArticleActivityEO = (BCcForumTopicArticleActivityEO) activityEO;
			BCcForumTopicEO forumTopicEO = forumTopicArticleActivityEO.getForumTopicArticle().getForumTopic();

			return BCsLocalizator.getText(
					BCrgSDSCBundle.COMMUNITY_ACTIVITY_TYPE_NEWFORUMTOPICARTICLE,
					userDisplayName,
					"<i>\"" + forumTopicEO.getForumTopicName() + "\"</i>");
		}
		else if (BCnCommunityActivityType.NEW_FORUM_TOPIC_RESPONSE.equals(activityType)) {
			BCcForumTopicArticleActivityEO forumTopicArticleActivityEO = (BCcForumTopicArticleActivityEO) activityEO;
			BCcForumTopicEO forumTopicEO = forumTopicArticleActivityEO.getForumTopicArticle().getForumTopic();

			return BCsLocalizator.getText(
					BCrgSDSCBundle.COMMUNITY_ACTIVITY_TYPE_NEWFORUMTOPICRESPONSE,
					userDisplayName,
					"<i>\"" + forumTopicEO.getForumTopicName() + "\"</i>");
		}
		else if (BCnCommunityActivityType.NEW_GALLERY.equals(activityType)) {
			BCcGalleryActivityEO galleryActivityEO = (BCcGalleryActivityEO) activityEO;
			BCcGalleryEO galleryEO = galleryActivityEO.getGallery();

			return BCsLocalizator.getText(
					BCrgSDSCBundle.COMMUNITY_ACTIVITY_TYPE_NEWGALLERY,
					userDisplayName,
					"<i>\"" + galleryEO.getGalleryName() + "\"</i>");
		}
		else if (BCnCommunityActivityType.NEW_GALLERY_MEDIA.equals(activityType)) {
			BCcGalleryMediaActivityEO galleryMediaActivityEO = (BCcGalleryMediaActivityEO) activityEO;
			BCcGalleryMediaEO galleryMediaEO = galleryMediaActivityEO.getGalleryMedia();
			BCcGalleryEO galleryEO = galleryMediaEO.getGallery();

			return BCsLocalizator.getText(
					BCrgSDSCBundle.COMMUNITY_ACTIVITY_TYPE_NEWGALLERYMEDIA,
					userDisplayName,
					"<i>\"" + galleryEO.getGalleryName() + "\"</i>");
		}
		else if (BCnCommunityActivityType.NEW_GALLERY_MEDIA_ARTICLE.equals(activityType)) {
			BCcGalleryMediaArticleActivityEO galleryMediaArticleActivityEO = (BCcGalleryMediaArticleActivityEO) activityEO;
			BCcGalleryMediaArticleEO galleryMediaArticleEO = galleryMediaArticleActivityEO.getGalleryMediaArticle();
			BCcGalleryMediaEO galleryMediaEO = galleryMediaArticleEO.getGalleryMedia();

			return BCsLocalizator.getText(
					BCrgSDSCBundle.COMMUNITY_ACTIVITY_TYPE_NEWGALLERYMEDIAARTICLE,
					userDisplayName,
					"<i>\"" + galleryMediaEO.getMediaName() + "\"</i>");
		}
		else {
			throw new IllegalArgumentException("Unknown activity type [" + activityType + "]!");
		}
	}

}
