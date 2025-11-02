package com.bcpraha.prj.sdsc.bl.facade.sales;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnSaleRegistrationGridViewType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationFilterType;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationActionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationCreationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationCreationResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationForceValidationDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationForceValidationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationITO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationSearchResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationStatisticsOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSalesRatingOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSaleRatingCarBrandFilter;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingFilterType;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingType;

/**
 * <p>
 * Title: {@link BCiSaleRegistrationFacade}
 * </p>
 * <p>
 * Description: Sale registration facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.01.2019 10:11
 */
@Validated
public interface BCiSaleRegistrationFacade {

	/**
	 * Modifies the view configuration
	 *
	 * @param aViewConfigurationOTO view configuration
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifySalesRatingViewConfiguration(
			@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);

	/**
	 * Gets sales rating overview
	 *
	 * @param aSalesmanGroupDefinitionId the identifier of the salesman group definition
	 * @param aDistrictId the identifier of the district
	 * @param aRegionId the identifier of teh region
	 * @param aSalesRatingType the sales rating type
	 * @param aSalesRatingFilterType sales rating filter type
	 * @param aSaleRatingCarBrandFilter sale rating car brand filter type
	 * @return sales rating overview
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSalesRatingOverviewOTO getSalesRatingOverview(
			BCcDataId aSalesmanGroupDefinitionId,
			BCcDataId aDistrictId,
			BCcDataId aRegionId,
			BCnSalesRatingType aSalesRatingType,
			BCnSalesRatingFilterType aSalesRatingFilterType,
			BCnSaleRatingCarBrandFilter aSaleRatingCarBrandFilter);

	/**
	 * Modifies the view configuration
	 *
	 * @param aSaleRegistrationId the identifier of the sale registration
	 * @param aSaleRegistrationFilterType sale registration filter type
	 * @param aViewConfigurationOTO view configuration
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifySaleRegistrationListViewConfiguration(
			BCcDataId aSaleRegistrationId,
			BCnSaleRegistrationFilterType aSaleRegistrationFilterType,
			@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);

	/**
	 * Gets salesman sale registration browse view
	 *
	 * @param aSaleRegistrationId selected sale registration
	 * @param aYear year
	 * @param aSaleRegistrationFilterType sale registration filter type.
	 * @param aDataFilter data filter
	 * @return browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSaleRegistrationBrowseViewOTO getSaleRegistrationBrowseView(
			BCcDataId aSaleRegistrationId,
			Integer aYear,
			BCnSaleRegistrationFilterType aSaleRegistrationFilterType,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify grid configuration according to given view type.
	 *
	 * @param aViewType wave view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifySaleRegistrationGridConfiguration(
			@NotNull BCnSaleRegistrationGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aYear year
	 * @param aSaleRegistrationFilterType sale registration filter type
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getSaleRegistrationBrowseExportAsyncProcess(
			Integer aYear,
			BCnSaleRegistrationFilterType aSaleRegistrationFilterType,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets sale registration action data
	 *
	 * @param aSaleRegistrationId the identifier of the sale registration
	 * @return sale registration action data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSaleRegistrationActionDataOTO getSaleRegistrationActionData(@NotNull BCcDataId aSaleRegistrationId);

	/**
	 * Finds sale registration
	 *
	 * @param aCommissionNumber the commission number
	 * @param aCommissionYear commission year
	 * @param aVin the vin
	 * @param aDataFilterITO data filter (filter for saleRegistrationBrowseView)
	 * @return the sale registration result OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSaleRegistrationSearchResultOTO findSaleRegistration(
			String aCommissionNumber,
			Integer aCommissionYear,
			String aVin,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilterITO);

	/**
	 * Gets sale registration creation data
	 *
	 * @return sale registration creation data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSaleRegistrationCreationDataOTO getSaleRegistrationCreationData();

	/**
	 * Deletes the salesman sale
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @param aCommissionNumber commission number
	 * @param aCommissionYear commission year
	 */
	void deleteAvailableSale(BCcDataId aSalesmanId, String aCommissionNumber, Integer aCommissionYear);

	/**
	 * Registers sale for currently logged salesman
	 *
	 * @param aSaleRegistrationITO Sale registration changed TO
	 * @param aSkipExternalCarValidation skip external car validation
	 * @param aDataFilter data filter (filter for saleRegistrationBrowseView)
	 * @return the creation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSaleRegistrationCreationResultOTO createSaleRegistration(
			@NotNull @Valid @ValidTO BCiSaleRegistrationITO aSaleRegistrationITO,
			boolean aSkipExternalCarValidation,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Updates the sale registration data from the external database
	 *
	 * @param aSaleRegistrationId Identifier of sale registration
	 */
	void updateSaleRegistration(@NotNull BCcDataId aSaleRegistrationId);

	/**
	 * Updates data for all relevant sale registrations
	 *
	 * @param aOnlyInvalidSaleRegistrations only invalid sale registrations
	 * @param aUpdatedCarDataExist only if updated car data exist
	 */
	void updateAllSaleRegistrations(boolean aOnlyInvalidSaleRegistrations, Boolean aUpdatedCarDataExist);

	/**
	 * Deletes the sale registration
	 *
	 * @param aSaleRegistrationId Identifier of sale registration
	 */
	void deleteSaleRegistration(@NotNull BCcDataId aSaleRegistrationId);

	/**
	 * Gets sale registration statistics
	 *
	 * @param aSaleRegistrationId the identifier of the sale registration
	 * @return sale registration statistics
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSaleRegistrationStatisticsOTO getSaleRegistrationStatistics(@NotNull BCcDataId aSaleRegistrationId);

	/**
	 * @param aSaleRegistrationId the identifier of the sale registration
	 * @return sale registration force validation data OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSaleRegistrationForceValidationDataOTO getSaleRegistrationForceValidationData(@NotNull BCcDataId aSaleRegistrationId);

	/**
	 * @param aSaleRegistrationForceValidationDataITO modification ITO
	 */
	void modifySaleRegistrationForceValidationData(@NotNull @Valid @ValidTO BCiSaleRegistrationForceValidationDataITO aSaleRegistrationForceValidationDataITO);
}
