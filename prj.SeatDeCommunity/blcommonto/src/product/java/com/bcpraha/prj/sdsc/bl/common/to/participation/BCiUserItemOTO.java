package com.bcpraha.prj.sdsc.bl.common.to.participation;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;

/**
 * <p>
 * Title: {@link BCiUserItemOTO}
 * </p>
 * <p>
 * Description: User Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.02.2019 15:11
 */
@BlTO
@PlTO(idProperty = "userId")
public interface BCiUserItemOTO extends BCiOutputDataObject {

	/**
	 * @return the userId
	 */
	BCcDataId getUserId();

	/**
	 * Gets user state
	 *
	 * @return the user state
	 */
	BCnUserState getUserState();

	/**
	 * Gets display name of the salesman
	 *
	 * @return display name of the salesman
	 */
	String getDisplayName();

	/**
	 * Gets name of the region for the salesman
	 *
	 * @return name of the region for the salesman
	 */
	String getRegion();

	/**
	 * Gets name of the district for the salesman
	 *
	 * @return name of the district for the salesman
	 */
	String getDistrict();

	/**
	 * Gets SEAT salesman number
	 *
	 * @return SEAT salesman number
	 */
	String getSeatSalesmanNumber();

	/**
	 * Gets dealer number which is associated with the salesman
	 *
	 * @return dealer number
	 */
	String getDealerNumber();

	/**
	 * Gets date of the registration
	 *
	 * @return date of the registration
	 */
	Date getRegistrationDate();

	/**
	 * Gets date of the last login
	 *
	 * @return date of the last login
	 */
	Date getLastLoginDate();

}
