package com.bcpraha.prj.psafs.pl.to.exception.car;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCarModelOverlappingInfoOTO}
 * </p>
 * <p>
 * Description: Car model overlapping info
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.03.2021 15:53
 */
@PlTO
public interface BCiCarModelOverlappingInfoOTO extends BCiOutputDataObject {

	/**
	 * Gets car model code.
	 *
	 * @return the car model code
	 */
	String getCarModelCode();

	/**
	 * Gets car model name.
	 *
	 * @return the car model name
	 */
	String getCarModelName();

	/**
	 * Gets start date.
	 *
	 * @return the start date
	 */
	Date getStartDate();

	/**
	 * Gets end date.
	 *
	 * @return the end date
	 */
	Date getEndDate();

}
