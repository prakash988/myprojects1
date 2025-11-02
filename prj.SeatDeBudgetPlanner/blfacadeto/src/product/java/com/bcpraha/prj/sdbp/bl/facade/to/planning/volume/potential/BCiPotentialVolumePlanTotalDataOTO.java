package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanTotalDataOTO}
 * </p>
 * <p>
 * Description: Potential based volume plan section data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.09.2021 14:34
 */
@PlTO
public interface BCiPotentialVolumePlanTotalDataOTO extends BCiOutputDataObject {

	/**
	 * @return potential  volume plan id
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	BCcDataId getPotentialVolumePlanId();

	/**
	 * @return selected potential selection list
	 */
	List<BCcDataId> getSelectedPotentialVolumePlanningSectionList();

	/**
	 * @return section selection list
	 */
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> getPotentialVolumePlanningSectionList();

	/**
	 * @return car model data
	 */
	@Valid
	BCiPotentialVolumePlanCarModelDataOTO getCarModelData();

}
