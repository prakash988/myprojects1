package com.bcpraha.prj.hdsm.bl.facade.reportarchiv;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiReportArchivFacadeTestParameter}
 * </p>
 * <p>
 * Description: Report archiv test parameter interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/29/2019 10:08 AM
 */
public interface BCiReportArchivFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * Gets Report archiv test parameter
	 *
	 * @return BCiReportArchivBenutzerTestParameter
	 */
	BCiReportArchivBenutzerTestParameter getReportArchivBenutzerTestParameter();

	/**
	 * @return count of report archive
	 */
	int getExpectedReportArchivCount();

	/**
	 * @return expected report typ count
	 */
	int getExpectedReportTypCount();

	/**
	 * @return expected report archiv portlet data count
	 */
	int getExpectedReportArchivPortletDataCount();

	/**
	 * @return id report archiv
	 */
	Long getIdReportArchiv();
}
