package com.bcpraha.prj.sdsc.bl.facade.competition;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnCompetitionSaleRegistrationGridViewType;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.sales.BCiCompetitionSaleRegistrationBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationStatisticsOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSalesRatingOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSaleRatingCarBrandFilter;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingFilterType;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingType;

/**
 * <p>
 * Title: {@link BCiSalesFacade}
 * </p>
 * <p>
 * Description: Sales facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2019 11:29
 */
@Validated
public interface BCiSalesFacade {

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
	BCiViewConfigurationOTO modifyCompetitionSalesRatingViewConfiguration(
			@NotNull BCcDataId aCompetitionId,
			@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);

	/**
	 * Gets sales rating overview
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @param aSalesmanGroupDefinitionId the identifier of the salesman grouped definition
	 * @param aDistrictId the identifier of the district
	 * @param aRegionId the identifier of teh region
	 * @param aSalesRatingType the sales rating type
	 * @param aSalesRatingFilterType sales rating filter type
	 * @param aSaleRatingCarBrandFilter car brand
	 * @return sales rating overview
	 * @throws IllegalArgumentException illegal arguments.
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSalesRatingOverviewOTO getSalesRatingOverview(
			@NotNull BCcDataId aCompetitionId,
			BCcDataId aSalesmanGroupDefinitionId,
			BCcDataId aDistrictId,
			BCcDataId aRegionId,
			BCnSalesRatingType aSalesRatingType,
			BCnSalesRatingFilterType aSalesRatingFilterType,
			BCnSaleRatingCarBrandFilter aSaleRatingCarBrandFilter);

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
	BCiViewConfigurationOTO modifyCompetitionSaleRegistrationListViewConfiguration(
			@NotNull BCcDataId aCompetitionId,
			@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);

	/**
	 * Gets salesman sale registration browse view
	 *
	 * @param aCompetitionId Identifier of the competition
	 * @param aDataFilter data filter
	 * @return browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCompetitionSaleRegistrationBrowseViewOTO getSaleRegistrationBrowseView(
			@NotNull BCcDataId aCompetitionId,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify grid configuration according to given view type.
	 *
	 * @param aCompetitionId Identifier of the competition
	 * @param aViewType wave view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifySaleRegistrationGridConfiguration(
			@NotNull BCcDataId aCompetitionId,
			@NotNull BCnCompetitionSaleRegistrationGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aCompetitionId Identifier of the competition
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getSaleRegistrationBrowseExportAsyncProcess(
			@NotNull BCcDataId aCompetitionId,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets sale registration statistics
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @param aSaleRegistrationId the identifier of the sale registration
	 * @return sale registration statistics
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSaleRegistrationStatisticsOTO getSaleRegistrationStatistics(
			@NotNull BCcDataId aCompetitionId,
			@NotNull BCcDataId aSaleRegistrationId);

	/* Reports */

	/**
	 * Generates the invalid sale registration report
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @return process identifier.
	 */
	@NotNull
	String getInvalidSaleRegistrationReportAsyncProcess(@NotNull BCcDataId aCompetitionId);

}
