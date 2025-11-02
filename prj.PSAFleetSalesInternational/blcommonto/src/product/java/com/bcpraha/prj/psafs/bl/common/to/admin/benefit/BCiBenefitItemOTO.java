package com.bcpraha.prj.psafs.bl.common.to.admin.benefit;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiBenefitItemOTO}
 * </p>
 * <p>
 * Description: Benefit Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24.05.2021 14:07
 */
@PlTO(idProperty = "benefitId")
@BlTO
public interface BCiBenefitItemOTO extends BCiOutputDataObject {

	/**
	 * Gets benefit id.
	 *
	 * @return the benefit id
	 */
	BCcDataId getBenefitId();

	/**
	 * Gets market name.
	 *
	 * @return market name
	 */
	String getMarketName();

	/**
	 * Gets benefit code.
	 *
	 * @return benefit code
	 */
	String getBenefitCode();

	/**
	 * Gets benefit name.
	 *
	 * @return benefit name
	 */
	String getBenefitName();

	/**
	 * Gets default description.
	 *
	 * @return default description
	 */
	String getDefaultDescription();

	/**
	 * @return created at
	 */
	Date getCreatedAt();

	/**
	 * @return created by user name
	 */
	String getCreatedByUserName();

	/**
	 * @return changed at
	 */
	Date getChangedAt();

	/**
	 * @return changed by username
	 */
	String getChangedByUserName();

}
