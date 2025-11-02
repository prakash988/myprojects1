package com.bcpraha.prj.sdsc.bl.facade.competition;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCiCompetitionOverviewOTO;

/**
 * <p>
 * Title: {@link BCiCompetitionFacade}
 * </p>
 * <p>
 * Description: Competition facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.12.2018 13:32
 */
@Validated
public interface BCiCompetitionFacade {

	/**
	 * Modifies the view configuration
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @param aViewConfigurationOTO view configuration
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifyCompetitionIntroductionViewConfiguration(
			@NotNull BCcDataId aCompetitionId,
			@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);

	/**
	 * Modifies the view configuration
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @param aViewConfigurationOTO view configuration
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifyCompetitionInformationViewConfiguration(
			@NotNull BCcDataId aCompetitionId,
			@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);

	/**
	 * Modifies the view configuration
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @param aViewConfigurationOTO view configuration
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifyCompetitionRulesViewConfiguration(
			@NotNull BCcDataId aCompetitionId,
			@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);


	/**
	 * Gets competition overview
	 *
	 * @param aCompetitionOverviewId the identifier of the competition
	 * @return competition overview
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCompetitionOverviewOTO getCompetitionOverview(@NotNull BCcDataId aCompetitionOverviewId);

	/**
	 * Gets list of available salesmen
	 *
	 * @param aSearchPattern search pattern
	 * @return list of available salesman
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSalesmanList(String aSearchPattern);

	/**
	 * Gets available salesman group definitions
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @return available salesman group definition list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSalesmanGroupDefinitionList(@NotNull BCcDataId aCompetitionId);

}
