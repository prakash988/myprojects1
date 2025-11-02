package com.bcpraha.prj.sdsc.bl.facade.community.member;

/**
 * <p>
 * Title: {@link BCcMemberExpectedExceptions}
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
 * @date 20. 10. 2016 22:12:32
 */
public class BCcMemberExpectedExceptions implements BCiMemberExpectedExceptions {

	private final Class<?> expectedMemberListViewException;
	private final Class<?> expectedLoggedInMemberListViewException;
	private final Class<?> expectedNewMemberListViewException;
	private final Class<?> expectedMemberViewException;
	private final Class<?> expectedMemberImageModificationException;
	private final Class<?> expectedMemberHobbyDescriptionModificationException;
	private final Class<?> expectedMemberSignatureModificationException;
	private final Class<?> expectedMemberEmailNotificationTypeModificationException;
	private final Class<?> expectedMemberContactListViewException;
	private final Class<?> expectedMemberContactRequestSendingException;
	private final Class<?> expectedMemberContactRequestAcceptingException;
	private final Class<?> expectedMemberContactRequestRefusingException;
	private final Class<?> expectedMemberContactDeletionException;
	private final Class<?> expectedMemberSearchResultViewException;
	private final Class<?> expectedModifyMemberListViewConfigurationException;

	/**
	 * Constructs {@link BCcMemberExpectedExceptions}
	 *
	 * @param aExpectedMemberListViewException member list view exception
	 * @param aExpectedLoggedInMemberListViewException "logged-in" member list view exception
	 * @param aExpectedNewMemberListViewException "new" member list view exception
	 * @param aExpectedMemberViewException member view exception
	 * @param aExpectedMemberImageModificationException member image modification exception
	 * @param aExpectedMemberHobbyDescriptionModificationException member hobby description
	 * 		modification exception
	 * @param aExpectedMemberSignatureModificationException member signature modification exception
	 * @param aExpectedMemberEmailNotificationTypeModificationException member email notification type
	 * 		modification exception
	 * @param aExpectedMemberContactListViewException
	 * @param aExpectedMemberContactRequestSendingException member contact request sending exception
	 * @param aExpectedMemberContactRequestAcceptingException member contact request accepting
	 * 		exception
	 * @param aExpectedMemberContactRequestRefusingException member contact request refusing exception
	 * @param aExpectedMemberContactDeletionException member contact deletion exception
	 * @param aExpectedMemberSearchResultViewException exception
	 * @param aExpectedModifyMemberListViewConfigurationException modify member list view configuration exception.
	 */
	public BCcMemberExpectedExceptions(
			Class<?> aExpectedMemberListViewException,
			Class<?> aExpectedLoggedInMemberListViewException,
			Class<?> aExpectedNewMemberListViewException,
			Class<?> aExpectedMemberViewException,
			Class<?> aExpectedMemberImageModificationException,
			Class<?> aExpectedMemberHobbyDescriptionModificationException,
			Class<?> aExpectedMemberSignatureModificationException,
			Class<?> aExpectedMemberEmailNotificationTypeModificationException,
			Class<?> aExpectedMemberContactListViewException,
			Class<?> aExpectedMemberContactRequestSendingException,
			Class<?> aExpectedMemberContactRequestAcceptingException,
			Class<?> aExpectedMemberContactRequestRefusingException,
			Class<?> aExpectedMemberContactDeletionException,
			Class<?> aExpectedMemberSearchResultViewException,
			Class<?> aExpectedModifyMemberListViewConfigurationException) {

		expectedMemberListViewException = aExpectedMemberListViewException;
		expectedLoggedInMemberListViewException = aExpectedLoggedInMemberListViewException;
		expectedNewMemberListViewException = aExpectedNewMemberListViewException;
		expectedMemberViewException = aExpectedMemberViewException;
		expectedMemberImageModificationException = aExpectedMemberImageModificationException;
		expectedMemberHobbyDescriptionModificationException = aExpectedMemberHobbyDescriptionModificationException;
		expectedMemberSignatureModificationException = aExpectedMemberSignatureModificationException;
		expectedMemberEmailNotificationTypeModificationException = aExpectedMemberEmailNotificationTypeModificationException;
		expectedMemberContactListViewException = aExpectedMemberContactListViewException;
		expectedMemberContactRequestSendingException = aExpectedMemberContactRequestSendingException;
		expectedMemberContactRequestAcceptingException = aExpectedMemberContactRequestAcceptingException;
		expectedMemberContactRequestRefusingException = aExpectedMemberContactRequestRefusingException;
		expectedMemberContactDeletionException = aExpectedMemberContactDeletionException;
		expectedMemberSearchResultViewException = aExpectedMemberSearchResultViewException;
		expectedModifyMemberListViewConfigurationException = aExpectedModifyMemberListViewConfigurationException;
	}

	/**
	 * Constructs {@link BCcMemberExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcMemberExpectedExceptions(Class<?> aExceptionClass) {

		expectedMemberListViewException = aExceptionClass;
		expectedLoggedInMemberListViewException = aExceptionClass;
		expectedNewMemberListViewException = aExceptionClass;
		expectedMemberViewException = aExceptionClass;
		expectedMemberImageModificationException = aExceptionClass;
		expectedMemberHobbyDescriptionModificationException = aExceptionClass;
		expectedMemberSignatureModificationException = aExceptionClass;
		expectedMemberEmailNotificationTypeModificationException = aExceptionClass;
		expectedMemberContactListViewException = aExceptionClass;
		expectedMemberContactRequestSendingException = aExceptionClass;
		expectedMemberContactRequestAcceptingException = aExceptionClass;
		expectedMemberContactRequestRefusingException = aExceptionClass;
		expectedMemberContactDeletionException = aExceptionClass;
		expectedMemberSearchResultViewException = aExceptionClass;
		expectedModifyMemberListViewConfigurationException = aExceptionClass;
	}

	@Override
	public Class<?> getExpectedMemberListViewException() {
		return expectedMemberListViewException;
	}

	@Override
	public Class<?> getExpectedLoggedInMemberListViewException() {
		return expectedLoggedInMemberListViewException;
	}

	@Override
	public Class<?> getExpectedNewMemberListViewException() {
		return expectedNewMemberListViewException;
	}

	@Override
	public Class<?> getExpectedMemberViewException() {
		return expectedMemberViewException;
	}

	@Override
	public Class<?> getExpectedMemberImageModificationException() {
		return expectedMemberImageModificationException;
	}

	@Override
	public Class<?> getExpectedMemberHobbyDescriptionModificationException() {
		return expectedMemberHobbyDescriptionModificationException;
	}

	@Override
	public Class<?> getExpectedMemberSignatureModificationException() {
		return expectedMemberSignatureModificationException;
	}

	@Override
	public Class<?> getExpectedMemberEmailNotificationTypeModificationException() {
		return expectedMemberEmailNotificationTypeModificationException;
	}

	/**
	 * @return the expectedMemberContactListViewException
	 */
	@Override
	public Class<?> getExpectedMemberContactListViewException() {
		return expectedMemberContactListViewException;
	}

	@Override
	public Class<?> getExpectedMemberContactRequestSendingException() {
		return expectedMemberContactRequestSendingException;
	}

	@Override
	public Class<?> getExpectedMemberContactRequestAcceptingException() {
		return expectedMemberContactRequestAcceptingException;
	}

	@Override
	public Class<?> getExpectedMemberContactRequestRefusingException() {
		return expectedMemberContactRequestRefusingException;
	}

	@Override
	public Class<?> getExpectedMemberContactDeletionException() {
		return expectedMemberContactDeletionException;
	}

	@Override
	public Class<?> getExpectedMemberSearchResultViewException() {
		return expectedMemberSearchResultViewException;
	}

	@Override
	public Class<?> getExpectedModifyMemberListViewConfigurationException() {
		return expectedModifyMemberListViewConfigurationException;
	}

}
