package com.bcpraha.prj.psafs.bl.facade.car;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCarExpectedExceptions}
 * </p>
 * <p>
 * Description: Car expected exceptions implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 3. 3. 2014 13:46:16
 * @version $Rev$
 */
public class BCcCarExpectedExceptions extends BCcExpectedExceptions implements BCiCarExpectedExceptions {

	private final Class<?> viewPortletExceptionClass;
	private final Class<?> carBonusApplicationReportGenerationExceptionClass;

	/**
	 * Constructs {@link BCcCarExpectedExceptions}
	 * 
	 * @param aBrowseViewExceptionClass ...
	 * @param aBrowseExportExceptionClass ...
	 * @param aViewDetailExceptionClass ...
	 * @param aCreationExceptionClass ...
	 * @param aModificationExceptionClass ...
	 * @param aDeletionExceptionClass ...
	 * @param aViewPortletExceptionClass ...
	 * @param aCarBonusApplicationReportGenerationExceptionClass ...
	 */
	public BCcCarExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aViewPortletExceptionClass,
			Class<?> aCarBonusApplicationReportGenerationExceptionClass) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);

		this.viewPortletExceptionClass = aViewPortletExceptionClass;
		this.carBonusApplicationReportGenerationExceptionClass = aCarBonusApplicationReportGenerationExceptionClass;
	}

	/**
	 * Constructs {@link BCcCarExpectedExceptions}
	 * 
	 * @param aExceptionClass ...
	 */
	public BCcCarExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		this.carBonusApplicationReportGenerationExceptionClass = aExceptionClass;
		this.viewPortletExceptionClass = aExceptionClass;
	}

	@Override
	public Class<?> getExpectedViewPortletException() {
		return viewPortletExceptionClass;
	}

	@Override
	public Class<?> getExpectedCarBonusApplicationReportGenerationException() {
		return this.carBonusApplicationReportGenerationExceptionClass;
	}
}
