package com.bcpraha.prj.sdbp.bl.facade.planning.volume.potential;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSectionType;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanningTestParameter}
 * </p>
 * <p>
 * Description: Potential volume planning test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.10.2021 16:01
 */
public interface BCiPotentialVolumePlanningTestParameter extends BCiCommonTestParameter {

	/**
	 * @return potential volume plan id
	 */
	BCcDataId getPotentialVolumePlanId();

	/**
	 * @return potential volume planning section
	 */
	BCcDataId getPotentialVolumePlanningSectionId();

	/**
	 * @return planning instrument input id
	 */
	BCcDataId getPlanningInstrumentInputId();

	/**
	 * @return car model id
	 */
	BCcDataId getCarModelId();

	/**
	 * @return potential volume planning section type
	 */
	BCnPotentialVolumePlanningSectionType getPotentialVolumePlanningSectionType();

	/**
	 * @return data source type
	 */
	BCnDataSourceType getDataSourceType();

	/**
	 * @return stock arrival date
	 */
	Date getStockArrivalDate();

	/**
	 * @return importer arrival date
	 */
	Date getImporterArrivalDate();

	/**
	 * @return customer category id list
	 */
	List<BCcDataId> getCustomerCategoryIdList();

	/**
	 * @return nadin action code list
	 */
	List<String> getNadinActionCodeList();

	/**
	 * @return selling dealer id list
	 */
	List<BCcDataId> getSellingDealerIdList();

	/**
	 * @return supplier dealer id list
	 */
	List<BCcDataId> getSupplierDealerIdList();

	/**
	 * @return expected exceptions
	 */
	BCiPotentialVolumePlanningExpectedExceptions getExpectedExceptions();
}
