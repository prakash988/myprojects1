package com.bcpraha.prj.hdsm.common.to.reportarchiv;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiReportArchivPortletItemOTO}
 * </p>
 * <p>
 * Description: Report Archiv Portlet
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/29/2019 10:35 AM
 */
@PlTO
public interface BCiReportArchivPortletItemOTO extends BCiOutputDataObject {

	/**
	 * @return ID report archiv
	 */
	Long getIdReportArchiv();

	/**
	 * @return report typ name
	 */
	String getReportTypName();

	/**
	 * @return erstellt datum
	 */
	Date getErstelltDatum();
}
