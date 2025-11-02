package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSalesType;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedPromoteActionDataOTO}
 * </p>
 * <p>
 * Description: Changed promote action data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.02.2020 12:09
 */
@PlTO
public interface BCiChangedPromoteActionDataOTO extends BCiOutputDataObject {

	/**
	 * @return the data source type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_ENTITY.DATA_SOURCE_TYPE_NULLABLE)
	BCnDataSourceType getDataSourceType();

	/**
	 * @return default sales type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_ENTITY.SALES_TYPE_NULLABLE)
	BCnPromoteActionSalesType getSalesType();

	/**
	 * This TO might not be valid - it might contain default data for a new action/version (we can not user Valid annotation...)
	 *
	 * @return promote action version base data
	 */
	@NotNull
	BCiPromoteActionVersionBaseDataOTO getPromoteActionVersionBaseData();

	/* Field permissions */

	/**
	 * @return modification permission for data source type field
	 */
	BCnPermissionLevel getDataSourceTypeModificationPermissionLevel();

	/**
	 * @return modification permission for sales type field
	 */
	BCnPermissionLevel getSaleTypeModificationPermissionLevel();

}
