package com.bcpraha.prj.psafs.bl.facade.to.contact.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiContactFrequencyReportItemOTO}
 * </p>
 * <p>
 * Description: The contact frequency report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 19. 6. 2014 13:53:15
 * @version $Rev$
 */
@BlTO
public interface BCiContactFrequencyReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return the name of the user who is responsible for the contact
	 */
	String getResponsibleUserName();

	/**
	 * @return the total number of contacts in January
	 */
	Integer getJanuary();

	/**
	 * @return the total number of contacts in February
	 */
	Integer getFebruary();

	/**
	 * @return the total number of contacts in March
	 */
	Integer getMarch();

	/**
	 * @return the total number of contacts in April
	 */
	Integer getApril();

	/**
	 * @return the total number of contacts in May
	 */
	Integer getMay();

	/**
	 * @return the total number of contacts in June
	 */
	Integer getJune();

	/**
	 * @return the total number of contacts in July
	 */
	Integer getJuly();

	/**
	 * @return the total number of contacts in August
	 */
	Integer getAugust();

	/**
	 * @return the total number of contacts in September
	 */
	Integer getSeptember();

	/**
	 * @return the total number of contacts in October
	 */
	Integer getOctober();

	/**
	 * @return the total number of contacts in November
	 */
	Integer getNovember();

	/**
	 * @return the total number of contacts in December
	 */
	Integer getDecember();

	/**
	 * Gets the total
	 * 
	 * @return the total number of contacts
	 */
	Integer getTotal();

}
