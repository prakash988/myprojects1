package com.bcpraha.prj.sdsc.bl.common.to.community.statistics;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCiCommunityStatisticsNotificationMailDataOTO}
 * </p>
 * <p>
 * Description: Community statistics notification mail data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 27. 1. 2017 13:49:52
 */
public interface BCiCommunityStatisticsNotificationMailDataOTO extends BCiOutputDataObject {

	/**
	 * @return start date
	 */
	Date getStartDate();

	/**
	 * @return end date
	 */
	Date getEndDate();

	/**
	 * @return the report
	 */
	BCiDocumentOTO getReport();

}
