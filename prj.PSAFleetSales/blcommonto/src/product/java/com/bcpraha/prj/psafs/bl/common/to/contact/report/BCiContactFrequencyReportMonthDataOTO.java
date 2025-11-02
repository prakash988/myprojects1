package com.bcpraha.prj.psafs.bl.common.to.contact.report;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiContactFrequencyReportMonthDataOTO}
 * </p>
 * <p>
 * Description: Contact frequency month data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date Jul 3, 2014 9:09:19 AM
 * @version $Rev$
 */
@BlTO
public interface BCiContactFrequencyReportMonthDataOTO extends BCiOutputDataObject {

	/**
	 * @return responsible user ID
	 */
	BCcDataId getResponsibleUserId();
	
	/**
	 * @return responsible user first name
	 */
	String getResponsibleUserFirstName();

	/**
	 * @return responsible user last name
	 */
	String getResponsibleUserLastName();

	/**
	 * @return contact count
	 */
	Long getContactCount();
}
