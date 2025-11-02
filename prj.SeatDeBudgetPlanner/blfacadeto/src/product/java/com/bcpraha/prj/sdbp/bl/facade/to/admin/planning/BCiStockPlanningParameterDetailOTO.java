package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiStockPlanningParameterDetailOTO}
 * </p>
 * <p>
 * Description: Stock planning parameter detail
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 12:46
 */
@PlTO
@BlTO
public interface BCiStockPlanningParameterDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return standard planning parameter id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_STOCK_PP_ENTITY.STOCK_PLANNING_PARAM_ID_NULLABLE)
	BCcDataId getStockPlanningParameterId();

	/**
	 * @return code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_STOCK_PP_ENTITY.STOCK_PLANNING_PARAM_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPL_STOCK_PP_ENTITY.STOCK_PLANNING_PARAM_CODE_LENGTH)
	String getStockPlanningParameterCode();

	/**
	 * @return car model list
	 */
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> getCarModelList();

	/**
	 * @return car model list
	 */
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> getCustomerCategoryList();

	/**
	 * @return valid since
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_STOCK_PP_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return valid until
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_STOCK_PP_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * @return stock in days
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_STOCK_PP_ENTITY.STOCK_IN_DAYS_NULLABLE)
	@Min(0)
	Integer getStockInDays();

	/**
	 * @return active
	 */
	boolean isActive();

	/**
	 * @return list of field descriptors
	 */
	@Valid
	List<BCiFieldDescriptorOTO> getFieldDescriptorList();

	/* Field permissions */

	/**
	 * @return car model list field permission
	 */
	BCnPermissionLevel getCarModelListFieldPermissionLevel();

	/**
	 * @return car model list field permission
	 */
	BCnPermissionLevel getCustomerCategoryListFieldPermissionLevel();

	/**
	 * @return valid since field permission
	 */
	BCnPermissionLevel getValidSinceFieldPermissionLevel();

	/**
	 * @return valid until field permission
	 */
	BCnPermissionLevel getValidUntilFieldPermissionLevel();

	/**
	 * @return valid until field permission
	 */
	BCnPermissionLevel getActiveFieldPermissionLevel();

	/* Action permissions */

	/**
	 * Indicates whether stock planning parameter can be created or not
	 *
	 * @return permission level for the stock planning parameter creation
	 */
	BCnPermissionLevel getStockPlanningParameterCreationPermissionLevel();

	/**
	 * Indicates whether stock planning parameter can be modified or not
	 *
	 * @return permission level for the stock planning parameter modification
	 */
	BCnPermissionLevel getStockPlanningParameterModificationPermissionLevel();

	/**
	 * Indicates whether stock planning parameter be deleted or not
	 *
	 * @return permission level for the stock planning parameter deletion
	 */
	BCnPermissionLevel getStockPlanningParameterDeletionPermissionLevel();

}
