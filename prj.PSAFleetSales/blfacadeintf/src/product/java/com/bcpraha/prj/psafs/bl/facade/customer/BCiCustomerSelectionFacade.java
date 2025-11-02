package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiGroupedKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerSelectionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerSelectionMemberGridViewType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiChangedCustomerSelectionITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerInterestModificationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionFilterStatisticOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionMemberBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiNewCustomerSelectionITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCnCustomerSelectionType;

/**
 * <p>
 * Title: {@link BCiCustomerSelectionFacade}
 * </p>
 * <p>
 * Description: The customer selection facade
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
 * @date 13. 8. 2014 22:11:04
 */
@Validated
public interface BCiCustomerSelectionFacade {

	/* Customer selection */

	/**
	 * Get list of currently filtered customer selection and their total count.
	 *
	 * @param aDataFilter customer selection data filter
	 * @return view for customer selection data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerSelectionBrowseViewOTO getCustomerSelectionBrowseView(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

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
	BCiGridConfigurationOTO modifyCustomerSelectionGridConfiguration(
			@NotNull BCnCustomerSelectionGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Creates the asynchronous process for exporting customer selection data
	 *
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getCustomerSelectionBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Exports data from the customer selection browse grid
	 *
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getCustomerSelectionBrowseExport(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets customer selection detail
	 *
	 * @param aCustomerSelectionId Identifier of the customer selection
	 * @return customer selection detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerSelectionDetailOTO getCustomerSelectionDetail(@NotNull BCcDataId aCustomerSelectionId);

	/**
	 * Creates new "customer selection"
	 *
	 * @param aNewCustomerSelectionITO New "customer selection" data
	 * @return Identifier of the new "customer selection"
	 */
	@NotNull
	BCcDataId createCustomerSelection(@NotNull @Valid @ValidTO BCiNewCustomerSelectionITO aNewCustomerSelectionITO);

	/**
	 * Modify customer selection data.
	 *
	 * @param aChangedCustomerSelectionITO data to be modified
	 */
	void modifyCustomerSelection(@NotNull @Valid @ValidTO BCiChangedCustomerSelectionITO aChangedCustomerSelectionITO);

	/**
	 * Deletes existing "customer selection"
	 *
	 * @param aCustomerSelectionId Identifier of the "customer selection"
	 */
	void deleteCustomerSelection(@NotNull BCcDataId aCustomerSelectionId);

	/* Customer selection member */

	/**
	 * Get list of currently filtered customer selection members and their total count.
	 *
	 * @param aCustomerSelectionId The identifier of the customer selection
	 * @param aDataFilter customer selection member data filter
	 * @return view for customer selection member data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerSelectionMemberBrowseViewOTO getCustomerSelectionMemberBrowseView(
			@NotNull BCcDataId aCustomerSelectionId,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify grid configuration according to given view type.
	 *
	 * @param aCustomerSelectionId The identifier of the customer selection
	 * @param aViewType news view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCustomerSelectionMemberGridConfiguration(
			@NotNull BCcDataId aCustomerSelectionId,
			@NotNull BCnCustomerSelectionMemberGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Creates the asynchronous process for exporting customer selection member data
	 *
	 * @param aCustomerSelectionId The identifier of the customer selection
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getCustomerSelectionMemberBrowseExportAsyncProcess(
			@NotNull BCcDataId aCustomerSelectionId,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Exports data from the customer selection member browse grid
	 *
	 * @param aCustomerSelectionId The identifier of the customer selection
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getCustomerSelectionMemberBrowseExport(
			@NotNull BCcDataId aCustomerSelectionId,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Finds customer persons according to search pattern for the customer selection. The method tries
	 * to find the customer person according to the first name, last name, and customer name
	 *
	 * @param aSearchPattern Search pattern
	 * @return List of found customer persons
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findCustomerPersons(String aSearchPattern);

	/**
	 * Adds the customer person to the customer selection
	 *
	 * @param aCustomerSelectionId Identifier of the customer selection
	 * @param aCustomerPersonId Identifier of the customer person
	 */
	void addCustomerSelectionMember(@NotNull BCcDataId aCustomerSelectionId, @NotNull BCcDataId aCustomerPersonId);

	/**
	 * Adds the customer and customer persons to the customer selection according to the filter
	 * criteria
	 *
	 * @param aCustomerSelectionId Identifier of the customer selection
	 * @param aCustomerSelectionFilterITO The customer selection filter
	 */
	void addCustomerSelectionMembers(
			@NotNull BCcDataId aCustomerSelectionId,
			@NotNull @Valid @ValidTO BCiCustomerSelectionFilterITO aCustomerSelectionFilterITO);

	/**
	 * Removes the particular customer selection member
	 *
	 * @param aCustomerSelectionMemberId Identifier of the customer selection member
	 */
	void removeCustomerSelectionMember(@NotNull BCcDataId aCustomerSelectionMemberId);

	/**
	 * Removes the customer and customer persons from the customer selection according to the filter
	 * criteria
	 *
	 * @param aCustomerSelectionId Identifier of the customer selection
	 * @param aCustomerSelectionFilterITO The customer selection filter
	 */
	void removeCustomerSelectionMembers(
			@NotNull BCcDataId aCustomerSelectionId,
			@NotNull @Valid @ValidTO BCiCustomerSelectionFilterITO aCustomerSelectionFilterITO);

	/**
	 * Removes all members of the customer selection
	 *
	 * @param aCustomerSelectionId Identifier of the customer selection
	 */
	void removeAllCustomerSelectionMembers(@NotNull BCcDataId aCustomerSelectionId);

	/**
	 * Test adding of the customer and customer persons to the customer selection according to the
	 * filter criteria
	 *
	 * @param aCustomerSelectionId Identifier of the customer selection
	 * @param aCustomerSelectionFilterITO The customer selection filter
	 * @return the customer selection filter statistic
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerSelectionFilterStatisticOTO testAddingCustomerSelectionMembers(
			@NotNull BCcDataId aCustomerSelectionId,
			@NotNull @Valid @ValidTO BCiCustomerSelectionFilterITO aCustomerSelectionFilterITO);

	/**
	 * Test removing of the customer and customer persons from the customer selection according to the
	 * filter criteria
	 *
	 * @param aCustomerSelectionId Identifier of the customer selection
	 * @param aCustomerSelectionFilterITO The customer selection filter
	 * @return the customer selection filter statistic
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerSelectionFilterStatisticOTO testRemovingCustomerSelectionMembers(
			@NotNull BCcDataId aCustomerSelectionId,
			@NotNull @Valid @ValidTO BCiCustomerSelectionFilterITO aCustomerSelectionFilterITO);

	/**
	 * Gets the list of available customer branches
	 *
	 * @return the list of available customer branches
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiGroupedKeyValueOTO<BCcDataId, String>> getAvailableCustomerBranchList();

	/**
	 * Gets a list of available customer interests.
	 *
	 * @param aCustomerInterestType The customer interest type
	 * @return a list of available customer interests
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiGroupedKeyValueOTO<BCcDataId, String>> getAvailableCustomerInterestList(@NotNull BCnCustomerInterestType aCustomerInterestType);

	/**
	 * Gets the list of available responsible sales area users
	 *
	 * @return the list of available responsible sales area users
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableResponsibleSalesAreaUserList();

	/**
	 * Gets the list of available zip codes
	 *
	 * @param aZipCodeEquals zip code equals
	 * @param aZipCodeBeginsWith zip code begins with
	 * @param aStartZipCode Start zip code pattern
	 * @param aEndZipCode End zip code pattern
	 * @return the list of available zip codes
	 */
	@NotNull
	List<String> getAvailableZipCodeList(String aZipCodeEquals, String aZipCodeBeginsWith, String aStartZipCode, String aEndZipCode);

	/**
	 * Gets customer selection type list ordered as neede for presentation purposes.
	 *
	 * @return customer selection type list
	 */
	@NotNull
	List<BCnCustomerSelectionType> getCustomerSelectionTypeList();

	/* Serial actions */

	/**
	 * Finds customer selection according to its name
	 *
	 * @param aSearchPattern Search pattern
	 * @return the list of found customer selections
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findCustomerSelections(String aSearchPattern);

	/**
	 * Modifies the set of customer interests for the specification target group (customers or
	 * customer persons)
	 *
	 * @param aCustomerInterestModificationDataITO The input data for the customer interests
	 * 		modification
	 */
	void modifyCustomerInterests(@NotNull @Valid @ValidTO BCiCustomerInterestModificationDataITO aCustomerInterestModificationDataITO);
}
