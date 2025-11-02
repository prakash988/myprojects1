package com.bcpraha.prj.psafs.bl.facade.admin.carbrand;

/**
 * <p>
 * Title: {@link BCiExternalCarBrandExpectedExceptions}
 * </p>
 * <p>
 * Description: External Car brand expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 26-10-2023 08:27
 */
public interface BCiExternalCarBrandExpectedExceptions {

	/**
	 * Expected exception for get external car brand data
	 *
	 * @return expected  external car brand data exception
	 */
	Class<?> getExpectedExternalCarBrandDataViewingException();

	/**
	 * Expected exception for modification of external car brand data
	 *
	 * @return expected  external car brand data modification exception
	 */
	Class<?> getExpectedExternalCarBrandDataModificationException();
}
