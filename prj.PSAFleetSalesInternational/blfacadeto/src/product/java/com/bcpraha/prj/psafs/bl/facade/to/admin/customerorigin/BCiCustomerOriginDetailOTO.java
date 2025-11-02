package com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiCustomerOriginDetailOTO}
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
public interface BCiCustomerOriginDetailOTO extends BCiOutputDataObject, BCiMarketContextAwareOTO, BCiVersionable {

	/**
	 * Gets identifier of the customer origin
	 *
	 * @return identifier of the customer origin
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_ID_NULLABLE)
	BCcDataId getCustomerOriginId();

	/**
	 * @return the customer origin code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_CODE_LENGTH)
	String getCustomerOriginCode();

	/**
	 * @return the customer origin externalCode
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.EXTERNAL_CUSTOMER_ORIGIN_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.EXTERNAL_CUSTOMER_ORIGIN_CODE_LENGTH)
	String getExternalCustomerOriginCode();

	/**
	 * @return the customer origin name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_NAME_LENGTH)
	String getCustomerOriginName();

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/**
	 * @return customer care type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.CUSTOMER_CARE_TYPE_NULLABLE)
	BCnCustomerCareType getCustomerCareType();


	/* Field permission */

	/**
	 * @return the active field permission level
	 */
	BCnPermissionLevel getActiveFieldPermissionLevel();

	/**
	 * @return the customer care field permission level
	 */
	BCnPermissionLevel getCustomerCareFieldPermissionLevel();

	/* Action permissions */

	/**
	 * Indicates whether customer origin can be modified or not
	 *
	 * @return permission level for the customer origin modification
	 */
	BCnPermissionLevel getCustomerOriginModificationPermissionLevel();

	/**
	 * Indicates whether customer origin be deleted or not
	 *
	 * @return permission level for the customer origin deletion
	 */
	BCnPermissionLevel getCustomerOriginDeletionPermissionLevel();

}
