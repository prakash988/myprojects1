package com.bcpraha.prj.sdbp.bl.facade.to.admin.customer;

import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryIncentiveType;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerCategoryStructureMemberDetailOTO}
 * </p>
 * <p>
 * Description: Customer category structure category member detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.07.2023 12:43
 */
@PlTO
@BlTO
public interface BCiCustomerCategoryStructureMemberDetailOTO extends BCiOutputDataObject {

	/**
	 * @return customer category id
	 */
	@Nullable(BCcgTOConstraintMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE
			&& BCcgTOConstraintMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	BCcDataId getCustomerCategoryId();

	/**
	 * @return customer category code
	 */
	@Nullable(BCcgTOConstraintMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE
			&& BCcgTOConstraintMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_CODE_LENGTH)
	String getCustomerCategoryCode();

	/**
	 * @return customer category name
	 */
	@Nullable(BCcgTOConstraintMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE
			&& BCcgTOConstraintMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_NAME_LENGTH)
	String getCustomerCategoryName();

	/**
	 * @return is channel
	 */
	boolean isChannel();

	/**
	 * Gets parent customer category.
	 *
	 * @return the parent customer category
	 */
	@Nullable(true)
	BCiKeyValueOTO<BCcDataId, String> getParentCustomerCategory();

	/**
	 * Gets customer cluster.
	 *
	 * @return customer cluster
	 */
	@Nullable(BCcgTOConstraintMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CLUSTER_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getCustomerCluster();

	/**
	 * Gets customer category group.
	 *
	 * @return customer category group
	 */
	@Nullable(BCcgTOConstraintMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_KPI_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getCustomerCategoryKpi();

	/**
	 * Gets description.
	 *
	 * @return description description
	 */
	@Nullable(BCcgTOConstraintMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.DESCRIPTION_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.DESCRIPTION_LENGTH)
	String getDescription();

	/**
	 * @return is demo car customer category
	 */
	boolean isDemoCarCustomerCategory();

	/**
	 * @return incentive type
	 */
	@Nullable(BCcgTOConstraintMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.INCENTIVE_TYPE_NULLABLE)
	BCnCustomerCategoryIncentiveType getIncentiveType();

	/**
	 * @return is active
	 */
	boolean isActive();

	/**
	 * Gets created by user name.
	 *
	 * @return the created by user name
	 */
	String getCreatedByUserName();

	/**
	 * Gets created at.
	 *
	 * @return created at
	 */
	Date getCreatedAt();

	/**
	 * Gets changed by user name.
	 *
	 * @return the changed by user name
	 */
	String getChangedByUserName();

	/**
	 * Gets changed at.
	 *
	 * @return changed at
	 */
	Date getChangedAt();

	/* Field permissions */

	/**
	 * Gets customer category code field permission level.
	 *
	 * @return the customer category code field permission level
	 */
	BCnPermissionLevel getCustomerCategoryCodeFieldPermissionLevel();

	/**
	 * Gets customer category name field permission level.
	 *
	 * @return the customer category name field permission level
	 */
	BCnPermissionLevel getCustomerCategoryNameFieldPermissionLevel();

	/**
	 * Gets parent customer category field permission level.
	 *
	 * @return the parent customer category field permission level
	 */
	BCnPermissionLevel getParentCustomerCategoryFieldPermissionLevel();

	/**
	 * Gets customer cluster field permission level.
	 *
	 * @return the customer cluster field permission level
	 */
	BCnPermissionLevel getCustomerClusterFieldPermissionLevel();

	/**
	 * Gets customer category kpi field permission level.
	 *
	 * @return the customer category kpi field permission level
	 */
	BCnPermissionLevel getCustomerCategoryKpiFieldPermissionLevel();

	/**
	 * Gets "is demo car customer category" field permission level.
	 *
	 * @return the "is demo car customer category" field permission level
	 */
	BCnPermissionLevel getIsDemoCarCustomerCategoryFieldPermissionLevel();

	/**
	 * Gets "incentive type" field permission level.
	 *
	 * @return the "incentive type" field permission level
	 */
	BCnPermissionLevel getIncentiveTypeFieldPermissionLevel();

	/**
	 * Gets activity field permission level.
	 *
	 * @return the activity field permission level
	 */
	BCnPermissionLevel getActivityFieldPermissionLevel();

	/* Permissions */

	/**
	 * Gets customer category structure member modification permission level.
	 *
	 * @return the customer category structure member modification permission level
	 */
	BCnPermissionLevel getCustomerCategoryStructureMemberModificationPermissionLevel();

	/**
	 * Gets customer category structure member deletion permission level.
	 *
	 * @return the customer category structure member deletion permission level
	 */
	BCnPermissionLevel getCustomerCategoryStructureMemberDeletionPermissionLevel();

}
