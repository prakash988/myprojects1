package com.bcpraha.prj.sdsc.bl.facade.community;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.community.report.BCiCommunityStatisticsReportService;
import com.bcpraha.prj.sdsc.bl.facade.community.report.BCiReportTOResolver;

/**
 * <p>
 * Title: {@link BCcReportFacade}
 * </p>
 * <p>
 * Description: Report facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.10.2017 15:35
 */
@Service
public class BCcReportFacade extends BCcCommonFacade implements BCiReportFacade {

	@Autowired
	private BCiCommunityStatisticsReportService communityStatisticsReportService;

	@Autowired
	private BCiReportTOResolver reportTOResolver;

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.REPORT_SECURITY_ACTION.GENERATE_COMMUNITY_STATISTICS_REPORT)
	public BCcDataId getCommunityStatisticsReport(BCcDataId aDepartmentId, Date aStartDate, Date aEndDate) {
		BCcDataId dataId = getDataReportExecutor().generateReport(
				communityStatisticsReportService,
				null,
				() -> reportTOResolver.resolveCommunityStatisticsReportData(
						aDepartmentId,
						aStartDate,
						aEndDate));
		return dataId;
	}

}
