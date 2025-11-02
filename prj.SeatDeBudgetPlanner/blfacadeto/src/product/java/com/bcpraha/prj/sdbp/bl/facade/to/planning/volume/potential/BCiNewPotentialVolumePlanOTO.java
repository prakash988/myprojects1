package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;

/**
 * <p>
 * Title: {@link BCiNewPotentialVolumePlanOTO}
 * </p>
 * <p>
 * Description: New potential  volume plan OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.09.2021 14:07
 */
@PlTO
public interface BCiNewPotentialVolumePlanOTO extends BCiOutputDataObject {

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
	 * @return available data source type list
	 */
	@NotNull
	List<BCnDataSourceType> getAvailableDataSourceTypeList();

	/**
	 * @return creation type
	 */
	@NotNull
	BCnPotentialVolumeCreationType getCreationType();

	/**
	 * @return source potential base volume plan
	 */
	BCiKeyValueOTO<BCcDataId, String> getSourcePotentialVolumePlan();
}
