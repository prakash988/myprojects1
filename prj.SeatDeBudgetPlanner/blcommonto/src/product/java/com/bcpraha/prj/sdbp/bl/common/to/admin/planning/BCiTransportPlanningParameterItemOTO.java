package com.bcpraha.prj.sdbp.bl.common.to.admin.planning;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiTransportPlanningParameterItemOTO}
 * </p>
 * <p>
 * Description: Standard planning parameter item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 9:47
 */
@PlTO(idProperty = "transportPlanningParameterId")
@BlTO
public interface BCiTransportPlanningParameterItemOTO extends BCiOutputDataObject {

	/**
	 * @return standard planning parameter id
	 */
	BCcDataId getTransportPlanningParameterId();

	/**
	 * @return code
	 */
	String getTransportPlanningParameterCode();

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
	 * @return is in effect
	 */
	boolean isInEffect();

	/**
	 * @return the name of the user who created the parameter
	 */
	String getCreatedByUserName();

	/**
	 * @return the date when the parameter was created
	 */
	Date getCreatedAt();

	/**
	 * @return the name of the user who modified the parameter
	 */
	String getChangedByUserName();

	/**
	 * @return the date when the parameter was modified
	 */
	Date getChangedAt();

}
