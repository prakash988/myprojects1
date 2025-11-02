package com.bcpraha.prj.psafs.bl.facade.to.contact;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;


/**
 * <p>Title: {@link BCiContactParticipantOTO}</p>
 * <p>Description: Contact participant OTO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 2.5.2013 8:39:32
 * @version $Rev$
 *
 */

@PlTO
public interface BCiContactParticipantOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the dealer/customer/contact person
	 */
	BCcDataId getContactPersonId();

	/**
	 * @return the type of the contact participant
	 */
	BCnContactParticipantType getContactParticipantType();
	
	/**
	 * @return the first name of the contact person
	 */
	String getFirstName();

	/**
	 * @return the last name of the contact person
	 */
	String getLastName();
	
	/**
	 * @return the phone of the dealer/customer person 
	 */
	String getPhone();

	/**
	 * @return the email of the dealer/customer person 
	 */
	String getEmail();
	
	/**
	 * Indicates whether the dealer/customer person is/was participating
	 * @return <code>true</code> if the dealer/customer person was participating; otherwise <code>false</code>
	 */
	boolean isParticipating();
	
}
