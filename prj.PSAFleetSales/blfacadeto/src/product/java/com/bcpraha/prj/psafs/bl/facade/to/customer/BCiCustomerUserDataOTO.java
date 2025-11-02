package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerUserDataOTO}
 * </p>
 * <p>
 * Description: Customer user data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 8.12.2015 13:14:37
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerUserDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();

	/**
	 * @return the maximal number of customer users that could be created
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.MAX_CUSTOMER_USERS_NULLABLE)
	Integer getMaximalCustomerUserCount();

	/**
	 * @return the current number of already created customer users
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.MAX_CUSTOMER_USERS_NULLABLE)
	Integer getCurrentCustomerUserCount();

	/* Action securities */

	/**
	 * Indicates whether "customer user data" can be modified or not
	 * 
	 * @return permission level for the "customer user data" modification
	 */
	BCnPermissionLevel getCustomerUserDataModificationPermissionLevel();

}
