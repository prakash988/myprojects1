package com.bcpraha.prj.psafs.bl.facade.car;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationPaymentType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarBonusApplicationAdvertisingSubsidyGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarBonusApplicationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnExternalCarGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationAdvertisingSubsidyBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationOpvDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationPaymentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiChangedCarBonusApplicationITO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiExternalCarBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiNewCarBonusApplicationITO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiRetailCarOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCnRetailCarOverviewType;

/**
 * <p>
 * Title: {@link BCiCarFacade}
 * </p>
 * <p>
 * Description: Car facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 26. 2. 2014 22:19:14
 */
@Validated
public interface BCiCarFacade {

	/**
	 * Finds dealers for the retail car overview portlet according to search pattern. The method tries
	 * to find the dealer according to the dealer number or dealer nam of city
	 *
	 * @param aSearchPattern Search pattern
	 * @return List of found dealers
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findRetailCarOverviewDealers(String aSearchPattern);

	/**
	 * Get retail car overview.
	 *
	 * @param aOverviewType overview type
	 * @param aRegionId the identifier of the region (it is <code>not null</code> if aOverviewType is
	 * 		set to {@link BCnRetailCarOverviewType#REGION})
	 * @param aDealerId the identifier of the dealer (it is <code>not null</code> if aOverviewType is
	 * 		set to {@link BCnRetailCarOverviewType#DEALER})
	 * @return retail car overview
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiRetailCarOverviewOTO getRetailCarOverview(BCnRetailCarOverviewType aOverviewType, BCcDataId aRegionId, BCcDataId aDealerId);

	/**
	 * @return array of support retail car overviews
	 */
	@NotNull
	BCnRetailCarOverviewType[] getRetailCarOverviewTypes();

	/**
	 * @return list of available regions
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableRetailCarOverviewRegionList();

	/* Car bonus application */

	/**
	 * Gets the car bonus application overview
	 *
	 * @param aDealerId the identifier of the dealer
	 * @return the car bonus application overview
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarBonusApplicationOverviewOTO getCarBonusApplicationOverview(BCcDataId aDealerId);

	/**
	 * @param aCustomerId Identifier of the customer
	 * @param aCarBonusApplicationId Identifier of the car bonus application
	 * @param aDataFilter data filter the contact position is detected with respect to
	 * @return position description. If the given contact does not match the defined filter, set
	 * 		{@link BCiRecordPositionInResultSetOTO#getIsRecordFound()} to <code>false</code> and
	 * 		values {@link BCiRecordPositionInResultSetOTO#getPage()} and
	 * 		{@link BCiRecordPositionInResultSetOTO#getRowIndex()} to <code>-1</code>.
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiRecordPositionInResultSetOTO getCarBonusApplicationPositionByFilter(
			BCcDataId aCustomerId,
			BCcDataId aCarBonusApplicationId,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get list of currently filtered car bonus applications and total count of available data.
	 *
	 * @param aCustomerId identifier of the customer (if the data is shown in the customer context)
	 * @param aCarBonusApplicationId identifier of the car bonus application
	 * @param aDataFilter car bonus application data filter
	 * @return view for car bonus application data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarBonusApplicationBrowseViewOTO getCarBonusApplicationBrowseView(
			BCcDataId aCustomerId,
			BCcDataId aCarBonusApplicationId,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aCustomerId Identifier of the customer (if the data is shown in the customer context)
	 * @param aViewType task view type
	 * @param aGridConfigurationOTO grid filter to be modified
	 * @param aSalesContractDateFrom Optional filter of the sales contract date
	 * @param aSalesContractDateTo Optional filter of the sales contract date
	 * @param aDealerId dealer Id
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCarBonusApplicationGridConfiguration(
			BCcDataId aCustomerId,
			@NotNull BCnCarBonusApplicationGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfigurationOTO,
			Date aSalesContractDateFrom,
			Date aSalesContractDateTo, BCcDataId aDealerId);

	/**
	 * @param aCustomerId identifier of the customer (if the data is shown in the customer context)
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCarBonusApplicationBrowseExportAsyncProcess(BCcDataId aCustomerId, @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aCustomerId identifier of the customer (if the data is shown in the customer context)
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getCarBonusApplicationBrowseExport(BCcDataId aCustomerId, @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets the detail of the car bonus application
	 *
	 * @param aCarBonusApplicationId Identifier of the car bonus application
	 * @return the detail data of the the car bonus application
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarBonusApplicationDetailOTO getCarBonusApplicationDetail(@NotNull BCcDataId aCarBonusApplicationId);

	/**
	 * Gets the detail of the car bonus application for the new car bonus application
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aOpvDataITO the OPV data (optional)
	 * @return the detail data of the the car bonus application
	 */
	@NotNull
	@ValidTO
	BCiCarBonusApplicationDetailOTO getCarBonusApplicationDetailForNewCarBonusApplication(
			@NotNull BCcDataId aCustomerId,
			BCiCarBonusApplicationOpvDataITO aOpvDataITO);

	/**
	 * Gets the list of car bonus application payments
	 *
	 * @param aCarBonusApplicationId Identifier of the car bonus application
	 * @param aPaymentType payment type
	 * @return the list of car bonus application payments
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCarBonusApplicationPaymentOTO> getCarBonusApplicationPaymentList(
			@NotNull BCcDataId aCarBonusApplicationId,
			@NotNull BCnCarBonusApplicationPaymentType aPaymentType);

	/**
	 * Creates new car bonus application
	 *
	 * @param aNewCarBonusApplicationITO Car bonus application data
	 * @return identifier of the car bonus application
	 */
	@NotNull
	BCcDataId createCarBonusApplication(@NotNull @Valid @ValidTO BCiNewCarBonusApplicationITO aNewCarBonusApplicationITO);

	/**
	 * Creates new car bonus application
	 *
	 * @param aChangedCarBonusApplicationITO Car bonus application data
	 */
	void modifyCarBonusApplication(@NotNull @Valid @ValidTO BCiChangedCarBonusApplicationITO aChangedCarBonusApplicationITO);

	/**
	 * Deletes the car bonus application
	 *
	 * @param aCarBonusApplicationId Identifier of the car bonus application
	 */
	void deleteCarBonusApplication(@NotNull BCcDataId aCarBonusApplicationId);

	/**
	 * Validates car bonus application
	 *
	 * @param aCarBonusApplicationId Identifier of the car bonus application (optional)
	 * @param aCustomerId Identifier of the customer
	 * @param aDealerId Identifier of the dealer (optional)
	 * @param aOrderNumber The order number
	 * @param aBankProductNumber The bank product number
	 * @param aOpvDataITO the OPV data
	 * @return the validation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarBonusApplicationValidationResultOTO validateCarBonusApplication(
			BCcDataId aCarBonusApplicationId,
			@NotNull BCcDataId aCustomerId,
			BCcDataId aDealerId,
			String aOrderNumber,
			String aBankProductNumber,
			@Valid @ValidTO BCiCarBonusApplicationOpvDataITO aOpvDataITO);

	/**
	 * Calculates the bonus for the given discount for the particular customer contract car model
	 *
	 * @param aCustomerContractCarModelId The identifier of the customer contract car model
	 * @param aDiscount Discount
	 * @return calculated bonus
	 */
	BigDecimal calculateCustomerContractCarModelBonus(@NotNull BCcDataId aCustomerContractCarModelId, @NotNull BigDecimal aDiscount);

	/**
	 * Get identifier to the generated car bonus application report.
	 *
	 * @param aCarBonusApplicationId the car bonus application report identifier
	 * @return report document ID
	 */
	@NotNull
	BCcDataId getCarBonusApplicationReport(@NotNull BCcDataId aCarBonusApplicationId);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aCarBonusApplicationId the car bonus application identifier
	 * @return process ID
	 */
	@NotNull
	String getCarBonusApplicationReportAsyncProcess(@NotNull BCcDataId aCarBonusApplicationId);

	/**
	 * Finds dealers suitable for the car bonus applications
	 *
	 * @param aSearchPattern search pattern
	 * @return found dealer list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findCarBonusApplicationDealers(String aSearchPattern);

	/**
	 * Finds car orders suitable for creation or modification of the car bonus applications
	 *
	 * @param aCustomerId the identifier of the customer
	 * @param aDealerId the identifier of the dealer
	 * @param aSearchPattern search pattern
	 * @return found car order list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> findCarBonusApplicationOrders(
			@NotNull BCcDataId aCustomerId,
			BCcDataId aDealerId,
			String aSearchPattern);

	/**
	 * @param aMandant mandant
	 * @param aDeletedCarBonusApplicationsMaxMonths deleted car bonus application max months
	 */
	void updateCarBonusApplications(@NotNull BCnMandant aMandant, int aDeletedCarBonusApplicationsMaxMonths);


	/* Car bonus application advertising subsidy */

	/**
	 * Get list of currently filtered car bonus applications with advertising subsidy and total count of available data.
	 *
	 * @param aCustomerId identifier of the customer (if the data is shown in the customer context)
	 * @param aDataFilter car bonus application advertising subsidy data filter
	 * @return view for car bonus application advertising subsidy data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarBonusApplicationAdvertisingSubsidyBrowseViewOTO getCarBonusApplicationAdvertisingSubsidyBrowseView(
			BCcDataId aCustomerId,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aCustomerId Identifier of the customer (if the data is shown in the customer context)
	 * @param aViewType the view type
	 * @param aGridConfigurationOTO grid filter to be modified
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCarBonusApplicationAdvertisingSubsidyGridConfiguration(
			BCcDataId aCustomerId,
			@NotNull BCnCarBonusApplicationAdvertisingSubsidyGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * @param aCustomerId identifier of the customer (if the data is shown in the customer context)
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCarBonusApplicationAdvertisingSubsidyBrowseExportAsyncProcess(
			BCcDataId aCustomerId,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aCustomerId identifier of the customer (if the data is shown in the customer context)
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getCarBonusApplicationAdvertisingSubsidyBrowseExport(BCcDataId aCustomerId, @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);


	/* External car */

	/**
	 * Get list of currently filtered external car and total count of available data.
	 *
	 * @param aDataFilter external car data filter
	 * @return view for external car data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiExternalCarBrowseViewOTO getExternalCarBrowseView(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aViewType the view type
	 * @param aGridConfigurationOTO grid filter to be modified
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyExternalCarGridConfiguration(
			@NotNull BCnExternalCarGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getExternalCarBrowseExport(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getExternalCarBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

}
