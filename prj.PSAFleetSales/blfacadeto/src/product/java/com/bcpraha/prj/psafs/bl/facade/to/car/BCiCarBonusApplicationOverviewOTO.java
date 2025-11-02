package com.bcpraha.prj.psafs.bl.facade.to.car;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationFaultType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;

/**
 * <p>
 * Title: {@link BCiCarBonusApplicationOverviewOTO}
 * </p>
 * <p>
 * Description: The car bonus application overview OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 22.03.2019 11:34
 */
@PlTO
public interface BCiCarBonusApplicationOverviewOTO extends BCiOutputDataObject {

	/**
	 * @return the selected dealer or null (typically in case of the dealer users)
	 */
	BCiKeyValueOTO<BCcDataId, String> getSelectedDealer();

	/* Overview items*/

	/**
	 * @return the information about the applications is the state {@link BCnCarBonusApplicationState#INCOMPLETE}
	 */
	BCiCarBonusApplicationOverviewItemOTO getIncomplete();

	/**
	 * @return the information about the applications is the state {@link BCnCarBonusApplicationState#FAULTY}
	 */
	BCiCarBonusApplicationOverviewItemOTO getFaulty();

	/**
	 * @return the information about the applications with the fault type {@link BCnCarBonusApplicationFaultType#SALES_CONTRACT_DATE}
	 */
	BCiCarBonusApplicationOverviewItemOTO getSalesContractDateFault();

	/**
	 * @return the information about the applications with the fault type {@link BCnCarBonusApplicationFaultType#LCDV_CODE}
	 */
	BCiCarBonusApplicationOverviewItemOTO getLcdvCodeFault();

	/**
	 * @return the information about the applications with the fault type {@link BCnCarBonusApplicationFaultType#CUSTOMER_CONTRACT_USAGE_TYPE}
	 */
	BCiCarBonusApplicationOverviewItemOTO getCustomerContractUsageTypeFault();

	/**
	 * @return the information about the applications with the fault type {@link BCnCarBonusApplicationFaultType#BANK_PRODUCT}
	 */
	BCiCarBonusApplicationOverviewItemOTO getBankProductFault();

	/* Fields visibility permissions */

	/**
	 * @return the permission level for showing the selected dealer field
	 */
	BCnPermissionLevel getViewDealerPermissionLevel();

}
