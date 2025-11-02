package com.bcpraha.prj.psafs.pl.to.exception.car;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCarModelSetOverlappingExceptionDataOTO}
 * </p>
 * <p>
 * Description: Car model set overlapping exception data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.03.2021 16:31
 */
@PlTO
public interface BCiCarModelSetOverlappingExceptionDataOTO extends BCiOutputDataObject {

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
	 * @return car model set list
	 */
	List<BCiCarModelSetOverlappingInfoOTO> getCarModelSetList();

}
