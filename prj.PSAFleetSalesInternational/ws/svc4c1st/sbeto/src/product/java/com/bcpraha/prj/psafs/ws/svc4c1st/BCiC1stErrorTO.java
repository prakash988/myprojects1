package com.bcpraha.prj.psafs.ws.svc4c1st;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiC1stErrorTO}
 * </p>
 * <p>
 * Description: C1ST Error TO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 10.02.2023 13:08
 */
public interface BCiC1stErrorTO extends BCiOutputDataObject {

	/**
	 * Gets error code
	 *
	 * @return error code
	 */
	String getErrorCode();

	/**
	 * Gets error description
	 *
	 * @return error description
	 */
	String getErrorDescription();

}
