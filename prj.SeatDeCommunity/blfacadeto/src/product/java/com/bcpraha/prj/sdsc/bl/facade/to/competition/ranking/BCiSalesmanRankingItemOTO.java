package com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanStatus;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiCommonRankingItemOTO;

/**
 * <p>
 * Title: {@link BCiSalesmanRankingItemOTO}
 * </p>
 * <p>
 * Description: Salesman ranking item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.12.2018 15:46
 */
@PlTO(idProperty = "salesmanId")
@BlTO
public interface BCiSalesmanRankingItemOTO extends BCiCommonRankingItemOTO {

	/**
	 * @return <code>true</code> if the record is selected in the grid
	 */
	Boolean getIsSelected();

	/**
	 * Gets identifier of the salesman
	 *
	 * @return identifier of the salesman
	 */
	BCcDataId getSalesmanId();

	/**
	 * Gets identifier of the member
	 *
	 * @return identifier of the member
	 */
	BCcDataId getMemberId();

	/**
	 * Gets first name of the salesman
	 *
	 * @return first name of the salesman
	 */
	String getFirstName();

	/**
	 * Gets first name of the salesman
	 *
	 * @return first name of the salesman
	 */
	String getLastName();

	/**
	 * @return salesman status
	 */
	BCnSalesmanStatus getSalesmanStatus();

	/**
	 * Gets region name in the context of the salesman
	 *
	 * @return region name for the current salesman
	 */
	String getRegionName();

	/**
	 * Gets district name in the context of the salesman
	 *
	 * @return district name in the context of the salesman
	 */
	String getDistrictName();

	/**
	 * Gets dealer number which is associated with the salesman
	 *
	 * @return dealer number
	 */
	String getDealerNumber();

	/**
	 * Gets dealer name which is associated with the salesman
	 *
	 * @return dealer name
	 */
	String getDealerName();

	/**
	 * Indicates whether the salesman has accepted the last agreement
	 *
	 * @return <code>true</code> if the last agreement has been accepted; otherwise <code>false</code>
	 */
	boolean isAgreementAccepted();

	/**
	 * Indicates whether the row with salesman is highlighted or not
	 *
	 * @return highlighted type
	 */
	BCnHighlightedRankingType getHighlightedType();

	/* Permissions */

	/**
	 * @return member viewing permission level
	 */
	BCnPermissionLevel getMemberViewingPermissionLevel();

	/**
	 * @return indicates whether the user can see competition sale registration page
	 */
	BCnPermissionLevel getSaleRegistrationListViewingPermissionLevel();

	/**
	 * @return indicates whether the user can see trophy page
	 */
	BCnPermissionLevel getViewSalesmanTrophiesPermissionLevel();

//
//
//	/**
//	 * Indicates whether is possible to view salesman community profile
//	 *
//	 * @return <code>true</code> if the user action is allowed; <code>false</code> otherwise
//	 */
//
//	/**
//	 * Indicates whether the sale registration link is shown in the total column or in the sale
//	 * registration column
//	 *
//	 * @return <code>true</code> if the link is shown in the total column; otherwise
//	 * 		<code>false</code>
//	 */
//	boolean isTotalSummaryShowingSaleRegistrationLink();

}
