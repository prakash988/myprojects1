package com.bcpraha.prj.sdsc.bl.facade.community.member;

/**
 * <p>
 * Title: {@link BCiMemberExpectedExceptions}
 * </p>
 * <p>
 * Description: Member expected exceptions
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
 * @date 20. 10. 2016 22:10:13
 */
public interface BCiMemberExpectedExceptions {

	/**
	 * @return expected exception for member list view
	 */
	Class<?> getExpectedMemberListViewException();

	/**
	 * @return expected exception for "logged-in" member list view
	 */
	Class<?> getExpectedLoggedInMemberListViewException();

	/**
	 * @return expected exception for "new" member list view
	 */
	Class<?> getExpectedNewMemberListViewException();

	/**
	 * @return expected exception for member view
	 */
	Class<?> getExpectedMemberViewException();

	/**
	 * @return expected exception for member image modification
	 */
	Class<?> getExpectedMemberImageModificationException();

	/**
	 * @return expected exception for member hobby description modification
	 */
	Class<?> getExpectedMemberHobbyDescriptionModificationException();

	/**
	 * @return expected exception for member signature modification
	 */
	Class<?> getExpectedMemberSignatureModificationException();

	/**
	 * @return expected exception for member email notification type modification
	 */
	Class<?> getExpectedMemberEmailNotificationTypeModificationException();

	/**
	 * @return expected exception for member contact list view
	 */
	Class<?> getExpectedMemberContactListViewException();

	/**
	 * @return expected exception for member contact request sending
	 */
	Class<?> getExpectedMemberContactRequestSendingException();

	/**
	 * @return expected exception for member contact request accepting
	 */
	Class<?> getExpectedMemberContactRequestAcceptingException();

	/**
	 * @return expected exception for member contact request refusing
	 */
	Class<?> getExpectedMemberContactRequestRefusingException();

	/**
	 * @return expected exception for member contact deletion
	 */
	Class<?> getExpectedMemberContactDeletionException();

	/**
	 * @return expected exception for member search result view
	 */
	Class<?> getExpectedMemberSearchResultViewException();

	/**
	 * @return expected exception for modify member list view configuration
	 */
	Class<?> getExpectedModifyMemberListViewConfigurationException();
}
