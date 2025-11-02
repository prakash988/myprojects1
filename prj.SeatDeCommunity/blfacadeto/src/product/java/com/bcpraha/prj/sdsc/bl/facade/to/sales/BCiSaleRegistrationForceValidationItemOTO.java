package com.bcpraha.prj.sdsc.bl.facade.to.sales;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiSaleRegistrationForceValidationItemOTO}
 * </p>
 * <p>
 * Description: Sale registration force validation item OTO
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
@BlTO
public interface BCiSaleRegistrationForceValidationItemOTO extends BCiOutputDataObject {

	/**
	 * @return competition id
	 */
	BCcDataId getCompetitionId();

	/**
	 * @return competition name
	 */
	String getCompetitionName();

	/**
	 * @return is force validation
	 */
	boolean isForceValidation();

	/**
	 * @return description
	 */
	String getDescription();

	/**
	 * @return modification permission level
	 */
	BCnPermissionLevel getSaleRegistrationForceValidationItemModificationPermissionLevel();

}
