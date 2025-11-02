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
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerOriginGridViewType;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCiChangedCustomerOriginITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCiCustomerOriginBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCiCustomerOriginDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCiNewCustomerOriginITO;

/**
 * <p>
 * Title: {@link BCiCustomerOriginFacade}
 * </p>
 * <p>
 * Description: Customer origin facade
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
public interface BCiCustomerOriginFacade {

	/**
	 * Gets browse view for the customer origins
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the customer origins
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerOriginBrowseViewOTO getCustomerOriginBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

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
	BCiGridConfigurationOTO modifyCustomerOriginConfiguration(
			@NotNull BCnCustomerOriginGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCustomerOriginBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets detail of the customer origin
	 *
	 * @param aCustomerOriginId Identifier of the customer origin
	 * @return customer origin detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerOriginDetailOTO getCustomerOriginDetail(@NotNull BCcDataId aCustomerOriginId);

	/**
	 * Gets customer origin detail for new
	 *
	 * @return customer origin detail
	 */
	@NotNull
	@ValidTO
	BCiCustomerOriginDetailOTO getCustomerOriginDetailForNew();

	/**
	 * Creates new customer origin
	 *
	 * @param aNewCustomerOriginITO Source data
	 * @return Identifier of new created customer origin
	 */
	@NotNull
	BCcDataId createCustomerOrigin(@NotNull @Valid @ValidTO BCiNewCustomerOriginITO aNewCustomerOriginITO);

	/**
	 * Modifies customer origin data
	 *
	 * @param aChangedCustomerOriginITO Changed customer origin data
	 */
	void modifyCustomerOrigin(@NotNull @Valid @ValidTO BCiChangedCustomerOriginITO aChangedCustomerOriginITO);

	/**
	 * Deletes customer origin
	 *
	 * @param aCustomerOriginId identifier of the customer origin
	 * @param aChangeTimestamp change time stamp
	 */
	void deleteCustomerOrigin(@NotNull BCcDataId aCustomerOriginId, @NotNull Long aChangeTimestamp);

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
