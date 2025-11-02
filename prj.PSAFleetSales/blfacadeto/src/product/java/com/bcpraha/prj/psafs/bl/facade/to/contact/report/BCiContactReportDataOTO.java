package com.bcpraha.prj.psafs.bl.facade.to.contact.report;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiContactReportDataOTO}
 * </p>
 * <p>
 * Description: Root composite object of items to be rendered in the contact report.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev: 472 $
 * @date 5.5.2013 13:34:43
 */
public interface BCiContactReportDataOTO extends BCiOutputDataObject {

	/* basic data */

	/**
	 * @return <code>true</code> when the mandant is {@link BCnMandant#PEUGEOT}
	 */
	String getMandantCode();

	/**
	 * @return user name (the user this report is generated for)
	 */
	String getUserName();

	/**
	 * @return the name and number of the customer
	 */
	String getCustomerNameAndNumber();

	/* Customer basic data */

	/**
	 * @return the name and number of the customer
	 */
	String getCustomerName();

	/**
	 * @return the street with the number
	 */
	String getStreetAndNumber();

	/**
	 * @return the zip code and city
	 */
	String getZipAndCity();

	/**
	 * @return customer's phone
	 */
	String getPhone();

	/* Contact data */

	/**
	 * @return the date and start time of the contact
	 */
	Date getContactStartDate();

	/**
	 * @return the date and start time of the contact
	 */
	Date getContactEndDate();

	/**
	 * @return the list of contact types
	 */
	List<BCiContactReportCommonItemOTO> getContactTypeList();

	/**
	 * @return the list of contact categories
	 */
	List<BCiContactReportCommonItemOTO> getContactCategoryList();

	/**
	 * @return the list of contact persons
	 */
	List<BCiContactReportContactParticipantOTO> getContactParticipantList();

	/**
	 * @return the list of contact protocols
	 */
	List<BCiContactReportContactProtocolItemOTO> getContactProtocolList();

}
