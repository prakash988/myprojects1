package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiSlotMachineSalesmanReportItemOTO}
 * </p>
 * <p>
 * Description: SlotMachine salesman report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.03.2018 9:40
 */
public interface BCiSlotMachineSalesmanReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the portal user
	 */
	Integer getPortalUserId();

	/**
	 * @return the first name
	 */
	String getFirstName();

	/**
	 * @return the last name
	 */
	String getLastName();

	/**
	 * @return the email
	 */
	String getEmail();

	/* Dealer info */

	/**
	 * @return the dealer number
	 */
	String getDealerNumber();

	/**
	 * @return the dealer name
	 */
	String getDealerName();

	/**
	 * @return the dealer's street
	 */
	String getStreet();

	/**
	 * @return the dealer's city
	 */
	String getCity();

	/**
	 * @return the dealer's ZIP
	 */
	String getZip();


	/* Slot machine info */

	/**
	 * @return the usedLotteryCoinCount
	 */
	Integer getLotteryCoinCount();

	/**
	 * @return the usedLotteryCoinCount
	 */
	Integer getUsedLotteryCoinCount();

	/**
	 * @return the usedLotteryCoinCount
	 */
	Integer getAvailableLotteryCoinCount();

}
