package com.bcpraha.prj.sdbp.bl.facade.to.car;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiBulkModifyCarDataOTO}
 * </p>
 * <p>
 * Description: Bulk modify car data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.09.2021 12:39
 */
@PlTO
public interface BCiBulkModifyCarDataOTO extends BCiOutputDataObject {

	/**
	 * @return number of selected car entries
	 */
	Integer getSelectedCarCount();

	/**
	 * Indicates whether "PlannedTransshipPointArrivalDate" can be modified or not
	 *
	 * @return permission level for the "PlannedTransshipPointArrivalDate" modification
	 */
	BCnPermissionLevel getPlannedTransshipPointArrivalDateModificationPermissionLevel();

	/**
	 * Indicates whether "CorrectedActualTransshipPointArrivalDate" can be modified or not
	 *
	 * @return permission level for the "CorrectedActualTransshipPointArrivalDate" modification
	 */
	BCnPermissionLevel getCorrectedActualTransshipPointArrivalDateModificationPermissionLevel();

	/**
	 * Indicates whether "PlannedTransshipPointDepartureDate" can be modified or not
	 *
	 * @return permission level for the "PlannedTransshipPointDepartureDate" modification
	 */
	BCnPermissionLevel getPlannedTransshipPointDepartureDateModificationPermissionLevel();

	/**
	 * Indicates whether "CorrectedActualTransshipPointDepartureDate" can be modified or not
	 *
	 * @return permission level for the "CorrectedActualTransshipPointDepartureDate" modification
	 */
	BCnPermissionLevel getCorrectedActualTransshipPointDepartureDateModificationPermissionLevel();

	/**
	 * Indicates whether "PlannedStockArrivalDate" can be modified or not
	 *
	 * @return permission level for the "PlannedStockArrivalDate" modification
	 */
	BCnPermissionLevel getPlannedStockArrivalDateModificationPermissionLevel();

	/**
	 * Indicates whether "CorrectedActualStockArrivalDate" can be modified or not
	 *
	 * @return permission level for the "CorrectedActualStockArrivalDate" modification
	 */
	BCnPermissionLevel getCorrectedActualStockArrivalDateModificationPermissionLevel();

	/**
	 * Indicates whether "PlannedCustomerDeliveryDate" can be modified or not
	 *
	 * @return permission level for the "PlannedCustomerDeliveryDate" modification
	 */
	BCnPermissionLevel getPlannedCustomerDeliveryDateModificationPermissionLevel();
}
