package com.bcpraha.prj.psafs.bl.common.to.extsys.c1st;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiC1stProtocolUpdateRequestResultOTO}
 * </p>
 * <p>
 * Description: C1st protocol update request result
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
public interface BCiC1stProtocolUpdateRequestResultOTO extends BCiC1stUpdateRequestResultOTO, BCiOutputDataObject {

	/**
	 * @return c1st protocol id
	 */
	String getC1stProtocolId();

}
