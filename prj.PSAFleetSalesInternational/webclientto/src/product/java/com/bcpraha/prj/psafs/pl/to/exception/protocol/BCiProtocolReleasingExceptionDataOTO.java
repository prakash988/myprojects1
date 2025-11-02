package com.bcpraha.prj.psafs.pl.to.exception.protocol;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolReleasingExceptionDataOTO}
 * </p>
 * <p>
 * Description: Protocol releasing exception data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.06.2021 15:10
 */
@PlTO
public interface BCiProtocolReleasingExceptionDataOTO extends BCiOutputDataObject {

	/**
	 * @return title
	 */
	String getTitle();

	/**
	 * Gets message.
	 *
	 * @return the message
	 */
	String getMessage();

	/**
	 * @return problem list
	 */
	List<String> getProblemList();

}
