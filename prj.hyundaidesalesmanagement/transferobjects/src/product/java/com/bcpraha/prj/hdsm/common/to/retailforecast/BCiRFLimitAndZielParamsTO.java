package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;

/**
 * <p>
 * Title: {@link BCiRFLimitAndZielParamsTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 12/3/2020 10:48 AM
 */
@PlTO
public interface BCiRFLimitAndZielParamsTO {

	Integer getJahr();
	BCnMonat getMonat();
}
