package com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiCustomerBranchDetailOTO}
 * </p>
 * <p>
 * Description: Customer brand detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.03.2021 13:14
 */
@PlTO
@BlTO
public interface BCiCustomerBranchDetailOTO extends BCiOutputDataObject, BCiMarketContextAwareOTO, BCiVersionable {

	/**
	 * Gets identifier of the customer branch
	 *
	 * @return identifier of the customer branch
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_ID_NULLABLE)
	BCcDataId getCustomerBranchId();

	/**
	 * @return the customer branch code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_CODE_LENGTH)
	String getCustomerBranchCode();

	/**
	 * @return the customer branch name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_NAME_LENGTH)
	String getCustomerBranchName();

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/**
	 * @return the customer branch externalCode
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_BRANCH_ENTITY.EXTERNAL_CUSTOMER_BRANCH_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCU_CUSTOMER_BRANCH_ENTITY.EXTERNAL_CUSTOMER_BRANCH_CODE_LENGTH)
	String getExternalCustomerBranchCode();


	/* Field permission */

	/**
	 * @return the active field permission level
	 */
	BCnPermissionLevel getActiveFieldPermissionLevel();

	/* Action permissions */

	/**
	 * Indicates whether customer branch can be modified or not
	 *
	 * @return permission level for the customer branch modification
	 */
	BCnPermissionLevel getCustomerBranchModificationPermissionLevel();

	/**
	 * Indicates whether customer branch be deleted or not
	 *
	 * @return permission level for the customer branch deletion
	 */
	BCnPermissionLevel getCustomerBranchDeletionPermissionLevel();

}
