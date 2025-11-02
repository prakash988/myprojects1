package com.bcpraha.prj.psafs.bl.facade.to.contact.report;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCiContactProtocolItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerContactReportItemOTO}
 * </p>
 * <p>
 * Description: The customer contact report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 19. 6. 2014 13:53:15
 * @version $Rev$
 */
@BlTO
public interface BCiCustomerContactReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return Identifier of the contact
	 */
	BCcDataId getContactId();

	/**
	 * @return the type of the contact
	 */
	String getContactTypeName();

	/**
	 * @return the state of the contact
	 */
	String getContactStateName();

	/**
	 * @return the name of the contact category
	 */
	String getContactCategoryName();

	/**
	 * @return the date and start time of the contact
	 */
	Date getContactStartDate();

	/**
	 * @return the date and end time of the contact
	 */
	Date getContactEndDate();

	/**
	 * @return the name of the user who is responsible for the contact
	 */
	String getResponsibleUserName();

	/**
	 * @return the name of the user who created the contact, visited the dealer, ...
	 */
	String getContactCreatedByUserName();

	/**
	 * @return the date of the contact creation
	 */
	Date getContactCreatedAt();

	/**
	 * @return the date of the last contact modification
	 */
	Date getContactChangedAt();

	/**
	 * @return contact participants
	 */
	String getContactParticipants();

	/**
	 * @return identifier of the customer
	 */
	BCcDataId getCustomerId();

	/**
	 * @return name of the customer
	 */
	String getCustomerName();

	/**
	 * @return a zip of the customer
	 */
	String getZip();

	/**
	 * @return a city of the customer
	 */
	String getCity();

	/**
	 * @return the isDirectCustomerCare
	 */
	Boolean getIsDirectCustomerCare();

	/**
	 * @return the customer classification name
	 */
	String getCustomerClassificationName();

	/**
	 * @return the customerType
	 */
	String getCustomerTypeName();

	/**
	 * @return the list of contact protocols
	 */
	List<BCiContactProtocolItemOTO> getContactProtocolList();

}
