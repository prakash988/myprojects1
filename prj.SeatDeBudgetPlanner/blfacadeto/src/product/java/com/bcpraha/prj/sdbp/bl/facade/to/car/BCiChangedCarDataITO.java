package com.bcpraha.prj.sdbp.bl.facade.to.car;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiDateValueHistoryITO;

/**
 * <p>
 * Title: {@link BCiChangedCarDataITO}
 * </p>
 * <p>
 * Description: Changed car data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.09.2021 12:45
 */
@PlTO
public interface BCiChangedCarDataITO extends BCiInputDataObject {

	/**
	 * @return the planned transship point arrival date value
	 */
	@Valid
	@Nullable(true)
	BCiDateValueHistoryITO getPlannedTransshipPointArrivalDateValue();

	/**
	 * @return corrected actual planned transship point arrival data
	 */
	@Valid
	@Nullable(true)
	BCiDateValueHistoryITO getCorrectedActualTransshipPointArrivalDateValue();

	/**
	 * @return the planned transship point departure value
	 */
	@Valid
	@Nullable(true)
	BCiDateValueHistoryITO getPlannedTransshipPointDepartureDateValue();

	/**
	 * @return the corrected actual planned transship point departure date value
	 */
	@Valid
	@Nullable(true)
	BCiDateValueHistoryITO getCorrectedActualTransshipPointDepartureDateValue();

	/**
	 * @return the planned stock arrival date value
	 */
	@Valid
	@Nullable(true)
	BCiDateValueHistoryITO getPlannedStockArrivalDateValue();

	/**
	 * @return the corrected actual stock arrival date value
	 */
	@Valid
	@Nullable(true)
	BCiDateValueHistoryITO getCorrectedActualStockArrivalDateValue();

	/**
	 * @return the planned customer delivery date value
	 */
	@Valid
	@Nullable(true)
	BCiDateValueHistoryITO getPlannedCustomerDeliveryDateValue();

}
