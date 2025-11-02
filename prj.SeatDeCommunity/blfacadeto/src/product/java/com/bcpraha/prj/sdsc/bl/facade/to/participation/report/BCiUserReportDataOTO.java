package com.bcpraha.prj.sdsc.bl.facade.to.participation.report;

import java.util.List;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiUserReportDataOTO}
 * </p>
 * <p>
 * Description: User report Data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.02.2019 10:47
 */
public interface BCiUserReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return competition list
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> getCompetitionList();

	/**
	 * @return report item list
	 */
	List<BCiUserReportItemOTO> getReportItemList();

}
