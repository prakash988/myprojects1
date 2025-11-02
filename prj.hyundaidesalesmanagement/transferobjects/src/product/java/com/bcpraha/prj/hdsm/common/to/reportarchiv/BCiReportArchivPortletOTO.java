package com.bcpraha.prj.hdsm.common.to.reportarchiv;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiReportArchivPortletOTO}
 * </p>
 * <p>
 * Description: Report archiv portlet OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/23/2019 3:07 PM
 */
@PlTO
@BlTO
public interface BCiReportArchivPortletOTO extends BCiOutputDataObject {

	/**
	 * @return List of BCiReportArchivPortletItemOTO
	 */
	List<BCiReportArchivPortletItemOTO> getReportTypesPortletData();
}
