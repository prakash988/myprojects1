package com.bcpraha.prj.hdsm.bl.facade.system;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.lib.customers.common.quartz.bl.facade.to.job.BCiQuartzJobBrowseViewOTO;
import com.bcpraha.lib.customers.common.quartz.bl.facade.to.job.BCiQuartzJobDetailOTO;
import com.bcpraha.lib.customers.common.quartz.bl.facade.to.job.BCiQuartzJobITO;
import com.bcpraha.prj.hdsm.common.to.system.BCiDatenverarbeitungDatenstandOTO;

/**
 * <p>
 * Title: {@link BCiSystemFacade}
 * </p>
 * <p>
 * Description: System facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 715 $
 * @date 7.2.2013 16:19:18
 */
@Validated
public interface BCiSystemFacade {

	/**
	 * Confirms that the user has read the system message
	 *
	 * @param aSystemMessageId Identifier of the system message
	 */
	void confirmSystemMessage(@NotNull Long aSystemMessageId);

	/**
	 * Get Datenverarbeitung Datenstand for IMPORT_DWH_DATEN
	 *
	 * @return return Datenstand
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	BCiDatenverarbeitungDatenstandOTO getDatenstand();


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
