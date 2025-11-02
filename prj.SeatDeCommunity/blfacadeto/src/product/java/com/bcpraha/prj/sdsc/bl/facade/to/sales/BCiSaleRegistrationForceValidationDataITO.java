package com.bcpraha.prj.sdsc.bl.facade.to.sales;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSaleRegistrationForceValidationDataITO}
 * </p>
 * <p>
 * Description: Saůe registration force validation data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.03.2024 17:10
 */
@PlTO
public interface BCiSaleRegistrationForceValidationDataITO extends BCiInputDataObject {

	/**
	 * @return sale registration id
	 */
	@NotNull
	BCcDataId getSaleRegistrationId();

	/**
	 * @return sale registration validation item
	 */
	List<BCiSaleRegistrationForceValidationItemITO> getSaleForceValidationList();

}
