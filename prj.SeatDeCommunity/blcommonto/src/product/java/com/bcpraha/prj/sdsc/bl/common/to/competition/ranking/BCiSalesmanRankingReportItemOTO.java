package com.bcpraha.prj.sdsc.bl.common.to.competition.ranking;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanStatus;

/**
 * <p>
 * Title: {@link BCiSalesmanRankingReportItemOTO}
 * </p>
 * <p>
 * Description: The salesman ranking report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/5/2019 10:52 AM
 */
@BlTO
public interface BCiSalesmanRankingReportItemOTO extends BCiOutputDataObject {

	/**
	 * Gets position of salesman ranking item
	 *
	 * @return position of salesman ranking item
	 */
	Integer getPosition();

	/**
	 * Gets identifier of portal user
	 *
	 * @return identifier of portal user
	 */
	Integer getPortalUserId();

	/**
	 * Gets first name of salesman
	 *
	 * @return first name of salesman
	 */
	String getFirstName();

	/**
	 * Gets last name of salesman
	 *
	 * @return last name of salesman
	 */
	String getLastName();

	/**
	 * Gets status of salesman
	 *
	 * @return status of salesman
	 */
	BCnSalesmanStatus getSalesmanStatus();

	/**
	 * Gets dealer number
	 *
	 * @return dealer number
	 */
	String getDealerNumber();

	/**
	 * Gets dealer name
	 *
	 * @return dealer name
	 */
	String getDealerName();

	/**
	 * Gets is a dealer
	 *
	 * @return is a dealer
	 */
	Boolean getIsADealer();

	/**
	 * Gets ZIP of the dealer
	 *
	 * @return ZIP of the dealer
	 */
	String getZip();

	/**
	 * Gets city of the dealer
	 *
	 * @return city of the dealer
	 */
	String getCity();

	/**
	 * Gets street of the dealer
	 *
	 * @return street of the dealer
	 */
	String getStreet();

	/**
	 * Gets region name of salesman
	 *
	 * @return region name of sales man
	 */
	String getRegionName();

	/**
	 * Gets district name of salesman
	 *
	 * @return district name of salesman
	 */
	String getDistrictName();

	/**
	 * Gets ranking group name of salesman
	 *
	 * @return ranking group name of salesman
	 */
	String getRankingGroupName();

	/**
	 * Gets sales count of salesman ranking item
	 *
	 * @return sales count of salesman ranking item
	 */
	Integer getSalesCount();

	/**
	 * Gets sales points of salesman ranking item
	 *
	 * @return sales points of salesman ranking item
	 */
	Integer getSalesPoints();

	/**
	 * Gets trophy points of salesman ranking item
	 *
	 * @return trophy points of salesman ranking item
	 */
	Integer getTrophyPoints();

	/**
	 * Gets total points of salesman ranking item
	 *
	 * @return total points of salesman ranking item
	 */
	Integer getTotalPoints();
}
