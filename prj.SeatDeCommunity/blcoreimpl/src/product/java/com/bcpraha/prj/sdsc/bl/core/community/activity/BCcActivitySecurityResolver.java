package com.bcpraha.prj.sdsc.bl.core.community.activity;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.sdsc.bl.core.community.BCcCommunitySecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.community.BCsCommunitySecurityUtils;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.community.member.BCiMemberDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;

/**
 * <p>
 * Title: {@link BCcActivitySecurityResolver}
 * </p>
 * <p>
 * Description: Member security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 17. 10. 2016 10:58:52
 * @version $Rev$
 */
@Service
public class BCcActivitySecurityResolver extends BCcCommunitySecurityResolver<BCnActivitySecurityAction> implements
		BCiActivitySecurityResolver {

	@Override
	public Class<BCnActivitySecurityAction> getSecurityActionClass() {
		return BCnActivitySecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDataId, BCnActivitySecurityAction aSecurityAction) {
		if (BCnActivitySecurityAction.VIEW_ACTIVITY_LIST.equals(aSecurityAction)) {
			return resolveActivityListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnActivitySecurityAction aSecurityAction) {
		if (BCnActivitySecurityAction.VIEW_ACTIVITY_LIST.equals(aSecurityAction)) {
			return resolveActivityListViewingPermissionLevel(aSessionUser, null);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveActivityListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnActivitySecurityAction.VIEW_ACTIVITY_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aMemberId != null) {
			BCcMemberEO memberEO = resolveMember(aMemberId);
			permissionLevel = validateMemberAccess(aSessionUser, memberEO, false);
		}

		return permissionLevel;
	}

	/**
	 * Validates whether the member is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aMemberEO Tested member
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateMemberAccess(
			BCiSessionUser aSessionUser,
			BCcMemberEO aMemberEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommunitySecurityUtils.validateMemberAccess(aSessionUser, aMemberEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves member according to the member identifier
	 *
	 * @param aMemberId Member identifier
	 * @return the member
	 */
	private BCcMemberEO resolveMember(BCcDataId aMemberId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO forumDAO = daoManager.getMemberDAO();

		BCcMemberEO memberEO = forumDAO.getMember(aMemberId, LockMode.NONE);

		return memberEO;
	}

}
