package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiSlotMachineDrawReportItemOTO}
 * </p>
 * <p>
 * Description: Slot machine draw report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.10.2017 9:16
 */
public interface BCiSlotMachineDrawReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return first name
	 */
	String getFirstName();

	/**
	 * @return last name
	 */
	String getLastName();

	/**
	 * @return user portal id
	 */
	String getUserPortalId();

	/**
	 * @return dealer number
	 */
	String getDealerNumber();

	/**
	 * @return dealer name
	 */
	String getDealerName();

	/**
	 * @return street
	 */
	String getStreet();

	/**
	 * @return city
	 */
	String getCity();

	/**
	 * @return zip
	 */
	String getZip();

	/**
	 * @return draw state
	 */
	Date getDrawDate();

	/**
	 * @return prize category name
	 */
	String getPrizeCategoryName();

	/**
	 * @return prize name
	 */
	String getPrizeName();

	/**
	 * @return prize comment
	 */
	String getPrizeComment();

	/**
	 * @return prize parameters
	 */
	String getPrizeParameter();

}
