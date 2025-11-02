package com.bcpraha.prj.psafs.bl.facade.to.customer;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractITO;

/**
 * <p>Title: {@link BCiChangedCustomerITO}</p>
 * <p>Description: Changed customer ITO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 16.9.2013 14:53:00
 * @version $Rev: 658 $
 *
 */
@PlTO
public interface BCiChangedCustomerITO extends BCiInputDataObject {
	
	/**
	 * @return the data for the new customer address
	 */
	@Valid
	@Nullable(false)
	BCiChangedCustomerAddressDataITO getCustomerAddress();

	/**
	 * @return the data for the new customer care
	 */
	@Valid
	@Nullable(false)
	BCiChangedCustomerCareDataITO getCustomerCare();

	/**
	 * @return the data for the new customer profile
	 */
	@Valid
	@Nullable(false)
	BCiChangedCustomerProfileDataITO getCustomerProfile();

	/**
	 * @return the data for the new main customer person
	 */
	@Valid
	@Nullable(true)
	BCiCustomerPersonITO getNewMainCustomerPerson();

	/**
	 * @return the data for the new main customer person
	 */
	@Valid
	@Nullable(true)
	BCiChangedCustomerPersonITO getChangedMainCustomerPerson();
	
	/**
	 * @return the data for the new customer contract
	 */
	@Valid
	@Nullable(true)
	BCiCustomerContractITO getCustomerContract();	
}
