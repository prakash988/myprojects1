package com.bcpraha.prj.psafs.bl.facade.admin;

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
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerBranchGridViewType;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCiChangedCustomerBranchITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCiCustomerBranchBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCiCustomerBranchDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCiNewCustomerBranchITO;

/**
 * <p>
 * Title: {@link BCiCustomerBranchFacade}
 * </p>
 * <p>
 * Description: Customer branch facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.03.2021 13:23
 */
@Validated
public interface BCiCustomerBranchFacade {

	/**
	 * Gets browse view for the customer branches
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the customer branches
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerBranchBrowseViewOTO getCustomerBranchBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aViewType task view type
	 * @param aGridConfigurationOTO grid filter to be modified
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCustomerBranchConfiguration(
			@NotNull BCnCustomerBranchGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCustomerBranchBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets detail of the customer branch
	 *
	 * @param aCustomerBranchId Identifier of the customer branch
	 * @return customer branch detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerBranchDetailOTO getCustomerBranchDetail(@NotNull BCcDataId aCustomerBranchId);

	/**
	 * Gets customer branch detail for new
	 *
	 * @return customer branch detail
	 */
	@NotNull
	@ValidTO
	BCiCustomerBranchDetailOTO getCustomerBranchDetailForNew();

	/**
	 * Creates new customer branch
	 *
	 * @param aNewCustomerBranchITO Source data
	 * @return Identifier of new created customer branch
	 */
	@NotNull
	BCcDataId createCustomerBranch(@NotNull @Valid @ValidTO BCiNewCustomerBranchITO aNewCustomerBranchITO);

	/**
	 * Modifies customer branch data
	 *
	 * @param aChangedCustomerBranchITO Changed customer branch data
	 */
	void modifyCustomerBranch(@NotNull @Valid @ValidTO BCiChangedCustomerBranchITO aChangedCustomerBranchITO);

	/**
	 * Deletes customer branch
	 *
	 * @param aCustomerBranchId identifier of the customer branch
	 * @param aChangeTimestamp change time stamp
	 */
	void deleteCustomerBranch(@NotNull BCcDataId aCustomerBranchId, @NotNull Long aChangeTimestamp);

	/**
	 * @return available market list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList();

	/**
	 * @return available market name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList();

}
