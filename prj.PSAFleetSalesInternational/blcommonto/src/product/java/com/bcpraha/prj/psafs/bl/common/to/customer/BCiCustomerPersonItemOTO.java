package com.bcpraha.prj.psafs.bl.common.to.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>Title: {@link BCiCustomerPersonItemOTO}</p>
 * <p>Description: Customer person item OTO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 5.6.2013 12:50:10
 */

@PlTO(idProperty = "customerPersonId")
@BlTO
public interface BCiCustomerPersonItemOTO extends BCiOutputDataObject {

	/**
	 * @return the customerPersonId
	 */
	BCcDataId getCustomerPersonId();

	/**
	 * @return indicates whether the customer person is MAIN or not
	 */
	Boolean getIsMain();

	/**
	 * @return <code>true</code> if the customer person is the driver; <code>false</code> otherwise
	 */
	Boolean getIsDriver();

	/**
	 * @return <code>true</code> if the customer person is the active; <code>false</code> otherwise
	 */
	Boolean getIsActive();

	/**
	 * @return the secretary name
	 */
	String getSecretaryName();

	/**
	 * @return the job name
	 */
	String getJobName();

	/**
	 * @return the salutation
	 */
	String getSalutation();

	/**
	 * @return the firstName
	 */
	String getFirstName();

	/**
	 * @return the lastName
	 */
	String getLastName();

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
	 * @return the business phone
	 */
	String getBusinessPhone();

	/**
	 * @return the private phone
	 */
	String getPrivatePhone();

	/**
	 * @return the mobile
	 */
	String getMobile();

	/**
	 * @return the email
	 */
	String getEmail();

}
