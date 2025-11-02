package com.bcpraha.prj.sdsc.bl.facade.to.sales;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiSaleRegistrationForceValidationDataOTO}
 * </p>
 * <p>
 * Description: Sale registration force validation data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.03.2024 17:02
 */
@PlTO
public interface BCiSaleRegistrationForceValidationDataOTO extends BCiOutputDataObject {

	/**
	 * @return sale registration id
	 */
	@NotNull
	BCcDataId getSaleRegistrationId();

	/**
	 * @return sale registration validation item
	 */
	@Valid
	@NotNull
	List<BCiSaleRegistrationForceValidationItemOTO> getSaleForceValidationList();

	/**
	 * @return modification permission level
	 */
	BCnPermissionLevel getSaleRegistrationForceValidationDataModificationPermissionLevel();

}
