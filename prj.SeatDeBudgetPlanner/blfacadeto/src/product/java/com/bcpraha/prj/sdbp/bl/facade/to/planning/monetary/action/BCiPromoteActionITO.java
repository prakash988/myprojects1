package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSalesType;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiPromoteActionITO}
 * </p>
 * <p>
 * Description: Promote action ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.07.2019 14:31
 */
@PlTO
@BlTO
public interface BCiPromoteActionITO extends BCiInputDataObject {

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
	BCcDataId getPlanningYearId();

	/**
	 * @return promote action car brand
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_CAR_BRAND_NULLABLE)
	BCnPromoteActionCarBrand getPromoteActionCarBrand();

	/**
	 * @return baseline budget
	 */
	BCcDataId getBaselineBudgetId();

	/**
	 * @return promote action type id
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_TYPE_ID_NULLABLE)
	BCcDataId getPromoteActionTypeId();

	/**
	 * @return the data source type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_ENTITY.DATA_SOURCE_TYPE_NULLABLE)
	BCnDataSourceType getDataSourceType();

	/**
	 * @return sales type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_ENTITY.SALES_TYPE_NULLABLE)
	BCnPromoteActionSalesType getSalesType();

}
