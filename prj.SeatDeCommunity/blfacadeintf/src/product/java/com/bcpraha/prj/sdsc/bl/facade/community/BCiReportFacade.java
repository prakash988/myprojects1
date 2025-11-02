package com.bcpraha.prj.sdsc.bl.facade.community;

import java.util.Date;

import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiReportFacade}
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
 * @date 16.10.2017 15:28
 */
@Validated
public interface BCiReportFacade {

	/**
	 * Gets community statistics report
	 *
	 * @param aDepartmentId
	 * @param aStartDate start date
	 * @param aEndDate end date
	 * @return community statistics report
	 */
	@NotNull
	BCcDataId getCommunityStatisticsReport(BCcDataId aDepartmentId, Date aStartDate, Date aEndDate);

}
