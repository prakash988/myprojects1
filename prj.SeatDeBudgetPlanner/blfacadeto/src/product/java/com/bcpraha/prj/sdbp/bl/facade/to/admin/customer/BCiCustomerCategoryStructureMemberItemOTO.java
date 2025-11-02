package com.bcpraha.prj.sdbp.bl.facade.to.admin.customer;

import java.util.Date;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryIncentiveType;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiTreeItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerCategoryStructureMemberItemOTO}
 * </p>
 * <p>
 * Description: Customer category structure item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.07.2023 10:31
 */
@PlTO(idProperty = "customerCategoryId")
public interface BCiCustomerCategoryStructureMemberItemOTO extends BCiTreeItemOTO<BCiCustomerCategoryStructureMemberItemOTO> {

	/**
	 * Gets customer category id.
	 *
	 * @return customer category id
	 */
	BCcDataId getCustomerCategoryId();

	/**
	 * Gets customer category name.
	 *
	 * @return customer category name
	 */
	String getCustomerCategoryName();

	/**
	 * Gets customer category code.
	 *
	 * @return get customer category code
	 */
	String getCustomerCategoryCode();

	/**
	 * Gets description.
	 *
	 * @return description description
	 */
	String getDescription();

	/**
	 * @return is demo car customer category
	 */
	Boolean getIsDemoCarCustomerCategory();

	/**
	 * @return incentive type
	 */
	BCnCustomerCategoryIncentiveType getIncentiveType();

	/**
	 * @return is channel
	 */
	boolean isChannel();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * Gets created by user name.
	 *
	 * @return createdByUserName created by user name
	 */
	String getCreatedByUserName();

	/**
	 * Gets created at.
	 *
	 * @return createdAt created at
	 */
	Date getCreatedAt();

	/**
	 * Gets changed by user name.
	 *
	 * @return changedByUserName changed by user name
	 */
	String getChangedByUserName();

	/**
	 * Gets changed at.
	 *
	 * @return changedAt changed at
	 */
	Date getChangedAt();

	/**
	 * Gets customer category group data map.
	 *
	 * @return customer category group data map
	 */
	Map<String, Boolean> getCustomerCategoryKpiValueMap();

	/**
	 * Gets customer cluster data map.
	 *
	 * @return customer cluster data map
	 */
	Map<String, Boolean> getCustomerClusterValueMap();

	/* Permissions */

	/**
	 * Gets customer category structure member creation permission level.
	 *
	 * @return the customer category structure member creation permission level
	 */
	BCnPermissionLevel getCustomerCategoryStructureMemberCreationPermissionLevel();

	/**
	 * Gets customer category structure member deletion permission level.
	 *
	 * @return the customer category structure member deletion permission level
	 */
	BCnPermissionLevel getCustomerCategoryStructureMemberDeletionPermissionLevel();

	/**
	 * Gets customer category structure member modification permission level.
	 *
	 * @return the customer category structure member modification permission level
	 */
	BCnPermissionLevel getCustomerCategoryStructureMemberModificationPermissionLevel();

}
