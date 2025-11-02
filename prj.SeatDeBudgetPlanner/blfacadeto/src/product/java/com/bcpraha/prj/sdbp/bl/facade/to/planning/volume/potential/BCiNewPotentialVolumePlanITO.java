package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;

/**
 * <p>
 * Title: {@link BCiNewPotentialVolumePlanITO}
 * </p>
 * <p>
 * Description: New potential base volume plan ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.09.2021 13:53
 */
@PlTO
public interface BCiNewPotentialVolumePlanITO extends BCiInputDataObject {

	/**
	 * @return planning instrument input id
	 */
	@NotNull
	BCcDataId getPlanningInstrumentInputId();

	/**
	 * @return data source type
	 */
	@NotNull
	BCnDataSourceType getDataSourceType();

	/**
	 * @return source potential volume plan id
	 */
	BCcDataId getSourcePotentialVolumePlanId();

}
