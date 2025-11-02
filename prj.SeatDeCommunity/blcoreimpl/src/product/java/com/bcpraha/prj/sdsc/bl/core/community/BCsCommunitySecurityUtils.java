package com.bcpraha.prj.sdsc.bl.core.community;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.sdsc.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCsCommunitySecurityUtils}
 * </p>
 * <p>
 * Description: Community security utilities
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 18. 10. 2016 9:22:41
 */
public final class BCsCommunitySecurityUtils {

	private static final Set<BCnUserRole> COMMUNITY_ADMINISTRATOR_USER_ROLE_SET = new HashSet<>(
			Collections.singletonList(BCnUserRole.ADMINISTRATOR));

	private static final Set<BCnUserRole> COMMUNITY_READ_ONLY_USER_ROLE_SET = new HashSet<>(Collections.singletonList(BCnUserRole.ANALYST));

	private static final Set<BCnUserRole> COMMUNITY_EDITOR_USER_ROLE_SET = new HashSet<>(
			new ArrayList<>(Arrays.asList(BCnUserRole.SALES_COMPETITION_STAFF, BCnUserRole.AFTER_SALES_COMMUNITY_STAFF)));

	private static final Set<BCnUserRole> COMMUNITY_COMMON_USER_ROLE_SET = new HashSet<>(Arrays.asList(
			BCnUserRole.REGIONAL_REPRESENTATIVE,
			BCnUserRole.DISTRICT_MANAGER,
			BCnUserRole.SERVICE_PROVIDER,
			BCnUserRole.PRIVATE_SALESMAN,
			BCnUserRole.BUSINESS_SALESMAN,
			BCnUserRole.USED_CARS_SALESMAN,
			BCnUserRole.DEALER_MANAGER,
			BCnUserRole.DEALER_MANAGING_DIRECTOR,
			BCnUserRole.SERVICE_CLERK,
			BCnUserRole.SERVICE_MANAGER,
			BCnUserRole.AFTER_SALES_MODERATOR,
			BCnUserRole.SERVICE_ADVISOR,
			BCnUserRole.SPARE_PARTS,
			BCnUserRole.SPARE_PARTS_MANAGER));

	/**
	 * Validates access to the given forum for the user
	 *
	 * @param aSessionUser Session user
	 * @param aMemberEO Tested forum
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateMemberAccess(BCiSessionUser aSessionUser, BCcMemberEO aMemberEO) {
		BCnSecurityAccessType departmentDependentDataAccess = BCsCommonSecurityUtils.validateDepartmentDependentDataAccess(
				aSessionUser,
				aMemberEO);
		BCnSecurityAccessType memberAccessType = resolveMemberAccessType(aSessionUser, aMemberEO);

		memberAccessType = resolveSecurityAccessType(departmentDependentDataAccess, memberAccessType);

		checkSecurityAccessType(memberAccessType);
		return memberAccessType;
	}

	/**
	 * Resolves whether the forum is accessible
	 *
	 * @param aSessionUser Session user
	 * @param aMemberEO Tested forum
	 * @return the security access type
	 */
	private static BCnSecurityAccessType resolveMemberAccessType(BCiSessionUser aSessionUser, BCcMemberEO aMemberEO) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		BCcUserEO userEO = aMemberEO.getUser();

		if (COMMUNITY_ADMINISTRATOR_USER_ROLE_SET.contains(userRole)) {
			return userEO.isActive() ? BCnSecurityAccessType.WRITABLE : BCnSecurityAccessType.READ_ONLY;
		}
		else if (COMMUNITY_EDITOR_USER_ROLE_SET.contains(userRole) || COMMUNITY_READ_ONLY_USER_ROLE_SET.contains(userRole)
				|| COMMUNITY_COMMON_USER_ROLE_SET.contains(userRole)) {

			if (!userEO.isActive()) {
				return BCnSecurityAccessType.NONE;
			}

			return BCsObjectUtils.objectsEqual(userEO.getUserId(), aSessionUser.getUserId()) ? BCnSecurityAccessType.WRITABLE
					: BCnSecurityAccessType.READ_ONLY;
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}
	}

	/**
	 * Validates access to the given forum for the user
	 *
	 * @param aSessionUser Session user
	 * @param aForumEO Tested forum
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateForumAccess(BCiSessionUser aSessionUser, BCcForumEO aForumEO) {

		BCnSecurityAccessType departmentDependentDataAccess = BCsCommonSecurityUtils.validateDepartmentDependentDataAccess(
				aSessionUser,
				aForumEO);
		BCnSecurityAccessType forumAccessType = resolveForumAccessType(aSessionUser, aForumEO);

		forumAccessType = resolveSecurityAccessType(departmentDependentDataAccess, forumAccessType);

		checkSecurityAccessType(forumAccessType);
		return forumAccessType;
	}

	/**
	 * Resolves whether the forum is accessible
	 *
	 * @param aSessionUser Session user
	 * @param aForumEO Tested forum
	 * @return the security access type
	 */
	private static BCnSecurityAccessType resolveForumAccessType(BCiSessionUser aSessionUser, BCcForumEO aForumEO) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (COMMUNITY_ADMINISTRATOR_USER_ROLE_SET.contains(userRole)) {
			return BCnSecurityAccessType.WRITABLE;
		}
		else if (COMMUNITY_READ_ONLY_USER_ROLE_SET.contains(userRole)) {
			return BCnSecurityAccessType.READ_ONLY;
		}
		else if (COMMUNITY_EDITOR_USER_ROLE_SET.contains(userRole)) {
			return BCnSecurityAccessType.WRITABLE;
		}
		else if (COMMUNITY_COMMON_USER_ROLE_SET.contains(userRole)) {
			Collection<BCcForumCategoryEO> forumCategoryCollection = aForumEO.getForumCategoryCollection();
			if (forumCategoryCollection.isEmpty()) {
				return BCnSecurityAccessType.NONE;
			}

			if (!aForumEO.isVisible()) {
				return BCnSecurityAccessType.NONE;
			}
			return aForumEO.isActive() ? BCnSecurityAccessType.WRITABLE : BCnSecurityAccessType.READ_ONLY;
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}
	}

	/**
	 * Validates access to the given forum category for the user
	 *
	 * @param aSessionUser Session user
	 * @param aForumCategoryEO Tested forum category
	 * @return the security access type
	 */
	public static BCnSecurityAccessType validateForumCategoryAccess(BCiSessionUser aSessionUser, BCcForumCategoryEO aForumCategoryEO) {
		BCnSecurityAccessType forumAccessType = validateForumAccess(aSessionUser, aForumCategoryEO.getForum());
		if (BCnSecurityAccessType.NONE.equals(forumAccessType)) {
			return forumAccessType;
		}

		BCnSecurityAccessType forumCategoryAccessType = resolveForumCategoryAccessType(aSessionUser, aForumCategoryEO);
		checkSecurityAccessType(forumCategoryAccessType);

		forumCategoryAccessType = resolveSecurityAccessType(forumAccessType, forumCategoryAccessType);

		return forumCategoryAccessType;
	}

	/**
	 * Resolves whether the forum category is accessible
	 *
	 * @param aSessionUser Session user
	 * @param aForumCategoryEO Tested forum category
	 * @return the security access type
	 */
	private static BCnSecurityAccessType resolveForumCategoryAccessType(BCiSessionUser aSessionUser, BCcForumCategoryEO aForumCategoryEO) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (COMMUNITY_ADMINISTRATOR_USER_ROLE_SET.contains(userRole)) {
			return BCnSecurityAccessType.WRITABLE;
		}
		else if (COMMUNITY_READ_ONLY_USER_ROLE_SET.contains(userRole)) {
			return BCnSecurityAccessType.READ_ONLY;
		}
		else if (COMMUNITY_EDITOR_USER_ROLE_SET.contains(userRole)) {
			return BCnSecurityAccessType.WRITABLE;
		}
		else if (COMMUNITY_COMMON_USER_ROLE_SET.contains(userRole)) {
			if (!aForumCategoryEO.isVisible()) {
				return BCnSecurityAccessType.NONE;
			}
			return aForumCategoryEO.isActive() ? BCnSecurityAccessType.WRITABLE : BCnSecurityAccessType.READ_ONLY;
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}
	}

	/**
	 * Validates access to the given forum topic for the user
	 *
	 * @param aSessionUser Session user
	 * @param aForumTopicEO Tested forum topic
	 * @return the security access type
	 */
	public static BCnSecurityAccessType validateForumTopicAccess(BCiSessionUser aSessionUser, BCcForumTopicEO aForumTopicEO) {
		BCnSecurityAccessType forumCategoryAccessType = validateForumCategoryAccess(aSessionUser, aForumTopicEO.getForumCategory());
		if (BCnSecurityAccessType.NONE.equals(forumCategoryAccessType)) {
			return forumCategoryAccessType;
		}

		BCnSecurityAccessType forumTopicAccessType = resolveForumTopicAccessType(aSessionUser, aForumTopicEO);
		checkSecurityAccessType(forumTopicAccessType);

		forumTopicAccessType = resolveSecurityAccessType(forumCategoryAccessType, forumTopicAccessType);

		return forumTopicAccessType;
	}

	/**
	 * Resolves whether the forum topic is accessible
	 *
	 * @param aSessionUser Session user
	 * @param aForumTopicEO Tested forum topic
	 * @return the security access type
	 */
	private static BCnSecurityAccessType resolveForumTopicAccessType(BCiSessionUser aSessionUser, BCcForumTopicEO aForumTopicEO) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (COMMUNITY_ADMINISTRATOR_USER_ROLE_SET.contains(userRole)) {
			return BCnSecurityAccessType.WRITABLE;
		}
		else if (COMMUNITY_READ_ONLY_USER_ROLE_SET.contains(userRole)) {
			return BCnSecurityAccessType.READ_ONLY;
		}
		else if (COMMUNITY_EDITOR_USER_ROLE_SET.contains(userRole)) {
			return BCnSecurityAccessType.WRITABLE;
		}
		else if (COMMUNITY_COMMON_USER_ROLE_SET.contains(userRole)) {
			if (!aForumTopicEO.isVisible()) {
				return BCnSecurityAccessType.NONE;
			}

			Date visibleSince = aForumTopicEO.getVisibleSince();
			if (visibleSince != null) {
				BCcForumTopicArticleEO forumTopicArticleEO = aForumTopicEO.getForumTopicArticleCollection().stream()
						.filter(BCcForumTopicArticleEO::isMainArticle)
						.findFirst()
						.orElse(null);

				BCcDataId createUserId = forumTopicArticleEO == null ? null : forumTopicArticleEO.getArticle().getMember().getUser().getUserId();
				if (!BCsObjectUtils.objectsEqual(createUserId, aSessionUser.getUserId())) {
					Date currentDate = BCsDateTimeUtils.createCurrentDate();

					if (currentDate.before(visibleSince)) {
						return BCnSecurityAccessType.NONE;
					}
				}
			}

			return aForumTopicEO.isActive() ? BCnSecurityAccessType.WRITABLE : BCnSecurityAccessType.READ_ONLY;
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}
	}

	/**
	 * Resolves the filter for the forum "activity" flag
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the filter the forum "activity" flag
	 */
	public static Boolean resolveForumIsActiveFilter(BCiSessionUser aSessionUser, boolean aWriteableAccess) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (COMMUNITY_ADMINISTRATOR_USER_ROLE_SET.contains(userRole)) {
			return null;
		}
		else if (COMMUNITY_READ_ONLY_USER_ROLE_SET.contains(userRole)) {
			return aWriteableAccess ? Boolean.TRUE : null;
		}
		else if (COMMUNITY_EDITOR_USER_ROLE_SET.contains(userRole)) {
			return null;
		}
		else if (COMMUNITY_COMMON_USER_ROLE_SET.contains(userRole)) {
			return aWriteableAccess ? Boolean.TRUE : null;
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}
	}

	/**
	 * Resolves the filter for the forum "visibility" flag
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the filter the forum "visibility" flag
	 */
	public static Boolean resolveForumIsVisibleFilter(BCiSessionUser aSessionUser, boolean aWriteableAccess) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (COMMUNITY_ADMINISTRATOR_USER_ROLE_SET.contains(userRole)) {
			return null;
		}
		else if (COMMUNITY_READ_ONLY_USER_ROLE_SET.contains(userRole)) {
			return null;
		}
		else if (COMMUNITY_EDITOR_USER_ROLE_SET.contains(userRole)) {
			return null;
		}
		else if (COMMUNITY_COMMON_USER_ROLE_SET.contains(userRole)) {
			return Boolean.TRUE;
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}
	}

	/**
	 * Resolves the filter for the forum "visible since" date
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the filter the forum the forum "visible since" flag
	 */
	public static Date resolveForumVisibleSinceFilter(BCiSessionUser aSessionUser, boolean aWriteableAccess) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (COMMUNITY_ADMINISTRATOR_USER_ROLE_SET.contains(userRole)) {
			return null;
		}
		else if (COMMUNITY_READ_ONLY_USER_ROLE_SET.contains(userRole)) {
			return null;
		}
		else if (COMMUNITY_EDITOR_USER_ROLE_SET.contains(userRole)) {
			return null;
		}
		else if (COMMUNITY_COMMON_USER_ROLE_SET.contains(userRole)) {
			return BCsDateTimeUtils.createCurrentDate();
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}
	}

	/**
	 * Resolves the filter for the forum "category existence" flag
	 *
	 * @param aSessionUser session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the filter for the forum "category existence" flag
	 */
	public static Boolean resolveForumCategoryExistFilter(BCiSessionUser aSessionUser, boolean aWriteableAccess) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (COMMUNITY_ADMINISTRATOR_USER_ROLE_SET.contains(userRole)) {
			return null;
		}
		else if (COMMUNITY_READ_ONLY_USER_ROLE_SET.contains(userRole)) {
			return null;
		}
		else if (COMMUNITY_EDITOR_USER_ROLE_SET.contains(userRole)) {
			return null;
		}
		else if (COMMUNITY_COMMON_USER_ROLE_SET.contains(userRole)) {
			return Boolean.TRUE;
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}
	}

	/**
	 * Validates access to the given gallery for the user
	 *
	 * @param aSessionUser Session user
	 * @param aGalleryEO Tested gallery
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateGalleryAccess(BCiSessionUser aSessionUser, BCcGalleryEO aGalleryEO) {
		BCnSecurityAccessType departmentDependentDataAccess = BCsCommonSecurityUtils.validateDepartmentDependentDataAccess(
				aSessionUser,
				aGalleryEO);
		BCnSecurityAccessType galleryAccessType = resolveGalleryAccessType(aSessionUser, aGalleryEO);

		galleryAccessType = resolveSecurityAccessType(departmentDependentDataAccess, galleryAccessType);

		checkSecurityAccessType(galleryAccessType);
		return galleryAccessType;
	}

	/**
	 * Resolves whether the gallery is accessible
	 *
	 * @param aSessionUser Session user
	 * @param aGalleryEO Tested gallery
	 * @return the security access type
	 */
	private static BCnSecurityAccessType resolveGalleryAccessType(BCiSessionUser aSessionUser, BCcGalleryEO aGalleryEO) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (COMMUNITY_ADMINISTRATOR_USER_ROLE_SET.contains(userRole)) {
			return BCnSecurityAccessType.WRITABLE;
		}
		else if (COMMUNITY_READ_ONLY_USER_ROLE_SET.contains(userRole)) {
			return BCnSecurityAccessType.READ_ONLY;
		}
		else if (COMMUNITY_EDITOR_USER_ROLE_SET.contains(userRole)) {
			return BCnSecurityAccessType.WRITABLE;
		}
		else if (COMMUNITY_COMMON_USER_ROLE_SET.contains(userRole)) {
			if (!aGalleryEO.isVisible()) {
				return BCnSecurityAccessType.NONE;
			}
			return aGalleryEO.isActive() ? BCnSecurityAccessType.WRITABLE : BCnSecurityAccessType.READ_ONLY;
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}
	}

	/**
	 * Validates access to the given gallery media for the user
	 *
	 * @param aSessionUser Session user
	 * @param aGalleryMediaEO Tested gallery media
	 * @return the security access type
	 */
	public static BCnSecurityAccessType validateGalleryMediaAccess(BCiSessionUser aSessionUser, BCcGalleryMediaEO aGalleryMediaEO) {
		BCnSecurityAccessType galleryAccessType = validateGalleryAccess(aSessionUser, aGalleryMediaEO.getGallery());
		if (BCnSecurityAccessType.NONE.equals(galleryAccessType)) {
			return galleryAccessType;
		}

		BCnSecurityAccessType galleryMediaAccessType = resolveGalleryMediaAccessType(aSessionUser, aGalleryMediaEO);
		checkSecurityAccessType(galleryMediaAccessType);

		galleryMediaAccessType = resolveSecurityAccessType(galleryAccessType, galleryMediaAccessType);

		return galleryMediaAccessType;
	}

	/**
	 * Resolves whether the gallery media is accessible
	 *
	 * @param aSessionUser Session user
	 * @param aGalleryMediaEO Tested gallery media
	 * @return the security access type
	 */
	private static BCnSecurityAccessType resolveGalleryMediaAccessType(BCiSessionUser aSessionUser, BCcGalleryMediaEO aGalleryMediaEO) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (COMMUNITY_ADMINISTRATOR_USER_ROLE_SET.contains(userRole)) {
			return BCnSecurityAccessType.WRITABLE;
		}
		else if (COMMUNITY_READ_ONLY_USER_ROLE_SET.contains(userRole)) {
			return BCnSecurityAccessType.READ_ONLY;
		}
		else if (COMMUNITY_EDITOR_USER_ROLE_SET.contains(userRole)) {
			return BCnSecurityAccessType.WRITABLE;
		}
		else if (COMMUNITY_COMMON_USER_ROLE_SET.contains(userRole)) {
			if (!aGalleryMediaEO.isVisible()) {
				return BCnSecurityAccessType.NONE;
			}

			BCcMemberEO memberEO = aGalleryMediaEO.getMember();
			if (BCsObjectUtils.objectsEqual(memberEO.getUserId(), aSessionUser.getUserId())) {
				return BCnSecurityAccessType.WRITABLE;
			}
			return BCnSecurityAccessType.READ_ONLY;
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}
	}

	/**
	 * Resolves the filter for the Gallery "visibility" flag
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the filter the gallery "visibility" flag
	 */
	public static Boolean resolveGalleryIsVisibleFilter(BCiSessionUser aSessionUser, boolean aWriteableAccess) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (COMMUNITY_ADMINISTRATOR_USER_ROLE_SET.contains(userRole)) {
			return null;
		}
		else if (COMMUNITY_READ_ONLY_USER_ROLE_SET.contains(userRole)) {
			return null;
		}
		else if (COMMUNITY_EDITOR_USER_ROLE_SET.contains(userRole)) {
			return null;
		}
		else if (COMMUNITY_COMMON_USER_ROLE_SET.contains(userRole)) {
			return Boolean.TRUE;
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}
	}

	/**
	 * Resolves the filter for the gallery "activity" flag
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the filter the gallery "activity" flag
	 */
	public static Boolean resolveGalleryIsActiveFilter(BCiSessionUser aSessionUser, boolean aWriteableAccess) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (COMMUNITY_ADMINISTRATOR_USER_ROLE_SET.contains(userRole)) {
			return null;
		}
		else if (COMMUNITY_READ_ONLY_USER_ROLE_SET.contains(userRole)) {
			return aWriteableAccess ? Boolean.TRUE : null;
		}
		else if (COMMUNITY_EDITOR_USER_ROLE_SET.contains(userRole)) {
			return null;
		}
		else if (COMMUNITY_COMMON_USER_ROLE_SET.contains(userRole)) {
			return aWriteableAccess ? Boolean.TRUE : null;
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}
	}

	/**
	 * Resolve the final security access type from all given types
	 *
	 * @param aSecurityAccessTypes Array of security access types
	 * @return the final security access type
	 */
	private static BCnSecurityAccessType resolveSecurityAccessType(BCnSecurityAccessType... aSecurityAccessTypes) {
		if ((aSecurityAccessTypes == null) || (aSecurityAccessTypes.length == 0)) {
			return BCnSecurityAccessType.NONE;
		}

		BCnSecurityAccessType result = BCnSecurityAccessType.IGNORE;
		for (BCnSecurityAccessType securityAccessType : aSecurityAccessTypes) {
			if (securityAccessType.compareTo(result) < 0) {
				result = securityAccessType;
			}
		}

		return result;
	}

	/**
	 * Checks the security access type
	 *
	 * @param aSecurityAccessType the security access type
	 */
	private static void checkSecurityAccessType(BCnSecurityAccessType aSecurityAccessType) {
		if (BCnSecurityAccessType.IGNORE.equals(aSecurityAccessType)) {
			throw new IllegalStateException("Invalid evaluation of the security access type!");
		}
	}

}
