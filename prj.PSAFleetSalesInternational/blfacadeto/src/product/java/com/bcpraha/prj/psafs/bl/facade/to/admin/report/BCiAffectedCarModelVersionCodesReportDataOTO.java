package com.bcpraha.prj.psafs.bl.facade.to.admin.report;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiAffectedCarModelVersionCodesReportDataOTO}
 * </p>
 * <p>
 * Description: Affected lcdv codes report data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.08.2018 13:48
 */
public interface BCiAffectedCarModelVersionCodesReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return report item list
	 */
	List<BCiAffectedCarModelVersionCodesReportItemOTO> getReportItemList();

}
