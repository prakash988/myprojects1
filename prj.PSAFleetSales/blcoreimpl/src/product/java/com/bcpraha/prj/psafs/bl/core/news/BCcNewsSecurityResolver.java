package com.bcpraha.prj.psafs.bl.core.news;

import java.util.Collection;
import java.util.Date;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.psafs.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.news.BCiNewsDAO;
import com.bcpraha.prj.psafs.dal.eo.news.BCcNewsEO;
import com.bcpraha.prj.psafs.dal.eo.news.BCcNewsUserRoleEO;

/**
 * <p>
 * Title: {@link BCcNewsSecurityResolver}
 * </p>
 * <p>
 * Description: News security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 21.3.2013 11:10:00
 */
@Service
public class BCcNewsSecurityResolver extends BCcCommonSecurityResolver<BCnNewsSecurityAction> implements BCiNewsSecurityResolver {

	@Override
	public Class<BCnNewsSecurityAction> getSecurityActionClass() {
		return BCnNewsSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDataId, BCnNewsSecurityAction aSecurityAction) {
		if (BCnNewsSecurityAction.VIEW_NEWS.equals(aSecurityAction)) {
			return resolveNewsViewingPermissionLevel(aSessionUser, aDataId, BCsDateTimeUtils.createCurrentDate());
		}
		if (BCnNewsSecurityAction.VIEW_NEWS_DOCUMENT.equals(aSecurityAction)) {
			return resolveNewsDocumentViewingPermissionLevel(aSessionUser, aDataId, BCsDateTimeUtils.createCurrentDate());
		}
		else if (BCnNewsSecurityAction.MODIFY_NEWS.equals(aSecurityAction)) {
			return resolveNewsModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnNewsSecurityAction.DELETE_NEWS.equals(aSecurityAction)) {
			return resolveNewsDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnNewsSecurityAction aSecurityAction) {
		if (BCnNewsSecurityAction.VIEW_NEWS_OVERVIEW.equals(aSecurityAction)) {
			return resolveNewsOverviewViewingPermissionLevel(aSessionUser);
		}
		else if (BCnNewsSecurityAction.VIEW_NEWS_LIST.equals(aSecurityAction)) {
			return resolveNewsListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnNewsSecurityAction.EXPORT_NEWS_LIST.equals(aSecurityAction)) {
			return resolveNewsListExportPermissionLevel(aSessionUser);
		}
		else if (BCnNewsSecurityAction.VIEW_ALL_NEWS.equals(aSecurityAction)) {
			return resolveAllNewsViewingPermissionLevel(aSessionUser);
		}
		else if (BCnNewsSecurityAction.CREATE_NEWS.equals(aSecurityAction)) {
			return resolveNewsCreationPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveNewsOverviewViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnNewsSecurityAction.VIEW_NEWS_OVERVIEW);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveNewsListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnNewsSecurityAction.VIEW_NEWS_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveNewsListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnNewsSecurityAction.EXPORT_NEWS_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveNewsViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aNewsId, Date aDisplayDate) {
		return resolveNewsAndNewsDocumentViewingPermissionLevel(aSessionUser, aNewsId, aDisplayDate, BCnNewsSecurityAction.VIEW_NEWS);
	}

	@Override
	public BCnPermissionLevel resolveNewsDocumentViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aNewsId, Date aDisplayDate) {
		return resolveNewsAndNewsDocumentViewingPermissionLevel(aSessionUser, aNewsId, aDisplayDate, BCnNewsSecurityAction.VIEW_NEWS_DOCUMENT);
	}

	@Override
	public BCnPermissionLevel resolveAllNewsViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnNewsSecurityAction.VIEW_ALL_NEWS);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveNewsCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnNewsSecurityAction.CREATE_NEWS);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveNewsModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aNewsId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnNewsSecurityAction.MODIFY_NEWS);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		return resolveNewsViewingPermissionLevel(aSessionUser, aNewsId, BCsDateTimeUtils.createCurrentDate());
	}

	@Override
	public BCnPermissionLevel resolveNewsDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aNewsId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnNewsSecurityAction.DELETE_NEWS);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		return resolveNewsViewingPermissionLevel(aSessionUser, aNewsId, BCsDateTimeUtils.createCurrentDate());
	}

	@Override
	public BCiNewsSecurityCondition resolveNewsSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {

		BCnPermissionLevel allNewsViewingPermissionLevel = resolveAllNewsViewingPermissionLevel(aSessionUser);
		if (BCnPermissionLevel.ENABLED.equals(allNewsViewingPermissionLevel)) {
			return new BCcNewsSecurityCondition(null, false, null);
		}
		else {
			return new BCcNewsSecurityCondition(aSessionUser.getCurrentUserRole(), true, BCsDateTimeUtils.createCurrentDate());
		}
	}

	/**
	 * Validates whether the news is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aNewsEO Tested news
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateNewsAccess(BCiSessionUser aSessionUser, BCcNewsEO aNewsEO, boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMandantDependentDataAccess(aSessionUser, aNewsEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves news according to the news identifier
	 *
	 * @param aNewsId News identifier
	 * @return News
	 */
	private BCcNewsEO resolveNews(BCcDataId aNewsId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiNewsDAO newsDAO = daoManager.getNewsDAO();

		BCcNewsEO newsEO = newsDAO.getNews(aNewsId, LockMode.NONE);

		return newsEO;
	}

	private BCnPermissionLevel resolveNewsAndNewsDocumentViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aNewsId,
			Date aDisplayDate,
			BCnNewsSecurityAction aSecurityAction) {

		BCiSecurityManager securityManager = aSessionUser.getCurrentSecurityManager();
		boolean possibleToViewAllNews = securityManager.isPossibleTo(BCnNewsSecurityAction.VIEW_ALL_NEWS);
		if (possibleToViewAllNews) {
			return BCnPermissionLevel.ENABLED;
		}

		boolean possibleToPerformAction = securityManager.isPossibleTo(aSecurityAction);
		if (!possibleToPerformAction) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (aNewsId != null) {
			BCcNewsEO newsEO = resolveNews(aNewsId);

			BCnPermissionLevel permissionLevel = validateNewsAccess(aSessionUser, newsEO, false);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}

			if (BCsObjectUtils.objectsEqual(aSessionUser.getUserId(), newsEO.getCreateUserId())) {
				return BCnPermissionLevel.ENABLED;
			}

			if (BCsObjectUtils.objectsEqual(aSessionUser.getUserId(), newsEO.getChangeUserId())) {
				return BCnPermissionLevel.ENABLED;
			}

			if (!newsEO.isActive()) {
				return BCnPermissionLevel.DISABLED;
			}

			if (aDisplayDate == null) {
				throw new IllegalArgumentException("The display date is not specified!");
			}

			if (aDisplayDate.before(newsEO.getValidSince())) {
				return BCnPermissionLevel.DISABLED;
			}

			if (aDisplayDate.after(newsEO.getValidUntil())) {
				return BCnPermissionLevel.DISABLED;
			}

			Collection<BCcNewsUserRoleEO> newsUserRoleCollection = newsEO.getNewsUserRoleCollection();
			if (!newsUserRoleCollection.isEmpty()) {
				BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
				boolean validUserRole = false;
				for (BCcNewsUserRoleEO newsUserRoleEO : newsUserRoleCollection) {
					BCnUserRole userRole = newsUserRoleEO.getUserRoleDefinition().getUserRole();
					if (BCsObjectUtils.objectsEqual(userRole, currentUserRole)) {
						validUserRole = true;
						break;
					}
				}
				if (!validUserRole) {
					return BCnPermissionLevel.DISABLED;
				}
			}
		}

		return BCnPermissionLevel.ENABLED;
	}

}
