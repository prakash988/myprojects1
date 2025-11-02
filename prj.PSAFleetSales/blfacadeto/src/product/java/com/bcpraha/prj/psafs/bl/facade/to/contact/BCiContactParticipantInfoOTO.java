package com.bcpraha.prj.psafs.bl.facade.to.contact;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiContactParticipantInfoOTO}
 * </p>
 * <p>
 * Description: Contact participant info
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 3. 2. 2016 9:38:10
 * @version $Rev$
 */
public interface BCiContactParticipantInfoOTO {

	/**
	 * @return the identifier of the dealer/customer/contact person
	 */
	BCcDataId getContactPersonId();

	/**
	 * @return the type of the contact participant
	 */
	BCnContactParticipantType getContactParticipantType();

}
