package com.bcpraha.prj.psafs.bl.facade.customer;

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
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerPerformanceGridViewType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerPerformanceBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerPerformanceOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerSalesTargetDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerSalesTargetITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerSalesTargetItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformaceRelevantDataType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformanceCustomerType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformanceOverviewType;

/**
 * <p>
 * Title: {@link BCiCustomerPerformanceFacade}
 * </p>
 * <p>
 * Description: Customer performance facade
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
 * @date 14. 11. 2016 15:49:58
 */
@Validated
public interface BCiCustomerPerformanceFacade {

	/**
	 * Gets customer performance overview
	 *
	 * @param aCustomerPerformanceRelevantDataType customer performance relevant data type
	 * @param aCustomerPerformanceCustomerType customer performance customer type
	 * @param aCustomerPerformanceOverviewType overview type
	 * @param aSalesAreaResponsibleKamUserId Identifier of the sales area responsible user
	 * @param aCustomerId Identifier of the customer
	 * @param aCustomerContractTypeId Identifier of the customer contract type
	 * @return customer performance overview
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerPerformanceOverviewOTO getCustomerPerformanceOverview(
			BCnCustomerPerformaceRelevantDataType aCustomerPerformanceRelevantDataType,
			BCnCustomerPerformanceCustomerType aCustomerPerformanceCustomerType,
			BCnCustomerPerformanceOverviewType aCustomerPerformanceOverviewType,
			BCcDataId aSalesAreaResponsibleKamUserId,
			BCcDataId aCustomerId,
			BCcDataId aCustomerContractTypeId);

	/**
	 * Get list of currently filtered customer performance and their total count.
	 *
	 * @param aDataFilter customer data filter
	 * @return view for customer performance data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerPerformanceBrowseViewOTO getCustomerPerformanceBrowseView(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify grid configuration according to given view type.
	 *
	 * @param aViewType news view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @param aSalesAreaResponsibleKamUserId Identifier of the sales area responsible user
	 * @param aCustomerId Identifier of the customer
	 * @param aCustomerContractTypeId Identifier of the customer contract type
	 * @param aCustomerPerformanceCustomerType customer performance customer type
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCustomerPerformanceGridConfiguration(
			@NotNull BCnCustomerPerformanceGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration,
			BCcDataId aSalesAreaResponsibleKamUserId,
			BCcDataId aCustomerId,
			BCcDataId aCustomerContractTypeId,
			BCnCustomerPerformanceCustomerType aCustomerPerformanceCustomerType);

	/**
	 * Creates the asynchronous process for exporting customer performance data
	 *
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getCustomerPerformanceBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Exports data from the customer browse grid
	 *
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getCustomerPerformanceBrowseExport(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets customer sales target detail
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aYear year
	 * @return customer sales target detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerSalesTargetDetailOTO getCustomerSalesTargetDetail(@NotNull BCcDataId aCustomerId, @NotNull Integer aYear);

	/**
	 * Modify customer sales target
	 *
	 * @param aCustomerSalesTargetITO modified data
	 */
	void modifyCustomerSalesTarget(@NotNull @Valid @ValidTO BCiCustomerSalesTargetITO aCustomerSalesTargetITO);

	/**
	 * Calculates default customer sales targets
	 *
	 * @param aYearTarget year target
	 * @param aCustomerSalesTargetITO modified customer sales targets
	 * @return recalculated customer sales targets
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerSalesTargetItemOTO> calculateMonthlyCustomerSalesTargets(
			@NotNull Integer aYearTarget,
			@NotNull @Valid @ValidTO BCiCustomerSalesTargetITO aCustomerSalesTargetITO);

	/**
	 * Gets customer performance report
	 *
	 * @param aYear date
	 * @return customer performance report
	 */
	@NotNull
	BCcDataId getCustomerPerformanceReport(@NotNull Integer aYear);

	/**
	 * Gets customer performance report async process
	 *
	 * @param aYear date
	 * @return customer performance report async process
	 */
	@NotNull
	String getCustomerPerformanceReportAsyncProcess(@NotNull Integer aYear);

	// Support methods

	/**
	 * Finds users for the customer performance overview portlet according to search pattern. At least
	 * three characters has to be entered. The method tries to find the user according to the first
	 * name or last name
	 *
	 * @param aSearchPattern Search pattern
	 * @return List of found users
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findCustomerPerformanceOverviewUsers(String aSearchPattern);

	/**
	 * Finds customers for customer performance overview portlet according to search pattern. At least
	 * three characters has to be entered. The method tries to find the customer according to the
	 * number, name or city. The method works in the context of the current mandant
	 *
	 * @param aSearchPattern Search pattern
	 * @return List of found customers
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerKeyValueOTO> findCustomerPerformanceOverviewCustomers(String aSearchPattern);

	/**
	 * Gets available customer contract types for performance overview
	 * getAvailablePerformanceOverviewCustomerContractTypeList
	 *
	 * @return List of the available customer contract types
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePerformanceOverviewCustomerContractTypeList();

}
