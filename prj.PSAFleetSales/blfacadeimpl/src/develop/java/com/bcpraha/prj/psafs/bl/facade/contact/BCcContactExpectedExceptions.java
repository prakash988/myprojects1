package com.bcpraha.prj.psafs.bl.facade.contact;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcContactExpectedExceptions}
 * </p>
 * <p>
 * Description: Contact expected exceptions implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 28. 11. 2013 15:34:31
 * @version $Rev$
 */
public class BCcContactExpectedExceptions extends BCcExpectedExceptions implements BCiContactExpectedExceptions {

	private final Class<?> contactOtherMandantLinkingExceptionClass;
	private final Class<?> viewPortletExceptionClass;
	private final Class<?> reportGenerationExceptionClass;
	private final Class<?> kamReportGenerationExceptionClass;

	/**
	 * Constructs {@link BCcContactExpectedExceptions}
	 * 
	 * @param aExceptionClass expected contact other mandant linking exception
	 */
	public BCcContactExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		// CSOFF: ALL
		this.kamReportGenerationExceptionClass = this.reportGenerationExceptionClass = this.viewPortletExceptionClass = this.contactOtherMandantLinkingExceptionClass = aExceptionClass;
		// CSON: ALL
	}

	/**
	 * Constructs {@link BCcContactExpectedExceptions}
	 * 
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aContactOtherMandantLinkingExceptionClass expected contact other mandant linking
	 *        exception
	 * @param aViewPortletExceptionClass expected view portlet exception
	 * @param aReportGenerationExceptionClass expected report generation exception
	 * @param aKamReportGenerationExceptionClass expected report generation exception
	 */
	public BCcContactExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aContactOtherMandantLinkingExceptionClass,
			Class<?> aViewPortletExceptionClass,
			Class<?> aReportGenerationExceptionClass,
			Class<?> aKamReportGenerationExceptionClass) {

		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		this.contactOtherMandantLinkingExceptionClass = aContactOtherMandantLinkingExceptionClass;
		this.viewPortletExceptionClass = aViewPortletExceptionClass;
		this.reportGenerationExceptionClass = aReportGenerationExceptionClass;
		this.kamReportGenerationExceptionClass = aKamReportGenerationExceptionClass;
	}

	@Override
	public Class<?> getExpectedContactOtherMandantLinkingException() {
		return this.contactOtherMandantLinkingExceptionClass;
	}

	@Override
	public Class<?> getExpectedViewPortletException() {
		return this.viewPortletExceptionClass;
	}

	@Override
	public Class<?> getExpectedReportGenerationException() {
		return this.reportGenerationExceptionClass;
	}

	@Override
	public Class<?> getExpectedKamReportGenerationException() {
		return this.kamReportGenerationExceptionClass;
	}

}
