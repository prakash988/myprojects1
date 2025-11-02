package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiCustomerContractOverviewOTO}
 * </p>
 * <p>
 * Description: Customer contract overview OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 345 $
 * @date 7.2.2013 13:50:25
 */
@PlTO
public interface BCiCustomerContractOverviewOTO extends BCiOutputDataObject {

	/**
	 * Indicates whether the customer contract overview is for the "dealer" user or "non-dealer" user
	 *
	 * @return <code>true</code> if the customer contract overview is generated for "dealer" user;
	 * 		<code>false</code> otherwise
	 */
	boolean isDealerUserContext();

	/**
	 * Gets the selected sales area responsible user role. If the role is <code>null</code>, "all" roles are
	 * considered
	 *
	 * @return the sales area responsible user role
	 */
	BCiKeyValueOTO<String, String> getResponsibleUserRole();

	/**
	 * Gets the selected sales are responsible user. If the user is <code>null</code>, "all" users are
	 * considered
	 *
	 * @return the identifier of the sales area responsible user
	 */
	BCiKeyValueOTO<BCcDataId, String> getSalesAreaResponsibleUser();

	/**
	 * Gets "customer contracts" overview item of the currently logged user in progress
	 *
	 * @return "customer contracts" overview item
	 */
	@Valid
	BCiCustomerContractOverviewItemOTO getCurrentCustomerContractsInProgress();

	/**
	 * Gets "customer contracts" overview item of the selected responsible user in progress
	 *
	 * @return "customer contracts" overview item
	 */
	@Valid
	BCiCustomerContractOverviewItemOTO getCustomerContractsInProgress();

	/**
	 * Gets "expired customer contracts" overview item
	 *
	 * @return "expired customer contracts" overview item
	 */
	@Valid
	BCiCustomerContractOverviewItemOTO getExpiredCustomerContracts();

	/**
	 * Gets "customer contracts" overview item for the contracts that expire in next 30 days
	 *
	 * @return "customer contracts" overview item
	 */
	@Valid
	BCiCustomerContractOverviewItemOTO getCustomerContractsExpireIn30Days();

	/**
	 * Gets "applied customer contracts" overview item
	 *
	 * @return "applied customer contracts" overview item
	 */
	@Valid
	BCiCustomerContractOverviewItemOTO getAppliedCustomerContracts();

	/**
	 * Gets "released customer contracts" overview item
	 *
	 * @return "customer contracts" overview item
	 */
	@Valid
	BCiCustomerContractOverviewItemOTO getReleasedCustomerContracts();

	/**
	 * Gets "active customer contracts" overview item
	 *
	 * @return "customer contracts" overview item
	 */
	@Valid
	BCiCustomerContractOverviewItemOTO getActiveCustomerContracts();

	/* Available data */

	/**
	 * @return the list of available responsible user roles
	 */
	List<BCiKeyValueOTO<String, String>> getAvailableResponsibleUserRoleList();

	/* Action permissions */

	/**
	 * Indicates whether customer overview can be switched to the context of another user
	 *
	 * @return permission level for the customer overview
	 */
	BCnPermissionLevel getCustomerContractOverviewForOtherUsersPermissionLevel();

}
