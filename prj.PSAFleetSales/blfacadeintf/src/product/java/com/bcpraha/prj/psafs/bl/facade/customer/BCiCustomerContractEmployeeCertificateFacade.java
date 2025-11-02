package com.bcpraha.prj.psafs.bl.facade.customer;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerContractEmployeeCertificateGridViewType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiChangedCustomerContractEmployeeCertificateITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractEmployeeCertificateBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractEmployeeCertificateDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiNewCustomerContractEmployeeCertificateForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiNewCustomerContractEmployeeCertificateITO;

/**
 * <p>
 * Title: {@link BCiCustomerContractEmployeeCertificateFacade}
 * </p>
 * <p>
 * Description: Customer contract employee certificate facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 3. 12. 2015 16:01:22
 */
@Validated
public interface BCiCustomerContractEmployeeCertificateFacade {

	/**
	 * Get list of currently filtered customer contract employee certificates and their total count.
	 *
	 * @param aDataFilter the customer contract employee certificate data filter
	 * @return view for customer contract employee certificate data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerContractEmployeeCertificateBrowseViewOTO getCustomerContractEmployeeCertificateBrowseView(
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify grid configuration according to given view type.
	 *
	 * @param aViewType news view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCustomerContractEmployeeCertificateGridConfiguration(
			@NotNull BCnCustomerContractEmployeeCertificateGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Creates the asynchronous process for exporting customer contract employee certificate data
	 *
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getCustomerContractEmployeeCertificateBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Exports data from the customer contract employee certificate browse grid
	 *
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getCustomerContractEmployeeCertificateBrowseExport(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets customer contract employee certificate detail
	 *
	 * @param aCustomerContractEmployeeCertificateId Identifier of the customer contract employee
	 * 		certificate
	 * @return customer contract employee certificate detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerContractEmployeeCertificateDetailOTO getCustomerContractEmployeeCertificateDetail(
			@NotNull BCcDataId aCustomerContractEmployeeCertificateId);

	/**
	 * Gets the data for the creation of new customer contract employee certificate
	 *
	 * @return the data for the creation of new customer contract employee certificate
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiNewCustomerContractEmployeeCertificateForModificationOTO getNewCustomerContractEmployeeCertificateForModification();

	/**
	 * Creates new "customer contract employee certificate"
	 *
	 * @param aNewCustomerContractEmployeeCertificateITO New "customer contract employee certificate"
	 * 		data
	 * @return Identifier of the new "customer contract employee certificate" or <code>null</code> in
	 * 		case of creation of more certificates
	 */
	@NotNull
	BCcDataId createCustomerContractEmployeeCertificate(
			@NotNull @Valid @ValidTO BCiNewCustomerContractEmployeeCertificateITO aNewCustomerContractEmployeeCertificateITO);

	/**
	 * Modify customer contract employee certificate data.
	 *
	 * @param aChangedCustomerContractEmployeeCertificateITO data to be modified
	 */
	void modifyCustomerContractEmployeeCertificate(
			@NotNull @Valid @ValidTO BCiChangedCustomerContractEmployeeCertificateITO aChangedCustomerContractEmployeeCertificateITO);

	/**
	 * Modify customer contract employee certificate is used flag
	 *
	 * @param aCustomerContractEmployeeCertificateId customer contract employee id
	 * @param aUsed is checked flag
	 */
	void modifyCustomerContractEmployeeCertificateIsUsedFlag(
			@NotNull BCcDataId aCustomerContractEmployeeCertificateId,
			@NotNull Boolean aUsed);

	/**
	 * Deletes existing "customer contract employee certificate"
	 *
	 * @param aCustomerContractEmployeeCertificateId Identifier of the
	 * 		"customer contract employee certificate"
	 */
	void deleteCustomerContractEmployeeCertificate(@NotNull BCcDataId aCustomerContractEmployeeCertificateId);

	/**
	 * Get identifier to the generated customer contract employee certificate report.
	 *
	 * @param aCustomerContractEmployeeCertificateId the customer contract employee certificate
	 * 		identifier
	 * @return the document ID
	 */
	@NotNull
	BCcDataId getCustomerContractEmployeeCertificateReport(@NotNull BCcDataId aCustomerContractEmployeeCertificateId);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aCustomerContractEmployeeCertificateId the customer contract employee certificate
	 * 		identifier
	 * @return process ID
	 */
	@NotNull
	String getCustomerContractEmployeeCertificateReportAsyncProcess(@NotNull BCcDataId aCustomerContractEmployeeCertificateId);

}
