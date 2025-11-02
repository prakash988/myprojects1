package com.bcpraha.prj.sdsc.bl.facade.competition;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCiTrophyBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCiTrophyOverviewOTO;

/**
 * <p>
 * Title: {@link BCiTrophyFacade}
 * </p>
 * <p>
 * Description: Trophy facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/28/2019 9:24 AM
 */

@Validated
public interface BCiTrophyFacade {

	/**
	 * Modifies the view configuration
	 *
	 * @param aTrophyStepId the identifier of the trophy step
	 * @param aViewConfigurationOTO view configuration
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifyTrophiesViewConfiguration(
			BCcDataId aTrophyStepId, @NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);

	/**
	 * @param aTrophyShelfSize trophy shelf size
	 * @return trophy overview OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiTrophyOverviewOTO getTrophyOverview(Integer aTrophyShelfSize);

	/**
	 * Gets the salesman trophy browse view
	 *
	 * @param aTrophyStepId the identifier of the trophy step
	 * @param aActive active
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @return the gallery browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiTrophyBrowseViewOTO getTrophyBrowseView(
			BCcDataId aTrophyStepId,
			boolean aActive,
			Integer aStartIndex,
			Integer aRecordCount);

}
