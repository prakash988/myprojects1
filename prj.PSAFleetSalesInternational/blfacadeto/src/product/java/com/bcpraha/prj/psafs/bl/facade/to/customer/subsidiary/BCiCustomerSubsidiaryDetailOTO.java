package com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerSubsidiaryDetailOTO}
 * </p>
 * <p>
 * Description: Customer subsidiary detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.02.2022 16:48
 */
@PlTO
@BlTO
public interface BCiCustomerSubsidiaryDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return customer relation id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_RELATION_ENTITY.CUSTOMER_RELATION_ID_NULLABLE)
	BCcDataId getCustomerRelationId();

	/**
	 * @return customer id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_RELATION_ENTITY.MASTER_CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();

	/**
	 * @return the identifier of the customer (slave)
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_RELATION_ENTITY.SLAVE_CUSTOMER_ID_NULLABLE)
	BCiCustomerSubsidiaryKeyValueOTO getSubsidiary();

	/**
	 * @return the valid since
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_RELATION_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the valid until
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_RELATION_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * @return the permission level for modification of subsidiary
	 */
	BCnPermissionLevel getCustomerSubsidiaryModificationPermissionLevel();

	/**
	 * @return the permission level for deletion of subsidiary
	 */
	BCnPermissionLevel getCustomerSubsidiaryDeletionPermissionLevel();

	/**
	 * @return the permission level for viewing of valid until
	 */
	BCnPermissionLevel getViewValidUntilPermissionLevel();

}
