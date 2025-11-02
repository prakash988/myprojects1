package com.bcpraha.prj.psafs.bl.facade.to.customer;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractITO;

/**
 * <p>
 * Title: {@link BCiNewCustomerITO}
 * </p>
 * <p>
 * Description: New customer ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 16.9.2013 14:53:00
 * @version $Rev$
 */
@PlTO
public interface BCiNewCustomerITO extends BCiInputDataObject {

	/**
	 * @return the data for the new customer address
	 */
	@Valid
	@Nullable(false)
	BCiNewCustomerAddressDataITO getCustomerAddress();

	/**
	 * @return the data for the new customer care
	 */
	@Valid
	@Nullable(false)
	BCiNewCustomerCareDataITO getCustomerCare();

	/**
	 * @return the data for the new customer profile
	 */
	@Valid
	@Nullable(false)
	BCiNewCustomerProfileDataITO getCustomerProfile();

	/**
	 * @return the data for the new main customer person
	 */
	@Valid
	@Nullable(false)
	BCiCustomerPersonITO getMainCustomerPerson();

	/**
	 * @return the data for the new customer contract
	 */
	@Valid
	@Nullable(true)
	BCiCustomerContractITO getCustomerContract();

	/* External system connection */

	/**
	 * @return the data about the customer who is linked in the external system; <code>null</code> if
	 *         the customer isn't referenced with the external system.
	 */
	@Valid
	@Nullable(true)
	BCiExternalCustomerInfoITO getExternalCustomerInfo();

}
