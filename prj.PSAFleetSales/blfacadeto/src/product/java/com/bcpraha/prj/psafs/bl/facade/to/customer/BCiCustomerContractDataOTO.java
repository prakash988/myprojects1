package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractDetailOTO;

/**
 * <p>
 * Title: {@link BCiCustomerContractDataOTO}
 * </p>
 * <p>
 * Description: Customer contract data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 27. 11. 2013 8:40:37
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerContractDataOTO extends BCiOutputDataObject {

	/**
	 * @return the selected customer contract
	 */
	@Valid
	@Nullable(true)
	BCiKeyValueOTO<BCcDataId, String> getCustomerContract();

	/**
	 * @return the detail data of the selected customer contract
	 */
	@Nullable(true)
	BCiCustomerContractDetailOTO getCustomerContractDetail();

	/**
	 * @return the contract type of the selected customer contract
	 */
	@Valid
	@Nullable(true)
	String getCustomerContractTypeName();

	/**
	 * @return the contract state of the selected customer contract
	 */
	@Valid
	@Nullable(true)
	BCnCustomerContractState getCustomerContractState();

	/**
	 * Indicates whether the associated customer is the slave or not (Mutter <--> Tochter)
	 * {@link BCnCustomerRelationType#SLAVE}
	 * 
	 * @return <code>true</code> if the associated customer is the slave
	 */
	boolean isSlaveCustomer();

	/**
	 * @return the description from which master customer are the contracts used; only if the
	 *         {@link #isSlaveCustomer()} is <code>true</code>
	 */
	String getMasterCustomerContractDescription();

	/**
	 * Gets the message which has to be shown to the user. Optional.
	 * 
	 * @return the message or <code>null</code>
	 */
	@Valid
	BCiMessageOTO getMessage();

	/* Action security */

	/**
	 * Indicates whether new "customer contract" can be created or not
	 * 
	 * @return permission level for the "customer contract" creation
	 */
	BCnPermissionLevel getCustomerContractCreationPermissionLevel();

	/**
	 * Indicates whether new "customer contract" can be created or not. The method
	 * 
	 * @return permission level for the "customer contract" creation
	 */
	BCnPermissionLevel getCustomerContractCreationIncludingCustomerModificationPermissionLevel();

	/**
	 * Indicates whether the selected "customer contract" can be modified or not
	 *
	 * @return permission level for the "customer contract" modification
	 */
	BCnPermissionLevel getCustomerContractModificationPermissionLevel();

	/**
	 * Indicates whether the selected "customer contract" can be deleted or not
	 *
	 * @return permission level for the "customer contract" deletion
	 */
	BCnPermissionLevel getCustomerContractDeletionPermissionLevel();

	/* Available data */

	/**
	 * @return the list of available customer contracts
	 */
	@Nullable(false)
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCustomerContractList();

}
