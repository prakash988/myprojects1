package com.bcpraha.prj.psafs.bl.facade.to.customer;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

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
 * @version $Rev$
 * @date 16.9.2013 14:53:00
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
	 * @return the data for the new main customer person
	 */
	@Valid
	@Nullable(false)
	BCiCustomerPersonITO getMainCustomerPerson();

}
