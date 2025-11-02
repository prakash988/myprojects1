package com.bcpraha.prj.psafs.bl.common.to.customer;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCiCustomerUserItemOTO}
 * </p>
 * <p>
 * Description: Customer user item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 496 $
 * @date 4.12.2015 15:42:04
 */
@PlTO(idProperty = "customerUserId")
@BlTO
public interface BCiCustomerUserItemOTO extends BCiOutputDataObject {

	/**
	 * @return the customerUserId
	 */
	BCcDataId getCustomerUserId();

	/**
	 * @return the business customer number
	 */
	String getBusinessCustomerNumber();

	/**
	 * @return the customer name
	 */
	String getCustomerName();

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
	 * @return the jobName
	 */
	String getJobName();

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
	 * @return the businessPhone
	 */
	String getBusinessPhone();

	/**
	 * @return the fax
	 */
	String getFax();

	/**
	 * @return the email
	 */
	String getEmail();

	/**
	 * @return the userRole
	 */
	BCnUserRole getUserRole();

	/**
	 * @return the createByUserName
	 */
	String getCreateByUserName();

	/**
	 * @return the createdAt
	 */
	Date getCreatedAt();

	/**
	 * @return the active
	 */
	boolean isActive();

}
