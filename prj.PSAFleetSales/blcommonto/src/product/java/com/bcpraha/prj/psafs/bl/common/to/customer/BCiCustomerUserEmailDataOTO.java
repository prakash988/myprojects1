package com.bcpraha.prj.psafs.bl.common.to.customer;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiCustomerUserEmailDataOTO}
 * </p>
 * <p>
 * Description: Customer user mail data OTO to be sent in mail configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 8.12.2015 14:52:03
 * @version $Rev$
 */
public interface BCiCustomerUserEmailDataOTO extends BCiOutputDataObject {

	/**
	 * @return email address for TO field
	 */
	String getTo();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return the date when the email has been sent
	 */
	Date getSentAt();
	
	/**
	 * @return ID of the user that sent the e-mail
	 */
	String getSentByUserName();

	/* Customer user data */
	
	/**
	 * @return the name of the business customer number
	 */
	String getBusinessCustomerNumber();

	/**
	 * @return the salutation of the customer user
	 */
	String getCustomerUserSalutation();
	
	/**
	 * @return the name of the customer user
	 */
	String getCustomerUserName();

	/**
	 * @return the user's password
	 */
	String getCustomerUserPassword();

	/**
	 * @return the name of the KAM user
	 */
	String getResponsibleSalesAreaKamUserName();	

	/**
	 * @return the phone of the KAM user
	 */
	String getResponsibleSalesAreaKamUserPhone();	
	
}
