package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiStichtagYearOTO}
 * </p>
 * <p>
 * Description: BCiStichtagYearOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 10/20/2020 3:39 PM
 */
@PlTO
public interface BCiStichtagYearOTO extends BCiOutputDataObject {
	Integer getJahr();
	Integer getMaxMonat();
}
