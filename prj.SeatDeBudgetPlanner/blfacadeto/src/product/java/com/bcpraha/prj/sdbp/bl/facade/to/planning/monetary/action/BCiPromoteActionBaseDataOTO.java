package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSalesType;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiPromoteActionBaseDataOTO}
 * </p>
 * <p>
 * Description: Promote action base data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.07.2019 14:12
 */
@PlTO
@BlTO
public interface BCiPromoteActionBaseDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return promote action id
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_ID_NULLABLE)
	BCcDataId getPromoteActionId();

	/**
	 * @return the name of the promote action
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_NAME_LENGTH)
	String getPromoteActionName();

	/**
	 * @return planning year
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_ENTITY.PLANNING_YEAR_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, Integer> getPlanningYear();

	/**
	 * @return promote action car brand
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_CAR_BRAND_NULLABLE)
	BCnPromoteActionCarBrand getPromoteActionCarBrand();

	/**
	 * @return baseline budget
	 */
	BCiKeyValueOTO<BCcDataId, String> getBaselineBudget();

	/**
	 * @return promote action type id
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_TYPE_ID_NULLABLE)
	BCcDataId getPromoteActionTypeId();

	/**
	 * @return promote action type group list
	 */
	@Valid
	@NotNull
	List<BCiPromoteActionTypeGroupItemOTO> getAvailableCarRelatedPromoteActionTypeGroupList();

	/**
	 * @return promote action type group list
	 */
	@Valid
	@NotNull
	List<BCiPromoteActionTypeGroupItemOTO> getAvailableCarUnrelatedPromoteActionTypeGroupList();

	/**
	 * @return the data source type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_ENTITY.DATA_SOURCE_TYPE_NULLABLE)
	BCnDataSourceType getDataSourceType();

	/**
	 * @return available data source type list
	 */
	@NotNull
	List<BCnDataSourceType> getAvailableDataSourceTypeList();

	/**
	 * @return sales type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_ENTITY.SALES_TYPE_NULLABLE)
	BCnPromoteActionSalesType getSalesType();

	/**
	 * @return available data source type list
	 */
	@NotNull
	List<BCnPromoteActionSalesType> getAvailableSalesTypeList();

	/**
	 * @return list of field descriptors
	 */
	@Valid
	List<BCiFieldDescriptorOTO> getFieldDescriptorList();

	/* Permissions */

	/**
	 * @return planning year modification permission level
	 */
	BCnPermissionLevel getPlanningYearModificationPermissionLevel();

	/**
	 * @return modification permission for promote action car brand
	 */
	BCnPermissionLevel getPromoteActionCarBrandModificationPermissionLevel();

	/**
	 * @return modification permission for baseline budget
	 */
	BCnPermissionLevel getBaselineBudgetModificationPermissionLevel();

	/**
	 * @return type modification permission level
	 */
	BCnPermissionLevel getPromoteActionTypeModificationPermissionLevel();

	/**
	 * @return modification permission for data source type field
	 */
	BCnPermissionLevel getDataSourceTypeModificationPermissionLevel();

	/**
	 * @return modification permission for sales type field
	 */
	BCnPermissionLevel getSaleTypeModificationPermissionLevel();

}
