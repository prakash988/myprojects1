package com.bcpraha.prj.sdsc.bl.facade.competition;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnDistrictRankingGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnRegionRankingGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnSalesmanRankingGridViewType;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiDistrictRankingBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiRankingListDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiRegionRankingBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiSalesmanRankingBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCiRankingFacade}
 * </p>
 * <p>
 * Description: Ranking facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.12.2018 12:35
 */

@Validated
public interface BCiRankingFacade {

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
	BCiViewConfigurationOTO modifyCompetitionRankingListViewConfiguration(
			@NotNull BCcDataId aCompetitionId,
			@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);

	/**
	 * Gets ranking list data
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @return ranking list data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiRankingListDataOTO getRankingListData(@NotNull BCcDataId aCompetitionId);


	/* Salesman ranking browse view */

	/**
	 * Gets salesman ranking browse view
	 *
	 * @param aCompetitionId Identifier of the competition
	 * @param aSalesmanGroupDefinitionId Identifier of the salesman group definition
	 * @param aDataFilter data filter
	 * @return slot machine period browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSalesmanRankingBrowseViewOTO getSalesmanRankingBrowseView(
			@NotNull BCcDataId aCompetitionId,
			@NotNull BCcDataId aSalesmanGroupDefinitionId,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify slot machine period grid configuration according to given view type.
	 *
	 * @param aCompetitionId Identifier of the competition
	 * @param aViewType wave view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifySalesmanRankingGridConfiguration(
			@NotNull BCcDataId aCompetitionId,
			@NotNull BCnSalesmanRankingGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aCompetitionId Identifier of the competition
	 * @param aSalesmanGroupDefinitionId Identifier of the salesman group definition
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getSalesmanRankingBrowseExportAsyncProcess(
			@NotNull BCcDataId aCompetitionId,
			@NotNull BCcDataId aSalesmanGroupDefinitionId,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/* District ranking browse view */

	/**
	 * Gets district ranking browse view
	 *
	 * @param aCompetitionId Identifier of the competition
	 * @param aSalesmanGroupDefinitionId Identifier of the salesman group definition
	 * @param aDataFilter data filter
	 * @return slot machine period browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiDistrictRankingBrowseViewOTO getDistrictRankingBrowseView(
			@NotNull BCcDataId aCompetitionId,
			@NotNull BCcDataId aSalesmanGroupDefinitionId,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify slot machine period grid configuration according to given view type.
	 *
	 * @param aCompetitionId Identifier of the competition
	 * @param aViewType wave view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyDistrictRankingGridConfiguration(
			@NotNull BCcDataId aCompetitionId,
			@NotNull BCnDistrictRankingGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aCompetitionId Identifier of the competition
	 * @param aSalesmanGroupDefinitionId Identifier of the salesman group definition
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getDistrictRankingBrowseExportAsyncProcess(
			@NotNull BCcDataId aCompetitionId,
			@NotNull BCcDataId aSalesmanGroupDefinitionId,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/* Region ranking browse view */

	/**
	 * Gets region ranking browse view
	 *
	 * @param aCompetitionId Identifier of the competition
	 * @param aSalesmanGroupDefinitionId Identifier of the salesman group definition
	 * @param aDataFilter data filter
	 * @return slot machine period browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiRegionRankingBrowseViewOTO getRegionRankingBrowseView(
			@NotNull BCcDataId aCompetitionId,
			@NotNull BCcDataId aSalesmanGroupDefinitionId,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify slot machine period grid configuration according to given view type.
	 *
	 * @param aCompetitionId Identifier of the competition
	 * @param aViewType wave view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyRegionRankingGridConfiguration(
			@NotNull BCcDataId aCompetitionId,
			@NotNull BCnRegionRankingGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aCompetitionId Identifier of the competition
	 * @param aSalesmanGroupDefinitionId Identifier of the salesman group definition
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getRegionRankingBrowseExportAsyncProcess(
			@NotNull BCcDataId aCompetitionId,
			@NotNull BCcDataId aSalesmanGroupDefinitionId,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/* Reports */

	/**
	 * Generates the salesman ranking list report
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @return process identifier.
	 */
	@NotNull
	String getSalesmanRankingListReportAsyncProcess(@NotNull BCcDataId aCompetitionId);

}
