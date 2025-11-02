package com.bcpraha.prj.sdbp.bl.facade.admin.customer;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryStructureExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer category structure expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 8/24/2023 12:58 PM
 */
public class BCcCustomerCategoryStructureExpectedExceptions extends BCcExpectedExceptions
		implements BCiCustomerCategoryStructureExpectedExceptions {

	private final Class<?> expectedCustomerCategoryStructureCopyingException;
	private final Class<?> expectedCustomerCategoryStructureMemberViewDetailExceptionClass;
	private final Class<?> expectedCustomerCategoryStructureMemberCreationExceptionClass;
	private final Class<?> expectedCustomerCategoryStructureMemberModificationExceptionClass;
	private final Class<?> expectedCustomerCategoryStructureMemberDeletionExceptionClass;
	private final Class<?> expectedAvailableParentCustomerCategoryListException;
	private final Class<?> expectedOrderCustomerCategoryStructureMembersException;

	/**
	 * Constructs {@link BCcCustomerCategoryStructureExpectedExceptions}
	 *
	 * @param aExceptionClass exception class to set all exceptions to
	 */
	public BCcCustomerCategoryStructureExpectedExceptions(
			Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedCustomerCategoryStructureCopyingException =
				expectedCustomerCategoryStructureMemberViewDetailExceptionClass =
						expectedCustomerCategoryStructureMemberCreationExceptionClass =
								expectedCustomerCategoryStructureMemberModificationExceptionClass =
										expectedCustomerCategoryStructureMemberDeletionExceptionClass =
												expectedAvailableParentCustomerCategoryListException =
														expectedOrderCustomerCategoryStructureMembersException =
																aExceptionClass;
	}

	/**
	 * Constructs {@link BCcCustomerCategoryStructureExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass browse view exception class
	 * @param aBrowseExportExceptionClass browse export exception class
	 * @param aViewDetailExceptionClass view detail exception class
	 * @param aCreationExceptionClass creation exception class
	 * @param aModificationExceptionClass modification exception class
	 * @param aDeletionExceptionClass deletion exception class
	 * @param aExpectedCustomerCategoryStructureMemberViewDetailExceptionClass expected member view detail exception class
	 * @param aExpectedCustomerCategoryStructureMemberCreationExceptionClass expected member creation exception class
	 * @param aExpectedCustomerCategoryStructureMemberModificationExceptionClass expected member modification exception class
	 * @param aExpectedCustomerCategoryStructureMemberDeletionExceptionClass expected member deletion exception class
	 * @param aExpectedAvailableParentCustomerCategoryListException expected available parent customer category list exception
	 * @param aExpectedOrderCustomerCategoryStructureMembersException expected order customer category structure members exception
	 */
	public BCcCustomerCategoryStructureExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedCustomerCategoryStructureCopyingException,
			Class<?> aExpectedCustomerCategoryStructureMemberViewDetailExceptionClass,
			Class<?> aExpectedCustomerCategoryStructureMemberCreationExceptionClass,
			Class<?> aExpectedCustomerCategoryStructureMemberModificationExceptionClass,
			Class<?> aExpectedCustomerCategoryStructureMemberDeletionExceptionClass,
			Class<?> aExpectedAvailableParentCustomerCategoryListException,
			Class<?> aExpectedOrderCustomerCategoryStructureMembersException
	) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedCustomerCategoryStructureCopyingException = aExpectedCustomerCategoryStructureCopyingException;
		expectedCustomerCategoryStructureMemberViewDetailExceptionClass = aExpectedCustomerCategoryStructureMemberViewDetailExceptionClass;
		expectedCustomerCategoryStructureMemberCreationExceptionClass = aExpectedCustomerCategoryStructureMemberCreationExceptionClass;
		expectedCustomerCategoryStructureMemberModificationExceptionClass = aExpectedCustomerCategoryStructureMemberModificationExceptionClass;
		expectedCustomerCategoryStructureMemberDeletionExceptionClass = aExpectedCustomerCategoryStructureMemberDeletionExceptionClass;
		expectedAvailableParentCustomerCategoryListException = aExpectedAvailableParentCustomerCategoryListException;
		expectedOrderCustomerCategoryStructureMembersException = aExpectedOrderCustomerCategoryStructureMembersException;
	}

	@Override
	public Class<?> getExpectedCustomerCategoryStructureCopyingException() {
		return expectedCustomerCategoryStructureCopyingException;
	}

	@Override
	public Class<?> getExpectedMemberViewDetailException() {
		return expectedCustomerCategoryStructureMemberViewDetailExceptionClass;
	}

	@Override
	public Class<?> getExpectedMemberCreationException() {
		return expectedCustomerCategoryStructureMemberCreationExceptionClass;
	}

	@Override
	public Class<?> getExpectedMemberModificationException() {
		return expectedCustomerCategoryStructureMemberModificationExceptionClass;
	}

	@Override
	public Class<?> getExpectedMemberDeletionException() {
		return expectedCustomerCategoryStructureMemberDeletionExceptionClass;
	}

	@Override
	public Class<?> getExpectedAvailableParentCustomerCategoryListException() {
		return expectedAvailableParentCustomerCategoryListException;
	}

	@Override
	public Class<?> getExpectedOrderCustomerCategoryStructureMembersException() {
		return expectedOrderCustomerCategoryStructureMembersException;
	}
}
