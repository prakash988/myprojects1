package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;

/**
 * <p>
 * Title: {@link BCiPromoteActionStatisticsDataOTO}
 * </p>
 * <p>
 * Description: Promote action statistics data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.08.2019 11:10
 */
@PlTO
public interface BCiPromoteActionStatisticsDataOTO extends BCiOutputDataObject {

	/**
	 * @return identifier of the promote action version
	 */
	@NotNull
	BCcDataId getPromoteActionVersionId();

	/**
	 * Gets data source type
	 *
	 * @return data source type
	 */
	@NotNull
	String getDataSourceType();

	/**
	 * @return brand filter type
	 */
	@NotNull
	BCnPromoteActionCarBrand getPromoteActionCarBrand();

	/**
	 * @return primary grouping type
	 */
	@NotNull
	BCnPromoteActionStatisticsGroupingType getPrimaryGroupingType();

	/**
	 * @return secondary grouping type
	 */
	BCnPromoteActionStatisticsGroupingType getSecondaryGroupingType();

	/**
	 * @return is forecast included
	 */
	boolean isForecastIncluded();

	/**
	 * @return item list
	 */
	@NotNull
	@Valid
	List<BCiPromoteActionStatisticsItemOTO> getItemList();

	/* Permissions */

	/**
	 * @return promote action brand modification permission level
	 */
	BCnPermissionLevel getPromoteActionCarBrandFilterModificationPermissionLevel();

	/**
	 * @return promote action statistics generation permission level
	 */
	BCnPermissionLevel getPromoteActionStatisticsGenerationPermissionLevel();

	/**
	 * @return external action data updating permission level
	 */
	BCnPermissionLevel getExternalActionDataUpdatingPermissionLevel();

}
