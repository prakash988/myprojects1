package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerSubsidiaryGridViewType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiChangedCustomerSubsidiaryITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiNewCustomerSubsidiaryITO;

/**
 * <p>
 * Title: {@link BCiCustomerSubsidiaryFacade}
 * </p>
 * <p>
 * Description: Customer subsidiary facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.02.2022 11:38
 */
@Validated
public interface BCiCustomerSubsidiaryFacade {

	/**
	 * Get list of currently filtered customer subsidiary and total count of available customer subsidiaries.
	 *
	 * @param aCustomerId the identifier of the customer
	 * @param aDataFilter customer subsidiary data filter
	 * @return view for customer model data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerSubsidiaryBrowseViewOTO getCustomerSubsidiaryBrowseView(
			@NotNull BCcDataId aCustomerId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify customer subsidiary grid configuration according to given view type.
	 *
	 * @param aCustomerId the identifier of the customer
	 * @param aViewType customer subsidiary view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCustomerSubsidiaryGridConfiguration(
			@NotNull BCcDataId aCustomerId,
			@NotNull BCnCustomerSubsidiaryGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aCustomerId the identifier of the customer
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCustomerSubsidiaryBrowseExportAsyncProcess(
			@NotNull BCcDataId aCustomerId,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets customer subsidiary detail
	 *
	 * @param aCustomerRelationId the identifier of the customer relation
	 * @return customer subsidiary detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerSubsidiaryDetailOTO getCustomerSubsidiaryDetail(@NotNull BCcDataId aCustomerRelationId);

	/**
	 * Gets customer subsidiary detail
	 *
	 * @param aCustomerId the identifier of the customer
	 * @return customer subsidiary detail
	 */
	@NotNull
	@ValidTO
	BCiCustomerSubsidiaryDetailOTO getCustomerSubsidiaryDetailForNew(BCcDataId aCustomerId);

	/**
	 * Creates new customer subsidiary
	 *
	 * @param aNewCustomerSubsidiaryITO the input data
	 * @return identifier of the new customer relation
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerSubsidiaryCreationResultOTO createCustomerSubsidiary(@NotNull @Valid @ValidTO BCiNewCustomerSubsidiaryITO aNewCustomerSubsidiaryITO);

	/**
	 * Modifies customer subsidiary
	 *
	 * @param aChangedCustomerSubsidiaryITO the input data
	 */
	void modifyCustomerSubsidiary(@NotNull @Valid @ValidTO BCiChangedCustomerSubsidiaryITO aChangedCustomerSubsidiaryITO);

	/**
	 * .
	 * Deletes customer subsidiary
	 *
	 * @param aCustomerRelationId the identifier of the customer relation
	 * @param aChangeTimestamp change time stamp
	 */
	void deleteCustomerSubsidiary(@NotNull BCcDataId aCustomerRelationId, @NotNull Long aChangeTimestamp);


	/* Subsidiary import */

	/**
	 * @param aCustomerId the identifier of the customer
	 * @return process ID
	 */
	@NotNull
	String getCustomerSubsidiaryDataImportTemplateAsyncProcess(@NotNull BCcDataId aCustomerId);

	/**
	 * @param aCustomerId the identifier of the customer
	 * @param aDocumentId the document id
	 * @return process ID
	 */
	@NotNull
	String getImportCustomerSubsidiaryDataAsyncProcess(@NotNull BCcDataId aCustomerId, @NotNull BCcDataId aDocumentId);

	/* Global subsidiary import */

	/**
	 * @param aDocumentId the document id
	 * @return process ID
	 */
	@NotNull
	String getImportCustomerSubsidiaryGlobalDataAsyncProcess(@NotNull BCcDataId aDocumentId);

	/* Support methods */

	/**
	 * Gets available customers to assigned as a subsidiary to the given customer
	 *
	 * @param aCustomerId the identifier of the customer
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aSearchPattern search pattern
	 * @return customer list
	 */
	@ValidTO
	@NotNull
	@Valid
	List<BCiCustomerSubsidiaryKeyValueOTO> getAvailableSubsidiaryList(
			@NotNull BCcDataId aCustomerId,
			@NotNull Date aValidSince,
			@NotNull Date aValidUntil,
			String aSearchPattern);

}
