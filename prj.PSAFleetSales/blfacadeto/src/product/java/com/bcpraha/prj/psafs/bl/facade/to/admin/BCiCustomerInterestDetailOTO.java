package com.bcpraha.prj.psafs.bl.facade.to.admin;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerInterestDetailOTO}
 * </p>
 * <p>
 * Description: User detail
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jiri.pergl
 * @date 10.6.2013 15:36:12
 * @version $Rev: 526 $
 */

@PlTO
public interface BCiCustomerInterestDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * Gets identifier of the customer interest
	 * 
	 * @return identifier of the customer interest
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_ID_NULLABLE)
	BCcDataId getCustomerInterestId();

	/**
	 * @return the type of the customer interest
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.CUSTOMER_INTEREST_TYPE_NULLABLE)
	BCnCustomerInterestType getCustomerInterestType();

	/**
	 * @return the customer interest group name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_GROUP_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getCustomerInterestGroup();

	/**
	 * @return the customer interest name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_NAME_LENGTH)
	String getCustomerInterestName();

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/* Action permissions */

	/**
	 * Indicates whether customer interest can be modified or not
	 * 
	 * @return permission level for the customer interest modification
	 */
	BCnPermissionLevel getCustomerInterestModificationPermissionLevel();

	/**
	 * Indicates whether customer interest be deleted or not
	 * 
	 * @return permission level for the customer interest deletion
	 */
	BCnPermissionLevel getCustomerInterestDeletionPermissionLevel();

	/* Field permissions */

	/**
	 * Indicates whether customer interest type can be modified or not
	 * 
	 * @return permission level for the customer interest type modification
	 */
	BCnPermissionLevel getCustomerInterestTypeModificationPermissionLevel();
	
}
