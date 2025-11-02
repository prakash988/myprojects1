package com.bcpraha.prj.psafs.pl.to.exception.car;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCarModelSetOverlappingInfoOTO}
 * </p>
 * <p>
 * Description: Cr model set overlapping info
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.03.2021 16:33
 */
@PlTO
public interface BCiCarModelSetOverlappingInfoOTO extends BCiOutputDataObject {

	/**
	 * Gets car model set code.
	 *
	 * @return the car model set code
	 */
	String getCarModelSetCode();

	/**
	 * Gets car model set name.
	 *
	 * @return the car model set name
	 */
	String getCarModelSetName();

}
