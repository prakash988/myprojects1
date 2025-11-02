package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import java.util.Date;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractExtensionType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>Title: {@link BCiCustomerContractInfoOTO}</p>
 * <p>Description: Customer contract info OTO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 10. 1. 2014 15:01:31
 * @version $Rev$
 *
 */
public interface BCiCustomerContractInfoOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the customer contract
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.CONTRACT_ID_NULLABLE)
	BCcDataId getCustomerContractId();
	
	/**
	 * @return the start date of the contract
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the start date of the contract
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * @return the identifier of the contract type
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_TYPE_ID_NULLABLE)
	BCiCustomerContractTypeOTO getContractType();

	/**
	 * @return the contract usage type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_TYPE_ID_NULLABLE)
	String getContractUsageType();
	
	/**
	 * @return the contract state
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_STATE_NULLABLE)
	BCnCustomerContractState getContractState();
	
	/**
	 * @return the user who changed the contract state
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_STATE_CHANGED_BY_NULLABLE)
	String getContractStateChangedByUserName();

	/**
	 * @return the date when the contract state was changed
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_STATE_CHANGED_AT_NULLABLE)
	Date getContractStateChangedAt();

	/**
	 * @return the contract extension type
	 */
	@Nullable(true)
	BCnCustomerContractExtensionType getContractExtensionType();
	
	/**
	 * @return the responsible user role
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_HISTORY_ENTITY.RESPONSIBLE_USER_ROLE_DEF_ID_NULLABLE)
	BCnUserRole getResponsibleUserRole();
	
}
