package com.bcpraha.prj.psafs.pl.to.exception.car;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCarModelOverlappingPeriodOTO}
 * </p>
 * <p>
 * Description: Car model overlapping period
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.03.2021 15:52
 */
@PlTO
public interface BCiCarModelOverlappingPeriodOTO extends BCiOutputDataObject {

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

	/**
	 * @return car model list
	 */
	List<BCiCarModelOverlappingInfoOTO> getCarModelList();

}
