package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiPromoteActionTocDocumentReportItemOTO}
 * </p>
 * <p>
 * Description: Promote Action Toc Document Report Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 12.09.2022 9:12
 */
public interface BCiPromoteActionTocDocumentReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return category name
	 */
	String getCategoryName();

	/**
	 * @return formatted text
	 */
	String getFormattedText();

}
