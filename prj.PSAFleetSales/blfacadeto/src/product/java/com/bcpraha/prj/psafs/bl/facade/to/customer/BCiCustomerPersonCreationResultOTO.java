package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiCustomerPersonCreationResultOTO}
 * </p>
 * <p>
 * Description: The customer person creation result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 1. 2. 2016 11:44:33
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerPersonCreationResultOTO extends BCiOutputDataObject {

	/**
	 * @return The identifier of the new customer person
	 */
	BCcDataId getCustomerPersonId();

	/* Action securities */

	/**
	 * @return the permission level
	 */
	BCnPermissionLevel getCopyAndLinkCustomerPersonWithOtherMandantPermissionLevel();

}
