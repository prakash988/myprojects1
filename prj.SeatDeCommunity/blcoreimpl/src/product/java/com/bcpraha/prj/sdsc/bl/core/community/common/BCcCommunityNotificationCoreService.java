package com.bcpraha.prj.sdsc.bl.core.community.common;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.community.BCnCommunityActivityGroupType;
import com.bcpraha.prj.sdsc.bl.common.community.BCnCommunityActivityType;
import com.bcpraha.prj.sdsc.bl.common.community.BCnMemberContactState;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.system.BCnMailingListType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.common.to.community.activity.BCcgdCommunityActivityMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.activity.BCiCommunityActivityMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.activity.BCigdCommunityActivityMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.common.BCcgdCommunityNotificationMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.common.BCigdCommunityNotificationMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.forum.BCcgdForumTopicMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.forum.BCiForumTopicMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.forum.BCigdForumTopicMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.member.BCcgdMemberContactMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.member.BCcgdMemberNotificationMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.member.BCiMemberContactMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.member.BCigdMemberContactMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.member.BCigdMemberNotificationMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.statistics.BCcgdCommunityStatisticsNotificationMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.statistics.BCigdCommunityStatisticsNotificationMailDataOTO;
import com.bcpraha.prj.sdsc.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.sdsc.bl.core.community.activity.BCiActivityCoreService;
import com.bcpraha.prj.sdsc.bl.core.community.member.BCiMemberNotificationMailService;
import com.bcpraha.prj.sdsc.bl.core.community.statistics.BCiCommunityStatisticsNotificationMailService;
import com.bcpraha.prj.sdsc.bl.core.system.BCiApplicationLinkProvider;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdsc.dal.dao.community.activity.BCiActivityDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.forum.BCiForumDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.member.BCiMemberDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcForumTopicArticleActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcGalleryActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcGalleryMediaActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcGalleryMediaArticleActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcMemberActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberContactEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDepartmentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcMailingListEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcMailingListItemEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCommunityNotificationCoreService}
 * </p>
 * <p>
 * Description: Community notification core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 21. 12. 2016 11:55:59
 */
@Service
public class BCcCommunityNotificationCoreService extends BCcCommonCoreService implements BCiCommunityNotificationCoreService {

	@Autowired
	private BCiActivityCoreService activityCoreService;

	@Autowired
	private BCiCommunityNotificationMailService communityNotificationMailService;

	@Autowired
	private BCiCommunityStatisticsNotificationMailService communityStatisticsNotificationMailService;

	@Autowired
	private BCiApplicationLinkProvider applicationLinkProvider;

	@Override
	public void notifyMember(BCiMemberNotificationMailService aMailService, BCcDataId aMemberId, Date aStartDate, Date aEndDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();
		BCiActivityDAO activityDAO = daoManager.getActivityDAO();

		BCcMemberEO memberEO = memberDAO.getMember(aMemberId, LockMode.NONE);

		/* Member contacts' activities */

		Collection<BCcMemberContactEO> memberContactCollection = memberEO.getMemberContactCollection();
		List<BCcDataId> memberIdList = memberContactCollection.stream()
				.filter(e -> BCnMemberContactState.ACCEPTED.equals(e.getContactState()))
				.map(e -> e.getContact().getMemberId())
				.collect(Collectors.toList());

		List<BCcActivityEO> activityList = memberIdList.isEmpty() ? new ArrayList<>() : activityDAO.getActivityList(
				memberIdList,
				aStartDate,
				aEndDate,
				null,
				true,
				aStartDate,
				null,
				true,
				null);

		List<BCcForumTopicArticleActivityEO> forumTopicArticleActivityList = activityDAO.getForumTopicArticleActivityList(
				aMemberId,
				aStartDate,
				aEndDate,
				null,
				true,
				aStartDate);

		activityList.removeAll(forumTopicArticleActivityList);
		activityList.addAll(forumTopicArticleActivityList);

		List<BCiCommunityActivityMailDataOTO> activityMailDataList = activityList.stream()
				.sorted(Comparator.comparing(BCcActivityEO::getActivityAt))
				.map(
						activityEO -> {
							String activityText = resolveActivityText(activityEO);

							BCigdCommunityActivityMailDataOTO communityActivityMailDataOTO = new BCcgdCommunityActivityMailDataOTO();
							communityActivityMailDataOTO.setActivityAt(activityEO.getActivityAt());
							communityActivityMailDataOTO.setText(activityText);

							return communityActivityMailDataOTO;
						})
				.collect(Collectors.toList());

		/* Member contacts */

		List<BCcMemberContactEO> memberContactList = memberDAO.getMemberContactList(
				aMemberId,
				null,
				aStartDate,
				aEndDate,
				BCnMemberContactState.INCOMING_REQUEST,
				BCnMemberContactState.OUTGOING_REQUEST,
				BCnMemberContactState.ACCEPTED,
				BCnMemberContactState.REFUSED);

		List<BCiMemberContactMailDataOTO> contactMailDataList = memberContactList.stream()
				.sorted(Comparator.comparing(BCcMemberContactEO::getContactChangedAt))
				.map(memberContactEO -> {

					BCigdMemberContactMailDataOTO memberContactMailDataOTO = new BCcgdMemberContactMailDataOTO();

					BCcMemberEO changedByMember = memberContactEO.getContactChangedBy();
					BCcUserEO userEO = memberContactEO.getContact().getUser();
					boolean incomingRequest = !BCsObjectUtils.objectsEqual(memberEO, changedByMember);

					memberContactMailDataOTO.setUserName(BCsCommonUtils.resolveDisplayName(
							userEO.getFirstName(),
							userEO.getLastName(),
							BCnUserState.WITHDRAWN.equals(userEO.getState()),
							false));
					memberContactMailDataOTO.setDate(memberContactEO.getContactChangedAt());
					memberContactMailDataOTO.setMemberContactState(memberContactEO.getContactState());
					memberContactMailDataOTO.setIncomingRequest(incomingRequest);

					return memberContactMailDataOTO;
				})
				.collect(Collectors.toList());

		if (activityMailDataList.isEmpty() && contactMailDataList.isEmpty()) {
			return;
		}

		aMailService.sendEmail(() -> {
			BCigdMemberNotificationMailDataOTO memberNotificationMailDataOTO = new BCcgdMemberNotificationMailDataOTO();

			BCcUserEO userEO = memberEO.getUser();

			memberNotificationMailDataOTO.setDepartment(memberEO.getDepartment().getDepartment());
			memberNotificationMailDataOTO.setTo(userEO.getSalesCompetitionEmail());
			memberNotificationMailDataOTO.setUserName(BCsCommonUtils.resolveDisplayName(
					userEO.getFirstName(),
					userEO.getLastName(),
					BCnUserState.WITHDRAWN.equals(userEO.getState()),
					false));
			memberNotificationMailDataOTO.setStartDate(aStartDate);
			memberNotificationMailDataOTO.setEndDate(aEndDate);
			memberNotificationMailDataOTO.setCommunityActivityList(activityMailDataList);
			memberNotificationMailDataOTO.setMemberContactList(contactMailDataList);

			return memberNotificationMailDataOTO;
		});

	}

	private String resolveActivityText(BCcActivityEO aActivityEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiActivityDAO activityDAO = daoManager.getActivityDAO();

		BCnCommunityActivityType activityType = aActivityEO.getActivityType();
		BCnCommunityActivityGroupType activityGroupType = activityType.getActivityGroupType();

		BCcMemberEO memberEO;

		String link = null;

		if (BCnCommunityActivityGroupType.MEMBER.equals(activityGroupType)) {
			BCcMemberActivityEO memberActivityEO = activityDAO.getActivity(
					BCcMemberActivityEO.class,
					aActivityEO.getActivityId(),
					LockMode.NONE);

			memberEO = memberActivityEO.getMember();

		}
		else if (BCnCommunityActivityGroupType.MEMBER_IMAGE.equals(activityGroupType)) {
			BCcMemberActivityEO memberActivityEO = activityDAO.getActivity(
					BCcMemberActivityEO.class,
					aActivityEO.getActivityId(),
					LockMode.NONE);

			memberEO = memberActivityEO.getMember();

		}
		else if (BCnCommunityActivityGroupType.FORUM_TOPIC_ARTICLE.equals(activityGroupType)) {
			BCcForumTopicArticleActivityEO forumTopicArticleActivityEO = activityDAO.getActivity(
					BCcForumTopicArticleActivityEO.class,
					aActivityEO.getActivityId(),
					LockMode.NONE);

			BCcForumTopicArticleEO forumTopicArticleEO = forumTopicArticleActivityEO.getForumTopicArticle();
			BCcArticleEO articleEO = forumTopicArticleEO.getArticle();
			BCcForumTopicEO forumTopicEO = forumTopicArticleEO.getForumTopic();
			BCcForumEO forumEO = forumTopicEO.getForumCategory().getForum();

			memberEO = forumTopicArticleEO.getArticle().getMember();
			link = applicationLinkProvider.createForumTopicArticleLink(
					forumTopicEO.getForumTopicId(),
					articleEO.getArticleId(),
					forumEO.getDepartment().getDepartment());

		}
		else if (BCnCommunityActivityGroupType.GALLERY.equals(activityGroupType)) {
			BCcGalleryActivityEO galleryActivityEO = activityDAO.getActivity(
					BCcGalleryActivityEO.class,
					aActivityEO.getActivityId(),
					LockMode.NONE);

			BCcGalleryEO galleryEO = galleryActivityEO.getGallery();

			memberEO = galleryEO.getMember();
			link = applicationLinkProvider.createGalleryLink(galleryEO.getGalleryId(), galleryEO.getDepartment().getDepartment());

		}
		else if (BCnCommunityActivityGroupType.GALLERY_MEDIA.equals(activityGroupType)) {
			BCcGalleryMediaActivityEO galleryMediaActivityEO = activityDAO.getActivity(
					BCcGalleryMediaActivityEO.class,
					aActivityEO.getActivityId(),
					LockMode.NONE);

			BCcGalleryMediaEO galleryMediaEO = galleryMediaActivityEO.getGalleryMedia();
			BCcGalleryEO galleryEO = galleryMediaEO.getGallery();

			memberEO = galleryMediaEO.getMember();
			link = applicationLinkProvider.createGalleryMediaLink(
					galleryEO.getGalleryId(),
					galleryMediaEO.getGalleryMediaId(),
					galleryEO.getDepartment().getDepartment());
		}
		else if (BCnCommunityActivityGroupType.GALLERY_MEDIA_ARTICLE.equals(activityGroupType)) {
			BCcGalleryMediaArticleActivityEO galleryMediaArticleActivityEO = activityDAO.getActivity(
					BCcGalleryMediaArticleActivityEO.class,
					aActivityEO.getActivityId(),
					LockMode.NONE);

			BCcGalleryMediaArticleEO galleryMediaArticleEO = galleryMediaArticleActivityEO.getGalleryMediaArticle();
			BCcGalleryMediaEO galleryMediaEO = galleryMediaArticleEO.getGalleryMedia();
			BCcGalleryEO galleryEO = galleryMediaEO.getGallery();

			memberEO = galleryMediaArticleEO.getArticle().getMember();
			link = applicationLinkProvider.createGalleryMediaArticleLink(
					galleryEO.getGalleryId(),
					galleryMediaEO.getGalleryMediaId(),
					galleryMediaArticleEO.getArticleId(),
					galleryEO.getDepartment().getDepartment());
		}
		else {
			throw new IllegalArgumentException("Unknown activity group type [" + activityGroupType + "]!");
		}

		String text = activityCoreService.resolveActivityText(aActivityEO.getActivityId(), memberEO.getUserId());
		if (link != null) {
			text += "\n" + "<a href=\"" + link + "\">" + link + "</a>";
		}
		return text;
	}

	@Override
	public void notifyForumTopicArticlesChanges(
			BCnDepartment aDepartment,
			Date aArticleChangeStartDate,
			Date aArticleChangeEndDate,
			BCiNotificationReportGenerator aReportGenerator) {

		communityNotificationMailService.sendEmail(() -> {

			BCiDaoManager daoManager = getDaoManager();
			BCiSystemDAO systemDAO = daoManager.getSystemDAO();
			BCiForumDAO forumDAO = daoManager.getForumDAO();

			BCcDepartmentEO departmentEO = systemDAO.getDepartment(aDepartment);

			List<BCcForumTopicEO> forumTopicList = forumDAO.getForumTopicList(
					departmentEO.getDepartmentId(),
					null,
					null,
					null,
					null,
					null,
					aArticleChangeStartDate,
					aArticleChangeEndDate,
					false,
					null,
					null);

			List<BCiForumTopicMailDataOTO> forumTopicMailDataList = forumTopicList.stream().map(e -> {
				BCcForumCategoryEO forumCategoryEO = e.getForumCategory();
				BCcForumEO forumEO = forumCategoryEO.getForum();

				BCigdForumTopicMailDataOTO forumTopicMailDataOTO = new BCcgdForumTopicMailDataOTO();
				forumTopicMailDataOTO.setForumName(forumEO.getForumName());
				forumTopicMailDataOTO.setForumCategoryName(forumCategoryEO.getForumCategoryName());
				forumTopicMailDataOTO.setForumTopicName(e.getForumTopicName());

				return forumTopicMailDataOTO;

			}).collect(Collectors.toList());

			BCiDocumentOTO documentOTO = null;
			if (!forumTopicMailDataList.isEmpty()) {
				BCcDataId documentId = aReportGenerator.generateReport(
						departmentEO.getDepartmentId(),
						aArticleChangeStartDate,
						aArticleChangeEndDate);
				documentOTO = resolveDocumentOTO(documentId);
			}

			String emailList = getFormattedEmailList(departmentEO.getDepartmentId(), BCnMailingListType.COMMUNITY_NOTIFICATION);

			BCigdCommunityNotificationMailDataOTO communityNotificationMailDataOTO = new BCcgdCommunityNotificationMailDataOTO();
			communityNotificationMailDataOTO.setDepartment(departmentEO.getDepartment());
			communityNotificationMailDataOTO.setGeneratedAt(BCsDateTimeUtils.createCurrentDate());
			communityNotificationMailDataOTO.setStartDate(aArticleChangeStartDate);
			communityNotificationMailDataOTO.setEndDate(aArticleChangeEndDate);
			communityNotificationMailDataOTO.setReport(documentOTO);
			communityNotificationMailDataOTO.setForumTopicList(forumTopicMailDataList);
			communityNotificationMailDataOTO.setBcc(emailList);

			return communityNotificationMailDataOTO;
		});
	}

	@Override
	public void sendCommunityStatistics(
			BCnDepartment aDepartment,
			Date aStartDate,
			Date aEndDate,
			BCiNotificationReportGenerator aReportGenerator) {

		communityStatisticsNotificationMailService.sendEmail(() -> {

			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			BCcDepartmentEO departmentEO = systemDAO.getDepartment(aDepartment);

			BCcDataId documentId = aReportGenerator.generateReport(departmentEO.getDepartmentId(), aStartDate, aEndDate);
			BCiDocumentOTO documentOTO = resolveDocumentOTO(documentId);

			BCigdCommunityStatisticsNotificationMailDataOTO communityStatisticsNotificationMailDataOTO = new BCcgdCommunityStatisticsNotificationMailDataOTO();
			communityStatisticsNotificationMailDataOTO.setStartDate(aStartDate);
			communityStatisticsNotificationMailDataOTO.setEndDate(aEndDate);
			communityStatisticsNotificationMailDataOTO.setReport(documentOTO);

			return communityStatisticsNotificationMailDataOTO;
		});

	}

	private BCiDocumentOTO resolveDocumentOTO(BCcDataId aDocumentId) {
		BCcDocumentEO documentEO = getDaoManager().getResourceDAO().getDocument(aDocumentId);

		BCigdDocumentOTO documentOTO = new BCcgdDocumentOTO();
		documentOTO.setDocumentName(documentEO.getDocumentName());
		documentOTO.setDocumentData(BCsCommonDaoUtils.decodeResourceBinaryData(documentEO.getResourceData()));
		documentOTO.setDocumentExtension(documentEO.getFileName());

		return documentOTO;
	}

	private String getFormattedEmailList(BCcDataId aDepartmentId, BCnMailingListType aMailingListType) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMailingListEO mailingListEO = systemDAO.findMailingList(aDepartmentId, aMailingListType);

		if (mailingListEO != null) {
			String formattedEmailList = mailingListEO.getMailingListItemCollection()
					.stream()
					.map(BCcMailingListItemEO::getEmail)
					.collect(Collectors.joining(","));

			return formattedEmailList;
		}
		else {
			return null;
		}
	}

}
