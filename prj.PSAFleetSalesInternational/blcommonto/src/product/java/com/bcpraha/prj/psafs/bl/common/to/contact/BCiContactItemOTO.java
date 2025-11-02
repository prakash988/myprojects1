package com.bcpraha.prj.psafs.bl.common.to.contact;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactState;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTargetType;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTrafficLight;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiContactItemOTO}
 * </p>
 * <p>
 * Description: A basic contact TO.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev$
 * @date 3.2.2013 22:45:34
 */
@PlTO(idProperty = "contactId")
@BlTO
public interface BCiContactItemOTO extends BCiOutputDataObject {

	/**
	 * @return Identifier of the contact
	 */
	BCcDataId getContactId();

	/**
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return the type of the contact
	 */
	BCnContactType getContactType();

	/**
	 * @return the state of the contact
	 */
	BCnContactState getContactState();

	/**
	 * @return the name of the contact category
	 */
	String getContactCategoryName();

	/**
	 * @return the date and start time of the contact
	 */
	Date getContactStartDate();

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
	 * @return identifier of the dealer
	 */
	BCcDataId getDealerId();

	/**
	 * @return identifier of the customer
	 */
	BCcDataId getCustomerId();

	/**
	 * @return type of the contact target
	 */
	BCnContactTargetType getContactTargetType();

	/**
	 * @return the business customer number
	 */
	String getContactTargetNumber();

	/**
	 * @return name of the dealer or the customer
	 */
	String getContactTargetName();

	/**
	 * @return a title for the dealer or the customer
	 */
	String getContactTargetTitle();

	/**
	 * @return a zip for the dealer or the customer
	 */
	String getContactTargetZip();

	/**
	 * @return a city for the dealer or the customer
	 */
	String getContactTargetCity();

	/**
	 * @return the customer classification name
	 */
	String getCustomerClassificationName();

	/**
	 * @return contact participants
	 */
	String getContactParticipants();

	/**
	 * @return indicates whether the contact is confidential or not
	 */
	Boolean getIsConfidential();

	/**
	 * @return the list of contact protocols
	 */
	List<BCiContactProtocolItemOTO> getContactProtocolList();

	/**
	 * @return contact traffic light
	 */
	BCnContactTrafficLight getTrafficLight();

}
