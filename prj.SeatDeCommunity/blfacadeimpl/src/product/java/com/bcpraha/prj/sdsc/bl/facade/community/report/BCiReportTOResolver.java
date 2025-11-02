package com.bcpraha.prj.sdsc.bl.facade.community.report;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.facade.to.community.report.BCiCommunityStatisticsReportDataOTO;

/**
 * <p>
 * Title: {@link BCiReportTOResolver}
 * </p>
 * <p>
 * Description: Report TO Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.10.2017 15:43
 */
public interface BCiReportTOResolver {

	/**
	 * Resolve community statistics report data
	 *
	 * @param aDepartmentId department id
	 * @param aStartDate start date
	 * @param aEndDate end date
	 * @return community statistics report data
	 */
	BCiCommunityStatisticsReportDataOTO resolveCommunityStatisticsReportData(
			BCcDataId aDepartmentId,
			Date aStartDate,
			Date aEndDate);
}
