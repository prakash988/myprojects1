package com.bcpraha.prj.psafs.pl.to.exception.car;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCarModelOverlappingExceptionDataOTO}
 * </p>
 * <p>
 * Description: Car model overlapping exception data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.03.2021 15:49
 */
@PlTO
public interface BCiCarModelOverlappingExceptionDataOTO extends BCiOutputDataObject {

	/**
	 * Gets message.
	 *
	 * @return the message
	 */
	String getMessage();

	/**
	 * @return suggestion
	 */
	String getSuggestion();

	/**
	 * Gets period list.
	 *
	 * @return the period list
	 */
	List<BCiCarModelOverlappingPeriodOTO> getPeriodList();

}
