package com.bcpraha.prj.sdsc.bl.facade.community.member;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.community.BCnCommunityActivityType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnEmailNotificationType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.core.community.activity.BCiActivityCoreService;
import com.bcpraha.prj.sdsc.bl.core.community.forum.BCiForumSecurityCondition;
import com.bcpraha.prj.sdsc.bl.core.community.forum.BCiForumSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.community.gallery.BCiGallerySecurityCondition;
import com.bcpraha.prj.sdsc.bl.core.community.gallery.BCiGallerySecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.community.member.BCiMemberSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCcgdMemberExtendedInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCcgdMemberInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberExtendedInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberInfoOTO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.community.forum.BCiForumDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.gallery.BCiGalleryDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.member.BCiMemberDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDepartmentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcMemberTOResolver}
 * </p>
 * <p>
 * Description: Member TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1665 $
 * @date 20.10.2016 21:52:30
 */
@Service
public class BCcMemberTOResolver extends BCcCommonTOResolver implements BCiMemberTOResolver {

	@Autowired
	private BCiMemberSecurityResolver memberSecurityResolver;

	@Autowired
	private BCiForumSecurityResolver forumSecurityResolver;

	@Autowired
	private BCiGallerySecurityResolver gallerySecurityResolver;

	@Autowired
	private BCiActivityCoreService activityCoreService;

	@Autowired
	private BCcMemberTOHelper memberTOHelper;

	@Override
	public BCiMemberInfoOTO getMemberInfo(BCiSessionUser aSessionUser, BCcDataId aMemberId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCcMemberEO memberEO = memberDAO.getMember(aMemberId, LockMode.NONE);

		BCiMemberInfoOTO memberInfoOTO = getMemberInfo(aSessionUser, memberEO);
		return memberInfoOTO;
	}

	@Override
	public BCiMemberInfoOTO getMemberInfo(BCiSessionUser aSessionUser, BCcMemberEO aMemberEO) {

		BCnPermissionLevel memberViewingPermissionLevel = memberSecurityResolver.resolveMemberViewingPermissionLevel(
				aSessionUser,
				aMemberEO.getMemberId());

		BCiMemberInfoOTO memberInfoOTO = memberTOHelper.fillMemberInfoOTO(new BCcgdMemberInfoOTO(), aMemberEO, memberViewingPermissionLevel);

		return memberInfoOTO;
	}

	@Override
	public BCiMemberExtendedInfoOTO getExtendedMemberInfo(BCiSessionUser aSessionUser, BCcMemberEO aMemberEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();
		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();

		BCiForumSecurityCondition forumSecurityCondition = forumSecurityResolver.resolveForumSecurityCondition(aSessionUser, false);
		BCiGallerySecurityCondition gallerySecurityCondition = gallerySecurityResolver.resolveGallerySecurityCondition(aSessionUser, false);
		BCnPermissionLevel memberViewingPermissionLevel = memberSecurityResolver.resolveMemberViewingPermissionLevel(
				aSessionUser,
				aMemberEO.getMemberId());

		Integer forumArticleCount = BCsCommonUtils.coalesce(
				forumDAO.getForumTopicArticleCount(
						null,
						aMemberEO.getMemberId(),
						forumSecurityCondition.getIsActive(),
						forumSecurityCondition.getIsVisible(),
						forumSecurityCondition.getVisibleSince(),
						null,
						null), 0L)
				.intValue();
		Integer galleryMediaArticleCount = BCsCommonUtils.coalesce(
				galleryDAO.getGalleryMediaArticleCount(
						null,
						aMemberEO.getMemberId(),
						gallerySecurityCondition.getIsActive(),
						gallerySecurityCondition.getIsVisible()), 0L)
				.intValue();

		BCiMemberExtendedInfoOTO memberExtendedInfoOTO = memberTOHelper.fillMemberExtendedInfoOTO(
				new BCcgdMemberExtendedInfoOTO(),
				aMemberEO,
				BCsCommonUtils.sumIntegers(forumArticleCount, galleryMediaArticleCount),
				memberViewingPermissionLevel);

		return memberExtendedInfoOTO;
	}

	@Override
	public BCcMemberEO createMember(BCiSessionUser aSessionUser, BCcUserEO aUserEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDepartmentEO departmentEO = systemDAO.getDepartment(aSessionUser.getCurrentDepartmentId());

		String memberName = BCsCommonUtils.resolveDisplayName(
				aUserEO.getFirstName(),
				aUserEO.getLastName(),
				BCnUserState.WITHDRAWN.equals(aUserEO.getState()),
				false);

		BCcMemberEO memberEO = new BCcMemberEO();
		memberEO.setDepartment(departmentEO);
		memberEO.setUser(aUserEO);
		memberEO.setImage(null);
		memberEO.setMemberName(memberName);
		memberEO.setSignature(null);
		memberEO.setHobbyDescription(null);
		memberEO.setEmailNotificationType(BCnEmailNotificationType.NONE);

		memberEO = memberDAO.insertMember(memberEO);

		activityCoreService.insertMemberActivity(aSessionUser, BCnCommunityActivityType.NEW_MEMBER, memberEO.getMemberId());

		return memberEO;
	}
}
