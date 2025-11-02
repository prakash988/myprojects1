package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerUserGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerUserITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerUserDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerUserITO;

/**
 * <p>
 * Title: {@link BCiCustomerUserFacade}
 * </p>
 * <p>
 * Description: The customer user facade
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
 * @date 6. 12. 2015 17:38:22
 */
@Validated
public interface BCiCustomerUserFacade {

	/**
	 * Get list of currently filtered customer users and their total count.
	 *
	 * @param aCustomerId the identifier of the customer
	 * @param aDataFilter the customer user data filter
	 * @return view for customer user data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerUserBrowseViewOTO getCustomerUserBrowseView(BCcDataId aCustomerId, @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aCustomerId the identifier of the customer
	 * @param aViewType the view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCustomerUserGridConfiguration(
			BCcDataId aCustomerId,
			@NotNull BCnCustomerUserGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Creates the asynchronous process for exporting customer user data
	 *
	 * @param aCustomerId the identifier of the customer
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getCustomerUserBrowseExportAsyncProcess(BCcDataId aCustomerId, @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Exports data from the customer user browse grid
	 *
	 * @param aCustomerId the identifier of the customer
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getCustomerUserBrowseExport(BCcDataId aCustomerId, @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets customer user detail
	 *
	 * @param aCustomerUserId Identifier of the customer user
	 * @return customer user detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerUserDetailOTO getCustomerUserDetail(@NotNull BCcDataId aCustomerUserId);

	/**
	 * Gets customer user detail for the new customer user
	 *
	 * @param aCustomerId Identifier of the customer
	 * @return customer user detail
	 */
	@NotNull
	@ValidTO
	BCiCustomerUserDetailOTO getCustomerUserDetailForNewCustomerUser(BCcDataId aCustomerId);

	/**
	 * Creates new "customer user"
	 *
	 * @param aNewCustomerUserITO New "customer user" data
	 * @return Identifier of the new "customer user"
	 */
	@NotNull
	BCcDataId createCustomerUser(@NotNull @Valid @ValidTO BCiNewCustomerUserITO aNewCustomerUserITO);

	/**
	 * Modify customer user data.
	 *
	 * @param aChangedCustomerUserITO data to be modified
	 */
	void modifyCustomerUser(@NotNull @Valid @ValidTO BCiChangedCustomerUserITO aChangedCustomerUserITO);

	/**
	 * Deletes existing "customer user"
	 *
	 * @param aCustomerUserId Identifier of the "customer user"
	 */
	void deleteCustomerUser(@NotNull BCcDataId aCustomerUserId);

	/**
	 * Deletes current customer user
	 */
	void deleteCurrentCustomerUser();

	/**
	 * Sends the password for the customer user
	 *
	 * @param aCustomerUserId Identifier of the "customer user"
	 */
	void sendCustomerUserPassword(@NotNull BCcDataId aCustomerUserId);

	/**
	 * @param aPasswordMaxAge password max age
	 */
	void deactivateCustomerUsers(int aPasswordMaxAge);

	/**
	 * Gets all available customer user role list
	 *
	 * @return list of visible user roles
	 */
	@NotNull
	List<BCnUserRole> getAvailableCustomerUserRoleList();


}
