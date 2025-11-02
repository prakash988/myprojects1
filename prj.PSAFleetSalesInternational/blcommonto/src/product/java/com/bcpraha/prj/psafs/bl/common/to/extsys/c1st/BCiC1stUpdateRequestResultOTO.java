package com.bcpraha.prj.psafs.bl.common.to.extsys.c1st;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiC1stUpdateRequestResultOTO}
 * </p>
 * <p>
 * Description: C1st update request result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 04.10.2022 11:42
 */
public interface BCiC1stUpdateRequestResultOTO extends BCiOutputDataObject {

	/**
	 * @return error
	 */
	BCnExternalC1stError getError();

	/**
	 * @return error message
	 */
	String getErrorMessage();

}
