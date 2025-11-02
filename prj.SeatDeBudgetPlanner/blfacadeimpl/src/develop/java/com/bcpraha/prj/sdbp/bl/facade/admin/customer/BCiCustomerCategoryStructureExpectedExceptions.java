package com.bcpraha.prj.sdbp.bl.facade.admin.customer;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiCustomerCategoryStructureExpectedExceptions}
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
 * @date 8/24/2023 12:54 PM
 */
public interface BCiCustomerCategoryStructureExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * Gets expected copying exception
	 *
	 * @return expected copying exception
	 */
	Class<?> getExpectedCustomerCategoryStructureCopyingException();

	/**
	 * Gets expected member view detail exception
	 *
	 * @return expected member view detail exception
	 */
	Class<?> getExpectedMemberViewDetailException();

	/**
	 * Gets expected member creation exception
	 *
	 * @return expected member creation exception
	 */
	Class<?> getExpectedMemberCreationException();

	/**
	 * Gets expected member modification exception
	 *
	 * @return expected member modification exception
	 */
	Class<?> getExpectedMemberModificationException();

	/**
	 * Gets expected member modification exception
	 *
	 * @return expected member modification exception
	 */
	Class<?> getExpectedMemberDeletionException();

	/**
	 * Gets expected available parent customer category list exception
	 *
	 * @return expected available parent customer category list exception
	 */
	Class<?> getExpectedAvailableParentCustomerCategoryListException();

	/**
	 * Gets expected order customer category structure members exception
	 *
	 * @return expected order customer category structure members exception
	 */
	Class<?> getExpectedOrderCustomerCategoryStructureMembersException();
}
