package com.bcpraha.prj.hdsm.bl.facade.reportarchiv;

import com.bcpraha.prj.hdsm.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCcReportArchivFacadeTestParameter}
 * </p>
 * <p>
 * Description: Report Archiv Facade Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/29/2019 9:28 AM
 */
public class BCcReportArchivFacadeTestParameter extends BCcCommonTestParameter implements BCiReportArchivFacadeTestParameter {

	/**
	 * Report Archiv Benutzer Test Parameter
	 */
	private final BCiReportArchivBenutzerTestParameter reportArchivBenutzerTestParameter;

	/**
	 * Get expected report archiv count
	 */
	private final int expectedReportArchivCount;

	/**
	 * Get expected report type count
	 */
	private final int expectedReportTypCount;

	/**
	 * Expected report archiv portlet data count
	 */
	private final int expectedReportArchivPortletDataCount;

	private final Long idReportArchiv;

	/**
	 * Constructor
	 *
	 * @param aIdReportArchiv id report archiv
	 * @param aBenutzerTestParameter benutzer test parameter
	 * @param aReportArchivBenutzerTestParameter {@link BCiReportArchivBenutzerTestParameter}
	 * @param aExpectedReportArchivCount expected report archive item count
	 * @param aExpectedReportTypCount expected report typ count
	 * @param aExpectedReportArchivPortletDataCount expected report archiv portlet data count
	 */
	public BCcReportArchivFacadeTestParameter(
			Long aIdReportArchiv,
			BCiBenutzerTestParameter aBenutzerTestParameter,
			BCiReportArchivBenutzerTestParameter aReportArchivBenutzerTestParameter,
			int aExpectedReportArchivCount, int aExpectedReportTypCount, int aExpectedReportArchivPortletDataCount) {
		super(aBenutzerTestParameter);
		idReportArchiv = aIdReportArchiv;
		reportArchivBenutzerTestParameter = aReportArchivBenutzerTestParameter;
		expectedReportArchivCount = aExpectedReportArchivCount;
		expectedReportTypCount = aExpectedReportTypCount;
		expectedReportArchivPortletDataCount = aExpectedReportArchivPortletDataCount;
	}

	/**
	 * Gets Report archiv test parameter
	 *
	 * @return BCiReportArchivBenutzerTestParameter
	 */
	@Override
	public BCiReportArchivBenutzerTestParameter getReportArchivBenutzerTestParameter() {
		return reportArchivBenutzerTestParameter;
	}

	/**
	 * @return count of report archive
	 */
	@Override
	public int getExpectedReportArchivCount() {
		return expectedReportArchivCount;
	}

	/**
	 * @return expected report typ count
	 */
	@Override
	public int getExpectedReportTypCount() {
		return expectedReportTypCount;
	}

	/**
	 * @return expected report archiv portlet data count
	 */
	@Override
	public int getExpectedReportArchivPortletDataCount() {
		return expectedReportArchivPortletDataCount;
	}

	/**
	 * @return id report archiv
	 */
	@Override
	public Long getIdReportArchiv() {
		return idReportArchiv;
	}
}
