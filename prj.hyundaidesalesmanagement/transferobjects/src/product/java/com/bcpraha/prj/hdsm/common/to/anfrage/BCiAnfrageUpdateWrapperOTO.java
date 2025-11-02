package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiAnfrageUpdateWrapperOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 02-11-2023 12:22
 */
public interface BCiAnfrageUpdateWrapperOTO extends BCiOutputDataObject {

	/**
	 * @return error message
	 * if null, no error occured
	 */
	String getErrorMessage();

	/**
	 * @return timestamp
	 */
	Long getTimestamp();
}