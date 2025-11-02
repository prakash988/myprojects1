package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractDetailOTO;

/**
 * <p>
 * Title: {@link BCiCustomerWizardOTO}
 * </p>
 * <p>
 * Description: The customer wizard OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 30. 12. 2013 10:19:57
 */
@PlTO
public interface BCiCustomerWizardOTO extends BCiOutputDataObject {

	/**
	 * @return the default data for the customer address
	 */
	@Nullable(false)
	BCiCustomerAddressDataOTO getCustomerAddress();

	/**
	 * @return the default data for the customer care
	 */
	@Nullable(false)
	BCiCustomerCareDataOTO getCustomerCare();

	/**
	 * @return the default data for the customer profile
	 */
	@Nullable(false)
	BCiCustomerProfileDataOTO getCustomerProfile();

	/**
	 * @return the default data for the main customer person
	 */
	@Nullable(false)
	BCiCustomerPersonDetailOTO getMainCustomerPerson();

	/**
	 * @return the default data for the new customer contract; <code>null</code> if the customer
	 * 		contract doesn't exist
	 */
	@Nullable(true)
	BCiCustomerContractDetailOTO getCustomerContract();

	/**
	 * @return the data about the customer who is linked in the external system; <code>null</code> if
	 * 		the customer isn't referenced with the external system.
	 */
	@Nullable(true)
	BCiExternalCustomerInfoOTO getExternalCustomerInfo();

	/* Action securities */

	/**
	 * Indicates whether new "customer contract" can be created or not
	 *
	 * @return permission level for the "customer contract" creation
	 */
	BCnPermissionLevel getCustomerContractCreationPermissionLevel();

}
