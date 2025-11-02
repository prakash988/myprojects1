package com.bcpraha.prj.sdbp.bl.common.planning.volume;

import com.bcpraha.common.util.datatype.BCcDateRange;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanCarCondition}
 * </p>
 * <p>
 * Description: Potential volume plan car condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.10.2021 12:17
 */
public interface BCiPotentialVolumePlanCarCondition {

	/**
	 * @return car record used
	 */
	boolean isCarRecordUsed();

	/**
	 * @return is actual customer delivery null
	 */
	Boolean getActualCustomerDeliveryDateNull();

	/**
	 * @return is actual customer delivery date
	 */
	BCcDateRange getActualCustomerDeliveryDate();

	/**
	 * @return is actual transship point departure date null
	 */
	Boolean getActualTransshipPointDepartureDateNull();

	/**
	 * @return actual transship point departure date
	 */
	BCcDateRange getActualTransshipPointDepartureDate();

}
