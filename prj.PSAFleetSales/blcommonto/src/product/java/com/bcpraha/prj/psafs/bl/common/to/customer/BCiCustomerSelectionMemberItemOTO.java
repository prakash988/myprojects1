package com.bcpraha.prj.psafs.bl.common.to.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>Title: {@link BCiCustomerSelectionMemberItemOTO}</p>
 * <p>Description: The customer selection member item OTO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 15. 8. 2014 11:13:56
 * @version $Rev$
 *
 */
@BlTO
@PlTO
public interface BCiCustomerSelectionMemberItemOTO extends BCiOutputDataObject {

	/**
	 * @return the customerSelectionMemberId
	 */
	BCcDataId getCustomerSelectionMemberId();

	/**
	 * @return the customerId
	 */
	BCcDataId getCustomerId();

	/**
	 * @return the customerPersonId
	 */
	BCcDataId getCustomerPersonId();

	/**
	 * @return the dealerNumber
	 */
	String getDealerNumber();

	/**
	 * @return the dealerName
	 */
	String getDealerName();

	/**
	 * @return the businessCustomerNumber
	 */
	String getBusinessCustomerNumber();

	/**
	 * @return the customerName
	 */
	String getCustomerName();

	/**
	 * @return the customerPersonName
	 */
	String getCustomerPersonName();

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
	 * @return the phone
	 */
	String getPhone();

	/**
	 * @return the email
	 */
	String getEmail();

	/**
	 * @return the customerBranchName
	 */
	String getCustomerBranchName();

	/**
	 * @return the customerInterests
	 */
	String getCustomerInterests();
	
}
