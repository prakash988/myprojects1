package com.bcpraha.prj.sdbp.bl.facade.to.admin.car;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCarModelSetITO}
 * </p>
 * <p>
 * Description: Car model set ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.07.2023 10:27
 */
@PlTO
public interface BCiCarModelSetITO extends BCiInputDataObject {

	/**
	 * @return planning year
	 */
	@Nullable(false)
	Integer getYear();

	/**
	 * Gets planning instrument type
	 *
	 * @return Planning instrument type
	 */
	@Nullable(BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.PLANNING_INSTRUMENT_TYPE_NULLABLE)
	BCnPlanningInstrumentType getPlanningInstrumentType();

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/**
	 * @return car model id list
	 */
	List<BCcDataId> getCarModelIdList();

}
