package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiValidateCarModelSetTestParameter}
 * </p>
 * <p>
 * Description: validate car model set test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/12/2019 10:06 AM
 */
public interface BCiValidateCarModelSetTestParameter {
	/**
	 * Gets car line
	 *
	 * @return car line id
	 */
	BCcDataId getCarLineId();

	/**
	 * Gets car model attribute test parameter list
	 *
	 * @return car model attribute test parameter list
	 */
	List<List<BCiCarModelAttributeTestParameter>> getCarModelAttributeTestParameterList();

	/**
	 * Gets expected car model set validation
	 *
	 * @return expected car model set validation
	 */
	boolean getExpectedCarModelSetValidation();
}
