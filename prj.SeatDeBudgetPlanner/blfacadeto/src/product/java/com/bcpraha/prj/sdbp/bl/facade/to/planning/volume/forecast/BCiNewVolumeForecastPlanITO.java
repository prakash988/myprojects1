package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewVolumeForecastPlanITO}
 * </p>
 * <p>
 * Description: New volume forecast plan OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.05.2022 14:46
 */
@PlTO
public interface BCiNewVolumeForecastPlanITO extends BCiInputDataObject {

	/**
	 * @return monthly planning instrument input id
	 */
	@NotNull
	BCcDataId getPlanningInstrumentInputId();

	/**
	 * @return the data source type
	 */
	@NotNull
	BCnDataSourceType getDataSourceType();

	/**
	 * @return document
	 */
	@NotNull
	BCcDataId getDocumentId();

	/**
	 * @return description
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PLANNING_SHEET_ENTITY.DESCRIPTION_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPL_PLANNING_SHEET_ENTITY.DESCRIPTION_LENGTH)
	String getDescription();

}
