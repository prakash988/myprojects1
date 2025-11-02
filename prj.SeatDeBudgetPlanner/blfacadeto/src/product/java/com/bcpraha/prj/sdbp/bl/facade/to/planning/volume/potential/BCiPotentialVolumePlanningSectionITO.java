package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSectionType;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanningSectionITO}
 * </p>
 * <p>
 * Description: Potential volume planning section ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.10.2021 15:59
 */
@PlTO
@BlTO
public interface BCiPotentialVolumePlanningSectionITO extends BCiOutputDataObject {

	/**
	 * @return section name
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PLANNING_SECTION_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PLANNING_SECTION_NAME_LENGTH)
	String getPlanningSectionName();

	/**
	 * @return section type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PLANNING_SECTION_TYPE_NULLABLE)
	BCnPotentialVolumePlanningSectionType getPlanningSectionType();

	/**
	 * @return importer arrival date condition
	 */
	@Valid
	BCiPotentialVolumePlanningSectionDateConditionITO getImporterArrivalDateCondition();

	/**
	 * @return stock arrival date condition
	 */
	@Valid
	BCiPotentialVolumePlanningSectionDateConditionITO getStockArrivalDateCondition();

	/**
	 * @return customer category condition
	 */
	@Valid
	BCiPotentialVolumePlanningSectionCustomerCategoryConditionITO getCustomerCategoryCondition();

	/**
	 * @return nadin action condition
	 */
	@Valid
	BCiPotentialVolumePlanningSectionNadinActionConditionITO getNadinActionCondition();

	/**
	 * @return selling dealer condition
	 */
	@Valid
	BCiPotentialVolumePlanningSectionDealerConditionITO getSellingDealerCondition();

	/**
	 * @return supplier dealer condition
	 */
	@Valid
	BCiPotentialVolumePlanningSectionDealerConditionITO getSupplierDealerCondition();

	/**
	 * @return car model list
	 */
	@Valid
	List<BCiPotentialVolumePlanCarModelItemITO> getCarModelList();

}
