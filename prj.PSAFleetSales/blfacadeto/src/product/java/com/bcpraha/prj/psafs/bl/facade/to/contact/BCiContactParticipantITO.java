package com.bcpraha.prj.psafs.bl.facade.to.contact;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;


/**
 * <p>Title: {@link BCiContactParticipantITO}</p>
 * <p>Description: Contact participant ITO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 2.5.2013 8:39:32
 * @version $Rev: 919 $
 *
 */

@PlTO
public interface BCiContactParticipantITO extends BCiInputDataObject {

	/**
	 * @return the identifier of the dealer/customer/contact person
	 */
	BCcDataId getContactPersonId();

	/**
	 * @return the type of the contact participant
	 */
	BCnContactParticipantType getContactParticipantType();
	
}
