package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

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
	 * @return the default data for the main customer person
	 */
	@Nullable(false)
	BCiCustomerPersonDetailOTO getMainCustomerPerson();

}
