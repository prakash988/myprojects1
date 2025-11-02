package com.bcpraha.prj.sdbp.bl.facade.to.admin.customer;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryIncentiveType;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerCategoryStructureMemberITO}
 * </p>
 * <p>
 * Description: Customer category structure common member detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.07.2023 12:48
 */
@PlTO
public interface BCiCustomerCategoryStructureMemberITO extends BCiInputDataObject {

	/**
	 * @return financial approval type id
	 */
	@Nullable(true)
	BCcDataId getCustomerCategoryStructureId();

	/**
	 * @return transaction id
	 */
	@Nullable(false)
	BCcDataId getTransactionId();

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
	 * Gets parent customer category.
	 *
	 * @return the parent customer category
	 */
	@Nullable(BCcgTOConstraintMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.PARENT_CUSTOMER_CATEGORY_ID_NULLABLE)
	BCcDataId getParentCustomerCategoryId();

	/**
	 * @return customer cluster
	 */
	@Nullable(BCcgTOConstraintMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CLUSTER_ID_NULLABLE)
	BCcDataId getCustomerClusterId();

	/**
	 * @return customer category kpi
	 */
	@Nullable(BCcgTOConstraintMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_KPI_ID_NULLABLE)
	BCcDataId getCustomerCategoryKpiId();

	/**
	 * @return description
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

}
