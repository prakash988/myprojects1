package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanningSectionConditionsOTO}
 * </p>
 * <p>
 * Description: BCiPotential volume planning section OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.10.2021 10:11
 */
@PlTO
public interface BCiPotentialVolumePlanningSectionConditionsOTO extends BCiOutputDataObject {

	/**
	 * @return importer arrival date condition
	 */
	@Valid
	BCiPotentialVolumePlanningSectionDateConditionOTO getImporterArrivalDateCondition();

	/**
	 * @return importer arrival date condition
	 */
	@Valid
	BCiPotentialVolumePlanningSectionDateConditionOTO getStockArrivalDateCondition();

	/**
	 * @return customer category condition
	 */
	@Valid
	BCiPotentialVolumePlanningSectionConditionOTO<BCiKeyValueOTO<BCcDataId, String>> getCustomerCategoryCondition();

	/**
	 * @return customer category condition
	 */
	@Valid
	BCiPotentialVolumePlanningSectionConditionOTO<String> getNadinActionCondition();

	/**
	 * @return selling dealer condition
	 */
	@Valid
	BCiPotentialVolumePlanningSectionConditionOTO<BCiKeyValueOTO<BCcDataId, String>> getSellingDealerCondition();

	/**
	 * @return supplier dealer condition
	 */
	@Valid
	BCiPotentialVolumePlanningSectionConditionOTO<BCiKeyValueOTO<BCcDataId, String>> getSupplierDealerCondition();
}
