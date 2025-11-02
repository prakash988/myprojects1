package com.bcpraha.prj.sdsc.bl.common.to.competition.ranking;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanStatus;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;

/**
 * <p>
 * Title: {@link BCiSalesmanRankingFlatItemOTO}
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
@BlTO
public interface BCiSalesmanRankingFlatItemOTO extends BCiCommonRankingItemOTO {

	/**
	 * Gets identifier of the salesman
	 *
	 * @return identifier of the salesman
	 */
	BCcDataId getSalesmanId();

	/**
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
	 * @return user state
	 */
	BCnUserState getUserState();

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

}
