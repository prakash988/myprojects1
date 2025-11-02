package com.bcpraha.prj.sdbp.bl.common.to.admin.planning;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDiscriminator;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterType;

/**
 * <p>
 * Title: {@link BCiCorrectionPlanningParameterItemOTO}
 * </p>
 * <p>
 * Description: Correction planning parameter item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 9:46
 */
@PlTO(idProperty = "correctionPlanningParameterId")
@BlTO
public interface BCiCorrectionPlanningParameterItemOTO extends BCiOutputDataObject {

	/**
	 * @return standard planning parameter id
	 */
	BCcDataId getCorrectionPlanningParameterId();

	/**
	 * @return correction planning parameter code
	 */
	String getCorrectionPlanningParameterCode();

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
