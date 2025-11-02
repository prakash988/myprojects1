package com.bcpraha.prj.sdsc.bl.facade.community;

import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.community.BCnCommunityActivityType;
import com.bcpraha.prj.sdsc.bl.common.community.BCnMemberContactState;
import com.bcpraha.prj.sdsc.bl.common.resource.BCnImageType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnEmailNotificationType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.core.community.activity.BCiActivityCoreService;
import com.bcpraha.prj.sdsc.bl.core.community.activity.BCiActivitySecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.community.member.BCiMemberSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.community.search.BCiSearchSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.community.activity.BCcActivityTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.community.member.BCcMemberTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.resource.BCiImageTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCcgdActivityContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCcgdMemberBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCcgdMemberContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCcgdMemberDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCcgdMemberItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCcgdMemberListViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCcgdMemberSearchResultBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCcgdMemberViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberListViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberSearchResultBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCnMemberListType;
import com.bcpraha.prj.sdsc.bl.facade.to.resource.BCiImageCropDataITO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.community.member.BCiMemberDAO;
import com.bcpraha.prj.sdsc.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberContactEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserSessionEO;

/**
 * <p>
 * Title: {@link BCcMemberFacade}
 * </p>
 * <p>
 * Description: Member facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 367 $
 * @date 20.10.2016 22:06:06
 */
@Service
public class BCcMemberFacade extends BCcCommonFacade implements BCiMemberFacade {

	private static final String MEMBER_ID_PARAM_NAME = "aMemberId";
	private static final String MEMBER_CONTACT_ID_PARAM_NAME = "aMemberContactId";

	@Autowired
	private BCcMemberTOHelper memberTOHelper;

	@Autowired
	private BCiMemberSecurityResolver memberSecurityResolver;

	@Autowired
	private BCiActivitySecurityResolver activitySecurityResolver;

	@Autowired
	private BCcActivityTOHelper activityTOHelper;

	@Autowired
	private BCiSearchSecurityResolver searchSecurityResolver;

	@Autowired
	private BCiImageTOResolver imageTOResolver;

	@Autowired
	private BCiActivityCoreService activityCoreService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEMBER_SECURITY_ACTION.VIEW_MEMBER_LIST)
	public BCiMemberListViewOTO getMemberListView() {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel viewMemberListPermissionLevel = memberSecurityResolver.resolveMemberListViewingPermissionLevel(sessionUser, null);
		BCnPermissionLevel viewMemberActivityListPermissionLevel = activitySecurityResolver.resolveActivityListViewingPermissionLevel(
				sessionUser,
				null);

		BCiMemberListViewOTO memberListViewOTO = memberTOHelper.fillMemberListViewOTO(
				new BCcgdMemberListViewOTO(),
				viewMemberListPermissionLevel,
				viewMemberListPermissionLevel,
				viewMemberActivityListPermissionLevel);

		return memberListViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEMBER_SECURITY_ACTION.VIEW_MEMBER_LIST)
	public BCiViewConfigurationOTO modifyMemberListViewConfiguration(BCiViewConfigurationOTO aViewConfigurationOTO) {

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.MEMBER_LIST);

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel viewMemberListPermissionLevel = memberSecurityResolver.resolveMemberListViewingPermissionLevel(sessionUser, null);
		BCnPermissionLevel viewMemberActivityListPermissionLevel = activitySecurityResolver.resolveActivityListViewingPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel viewSearchResultPermissionLevel = searchSecurityResolver.resolveSearchResultViewingPermissionLevel(sessionUser);

		Map<BCnWidgetType, BCnPermissionLevel> widgetPermissionLevelMap = new HashMap<>();
		Map<BCnWidgetType, BCiWidgetContextDataOTO> widgetContextDataMap = new HashMap<>();

		widgetPermissionLevelMap.put(BCnWidgetType.MEMBER_LIST, viewMemberListPermissionLevel);
		widgetContextDataMap.put(BCnWidgetType.MEMBER_LIST, null);

		widgetPermissionLevelMap.put(BCnWidgetType.ACTIVITY_LIST, viewMemberActivityListPermissionLevel);
		widgetContextDataMap.put(
				BCnWidgetType.ACTIVITY_LIST,
				activityTOHelper.fillActivityContextDataOTO(new BCcgdActivityContextDataOTO(), null));

		widgetPermissionLevelMap.put(BCnWidgetType.SEARCH, viewSearchResultPermissionLevel);
		widgetContextDataMap.put(BCnWidgetType.SEARCH, null);

		modifyViewConfiguration(aViewConfigurationOTO, widgetPermissionLevelMap, widgetContextDataMap);

		return aViewConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiMemberBrowseViewOTO getMemberBrowseView(
			BCnMemberListType aMemberListType,
			BCcDataId aMemberId,
			Integer aStartIndex,
			Integer aRecordCount) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiMemberBrowseViewOTO memberBrowseViewOTO;
		if (BCnMemberListType.ALL.equals(aMemberListType)) {
			if (aMemberId != null) {
				throw new IllegalArgumentException("Member id must be null");
			}

			BCnPermissionLevel permissionLevel = memberSecurityResolver.resolveMemberListViewingPermissionLevel(sessionUser, null);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				throw new AccessDeniedException("User cant see member list!");
			}

			memberBrowseViewOTO = resolveAllMemberTypeList(sessionUser, aStartIndex, aRecordCount);
		}
		else if (BCnMemberListType.ALL_CONTACTS.equals(aMemberListType) || BCnMemberListType.PENDING_CONTACTS.equals(aMemberListType)
				|| BCnMemberListType.ACCEPTED_CONTACTS.equals(aMemberListType)) {

			if (aMemberId == null) {
				throw new IllegalArgumentException("Member id cant be null");
			}

			BCnPermissionLevel permissionLevel = memberSecurityResolver.resolveMemberContactListViewingPermissionLevel(
					sessionUser,
					aMemberId,
					BCnMemberListType.PENDING_CONTACTS.equals(aMemberListType));

			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				throw new AccessDeniedException("User cant see member list!");
			}

			memberBrowseViewOTO = resolveOtherMemberTypeList(sessionUser, aMemberListType, aMemberId, aStartIndex, aRecordCount);
		}
		else {
			throw new IllegalArgumentException("Not supported member list type!");
		}

		return memberBrowseViewOTO;
	}

	private BCiMemberBrowseViewOTO resolveAllMemberTypeList(BCiSessionUser aSessionUser, Integer aStartIndex, Integer aRecordCount) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();
		BCiMemberDAO memberDAO = getDaoManager().getMemberDAO();

		Date lastActivityStartDate = resolveLastActivityStartDate(aSessionUser);

		Long memberCount = memberDAO.getMemberCount(
				aSessionUser.getCurrentDepartmentId(),
				null,
				null,
				null,
				null,
				null,
				BCnUserState.ACTIVE);
		Long loggedInMemberCount = memberDAO.getMemberCount(
				aSessionUser.getCurrentDepartmentId(),
				null,
				null,
				null,
				lastActivityStartDate,
				null,
				BCnUserState.ACTIVE);
		List<BCcMemberEO> memberList = memberDAO.getMemberList(
				aSessionUser.getCurrentDepartmentId(),
				null,
				null,
				null,
				null,
				null,
				BCnUserState.ACTIVE,
				aStartIndex,
				aRecordCount);

		Set<BCcUserEO> loggedInUserSet = resolveLoggedInUserSet(aSessionUser, memberList, null);

		List<BCiMemberItemOTO> memberItemList = memberList.stream()
				.map(item -> memberTOHelper.fillMemberItemOTO(
						new BCcgdMemberItemOTO(),
						item,
						loggedInUserSet.contains(item.getUser()),
						memberSecurityResolver.resolveMemberViewingPermissionLevel(aSessionUser, item.getMemberId())))
				.collect(Collectors.toList());

		BCiMemberBrowseViewOTO memberBrowseViewOTO = memberTOHelper.fillMemberBrowseViewOTO(
				new BCcgdMemberBrowseViewOTO(),
				memberItemList,
				memberCount,
				loggedInMemberCount,
				userRole.isDealerUserRole() ? BCnPermissionLevel.HIDDEN : BCnPermissionLevel.ENABLED);
		return memberBrowseViewOTO;
	}

	private BCiMemberBrowseViewOTO resolveOtherMemberTypeList(
			BCiSessionUser aSessionUser,
			BCnMemberListType aMemberListType,
			BCcDataId aMemberId,
			Integer aStartIndex,
			Integer aRecordCount) {

		BCiMemberDAO memberDAO = getDaoManager().getMemberDAO();

		BCcMemberEO memberEO = memberDAO.getMember(aMemberId, LockMode.NONE);

		BCnMemberContactState[] memberContactStates;
		if (BCnMemberListType.PENDING_CONTACTS.equals(aMemberListType)) {
			memberContactStates = new BCnMemberContactState[] {
					BCnMemberContactState.INCOMING_REQUEST,
					BCnMemberContactState.OUTGOING_REQUEST
			};
		}
		else if (BCnMemberListType.ALL_CONTACTS.equals(aMemberListType)
				&& BCsObjectUtils.objectsEqual(memberEO.getUserId(), aSessionUser.getUserId())) {
			memberContactStates = new BCnMemberContactState[] {
					BCnMemberContactState.INCOMING_REQUEST,
					BCnMemberContactState.OUTGOING_REQUEST,
					BCnMemberContactState.ACCEPTED
			};
		}
		else {
			memberContactStates = new BCnMemberContactState[] {
					BCnMemberContactState.ACCEPTED
			};
		}

		Long memberCount = memberDAO.getMemberContactCount(
				memberEO.getMemberId(),
				memberContactStates);
		List<BCcMemberContactEO> memberContactList = memberDAO.getMemberContactList(
				memberEO.getMemberId(),
				memberContactStates,
				aStartIndex,
				aRecordCount);

		Set<BCcUserEO> loggedInUserSet = resolveLoggedInUserSet(aSessionUser, null, memberContactList);

		List<BCiMemberItemOTO> memberItemList = memberContactList.stream()
				.map(
						item -> memberTOHelper.fillMemberItemOTO(
								new BCcgdMemberItemOTO(),
								item,
								loggedInUserSet.contains(item.getContact().getUser()),
								memberSecurityResolver.resolveMemberViewingPermissionLevel(aSessionUser, item.getContact().getMemberId())))
				.collect(Collectors.toList());

		BCiMemberBrowseViewOTO memberBrowseViewOTO = memberTOHelper.fillMemberBrowseViewOTO(
				new BCcgdMemberBrowseViewOTO(),
				memberItemList,
				memberCount,
				null,
				BCnPermissionLevel.HIDDEN);
		return memberBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEMBER_SECURITY_ACTION.VIEW_LOGGED_IN_MEMBER_LIST)
	public BCiMemberBrowseViewOTO getLoggedInMemberBrowseView(Integer aStartIndex, Integer aRecordCount) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		Date lastActivityStartDate = resolveLastActivityStartDate(sessionUser);

		Long memberCount = memberDAO.getMemberCount(
				sessionUser.getCurrentDepartmentId(),
				null,
				null,
				null,
				lastActivityStartDate,
				null,
				BCnUserState.ACTIVE);
		List<BCcMemberEO> memberList = memberDAO.getMemberList(
				sessionUser.getCurrentDepartmentId(),
				null,
				null,
				null,
				lastActivityStartDate,
				null,
				BCnUserState.ACTIVE,
				aStartIndex, aRecordCount);

		List<BCiMemberItemOTO> memberItemList = memberList.stream()
				.map(item -> memberTOHelper.fillMemberItemOTO(
						new BCcgdMemberItemOTO(),
						item,
						true,
						memberSecurityResolver.resolveMemberViewingPermissionLevel(sessionUser, item.getMemberId())))
				.collect(Collectors.toList());

		BCiMemberBrowseViewOTO memberBrowseViewOTO = memberTOHelper.fillMemberBrowseViewOTO(
				new BCcgdMemberBrowseViewOTO(),
				memberItemList,
				memberCount,
				null,
				BCnPermissionLevel.HIDDEN);
		return memberBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEMBER_SECURITY_ACTION.VIEW_NEW_MEMBER_LIST)
	public BCiMemberBrowseViewOTO getNewMemberBrowseView(Integer aStartIndex, Integer aRecordCount) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale());
		calendar.add(Calendar.DAY_OF_MONTH, -10);
		Date memberCreateStartDate = calendar.getTime();

		Long memberCount = memberDAO.getMemberCount(
				sessionUser.getCurrentDepartmentId(),
				null,
				memberCreateStartDate,
				null,
				null,
				null,
				BCnUserState.ACTIVE);
		List<BCcMemberEO> memberList = memberDAO.getMemberList(
				sessionUser.getCurrentDepartmentId(),
				null,
				memberCreateStartDate,
				null,
				null,
				null,
				BCnUserState.ACTIVE,
				aStartIndex, aRecordCount);

		Set<BCcUserEO> loggedInUserSet = resolveLoggedInUserSet(sessionUser, memberList, null);

		List<BCiMemberItemOTO> memberItemList = memberList.stream()
				.map(item -> memberTOHelper.fillMemberItemOTO(
						new BCcgdMemberItemOTO(),
						item,
						loggedInUserSet.contains(item.getUser()),
						memberSecurityResolver.resolveMemberViewingPermissionLevel(sessionUser, item.getMemberId())))
				.collect(Collectors.toList());

		BCiMemberBrowseViewOTO memberBrowseViewOTO = memberTOHelper.fillMemberBrowseViewOTO(
				new BCcgdMemberBrowseViewOTO(),
				memberItemList,
				memberCount,
				null,
				BCnPermissionLevel.HIDDEN);
		return memberBrowseViewOTO;
	}

	/**
	 * Resolves the set of logged in users (members)
	 *
	 * @param aSessionUser the session user
	 * @param aMemberList the list of members
	 * @param aMemberContactList the list of member contacts
	 * @return the set of users
	 */
	private Set<BCcUserEO> resolveLoggedInUserSet(
			BCiSessionUser aSessionUser,
			List<BCcMemberEO> aMemberList,
			List<BCcMemberContactEO> aMemberContactList) {

		Date lastActivityStartDate = resolveLastActivityStartDate(aSessionUser);

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		List<BCcDataId> userIdList;
		if (aMemberList != null) {
			if (aMemberList.isEmpty()) {
				return Collections.emptySet();
			}

			userIdList = aMemberList.stream()
					.map(BCcMemberEO::getUserId)
					.collect(Collectors.toList());
		}
		else if (aMemberContactList != null) {
			if (aMemberContactList.isEmpty()) {
				return Collections.emptySet();
			}

			userIdList = aMemberContactList.stream()
					.map(item -> item.getContact().getUserId())
					.collect(Collectors.toList());

		}
		else {
			throw new IllegalArgumentException("Neither member nor member contact list is specified!");
		}

		BCcDataId[] userIds = userIdList.toArray(new BCcDataId[0]);

		List<BCcUserSessionEO> userSessionList = systemDAO.getUserSessionList(
				aSessionUser.getCurrentDepartmentId(),
				userIds,
				lastActivityStartDate,
				null);

		Set<BCcUserEO> userSet = userSessionList.stream()
				.map(BCcUserSessionEO::getUser)
				.collect(Collectors.toSet());

		return userSet;
	}

	/**
	 * Resolve the last activity start date
	 *
	 * @param aSessionUser the session user
	 * @return the last activity start date
	 */
	private Date resolveLastActivityStartDate(BCiSessionUser aSessionUser) {
		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		calendar.add(Calendar.MINUTE, -30);
		Date lastActivityStartDate = calendar.getTime();

		return lastActivityStartDate;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEMBER_SECURITY_ACTION.VIEW_MEMBER, paramName = MEMBER_ID_PARAM_NAME)
	public BCiMemberViewOTO getMemberView(BCcDataId aMemberId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcMemberEO memberEO = resolveMember(sessionUser, aMemberId);

		BCnPermissionLevel viewMemberContactListPermissionLevel = memberSecurityResolver.resolveMemberContactListViewingPermissionLevel(
				sessionUser,
				memberEO.getMemberId(),
				false);
		BCnPermissionLevel viewMemberDetailPermissionLevel = memberSecurityResolver.resolveMemberListViewingPermissionLevel(
				sessionUser,
				memberEO.getMemberId());
		BCnPermissionLevel viewMemberActivityListPermissionLevel = activitySecurityResolver.resolveActivityListViewingPermissionLevel(
				sessionUser,
				memberEO.getMemberId());

		BCiMemberViewOTO memberViewOTO = memberTOHelper.fillMemberViewOTO(
				new BCcgdMemberViewOTO(),
				memberEO,
				viewMemberContactListPermissionLevel,
				viewMemberDetailPermissionLevel,
				viewMemberActivityListPermissionLevel);

		return memberViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEMBER_SECURITY_ACTION.VIEW_MEMBER, paramName = MEMBER_ID_PARAM_NAME)
	public BCiViewConfigurationOTO modifyMemberViewConfiguration(BCcDataId aMemberId, BCiViewConfigurationOTO aViewConfigurationOTO) {

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.MEMBER);

		BCiSessionUser sessionUser = getSessionUser();

		BCcMemberEO memberEO = resolveMember(sessionUser, aMemberId);

		BCiMemberContextDataOTO memberContextOTO = memberTOHelper.fillMemberContextDataOTO(new BCcgdMemberContextDataOTO(), memberEO);

		Map<BCnWidgetType, BCnPermissionLevel> widgetPermissionLevelMap = new HashMap<>();
		Map<BCnWidgetType, BCiWidgetContextDataOTO> widgetContextMap = new HashMap<>();

		BCnPermissionLevel viewMemberContactListPermissionLevel = memberSecurityResolver.resolveMemberContactListViewingPermissionLevel(
				sessionUser,
				memberEO.getMemberId(),
				false);
		widgetPermissionLevelMap.put(BCnWidgetType.MEMBER_CONTACT_LIST, viewMemberContactListPermissionLevel);
		widgetContextMap.put(BCnWidgetType.MEMBER_CONTACT_LIST, memberContextOTO);

		BCnPermissionLevel viewMemberPendingContactListPermissionLevel = memberSecurityResolver.resolveMemberContactListViewingPermissionLevel(
				sessionUser,
				memberEO.getMemberId(),
				true);
		widgetPermissionLevelMap.put(BCnWidgetType.MEMBER_PENDING_CONTACT_LIST, viewMemberPendingContactListPermissionLevel);
		widgetContextMap.put(BCnWidgetType.MEMBER_PENDING_CONTACT_LIST, memberContextOTO);

		BCnPermissionLevel viewMemberDetailPermissionLevel = memberSecurityResolver.resolveMemberListViewingPermissionLevel(
				sessionUser,
				memberEO.getMemberId());
		widgetPermissionLevelMap.put(BCnWidgetType.MEMBER_DETAIL, viewMemberDetailPermissionLevel);
		widgetContextMap.put(BCnWidgetType.MEMBER_DETAIL, memberContextOTO);

		BCnPermissionLevel viewActivityListPermissionLevel = activitySecurityResolver.resolveActivityListViewingPermissionLevel(
				sessionUser,
				memberEO.getMemberId());
		widgetPermissionLevelMap.put(BCnWidgetType.ACTIVITY_LIST, viewActivityListPermissionLevel);
		widgetContextMap.put(
				BCnWidgetType.ACTIVITY_LIST,
				activityTOHelper.fillActivityContextDataOTO(new BCcgdActivityContextDataOTO(), memberEO));

		modifyViewConfiguration(aViewConfigurationOTO, widgetPermissionLevelMap, widgetContextMap);

		return aViewConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEMBER_SECURITY_ACTION.VIEW_MEMBER, paramName = MEMBER_ID_PARAM_NAME)
	public BCiMemberDetailOTO getMemberDetail(BCcDataId aMemberId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcMemberEO memberEO = memberDAO.getMember(aMemberId, LockMode.NONE);
		BCcUserEO userEO = memberEO.getUser();

		BCcDealerEO dealerEO = dealerDAO.findDealer(userEO.getDealerNumber());

		BCnPermissionLevel memberSignatureViewingPermissionLevel = memberSecurityResolver.resolveMemberSignatureViewingPermissionLevel(
				sessionUser,
				aMemberId);
		BCnPermissionLevel memberEmailNotificationTypeViewingPermissionLevel = memberSecurityResolver.resolveMemberEmailNotificationTypeViewingPermissionLevel(
				sessionUser,
				aMemberId);

		BCnPermissionLevel memberImageModificationPermissionLevel = memberSecurityResolver.resolveMemberImageModificationPermissionLevel(
				sessionUser,
				aMemberId);
		BCnPermissionLevel memberHobbyDescriptionModificationPermissionLevel = memberSecurityResolver.resolveMemberHobbyDescriptionModificationPermissionLevel(
				sessionUser,
				aMemberId);
		BCnPermissionLevel memberSignatureModificationPermissionLevel = memberSecurityResolver.resolveMemberSignatureModificationPermissionLevel(
				sessionUser,
				aMemberId);
		BCnPermissionLevel memberEmailNotificationTypeModificationPermissionLevel = memberSecurityResolver.resolveMemberEmailNotificationTypeModificationPermissionLevel(
				sessionUser,
				aMemberId);
		BCnPermissionLevel memberEmailSendingPermissionLevel = memberSecurityResolver.resolveMemberEmailSendingPermissionLevel(
				sessionUser,
				aMemberId);
		BCnPermissionLevel memberContactRequestSendingPermissionLevel = memberSecurityResolver.resolveMemberContactRequestSendingPermissionLevel(
				sessionUser,
				aMemberId);
		BCnPermissionLevel memberContactDeletionPermissionLevel = memberSecurityResolver.resolveMemberContactDeletionPermissionLevel(
				sessionUser,
				aMemberId);

		BCiMemberDetailOTO memberDetailOTO = memberTOHelper.fillMemberDetailOTO(
				new BCcgdMemberDetailOTO(),
				memberEO,
				dealerEO,
				memberSignatureViewingPermissionLevel,
				memberEmailNotificationTypeViewingPermissionLevel,
				memberImageModificationPermissionLevel,
				memberHobbyDescriptionModificationPermissionLevel,
				memberSignatureModificationPermissionLevel,
				memberEmailNotificationTypeModificationPermissionLevel,
				memberEmailSendingPermissionLevel,
				memberContactRequestSendingPermissionLevel,
				memberContactDeletionPermissionLevel);
		return memberDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEMBER_SECURITY_ACTION.MODIFY_MEMBER_IMAGE, paramName = MEMBER_ID_PARAM_NAME)
	public void modifyMemberImage(
			BCcDataId aMemberId,
			BCiDocumentITO aImageITO,
			BCiImageCropDataITO aImageCropDataITO,
			Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCcImageEO imageEO = imageTOResolver.uploadImage(
				sessionUser,
				aImageITO,
				aImageCropDataITO,
				BCnImageType.MEDIUM,
				BCnImageType.SMALL);

		BCcMemberEO memberEO = memberDAO.getMember(aMemberId, LockMode.PESSIMISTIC_WRITE);

		memberEO.setImage(imageEO);
		memberEO.setChangeTimestamp(aChangeTimestamp);

		activityCoreService.insertMemberActivity(sessionUser, BCnCommunityActivityType.MEMBER_IMAGE_UPDATE, aMemberId);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEMBER_SECURITY_ACTION.MODIFY_MEMBER_HOBBY_DESCRIPTION, paramName = MEMBER_ID_PARAM_NAME)
	public void modifyMemberHobbyDescription(BCcDataId aMemberId, String aHobbyDescription, Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCcMemberEO memberEO = memberDAO.getMember(aMemberId, LockMode.PESSIMISTIC_WRITE);

		memberEO.setHobbyDescription(aHobbyDescription);
		memberEO.setChangeTimestamp(aChangeTimestamp);

		activityCoreService.insertMemberActivity(sessionUser, BCnCommunityActivityType.MEMBER_DATA_UPDATE, aMemberId);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEMBER_SECURITY_ACTION.MODIFY_MEMBER_SIGNATURE, paramName = MEMBER_ID_PARAM_NAME)
	public void modifyMemberSignature(BCcDataId aMemberId, String aSignature, Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCcMemberEO memberEO = memberDAO.getMember(aMemberId, LockMode.PESSIMISTIC_WRITE);

		memberEO.setSignature(aSignature);
		memberEO.setChangeTimestamp(aChangeTimestamp);

		activityCoreService.insertMemberActivity(sessionUser, BCnCommunityActivityType.MEMBER_DATA_UPDATE, aMemberId);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEMBER_SECURITY_ACTION.MODIFY_MEMBER_EMAIL_NOTIFICATION_TYPE, paramName = MEMBER_ID_PARAM_NAME)
	public void modifyMemberEmailNotification(
			BCcDataId aMemberId,
			BCnEmailNotificationType aEmailNotificationType,
			Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCcMemberEO memberEO = memberDAO.getMember(aMemberId, LockMode.PESSIMISTIC_WRITE);

		memberEO.setEmailNotificationType(aEmailNotificationType);
		memberEO.setChangeTimestamp(aChangeTimestamp);

		activityCoreService.insertMemberActivity(sessionUser, BCnCommunityActivityType.MEMBER_DATA_UPDATE, aMemberId);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEMBER_SECURITY_ACTION.SEND_MEMBER_CONTACT_REQUEST, paramName = MEMBER_ID_PARAM_NAME)
	public void sendMemberContactRequest(BCcDataId aMemberId, Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCcMemberEO memberEO = memberDAO.getMemberByUser(sessionUser.getUserId(), sessionUser.getCurrentDepartmentId());
		BCcMemberEO contactMemberEO = memberDAO.getMember(aMemberId, LockMode.PESSIMISTIC_WRITE);

		contactMemberEO.setChangeTimestamp(aChangeTimestamp);
		contactMemberEO.setForceDirty(true);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		insertOrUpdateMemberContact(memberEO, contactMemberEO, null, BCnMemberContactState.OUTGOING_REQUEST, memberEO, currentDate, null);
		insertOrUpdateMemberContact(contactMemberEO, memberEO, null, BCnMemberContactState.INCOMING_REQUEST, memberEO, currentDate, null);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEMBER_SECURITY_ACTION.ACCEPT_MEMBER_CONTACT_REQUEST, paramName = MEMBER_CONTACT_ID_PARAM_NAME)
	public void acceptMemberContactRequest(BCcDataId aMemberContactId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCcMemberContactEO memberContactEO = memberDAO.getMemberContact(aMemberContactId, LockMode.PESSIMISTIC_WRITE);
		memberContactEO.setChangeTimestamp(aChangeTimestamp);

		BCcMemberEO memberEO = memberContactEO.getMember();
		BCcMemberEO contactMemberEO = memberContactEO.getContact();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		insertOrUpdateMemberContact(memberEO, contactMemberEO, memberContactEO, BCnMemberContactState.ACCEPTED, memberEO, currentDate, null);
		insertOrUpdateMemberContact(contactMemberEO, memberEO, null, BCnMemberContactState.ACCEPTED, memberEO, currentDate, null);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEMBER_SECURITY_ACTION.REFUSE_MEMBER_CONTACT_REQUEST, paramName = MEMBER_CONTACT_ID_PARAM_NAME)
	public void refuseMemberContactRequest(BCcDataId aMemberContactId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCcMemberContactEO memberContactEO = memberDAO.getMemberContact(aMemberContactId, LockMode.PESSIMISTIC_WRITE);
		memberContactEO.setChangeTimestamp(aChangeTimestamp);

		BCcMemberEO memberEO = memberContactEO.getMember();
		BCcMemberEO contactMemberEO = memberContactEO.getContact();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		insertOrUpdateMemberContact(memberEO, contactMemberEO, memberContactEO, BCnMemberContactState.REFUSED, memberEO, currentDate, null);
		insertOrUpdateMemberContact(contactMemberEO, memberEO, null, BCnMemberContactState.REFUSED, memberEO, currentDate, null);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEMBER_SECURITY_ACTION.DELETE_MEMBER_CONTACT, paramName = MEMBER_ID_PARAM_NAME)
	public void deleteMemberContact(BCcDataId aMemberId, Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCcMemberEO memberEO = memberDAO.getMemberByUser(sessionUser.getUserId(), sessionUser.getCurrentDepartmentId());
		BCcMemberEO contactMemberEO = memberDAO.getMember(aMemberId, LockMode.PESSIMISTIC_WRITE);

		contactMemberEO.setChangeTimestamp(aChangeTimestamp);
		contactMemberEO.setForceDirty(true);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		insertOrUpdateMemberContact(memberEO, contactMemberEO, null, BCnMemberContactState.DELETED, memberEO, currentDate, null);
		insertOrUpdateMemberContact(contactMemberEO, memberEO, null, BCnMemberContactState.DELETED, memberEO, currentDate, null);
	}

	/**
	 * Inserts or updates the member contact
	 *
	 * @param aMemberEO the member EO
	 * @param aContactMemberEO the "contact" member EO
	 * @param aMemberContactEO the member contact EO
	 * @param aMemberContactState the member contact state
	 * @param aMemberContactChangedBy the member who changes the member contact
	 * @param aMemberContactChangedAt the member contact changed at
	 * @param aChangeTimestamp the change timestamp
	 * @return the member contact
	 */
	private BCcMemberContactEO insertOrUpdateMemberContact(
			BCcMemberEO aMemberEO,
			BCcMemberEO aContactMemberEO,
			BCcMemberContactEO aMemberContactEO,
			BCnMemberContactState aMemberContactState,
			BCcMemberEO aMemberContactChangedBy,
			Date aMemberContactChangedAt,
			Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		if (!BCsObjectUtils.objectsEqual(aMemberEO.getDepartmentId(), aContactMemberEO.getDepartmentId())) {
			throw new IllegalArgumentException("Members must belong to the same department!");
		}

		BCcMemberContactEO memberContactEO;
		if (aMemberContactEO != null) {
			memberContactEO = aMemberContactEO;
		}
		else {
			memberContactEO = memberDAO.findMemberContact(aMemberEO.getMemberId(), aContactMemberEO.getMemberId());
		}

		if (memberContactEO == null) {
			memberContactEO = new BCcMemberContactEO();
			memberContactEO.setMember(aMemberEO);
			memberContactEO.setContact(aContactMemberEO);
		}
		memberContactEO.setContactState(aMemberContactState);
		memberContactEO.setContactChangedBy(aMemberContactChangedBy);
		memberContactEO.setContactChangedAt(aMemberContactChangedAt);
		if (memberContactEO.getMemberContactId() == null) {
			memberContactEO = memberDAO.insertMemberContact(memberContactEO);
		}
		else {
			if (aChangeTimestamp != null) {
				memberContactEO.setChangeTimestamp(aChangeTimestamp);
			}
		}

		return memberContactEO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.MEMBER_SECURITY_ACTION.VIEW_MEMBER_SEARCH_RESULT)
	public BCiMemberSearchResultBrowseViewOTO getMemberSearchResultBrowseView(
			String aSearchPattern,
			Integer aStartIndex,
			Integer aRecordCount) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		List<BCcMemberEO> memberList = memberDAO.getMemberList(
				sessionUser.getCurrentDepartmentId(),
				aSearchPattern,
				null,
				null,
				null,
				null,
				BCnUserState.ACTIVE,
				aStartIndex, aRecordCount);
		Long totalCount = memberDAO.getMemberCount(
				sessionUser.getCurrentDepartmentId(),
				aSearchPattern,
				null,
				null,
				null,
				null,
				BCnUserState.ACTIVE);
		Map<BCcDataId, String> signatureHighlightedMap = memberDAO.getMemberSignatureHighlightedMap(aSearchPattern, memberList);
		Map<BCcDataId, String> hobbyDescriptionHighlightedMap = memberDAO.getMemberHobbyDescriptionHighlightedMap(aSearchPattern, memberList);

		Set<BCcUserEO> loggedInUserSet = resolveLoggedInUserSet(sessionUser, memberList, null);
		List<BCiMemberItemOTO> memberItemList = memberList.stream()
				.map(
						item -> {
							String signature = signatureHighlightedMap.get(item.getMemberId());
							String hobbyDescription = hobbyDescriptionHighlightedMap.get(item.getMemberId());

							BCnPermissionLevel memberViewingPermissionLevel = memberSecurityResolver.resolveMemberViewingPermissionLevel(
									sessionUser,
									item.getMemberId());

							return memberTOHelper.fillMemberItemOTO(
									new BCcgdMemberItemOTO(),
									item,
									hobbyDescription,
									signature,
									loggedInUserSet.contains(item.getUser()),
									memberViewingPermissionLevel);
						})
				.collect(Collectors.toList());

		BCiMemberSearchResultBrowseViewOTO memberSearchResultBrowseViewOTO = memberTOHelper.fillBaseDataList(
				new BCcgdMemberSearchResultBrowseViewOTO(),
				memberItemList,
				totalCount);

		return memberSearchResultBrowseViewOTO;
	}

	/**
	 * Resolves the member
	 *
	 * @param aSessionUser the session user
	 * @param aMemberId the identifier of the member (<code>null</code> represents the current member)
	 * @return the member
	 */
	private BCcMemberEO resolveMember(BCiSessionUser aSessionUser, BCcDataId aMemberId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCcMemberEO memberEO;
		if (aMemberId == null) {
			BCcDataId userId = aSessionUser.getUserId();
			memberEO = memberDAO.getMemberByUser(userId, aSessionUser.getCurrentDepartmentId());
		}
		else {
			memberEO = memberDAO.getMember(aMemberId, LockMode.NONE);
		}

		return memberEO;
	}

}
