package com.bcpraha.prj.psafs.bl.common.to.extsys.c1st;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiC1stRequestResultOTO}
 * </p>
 * <p>
 * Description: C1st request result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.09.2022 11:42
 */
public interface BCiC1stRequestResultOTO<T extends BCiOutputDataObject> extends BCiOutputDataObject {

	/**
	 * @return data
	 */
	T getData();

	/**
	 * @return error
	 */
	BCnExternalC1stError getError();

	/**
	 * @return error message
	 */
	String getErrorMessage();

}
