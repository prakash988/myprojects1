package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;

/**
 * <p>
 * Title: {@link BCiPromoteActionVersionInfoItemOTO}
 * </p>
 * <p>
 * Description: Promote action plan version item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.08.2019 13:56
 */
@PlTO(idProperty = "promoteActionVersionId")
public interface BCiPromoteActionVersionInfoItemOTO extends BCiOutputDataObject {

	/**
	 * @return identifier of the promote action plan version
	 */
	BCcDataId getPromoteActionVersionId();

	/**
	 * @return indicates whether the version is selected (green arrow...)
	 */
	boolean isSelected();

	/**
	 * @return version number
	 */
	Integer getVersionNumber();

	/**
	 * @return promote action version state
	 */
	BCnPromoteActionVersionState getPromoteActionVersionState();

	/**
	 * @return changed by user name
	 */
	String getChangedByUserName();

	/**
	 * @return change at
	 */
	Date getChangeAt();

	/**
	 * @return published at
	 */
	Date getPublishedSince();

	/**
	 * @return published until
	 */
	Date getPublishedUntil();

	/**
	 * @return planned volume value
	 */
	Integer getPlannedVolumeValue();

	/**
	 * @return planned budget
	 */
	BigDecimal getPlannedBudget();

	/**
	 * @return planned budget per car
	 */
	BigDecimal getPlannedBudgetPerCar();

}
