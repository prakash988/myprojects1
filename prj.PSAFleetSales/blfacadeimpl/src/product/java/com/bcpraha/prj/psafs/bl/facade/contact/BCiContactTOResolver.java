package com.bcpraha.prj.psafs.bl.facade.contact;

import java.util.List;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinksOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactFrequencyPerCustomerReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactFrequencyPerCustomerReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactFrequencyReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactFrequencyReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiCustomerContactReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiCustomerContactReportFilterITO;

/**
 * <p>
 * Title: {@link BCiContactTOResolver}
 * </p>
 * <p>
 * Description: The contact TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 24. 7. 2014 12:36:50
 * @version $Rev$
 */
public interface BCiContactTOResolver {

	/**
	 * Gets the other mandant contact links
	 * 
	 * @param aSessionUser Session user
	 * @param aContactId The identifier of the contact
	 * @return the other mandant contact links
	 */
	BCiOtherMandantDataLinksOTO<BCiContactInfoOTO> getOtherMandantContactLinks(BCiSessionUser aSessionUser, BCcDataId aContactId);
	
	/**
	 * Finds users for the contact reports according to search pattern. The method tries to find the
	 * user according to the first name or last name
	 * 
	 * @param aSessionUser Session user
	 * @param aSearchPattern Search pattern
	 * @return the list of found users
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> findContactReportUsers(BCiSessionUser aSessionUser, String aSearchPattern);

	/**
	 * Resolves data for the customer contact list report
	 * 
	 * @param aSessionUser Session user
	 * @param aCustomerContactReportFilterITO Customer contact report filter
	 * @return the report data
	 */
	BCiCustomerContactReportDataOTO resolveCustomerContactListReportData(
			BCiSessionUser aSessionUser,
			BCiCustomerContactReportFilterITO aCustomerContactReportFilterITO);

	/**
	 * Resolves data for the contact frequency report
	 * 
	 * @param aSessionUser Session user
	 * @param aContactFrequencyReportFilterITO Contact frequency report filter
	 * @return the report data
	 */
	BCiContactFrequencyReportDataOTO resolveContactFrequencyReportData(
			BCiSessionUser aSessionUser,
			BCiContactFrequencyReportFilterITO aContactFrequencyReportFilterITO);

	/**
	 * Resolves data for the contact frequency per customer report
	 * 
	 * @param aSessionUser Session user
	 * @param aContactFrequencyPerCustomerReportFilterITO Contact frequency per customer report filter
	 * @return the report data
	 */
	BCiContactFrequencyPerCustomerReportDataOTO resolveContactFrequencyPerCustomerReportData(
			BCiSessionUser aSessionUser,
			BCiContactFrequencyPerCustomerReportFilterITO aContactFrequencyPerCustomerReportFilterITO);
	
}
