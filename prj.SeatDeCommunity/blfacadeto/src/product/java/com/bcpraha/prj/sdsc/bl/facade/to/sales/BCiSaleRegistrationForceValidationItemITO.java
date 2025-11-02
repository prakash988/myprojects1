package com.bcpraha.prj.sdsc.bl.facade.to.sales;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSaleRegistrationForceValidationItemITO}
 * </p>
 * <p>
 * Description: Sale registration force validation item ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.03.2024 17:03
 */
@PlTO
public interface BCiSaleRegistrationForceValidationItemITO extends BCiInputDataObject {

	/**
	 * @return competition id
	 */
	BCcDataId getCompetitionId();

	/**
	 * @return is force validation
	 */
	boolean isForceValidation();

	/**
	 * @return description
	 */
	String getDescription();

}
