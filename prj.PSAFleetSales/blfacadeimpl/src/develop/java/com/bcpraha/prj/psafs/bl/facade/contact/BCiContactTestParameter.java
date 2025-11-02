package com.bcpraha.prj.psafs.bl.facade.contact;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiContactTestParameter}
 * </p>
 * <p>
 * Description: Contact test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 6.2.2013 23:32:26
 * @version $Rev$
 */
public interface BCiContactTestParameter extends BCiExpectedExceptionsProvider<BCiContactExpectedExceptions> {

	/**
	 * Gets expected number of contact in the overview portlet
	 * 
	 * @return expected number of contact in the overview portlet
	 */
	Integer getExpectedContactOverviewCount();

	/**
	 * Gets expected number of contact
	 * 
	 * @return expected number of contact
	 */
	Integer getExpectedContactCount();

	/**
	 * Gets the "contact" identifier
	 * 
	 * @return "contact" identifier
	 */
	BCcDataId getContactId();

	/**
	 * Gets the "dealer" identifier
	 * 
	 * @return "dealer" identifier
	 */
	BCcDataId getDealerId();

	/**
	 * Gets the "customer" identifier
	 * 
	 * @return "customer" identifier
	 */
	BCcDataId getCustomerId();

	/**
	 * Gets the contact report users search pattern
	 * 
	 * @return contact report users search pattern
	 */
	String getContactReportUsersSearchPattern();

	/**
	 * Gets the contact report users expected count
	 * 
	 * @return contact report users expected count
	 */
	Integer getExpectedContactReportUsersCount();
}
