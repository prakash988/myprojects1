package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDiscriminator;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterType;

/**
 * <p>
 * Title: {@link BCiCorrectionPlanningParameterHistoryItemOTO}
 * </p>
 * <p>
 * Description: Stock planning parameter history item OTO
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
@PlTO(idProperty = "correctionPlanningParameterHistoryId")
public interface BCiCorrectionPlanningParameterHistoryItemOTO extends BCiOutputDataObject {

	/**
	 * @return standard planning parameter id
	 */
	BCcDataId getCorrectionPlanningParameterHistoryId();

	/**
	 * @return parameter discriminator
	 */
	BCnPlanningParameterDiscriminator getParameterDiscriminator();

	/**
	 * @return parameter type
	 */
	BCnPlanningParameterType getParameterType();

	/**
	 * @return discriminator codes
	 */
	String getDiscriminatorCodes();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * @return correction in days
	 */
	Integer getCorrectionInDays();

	/**
	 * @return description
	 */
	String getDescription();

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
