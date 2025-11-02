package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>Title: {@link BCiCustomerCreationResultOTO}</p>
 * <p>Description: The customer creation result OTO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 30. 7. 2014 15:34:57
 */
@PlTO
public interface BCiCustomerCreationResultOTO extends BCiOutputDataObject {

	/**
	 * @return The identifier of the new customer
	 */
	BCcDataId getCustomerId();

	/* Action securities */

	/**
	 * @return the permission level
	 */
	BCnPermissionLevel getCopyAndLinkCustomerWithOtherMandantPermissionLevel();

}
