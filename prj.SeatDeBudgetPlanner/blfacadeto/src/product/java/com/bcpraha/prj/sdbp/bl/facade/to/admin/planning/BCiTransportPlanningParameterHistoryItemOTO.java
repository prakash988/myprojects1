package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiTransportPlanningParameterHistoryItemOTO}
 * </p>
 * <p>
 * Description: Transport planning parameter history item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 13:18
 */
@PlTO(idProperty = "transportPlanningParameterHistoryId")
public interface BCiTransportPlanningParameterHistoryItemOTO extends BCiOutputDataObject {

	/**
	 * @return standard planning parameter id
	 */
	BCcDataId getTransportPlanningParameterHistoryId();

	/**
	 * @return the car model codes
	 */
	String getCarModelCodes();

	/**
	 * @return transship point
	 */
	String getTransshipPointName();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * @return transit in days
	 */
	Integer getTransitInDays();

	/**
	 * @return transship in days
	 */
	Integer getTransshipInDays();

	/**
	 * @return transport in days
	 */
	Integer getTransitToDealerInDays();

	/**
	 * @return active
	 */
	boolean isActive();

	/**
	 * @return the name of the user who modified the parameter
	 */
	String getChangedByUserName();

	/**
	 * @return the date when the parameter was modified
	 */
	Date getChangedAt();

}
