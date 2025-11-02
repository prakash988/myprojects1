package com.bcpraha.prj.sdbp.bl.facade.admin;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.lib.customer.common.quartz.bl.facade.to.job.BCiQuartzJobBrowseViewOTO;
import com.bcpraha.lib.customer.common.quartz.bl.facade.to.job.BCiQuartzJobDetailOTO;
import com.bcpraha.lib.customer.common.quartz.bl.facade.to.job.BCiQuartzJobITO;

/**
 * <p>
 * Title: {@link BCiAdminFacade}
 * </p>
 * <p>
 * Description: Admin facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 8. 12. 2016 13:18:51
 */
@Validated
public interface BCiAdminFacade {

	/* Quartz jobs */

	/**
	 * Gets quartz job browse view
	 *
	 * @return quartz job browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiQuartzJobBrowseViewOTO getQuartzJobBrowseView();

	/**
	 * Gets quartz job detail
	 *
	 * @param aQuartzJobId the identifier of the job
	 * @return job detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiQuartzJobDetailOTO getQuartzJobDetail(@NotNull BCcDataId aQuartzJobId);

	/**
	 * Modifies quartz job
	 *
	 * @param aQuartzJobITO quartz job ITO
	 */
	void modifyQuartJob(@NotNull @Valid @ValidTO BCiQuartzJobITO aQuartzJobITO);

	/**
	 * Executes quartz job
	 *
	 * @param aQuartzJobId the identifier of the job
	 */
	void executeQuartJob(@NotNull BCcDataId aQuartzJobId);

}
