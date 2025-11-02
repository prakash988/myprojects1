package com.bcpraha.prj.hdsm.common.to.retailforecast;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;

/**
 * <p>
 * Title: {@link BCiVertriebKanalListParamsITO}
 * </p>
 * <p>
 * Description: BCiVertriebKanalListParamsITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 11/25/2020 10:43 AM
 */
@PlTO
public interface BCiVertriebKanalListParamsITO extends BCiInputDataObject {
	/**
	 * @return year parametr
	 */
	@NotNull
	Integer getYear();

	/**
	 * @return month parametr
	 */
	@NotNull
	BCnMonat getMonat();
}
