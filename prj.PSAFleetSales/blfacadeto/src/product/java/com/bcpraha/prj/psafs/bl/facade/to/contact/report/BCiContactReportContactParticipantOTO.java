package com.bcpraha.prj.psafs.bl.facade.to.contact.report;

import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactParticipantOTO;

/**
 * <p>
 * Title: {@link BCiContactReportContactParticipantOTO}
 * </p>
 * <p>
 * Description: Contact person OTO for dealer report.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.zakutny
 * @date 5.5.2013 13:45:03
 * @version $Rev: 507 $
 */
public interface BCiContactReportContactParticipantOTO extends BCiContactParticipantOTO {

	/**
	 * @return contact person name (in format "lastname, firstname")
	 */
	String getName();

	/**
	 * @return name of the salutation
	 */
	String getSalutationName();
	
	/**
	 * @return name of the job
	 */
	String getJobName();

	/**
	 * @return <code>true</code> if the contact person is the main one; <code>false</code> otherwise
	 */
	Boolean getIsMain();	
	
}
