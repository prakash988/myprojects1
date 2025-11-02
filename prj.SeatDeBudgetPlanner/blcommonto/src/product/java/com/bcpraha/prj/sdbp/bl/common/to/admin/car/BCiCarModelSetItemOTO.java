package com.bcpraha.prj.sdbp.bl.common.to.admin.car;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;

/**
 * <p>
 * Title: {@link BCiCarModelSetItemOTO}
 * </p>
 * <p>
 * Description: Car model set item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.07.2023 9:45
 */
@BlTO
@PlTO(idProperty = "carModelSetId")
public interface BCiCarModelSetItemOTO extends BCiOutputDataObject {

	/**
	 * @return car model id
	 */
	BCcDataId getCarModelSetId();

	/**
	 * @return the year
	 */
	Integer getYear();

	/**
	 * @return planning instrument type
	 */
	BCnPlanningInstrumentType getPlanningInstrumentType();

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/**
	 * @return is used flag
	 */
	boolean isUsed();

	/**
	 * @return createdByUserName
	 */
	String getCreatedByUserName();

	/**
	 * @return createdAt
	 */
	Date getCreatedAt();

	/**
	 * @return changedByUserName
	 */
	String getChangedByUserName();

	/**
	 * @return changedAt
	 */
	Date getChangedAt();

}
