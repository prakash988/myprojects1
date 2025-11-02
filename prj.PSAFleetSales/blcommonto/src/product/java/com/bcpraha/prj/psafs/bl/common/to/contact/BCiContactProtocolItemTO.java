package com.bcpraha.prj.psafs.bl.common.to.contact;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiDataObject;

/**
 * <p>
 * Title: {@link BCiContactProtocolItemTO}
 * </p>
 * <p>
 * Description: Contact protocal item TO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 2.5.2013 9:35:48
 * @version $Rev$
 */
public interface BCiContactProtocolItemTO extends BCiDataObject {

	/**
	 * @return the identifier of the contact protocol
	 */
	BCcDataId getContactProtocolId();

	/**
	 * @return the keyword
	 */
	String getKeyword();
	
	/**
	 * @return description
	 */
	String getDescription();
	
	/**
	 * @return the decision
	 */
	String getDecision();

	/**
	 * @return the list of responsible persons
	 */
	String getResponsibility();
	
	/**
	 * @return the deadline
	 */
	String getDeadline();
	
}
