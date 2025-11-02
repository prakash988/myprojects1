package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiCustomerContractPeriodOTO}
 * </p>
 * <p>
 * Description: Customer contract period OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 10. 1. 2014 15:12:18
 */
@PlTO(idProperty = "id")
public interface BCiCustomerContractPeriodOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/* Action securities */

	/**
	 * Indicates whether "customer contract period" can be modified or not
	 *
	 * @return permission level for the "customer contract period" modification
	 */
	BCnPermissionLevel getCustomerContractPeriodModificationPermissionLevel();

	/**
	 * Indicates whether "customer contract period" can be split or not
	 *
	 * @return permission level for the "customer contract period" splitting
	 */
	BCnPermissionLevel getCustomerContractPeriodSplittingPermissionLevel();

	/**
	 * Indicates whether "car model" can be added or not
	 *
	 * @return permission level for the "car model" adding
	 */
	BCnPermissionLevel getCarModelAddingPermissionLevel();

	/**
	 * Indicates whether "car model" can be assigned or not
	 *
	 * @return permission level for the "car model" assigned
	 */
	BCnPermissionLevel getCarModelAssigningPermissionLevel();

	/**
	 * Indicates whether "car model" can be removed or not
	 *
	 * @return permission level for the "car model" removal
	 */
	BCnPermissionLevel getCarModelRemovalPermissionLevel();

}
