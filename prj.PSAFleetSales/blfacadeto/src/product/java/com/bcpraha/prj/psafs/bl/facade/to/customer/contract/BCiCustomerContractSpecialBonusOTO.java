package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiCustomerContractSpecialBonusOTO}
 * </p>
 * <p>
 * Description: The customer contract special bonus OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 21. 12. 2015 14:49:54
 * @version $Rev$
 */
@PlTO(idProperty = "id")
public interface BCiCustomerContractSpecialBonusOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return <code>true</code> if the special bonus is used within the car bonus application
	 */
	boolean isUsed();
	
	/**
	 * @return the additional information (e.g. the name of the application where the bonus can be applied for)
	 */
	String getAdditionalInfo();

	/* Action securities */

	/**
	 * @return permission level for modification of the special bonus
	 */
	BCnPermissionLevel getCustomerContractSpecialBonusModificationPermissionLevel();

}
