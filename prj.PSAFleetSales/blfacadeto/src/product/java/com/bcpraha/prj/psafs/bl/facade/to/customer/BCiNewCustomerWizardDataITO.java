package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>Title: {@link BCiNewCustomerWizardDataITO}</p>
 * <p>Description: New customer wizard data ITO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 19. 3. 2014 10:18:17
 * @version $Rev$
 *
 */

@PlTO
public interface BCiNewCustomerWizardDataITO extends BCiInputDataObject {

	/**
	 * @return Identifier of external system (it can be <code>null</code>)
	 */
	BCcDataId getExternalSystemId();
	
	/**
	 * @return Identifier of the customer in the external system (it can be <code>null</code>)
	 */
	String getExternalCustomerIdent();
	
	/**
	 * @return Identifier of the associated dealer (it can be <code>null</code>)
	 */
	BCcDataId getDealerId();

	/* Customer address data */

	/**
	 * @return the customer name
	 */
	String getCustomerName();
	
	/**
	 * @return the street
	 */
	String getStreet();

	/**
	 * @return the streetNumber
	 */
	String getStreetNumber();

	/**
	 * @return the city
	 */
	String getCity();

	/**
	 * @return the zip
	 */
	String getZip();
	
	/**
	 * @return Indicates whether creation of the customer contract will be part of the wizard
	 */
	boolean isCustomerContractIncluded();	
}
